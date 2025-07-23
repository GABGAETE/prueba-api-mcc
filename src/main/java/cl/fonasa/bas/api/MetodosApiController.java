package cl.fonasa.bas.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.api.model.AccionBonoResponse;
import cl.fonasa.bas.api.model.BuscarBeneficiarioFullResponse;
import cl.fonasa.bas.api.model.BuscarBeneficiarioRequest;
import cl.fonasa.bas.api.model.BuscarBeneficiarioResponse;
import cl.fonasa.bas.api.model.BuscarPrestacionRequest;
import cl.fonasa.bas.api.model.BuscarPrestacionResponse;
import cl.fonasa.bas.api.model.ConfirmarPagoRequest;
import cl.fonasa.bas.api.model.ConfirmarPagoResponse;
import cl.fonasa.bas.api.model.CopiaBonoRequest;
import cl.fonasa.bas.api.model.CopiaBonoResponse;
import cl.fonasa.bas.api.model.InicioEncuentoRequest;
import cl.fonasa.bas.api.model.InicioEncuentoResponse;
import cl.fonasa.bas.api.model.LugaresAtencionResponse;
import cl.fonasa.bas.api.model.RegistroAtencionRequest;
import cl.fonasa.bas.api.model.SuperRequest;
import cl.fonasa.bas.api.model.SuperResponse;
import cl.fonasa.bas.api.model.ValidarCedulaRequest;
import cl.fonasa.bas.api.model.ValorizacionRequest;
import cl.fonasa.bas.api.model.ValorizacionV2Response;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.excepciones.RUNInvalidoException;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoExcepcion;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoException;
import cl.fonasa.bas.logic.AccionBonoService;
import cl.fonasa.bas.logic.ActivarBonoService;
import cl.fonasa.bas.logic.AutorizacionesService;
import cl.fonasa.bas.logic.BuscarBeneficiarioService;
import cl.fonasa.bas.logic.BuscarPrestacionService;
import cl.fonasa.bas.logic.BuscarSucursalesPrestadorService;
import cl.fonasa.bas.logic.GestionarCopagoServiceV3;
import cl.fonasa.bas.logic.IniciarEncuentroV2Service;
import cl.fonasa.bas.logic.ValidarCedulaService;
import cl.fonasa.bas.logic.ValidarConsistenciaEncuentroService;
import cl.fonasa.bas.logic.ValidarMetadataService;
import cl.fonasa.bas.logic.ValorizaServiceV3;
import cl.fonasa.bas.util.Constantes;
import cl.fonasa.bas.util.RUNHelper;
import cl.fonasa.jpa.dto.EstadoFolioEncuentroDTO;
import cl.fonasa.xml.bean.RespuestaCopiaBono;

/**
 * @author Pedro Carrasco
 * @date 17-08-2021
 */
@RestController
@RequestMapping(value = { "/api/bas" }, produces = { "application/json" })
public class MetodosApiController {

	@Value("${url.copia.bas}")
	private String urlCopiaBono;

	@Autowired
	private BuscarBeneficiarioService buscarBeneficiarioService;
	@Autowired
	private BuscarPrestacionService buscarPrestacion;

	@Autowired
	IniciarEncuentroV2Service iniciarV2EncuentroService;

	@Autowired
	GestionarCopagoServiceV3 copagoService;

	@Autowired
	private ValidarMetadataService validarMetadataService;
	@Autowired
	private ValidarConsistenciaEncuentroService validarConsistenciaService;
	@Autowired
	private ActivarBonoService activarBonoService;
	@Autowired
	private AccionBonoService accionBonoService;
	@Autowired
	private ValidarCedulaService validarCedulaService;

	@Autowired
	private AutorizacionesService autorizacionesService;

	@Autowired
	BuscarSucursalesPrestadorService buscarSucursalesPrestadorService;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	ValorizaServiceV3 valorizaServiceV3;

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/buscar-beneficiario", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> buscarBeneficiario(@RequestBody BuscarBeneficiarioRequest request) {
		aplicarValidaciones((SuperRequest) request, "INICIO");

		BuscarBeneficiarioResponse response = new BuscarBeneficiarioResponse();

