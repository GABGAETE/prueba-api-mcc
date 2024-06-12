package cl.fonasa.bas.logic;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.AccionBonoResponse;
import cl.fonasa.bas.api.model.SuperRequest;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.sonda.ClienteSondaWSVenta;
import cl.fonasa.bas.util.Constantes;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.entities.ReversaEntity;
import cl.fonasa.jpa.repositories.EncuentroRepository;
import cl.fonasa.jpa.repositories.ReversaRepository;
import cl.sonda.multiprestador.wsdl.AccionBonosIN;
import cl.sonda.multiprestador.wsdl.AccionBonosOUT;
import cl.sonda.multiprestador.wsdl.ArrayOfDatoBono;
import cl.sonda.multiprestador.wsdl.DatoBono;
import cl.sonda.multiprestador.wsdl.ResultadoBono;

@Service
public class AccionBonoService {
	private static final String ESTADO_REVERSA_ANULADO = "ANULADO";
	private static final String ESTADO_REVERSA_DEVUELTO = "DEVUELTO";
	private static final int ESTADO_REGISTRO_ATENCION_ACTIVA_BAS = 6;

	@Autowired
	EncuentroRepository encuentroRepository;

	@Autowired
	ReversaRepository reversaRepository;

	@Autowired
	ClienteSondaWSVenta clienteSonda;

	@Autowired
	BitacoraService bitacoraService;

	private static final Logger log = LoggerFactory.getLogger(AccionBonoService.class);

	public AccionBonoResponse procesarPeticion(SuperRequest request, short accionAnular)
			throws ProcesarRequerimientoExcepcion {
		log.debug("Anulando");
		Optional<EncuentroEntity> registroEncontrado = this.encuentroRepository
				.findById(request.getIdEncuentroMedico());

		AccionBonoResponse response = new AccionBonoResponse();

		validarTransaccionesPrevias(request.getIdEncuentroMedico(), accionAnular);

		// Avisar a Sonda
		try {
			AccionBonosIN wsAccionBonos = new AccionBonosIN();
			wsAccionBonos.setAccion(accionAnular);
			ArrayOfDatoBono bonosAnulando = new ArrayOfDatoBono();
			DatoBono bonoAnulando = new DatoBono();
			bonoAnulando.setFolio(registroEncontrado.get().getFolioBono());
			bonoAnulando.setMtoCopago(registroEncontrado.get().getMtoCopago());
			bonoAnulando.setRutBeneficiario(registroEncontrado.get().getBeneficiario());
			bonosAnulando.getDatoBono().add(bonoAnulando);
			wsAccionBonos.setListaBonos(bonosAnulando);
			// wsAccionBonos.setSucursal(value);
			AccionBonosOUT sonda = clienteSonda.wsAccionBonos(wsAccionBonos);
			ResultadoBono bonoAnulado = sonda.getListaBonos().getResultadoBono().get(0);
			response.setEstadoGlosa(bonoAnulado.getFolio() + "-" + bonoAnulado.getEstadoGlosa());

			// EVALUAR RESPUES DE SONDA Y GENERAR EXCEPCION EN CASO QUE CORRESPONDA
			if (sonda.getEstado() == 0) {
				ReversaEntity reversa = registrarTransaccionExitosa(registroEncontrado, accionAnular);
				response.setReversa(reversa);
				EncuentroEntity encuentro = registroEncontrado.get();
				encuentro.setEstado(estadoSegunAccion(accionAnular));
				this.encuentroRepository.save(encuentro);
				this.bitacoraService.crearRegistro(registroEncontrado.get().getIdentificador(), 7,
						response.getEstadoGlosa());
			} else {
				throw new ProcesarRequerimientoExcepcion(sonda.getEstadoGlosa());
			}
		} catch (ProcesarRequerimientoExcepcion e) {
			this.bitacoraService.crearRegistroError(registroEncontrado.get().getIdentificador(), 7,
					e.getLocalizedMessage());
			throw e;
		} catch (Exception e) {
			this.bitacoraService.crearRegistroError(registroEncontrado.get().getIdentificador(), 7,
					e.getLocalizedMessage());
			throw new ProcesarRequerimientoExcepcion(e.getLocalizedMessage());
		}

		return response;
	}

	private void validarTransaccionesPrevias(String idEncuentro, short accionAnular)
			throws ProcesarRequerimientoExcepcion {
		Optional<EncuentroEntity> encuentro = encuentroRepository.findById(idEncuentro);
		if (encuentro.isPresent()) {
			if (encuentro.get().getEstado().equals(estadoSegunAccion(accionAnular))) {
				throw new ProcesarRequerimientoExcepcion("Encuentro ya fue " + estadoSegunAccion(accionAnular)
						+ ", BAS " + encuentro.get().getFolioBono());
			} else if (encuentro.get().getEstado()
					.equals(Constantes.GLOSAS_ESTADOS[ESTADO_REGISTRO_ATENCION_ACTIVA_BAS])) {
				throw new ProcesarRequerimientoExcepcion(
						"El bono ya fue utilizado, folio BAS: " + encuentro.get().getFolioBono());
			}
		} else {
			throw new ProcesarRequerimientoExcepcion("No existe encuentro:" + idEncuentro);
		}

	}

	private ReversaEntity registrarTransaccionExitosa(Optional<EncuentroEntity> registroEncontrado,
			short accionAnular) {
		// Registrar reversa
		try {
			ReversaEntity reversaEntity = new ReversaEntity();
			reversaEntity.setCreacion(new Date());
			reversaEntity.setFolioBono(registroEncontrado.get().getFolioBono());
			UUID uuid = UUID.randomUUID();
			reversaEntity.setIdReversa(uuid.toString());
			reversaEntity.setIdEncuentroMedico(registroEncontrado.get().getIdentificador());
			reversaEntity.setMontoBonificado(registroEncontrado.get().getMtoBonificado());
			reversaEntity.setMontoCopago(registroEncontrado.get().getMtoCopago());
			reversaEntity.setRutBeneficiario(registroEncontrado.get().getBeneficiario());
			reversaEntity.setRutPrestador(registroEncontrado.get().getPrestador());
			reversaEntity.setTipo(tipoReversaSegunAccion(accionAnular));
			reversaRepository.save(reversaEntity);
			return reversaEntity;
		} catch (Exception e) {
			log.error(e.getLocalizedMessage());
		}
		return null;
	}

	private String tipoReversaSegunAccion(short accionAnular) {
		String glosa = "";
		switch (accionAnular) {
		case Constantes.CODIGO_ANULACION:
			glosa = "ANULACION";
			break;
		case Constantes.CODIGO_DEVOLUCION:
			glosa = "DEVOULUCION";
			break;

		default:
			break;
		}
		return glosa;
	}

	private String estadoSegunAccion(short accionAnular) {
		String glosa = "";
		switch (accionAnular) {
		case Constantes.CODIGO_ANULACION:
			glosa = ESTADO_REVERSA_ANULADO;
			break;
		case Constantes.CODIGO_DEVOLUCION:
			glosa = ESTADO_REVERSA_DEVUELTO;
			break;

		default:
			break;
		}
		return glosa;
	}
}
