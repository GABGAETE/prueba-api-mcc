package cl.fonasa.bas.logic;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;

import cl.fonasa.bas.api.model.BonoValorizado;
import cl.fonasa.bas.api.model.Prestacion;
import cl.fonasa.bas.api.model.PrestacionValorizada;
import cl.fonasa.bas.api.model.ValorizacionRequest;
import cl.fonasa.bas.api.model.ValorizacionV2Response;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.sonda.ClienteSondaWSVenta;
import cl.fonasa.bas.util.CadenasHelper;
import cl.fonasa.bas.util.Constantes;
import cl.fonasa.jpa.entities.ArancelMultiprestadorEntity;

import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.ArancelMultiprestadorRepository;

import cl.fonasa.jpa.repositories.EncuentroRepository;
import cl.sonda.multiprestador.wsdl.ArrayOfPrestacion;
import cl.sonda.multiprestador.wsdl.ClsLstValPrestacionesIntVE;
import cl.sonda.multiprestador.wsdl.GenBonosIN;
import cl.sonda.multiprestador.wsdl.VALENCINTOUT;

import cl.fonasa.jpa.dto.EstadoFolioEncuentroDTO;

/**
 * @author pacarrasco
 *
 */
@Service
@Transactional
public class ValorizaServiceV3 {

	private static final String VALORIZADO_OK = "VALORIZADO";

	private static final int SONDA_EXITO = 0;

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	ValidarLugarAtencion validarLugarAtencion;

	@Autowired
	ClienteSondaWSVenta sondaWSVenta;

	@Autowired
	EncuentroRepository encuentroRepository;

	@Autowired
	BitacoraService bitacoraService;

	@Autowired
	DetallePrestacionesService detallePrestacionesService;

	@Autowired
	ArancelMultiprestadorRepository arancelMultiprestadorRepository;

	private static final Logger log = LoggerFactory.getLogger(ValorizaServiceV3.class);