		try {
			response = this.buscarBeneficiarioService.buscarRegistro(request);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (RegistroNoEncontradoException e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NO_CONTENT.value());
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (RUNInvalidoException e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/buscar-beneficiario-full", method = RequestMethod.POST)
	public ResponseEntity<BuscarBeneficiarioFullResponse> buscarBeneficiarioFull(
			@RequestBody BuscarBeneficiarioRequest request) {
		aplicarValidaciones((SuperRequest) request, "INICIO");

		BuscarBeneficiarioFullResponse response = new BuscarBeneficiarioFullResponse();

		try {
			response = this.buscarBeneficiarioService.buscarRegistroFull(request);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (RUNInvalidoException e) {
			response.setEstadoGlosa(e.getLocalizedMessage());
			response.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (RegistroNoEncontradoException e) {
			response.setEstadoGlosa(e.getLocalizedMessage());
			response.setEstadoCodigo(HttpStatus.NO_CONTENT.value());
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (Exception e) {
			e.printStackTrace();
			response.setEstadoGlosa(e.getLocalizedMessage());
			response.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(response);
		}
	}

	// @ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/iniciar", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> iniciaEncuentro(@RequestBody InicioEncuentoRequest request) {
		return iniciaEncuentroV2(request);
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/valorizar", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> valorizarEncuentro(@RequestBody ValorizacionRequest request) {
		return valorizarEncuentroCMI(request);
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/confirmar-pago", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> confirmarPago(@RequestBody ConfirmarPagoRequest request) {
		return confirmarPagoVersion2(request);
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/buscar-prestacion", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> buscarPrestacion(@RequestBody BuscarPrestacionRequest request) {
		try {
			aplicarValidaciones((SuperRequest) request, "");
			BuscarPrestacionResponse response = this.buscarPrestacion.procesarRequerimiento(request);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/anular-pago", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> anularPago(@RequestBody SuperRequest request) {
		try {
			SuperResponse response = new SuperResponse();
			aplicarValidaciones(request, "INICIO");

			response = this.accionBonoService.procesarPeticion(request, Constantes.CODIGO_ANULACION);

			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/devolver-bono", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> devolverBono(@RequestBody SuperRequest request) {
		try {
			aplicarValidaciones(request, "INICIO");
			AccionBonoResponse response = this.accionBonoService.procesarPeticion(request, Constantes.CODIGO_DEVOLUCION);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/copia-bono", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> copiaBono(@RequestBody CopiaBonoRequest request) {
		try {
			RespuestaCopiaBono copia = (RespuestaCopiaBono) this.restTemplate
					.getForObject(urlCopiaBono + request.getFolioBono(), RespuestaCopiaBono.class, new Object[0]);
			CopiaBonoResponse response = new CopiaBonoResponse();
			if (copia.getEstado() == 0) {
				response.setUrl(copia.getUrlSalida());
				response.setEstadoGlosa("Folio Encontrado");
				return ResponseEntity.status(HttpStatus.OK).body(response);
			} else {
				response.setEstadoCodigo(HttpStatus.NO_CONTENT.value());
				;
				response.setEstadoGlosa("Folio No Encontrado");
			}
			return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NO_CONTENT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}

	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/registro-atencion", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> registroAtencion(@RequestBody RegistroAtencionRequest request) {
		try {
			SuperResponse response = activarBonoService.activarBono(request);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RegistroNoEncontradoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NO_CONTENT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/validar-cedula", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> validarCedula(@RequestBody ValidarCedulaRequest request) {
		try {
			aplicarValidaciones(request, "INICIO");

			SuperResponse response = validarCedulaService.procesarRequerimiento(request);
			return ResponseEntity.status(HttpStatus.OK).body(response);

		} catch (ProcesarRequerimientoExcepcion e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			e.printStackTrace();
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	private void aplicarValidaciones(SuperRequest request, String flag)
			throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoExcepcion, RUNInvalidoException {

		this.validarMetadataService.validarRutsEnRequest(request);

		if (!flag.equals("INICIO")) {
			this.validarMetadataService.validarRequest(request);
			this.validarConsistenciaService.validarRequest(request);
		}
	}

	@RequestMapping(value = "/v2/iniciar", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> iniciaEncuentroV2(@RequestBody InicioEncuentoRequest request) {

		try {
			aplicarValidaciones((SuperRequest) request, "INICIO");
			autorizacionesService.validarAutorizacionPrestador(request.getRutPrestador(),
					request.getIdEncuentroMedico(), "Iniciar");
			InicioEncuentoResponse registro = this.iniciarV2EncuentroService.procesarRequerimiento(request);
			return ResponseEntity.status(HttpStatus.OK).body(registro);
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RegistroNoEncontradoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NO_CONTENT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	/*
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/v2/valorizar", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> valorizarEncuentroCMI(@RequestBody ValorizacionRequest request) {
		try {
			System.out.println("request.getIdEncuentroMedico() Kar-->"+request.getIdEncuentroMedico());

			
			aplicarValidaciones((SuperRequest) request, "");
			autorizacionesService.validarAutorizacionPrestador(request.getRutPrestador(),
					request.getIdEncuentroMedico(), "Valorizar");
			autorizacionesService.validarAutorizacionPrestacion(request.getPrestaciones().getPrestacion(),
					request.getIdEncuentroMedico(), "Valorizar");
			ValorizacionV2Response response = this.valorizaServiceV3.valorizar(request);
			return ResponseEntity.status(response.getEstadoCodigo()).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}*/

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/v2/valorizar", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> valorizarEncuentroCMI(@RequestBody ValorizacionRequest request) {
		try {
			System.out.println("request.getIdEncuentroMedico() Kr-->" + request.getIdEncuentroMedico());

			// Obtener estado y folio antes de valorizar
			EstadoFolioEncuentroDTO estadoFolio = valorizaServiceV3.obtenerEstadoYFolioEncuentro(request.getIdEncuentroMedico());
			System.out.println("Estado del folio: " + (estadoFolio != null ? estadoFolio.getEstado() : "null"));
			System.out.println("Folio del estado: " + (estadoFolio != null ? estadoFolio.getFolio() : "null"));
			// Solo si existe folio y el estado es DISTINTO de COPAGO_RECEPCIONADO, se valoriza
			if (estadoFolio != null && estadoFolio.getFolio() != null && "COPAGO_RECEPCIONADO".equals(estadoFolio.getEstado())) {
				// NO valorizar, retorna error
				System.out.println("Dentro del if no valoriza mae");
				SuperResponse respuestaErronea = new SuperResponse();
				respuestaErronea.setEstadoGlosa("No se puede valorizar: El folio existe y el estado es COPAGO_RECEPCIONADO");
				respuestaErronea.setEstadoCodigo(HttpStatus.PRECONDITION_FAILED.value());
				return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
			} else {
				// SÍ valorizar
				System.out.println("Dentro del else valoriza an");
				aplicarValidaciones((SuperRequest) request, "");
				autorizacionesService.validarAutorizacionPrestador(request.getRutPrestador(),
						request.getIdEncuentroMedico(), "Valorizar");
				autorizacionesService.validarAutorizacionPrestacion(request.getPrestaciones().getPrestacion(),
						request.getIdEncuentroMedico(), "Valorizar");
				ValorizacionV2Response response = this.valorizaServiceV3.valorizar(request);
				return ResponseEntity.status(response.getEstadoCodigo()).body(response);
			}
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/v2/confirmar-pago", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> confirmarPagoVersion2(@RequestBody ConfirmarPagoRequest request) {
		try {
			aplicarValidaciones((SuperRequest) request, "");
			autorizacionesService.validarAutorizacionPrestador(request.getRutPrestador(),
					request.getIdEncuentroMedico(), "ConfirmarPago");
			ConfirmarPagoResponse response = this.copagoService.procesarCopagoValorizacion(request);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/prestador/sucursales", method = RequestMethod.POST)
	public ResponseEntity<SuperResponse> prestadorBuscarSucursales(@RequestBody SuperRequest request) {
		try {
			RUNHelper.validarRUN(request.getRutPrestador());
			LugaresAtencionResponse response = this.buscarSucursalesPrestadorService
					.buscar(request.getIdEncuentroMedico(), request.getRutPrestador());
			return ResponseEntity.status(response.getEstadoCodigo()).body(response);
		} catch (ProcesarRequerimientoExcepcion e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.NOT_ACCEPTABLE.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (RUNInvalidoException e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.CONFLICT.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		} catch (Exception e) {
			SuperResponse respuestaErronea = new SuperResponse();
			respuestaErronea.setEstadoGlosa(e.getLocalizedMessage());
			respuestaErronea.setEstadoCodigo(HttpStatus.BAD_GATEWAY.value());
			return ResponseEntity.status(HttpStatus.OK).body(respuestaErronea);
		}
	}

}

// Listado de todos los paths de la clase MetodosApiController.java
// Path: /api/bas/buscar-beneficiario
// Path: /api/bas/buscar-beneficiario-full
// Path: /api/bas/iniciar
// Path: /api/bas/valorizar
// Path: /api/bas/confirmar-pago
// Path: /api/bas/buscar-prestacion
// Path: /api/bas/anular-pago
// Path: /api/bas/devolver-bono
// Path: /api/bas/copia-bono
// Path: /api/bas/registro-atencion
// Path: /api/bas/validar-cedula
// Path: /api/bas/v2/iniciar
// Path: /api/bas/v2/valorizar
// Path: /api/bas/v2/confirmar-pago
// Path: /api/bas/prestador/sucursales
