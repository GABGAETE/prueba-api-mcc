package cl.fonasa.bas.logic;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import javax.transaction.Transactional;

import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.BonoValorizado;
import cl.fonasa.bas.api.model.ConfirmarPagoRequest;
import cl.fonasa.bas.api.model.ConfirmarPagoResponse;
import cl.fonasa.bas.api.model.PrestacionValorizada;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.sonda.ClienteSondaWSVenta;
import cl.fonasa.bas.util.Constantes;
import cl.fonasa.jpa.entities.CopagoEntity;
import cl.fonasa.jpa.entities.DetalleBasEntity;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.CopagoRepository;
import cl.fonasa.jpa.repositories.DetalleBasRepository;
import cl.fonasa.jpa.repositories.EncuentroRepository;
import cl.sonda.multiprestador.wsdl.Bono;
import cl.sonda.multiprestador.wsdl.GenerarBonosIN;
import cl.sonda.multiprestador.wsdl.GenerarBonosOUT;
import cl.sonda.multiprestador.wsdl.PrestacionBono;

/**
 * despues de recepcionar un copago esta clase contiene la logica para genear un
 * bono emitido en al core de venta
 * 
 * @author Pedro Carrasco
 * @date 04-10-2022
 */
@Service
@Transactional
public class GestionarCopagoServiceV3 {

	private static final int RESPUESTA_OK_SONDA = 0;

	@Autowired
	BitacoraService bitacoraService;

	@Autowired
	ClienteSondaWSVenta clienteSonda;

	@Autowired
	EncuentroRepository encuentroRepository;

	@Autowired
	CopagoRepository copagoRepository;

	@Autowired
	DetalleBasRepository detalleBasRepository;

	@Autowired
	EnviarCorreoService enviarCorreo;