	public ValorizacionV2Response valorizar(ValorizacionRequest request) throws ProcesarRequerimientoExcepcion {
		log.debug("INI:Valorizar");
		ValorizacionV2Response response = new ValorizacionV2Response();

		Optional<EncuentroEntity> encuentro = encuentroRepository.findById(request.getIdEncuentroMedico());
		log.debug("ENCONTRADO:" + request.getIdEncuentroMedico());
		try {

			GenBonosIN requestSondaValorizar = armarRequestValorizaSonda(request);
			VALENCINTOUT responseSondaValorizar;

			try {

				responseSondaValorizar = sondaWSVenta.wsValorizar(requestSondaValorizar);
				log.debug(responseSondaValorizar.toString());

			} catch (Exception exception) {
				throw new ProcesarRequerimientoExcepcion(
						"Error integracion interna WsValorizar" + exception.getLocalizedMessage());
			}

			if (responseSondaValorizar.getEstado() == SONDA_EXITO) {
				log.debug("Encuentro valorizado OK:" + request.getIdEncuentroMedico());
				response.setBonoValorizado(mapearValorizaciones(responseSondaValorizar, encuentro.get()));
				detallePrestacionesService.registrarDetalleBAS(response, request.getIdEncuentroMedico(),
						request.getRutPrestador());
				cambiarEstadoEncuentro(request.getIdEncuentroMedico(), VALORIZADO_OK, response.getBonoValorizado(),
						responseSondaValorizar);
				this.bitacoraService.crearRegistroLibre(request.getIdEncuentroMedico(), VALORIZADO_OK,
						responseSondaValorizar.getGloEstado());
			} else {
				log.debug("Encuentro NO valorizado:" + request.getIdEncuentroMedico());
				response.setEstadoCodigo(Constantes.ERROR_CODE_NEGOCIO);
				response.setEstadoGlosa(responseSondaValorizar.getGloEstado());
				this.bitacoraService.crearRegistroLibre(request.getIdEncuentroMedico(), "VALORIZA_ERROR",
						responseSondaValorizar.getGloEstado());
			}

		} catch (HttpServerErrorException e) {
			e.printStackTrace();
			// cambiarEstadoEncuentro(request.getIdEncuentroMedico(), "NO_VALORIZADO", null,
			// null);
			response.setEstadoCodigo(Constantes.ERROR_CODE_SERVIDOR);
			response.setEstadoGlosa("Error integracion interna, CMI Valorizador");
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), Constantes.C_VALORIZA_CUENTA,
					response.getEstadoGlosa());
		} catch (Exception e) {
			e.printStackTrace();
			// cambiarEstadoEncuentro(request.getIdEncuentroMedico(), "NO_VALORIZADO", null,
			// null);
			response.setEstadoCodigo(Constantes.ERROR_CODE_NEGOCIO);
			response.setEstadoGlosa(e.getLocalizedMessage());
			this.bitacoraService.crearRegistro(request.getIdEncuentroMedico(), Constantes.C_VALORIZA_CUENTA,
					e.getLocalizedMessage());
		}

		log.debug("FIN:Valorizar");

		return response;
	}

	/**
	 * 
	 * @param responseBackSonda
	 * @param encuentroEntity
	 * @return
	 */
	private BonoValorizado mapearValorizaciones(VALENCINTOUT responseBackSonda, EncuentroEntity encuentroEntity) {
		log.debug("INICIO:mapearValorizaciones");
		BonoValorizado valorizacion = new BonoValorizado();
		valorizacion.setFechaEmision(CadenasHelper.hoy_yyyyMMdd_HHmmss());
		valorizacion.setFolio("");
		int sumaBonificado = 0;
		int sumaCopago = 0;
		int sumaPrestamo = 0;
		int sumaTotal = 0;

		valorizacion.setRunBeneficiario(encuentroEntity.getBeneficiario());
		valorizacion.setRunTitular(encuentroEntity.getTitular());
		valorizacion.setRutPrestador(encuentroEntity.getPrestador());

		for (ClsLstValPrestacionesIntVE sondaPrestacion : responseBackSonda.getLstValPresta()
				.getClsLstValPrestacionesIntVE()) {
			PrestacionValorizada apiPrestacion = new PrestacionValorizada();
			apiPrestacion.setEstado(0);
			apiPrestacion.setGlosa(buscarGlosaPrestacion(sondaPrestacion.getCodPrestacion().trim()));
			apiPrestacion.setCodigo(sondaPrestacion.getCodPrestacion().trim());
			apiPrestacion.setMontoBonificado((int) sondaPrestacion.getMtoBonif());
			apiPrestacion.setMontoCopago((int) sondaPrestacion.getMtoCopago());
			apiPrestacion.setMontoPrestamo((int) sondaPrestacion.getMtoPrestamo());
			apiPrestacion.setMontoSeguro((int) sondaPrestacion.getCodCiaSeg());
			apiPrestacion.setMontoTotal((int) sondaPrestacion.getMtoTotal());
			apiPrestacion.setRecargo(sondaPrestacion.getRecargo());
			apiPrestacion.setCantidad((int) sondaPrestacion.getCantidad());
			valorizacion.setNivel(Integer.parseInt(sondaPrestacion.getNivel()));
			valorizacion.getPrestacionesValorizadas().add(apiPrestacion);
			valorizacion.setRecargo(sondaPrestacion.getRecargo());

			sumaBonificado = sumaBonificado + (int) sondaPrestacion.getMtoBonif();
			sumaCopago = sumaCopago + (int) sondaPrestacion.getMtoCopago();
			sumaPrestamo = sumaPrestamo + (int) sondaPrestacion.getMtoPrestamo();
			sumaTotal = sumaTotal + (int) sondaPrestacion.getMtoTotal();
		}

		valorizacion.setMontoBonificado(sumaBonificado);
		valorizacion.setMontoCopago(sumaCopago);
		valorizacion.setMontoPrestamo(sumaPrestamo);
		valorizacion.setMontoTotal(sumaTotal);
		log.debug("FIN:mapearValorizaciones");
		return valorizacion;
	}

	private String buscarGlosaPrestacion(String codPrestacion) {
		Optional<ArancelMultiprestadorEntity> prestacion;
		log.debug("INI:buscarGlosaPrestacion: "+codPrestacion);
		try {
			prestacion = arancelMultiprestadorRepository.findById(codPrestacion);
			log.debug("PRESTACION: "+prestacion.get());
			log.debug("FIN:buscarGlosaPrestacion");
			return prestacion.get().getDescripcion();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "";
		}
	}

	private GenBonosIN armarRequestValorizaSonda(ValorizacionRequest request) {
		log.debug("INI:armarRequestValorizaSonda");
		GenBonosIN requestBackend = new GenBonosIN();

		requestBackend.setFechaEmision(request.getFechaEmision());
		ArrayOfPrestacion listaBackendPrestaciones = new ArrayOfPrestacion();
		requestBackend.setListaPrestaciones(listaBackendPrestaciones);
		requestBackend.setRutBeneficiario(request.getRunBeneficiario());
		requestBackend.setRutPrestador(request.getRutPrestador());

		int i = 1;
		for (Prestacion prestacion : request.getPrestaciones().getPrestacion()) {
			log.debug("Valorizando Prestacion {}", prestacion.getCodigo());
			validarLugarAtencion.validar(request.getRutPrestador(), request.getCodigoSucursal(), prestacion.getCodigo(),
					request.getIdEncuentroMedico());
			cl.sonda.multiprestador.wsdl.Prestacion prestacionBackend = new cl.sonda.multiprestador.wsdl.Prestacion();
			prestacionBackend.setCantidad((short) prestacion.getCantidad());
			prestacionBackend.setCodPrestacion(prestacion.getCodigo());
			prestacionBackend.setCorrelativo((short) i);
			prestacionBackend.setRecargo(prestacion.getRecargo());
			prestacionBackend.setRutPrestador(prestacion.getRutPrestadorTratante());
			listaBackendPrestaciones.getPrestacion().add(prestacionBackend);
			i = i + 1;
		}

		log.debug("FIN:armarRequestValorizaSonda");
		return requestBackend;
	}

	private void cambiarEstadoEncuentro(String idEncuentroMedico, String nuevoEstado, BonoValorizado bono,
			VALENCINTOUT responseSondaValorizar) {
		Optional<EncuentroEntity> encuentro = encuentroRepository.findById(idEncuentroMedico);
		if (encuentro.isPresent()) {
			EncuentroEntity registro = encuentro.get();
			registro.setEstado(nuevoEstado);
			if (bono != null) {
				// registro.setFolioBono(Integer.valueOf(bono.getFolio()));
				registro.setMtoCopago((int) bono.getMontoCopago());
				registro.setMtoTotal((int) bono.getMontoTotal());
				registro.setMtoBonificado((int) bono.getMontoBonificado());
				registro.setNivelAtencion((int) bono.getNivel());
				registro.setTitular(bono.getRunTitular());
			}
			if (responseSondaValorizar != null) {
				long codigoValorizacion = responseSondaValorizar.getCodigoValor();
				registro.setCodigoValorizacion(codigoValorizacion);
			}
			log.debug("Guardando el estado {} para el encuentro {}", nuevoEstado, idEncuentroMedico);
			encuentroRepository.save(registro);
		}
	}


	public EstadoFolioEncuentroDTO obtenerEstadoYFolioEncuentro(String idEncuentroMedico) {
	    Optional<EncuentroEntity> encuentro = encuentroRepository.findById(idEncuentroMedico);
	    if (encuentro.isPresent()) {
	        EncuentroEntity entity = encuentro.get();
	        String estado = entity.getEstado();
			String folio = entity.getFolioBono() != 0 ? Integer.toString(entity.getFolioBono()) : null;
	        return new EstadoFolioEncuentroDTO(estado, folio);
	    }
	    return null;
	}
}
