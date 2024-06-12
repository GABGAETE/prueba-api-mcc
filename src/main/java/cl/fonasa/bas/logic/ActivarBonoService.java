package cl.fonasa.bas.logic;

import java.util.Date;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.RegistroAtencionRequest;
import cl.fonasa.bas.api.model.SuperResponse;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoException;
import cl.fonasa.bas.sonda.ClienteSondaWSVenta;
import cl.fonasa.bas.util.Constantes;
import cl.fonasa.jpa.entities.CopagoEntity;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.CopagoRepository;
import cl.fonasa.jpa.repositories.EncuentroRepository;
import cl.sonda.multiprestador.wsdl.ArrayOfBono2Conf;
import cl.sonda.multiprestador.wsdl.Bono2Conf;
import cl.sonda.multiprestador.wsdl.ConfPagoBonosIN;
import cl.sonda.multiprestador.wsdl.ConfPagoBonosOUT;

/**
 * Logica para procesar registro de copago y generar un bono
 * 
 * @author Pedro Carrasco
 * @date 17-08-2021
 * 
 *
 */
@Service
public class ActivarBonoService {
	private static final int ESTADO_REGISTRO_ATENCION_ACTIVA_BAS = 6;

	private static final int ESTADO_COPAGO_RECIBIDO = 5;

	@Autowired
	BitacoraService bitacoraService;

	@Autowired
	CopagoRepository copagoRepository;

	@Autowired
	EncuentroRepository encuentroRepository;

	@Autowired
	ClienteSondaWSVenta clienteSonda;

	@Autowired
	EnviarCorreoService enviarCorreo;

	public SuperResponse activarBono(RegistroAtencionRequest request) throws RegistroNoEncontradoException {

		SuperResponse response = new SuperResponse();

		Optional<CopagoEntity> copago = null;
		Optional<EncuentroEntity> encuentro = null;

		// parte I: buscar registros
		try {
			copago = copagoRepository.findByEncuentro(request.getIdEncuentroMedico());
			encuentro = encuentroRepository.findById(request.getIdEncuentroMedico());
		} catch (Exception e) {
			throw e;
		}

		// parte II: evaluar si existen registro asociados con la peticion

		if (!encuentro.isPresent()) {
			throw new RegistroNoEncontradoException("Encuentro médico no encontrado:" + request.getIdEncuentroMedico());
		}

		if (!encuentro.get().getEstado().equals(Constantes.GLOSAS_ESTADOS[ESTADO_COPAGO_RECIBIDO])) {
			throw new RegistroNoEncontradoException(
					"Estado incorrecto para registro de atención [" + encuentro.get().getEstado() + "]");
		}

		if (!copago.isPresent()) {
			throw new RegistroNoEncontradoException("No hay registros copago: " + request.getIdEncuentroMedico());
		}

		// parte III: procesar con el backend
		try {
			ConfPagoBonosIN confPagoBonosIN = new ConfPagoBonosIN();
			confPagoBonosIN.setRutPrestador(encuentro.get().getPrestador());

			ArrayOfBono2Conf listaBonos = new ArrayOfBono2Conf();
			Bono2Conf bono2 = new Bono2Conf();
			bono2.setEmailBeneficiario(copago.get().getCorreo());
			bono2.setFolio(encuentro.get().getFolioBono());
			bono2.setRutCajero(encuentro.get().getPrestador());
			listaBonos.getBono2Conf().add(bono2);

			confPagoBonosIN.setListaBonos(listaBonos);

			ConfPagoBonosOUT respSonda = this.clienteSonda.wsConfPagoBonos(confPagoBonosIN);

			// response.setEstadoCodigo(respSonda.getWsConfPagoBonosResult().getEstado());
			response.setEstadoGlosa("BAS:" + encuentro.get().getFolioBono() + ":" + respSonda.getEstadoGlosa());

			Date fechaProceso = new Date();
			response.setEstadoTimestamp(fechaProceso);

			try {
				enviarCorreo.notificarRegistroAtencion(request.getIdEncuentroMedico(), request.getRunBeneficiario());
			} catch (Exception exception) {
				exception.printStackTrace();
			}

			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), 6,
					"Atención Realizada:" + request.getFechaHoraAtencion());
			actualizarEstadoEncuentro(request.getIdEncuentroMedico(),
					Constantes.GLOSAS_ESTADOS[ESTADO_REGISTRO_ATENCION_ACTIVA_BAS]);

		} catch (Exception e) {
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), ESTADO_REGISTRO_ATENCION_ACTIVA_BAS,
					e.getLocalizedMessage());
		}

		return response;
	}

	private void actualizarEstadoEncuentro(String idEncuentroMedico, String nuevoEstado) {
		Optional<EncuentroEntity> encuentro = encuentroRepository.findById(idEncuentroMedico);
		if (encuentro.isPresent()) {
			EncuentroEntity registro = encuentro.get();
			registro.setEstado(nuevoEstado);
			encuentroRepository.save(registro);
		}
	}
}