	/**
	 * @param request
	 * @return
	 */
	public ConfirmarPagoResponse procesarCopagoValorizacion(ConfirmarPagoRequest request) {
		ConfirmarPagoResponse response = new ConfirmarPagoResponse();

		EmailValidator validator = EmailValidator.getInstance();
		if (!validator.isValid(request.getEmailBeneficiario()))
			throw new ProcesarRequerimientoExcepcion("Email ingresado no cumple validación");

		EncuentroEntity encuentro = validarEstadoEncuentro(request);
		borrarRegistrosDeCopagoPrevios(encuentro);
		CopagoEntity nuevoRegistroCopago = registrarCopago(request, encuentro);
		response = generarBonoCopagado(request, encuentro);
//		gestionarNuevoEstado();

		try {
			enviarCorreo.notificarEmisionYcopago(nuevoRegistroCopago, request.getRunBeneficiario());
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return response;
	}

	private CopagoEntity registrarCopago(ConfirmarPagoRequest request, EncuentroEntity encuentro) {

		// Eliminacion de registros previos
		// copagoRepository.deleteByEncuentro(encuentro.getIdentificador());

		UUID uuid = UUID.randomUUID();
		CopagoEntity nuevoRegistroCopago = new CopagoEntity();
		nuevoRegistroCopago.setMontoCopago(request.getMontoCopago());
		nuevoRegistroCopago.setCorreo(request.getEmailBeneficiario());
		nuevoRegistroCopago.setCreacion(new Date());
		nuevoRegistroCopago.setEncuentro(request.getIdEncuentroMedico());
		nuevoRegistroCopago.setIdentificador(uuid.toString());
		copagoRepository.save(nuevoRegistroCopago);

		return nuevoRegistroCopago;
	}

	private void borrarRegistrosDeCopagoPrevios(EncuentroEntity encuentro) {

		// Eliminacion de registros previos
		copagoRepository.deleteByEncuentro(encuentro.getIdentificador());

	}

	/**
	 * Validar que el estado = VALORIZADO y no exista un bono ya asociado
	 * 
	 * @param request
	 * @return
	 */
	private EncuentroEntity validarEstadoEncuentro(ConfirmarPagoRequest request) throws ProcesarRequerimientoExcepcion {
		// Validar que no ha sido generado un bono antes antes
		Optional<EncuentroEntity> encuentro = encuentroRepository.findById(request.getIdEncuentroMedico());

		// ¿Existe el registro?
		if (!encuentro.isPresent())
			throw new ProcesarRequerimientoExcepcion("Encuentro no existe");

		// ¿el encuentro esta valorizado?
		if (!encuentro.get().getEstado().equals("VALORIZADO"))
			throw new ProcesarRequerimientoExcepcion("Solo puede asociar copago un encuentro en estado VALORIZADO");

		// ¿Tiene un bono ya asociado?
		 if (encuentro.get().getFolioBono() > 0)
			 throw new ProcesarRequerimientoExcepcion("Ya tiene un bono asociado, BAS:" + encuentro.get().getFolioBono());

		// ¿el monto de copago corresponde a lo valorizado previamente?
		// if (encuentro.get().getMtoCopago() != request.getMontoCopago())
		// throw new ProcesarRequerimientoExcepcion("Monto copago no corresponde a la
		// valorización");

		return encuentro.get();
	}

	/**
	 * @param request
	 * @param encuentro
	 * @return
	 */
	private ConfirmarPagoResponse generarBonoCopagado(ConfirmarPagoRequest request, EncuentroEntity encuentro) {
		ConfirmarPagoResponse apiResponse = new ConfirmarPagoResponse();

		List<DetalleBasEntity> prestacionesValorizadasAnteriormente = detalleBasRepository
				.findByIdEncuentroMedico(request.getIdEncuentroMedico());

		if (prestacionesValorizadasAnteriormente.isEmpty()) {
			throw new ProcesarRequerimientoExcepcion("No hay prestaciones a valorizar");
		}

		try {
			GenerarBonosIN generarBonosRequest = new GenerarBonosIN();

			generarBonosRequest.setRutBeneficiario(request.getRunBeneficiario());
			generarBonosRequest.setRutPrestador(request.getRutPrestador());
			generarBonosRequest.setCodigoValor(encuentro.getCodigoValorizacion());

			GenerarBonosOUT generarBonosResponse = this.clienteSonda.wsGenerarBonos(generarBonosRequest);

			if (generarBonosResponse.getEstado() == RESPUESTA_OK_SONDA) {

				for (Bono bono : generarBonosResponse.getBonos().getBono()) {

					BonoValorizado nuevoBonoEmitido = new BonoValorizado();
					nuevoBonoEmitido.setFechaEmision(bono.getFechaEmision());
					nuevoBonoEmitido.setFolio("" + bono.getFolio());
					nuevoBonoEmitido.setMontoBonificado(bono.getMtoBonificado());
					nuevoBonoEmitido.setMontoCopago(bono.getMtoCopago());
					nuevoBonoEmitido.setMontoPrestamo(bono.getMtoPrestamo());
					nuevoBonoEmitido.setMontoTotal(bono.getMtoTotal());
					nuevoBonoEmitido.setNivel(Long.parseLong(bono.getNivel()));
					nuevoBonoEmitido.setRecargo(bono.getRecargo());
					nuevoBonoEmitido.setRunBeneficiario(bono.getRutBeneficiario());
					nuevoBonoEmitido.setRunTitular(bono.getRutCotizante());
					nuevoBonoEmitido.setRutPrestador(bono.getRutPrestador());

					List<PrestacionValorizada> prestacionesValorizadas = new ArrayList<>();
					for (PrestacionBono valorizadaSonda : bono.getPrestacionesBono().getPrestacionBono()) {
						PrestacionValorizada presValo = new PrestacionValorizada();
						presValo.setCodigo(valorizadaSonda.getPrestacionCod());
						presValo.setEstado(valorizadaSonda.getEstadoPrestCod());
						presValo.setGlosa(valorizadaSonda.getPrestacionGlosa());
						presValo.setMontoBonificado((int) valorizadaSonda.getMtoBonificado());
						presValo.setMontoCopago((int) valorizadaSonda.getMtoCopago());
						presValo.setMontoPrestamo((int) valorizadaSonda.getMtoPrestamo());
						presValo.setMontoSeguro((int) valorizadaSonda.getMtoSeguro());
						presValo.setMontoTotal((int) valorizadaSonda.getMtoTotal());
						presValo.setRecargo(valorizadaSonda.getRecargo());
						prestacionesValorizadas.add(presValo);
					}
					nuevoBonoEmitido.setPrestacionesValorizadas(prestacionesValorizadas);

					apiResponse.setBonoValorizado(nuevoBonoEmitido);
					cambiarEstadoEncuentro(request.getIdEncuentroMedico(),
							"COPAGO_RECEPCIONADO", nuevoBonoEmitido);
				}
			} else {
				apiResponse.setEstadoCodigo(Constantes.ERROR_CODE_NEGOCIO);
				apiResponse.setEstadoGlosa("Reintente de nuevo. #"+generarBonosResponse.getEstadoGlosa());
				//cambiarEstadoEncuentro(request.getIdEncuentroMedico(), "COPAGO_ERROR", null);
			}

			// registrarDetalleBAS(apiResponse,
			// request.getIdEncuentroMedico(),rutMedicoTratante);
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), Constantes.CE_CONFIRMA_PAGO,
					generarBonosResponse.getEstadoGlosa());
		} catch (ProcesarRequerimientoExcepcion requerimientoExcepcion) {
			requerimientoExcepcion.printStackTrace();
			throw requerimientoExcepcion;
		} catch (Exception e) {
			e.printStackTrace();
			apiResponse.setEstadoCodigo(Constantes.ERROR_CODE_SERVIDOR);
			apiResponse.setEstadoGlosa("Reintente de nuevo. #"+ e.getMessage());
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), Constantes.CE_CONFIRMA_PAGO,
					e.getMessage());
			//cambiarEstadoEncuentro(request.getIdEncuentroMedico(), "COPAGO_ERROR", null);
		}

		return apiResponse;
	}

	/**
	 * @param idEncuentroMedico
	 * @param nuevoEstado
	 * @param bono
	 */
	private void cambiarEstadoEncuentro(String idEncuentroMedico, String nuevoEstado, BonoValorizado bono) {
		Optional<EncuentroEntity> encuentro = encuentroRepository.findById(idEncuentroMedico);
		if (encuentro.isPresent()) {
			EncuentroEntity registro = encuentro.get();
			registro.setEstado(nuevoEstado);
			if (bono != null) {
				registro.setFolioBono(Integer.valueOf(bono.getFolio()));
				registro.setMtoCopago((int) bono.getMontoCopago());
				registro.setMtoTotal((int) bono.getMontoTotal());
				registro.setMtoBonificado((int) bono.getMontoBonificado());
				registro.setNivelAtencion((int) bono.getNivel());
				registro.setTitular(bono.getRunTitular());
			}
			encuentroRepository.save(registro);
		}
	}
}
