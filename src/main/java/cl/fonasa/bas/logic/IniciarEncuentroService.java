package cl.fonasa.bas.logic;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.ContactoResponse;
import cl.fonasa.bas.api.model.InicioEncuentoRequest;
import cl.fonasa.bas.api.model.InicioEncuentoResponse;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoException;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.EncuentroRepository;
import cl.fonasa.xml.bean.WSCertifTrabResponse;

/**
 * se debe utilizar IniciarEncuentroV2Service en su lugar
 * @author Pedro Carrasco
 * @date 17-08-2021
 */
@Service
@Deprecated
public class IniciarEncuentroService {
	private static final String MSG_SIN_DATOS_CONTACTO = "debe actualizar sus datos de contacto (telefono y correo) en www.fonasa.cl";
	private static final int COD_EMISION_PRESENCIAL = 0;
	@Autowired
	EncuentroRepository encuentroRepository;
	@Autowired
	BitacoraService bitacoraService;

	@Autowired
	BuscarBeneficiarioService beneficiarioService;

	public InicioEncuentoResponse procesarRequerimiento(InicioEncuentoRequest request)
			throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoException {
		
		InicioEncuentoResponse response = new InicioEncuentoResponse();
		
		UUID uuid = UUID.randomUUID();

		String uuidString = uuid.toString();
		EncuentroEntity encuentro = new EncuentroEntity();
		encuentro.setEstado("CREADO");
		encuentro.setBeneficiario(request.getRunBeneficiario());
		encuentro.setIdentificador(uuidString);
		encuentro.setPrestador(request.getRutPrestador());
		encuentro.setSucursal(request.getCodigoSucursal());
		encuentro.setUsuario(request.getRutUsuarioAplicacion());
		
		encuentro.setTipoEncuentro(request.getTipoEncuentro());
		
		if (request.getTipoEncuentro() == COD_EMISION_PRESENCIAL) {
			encuentro.setTipoEncuentro(2);
		}

		try {
			WSCertifTrabResponse datosBeneficiario = beneficiarioService.validarBeneficiarioFonasa(request.getRunBeneficiario());
			response.setIdEncuentroMedico(uuidString);
			this.bitacoraService.crearRegistro(encuentro.getIdentificador(), 1, "Beneficiario Válido");
			encuentro.setTitular(datosBeneficiario.getExtRutCotizante());
			encuentro.setTramoIngreso(datosBeneficiario.getExtGrupoIng());
		} catch (ProcesarRequerimientoExcepcion | RegistroNoEncontradoException e) {
			this.bitacoraService.crearRegistro(encuentro.getIdentificador(), 1, e.getLocalizedMessage());
			throw e;
		}
		this.encuentroRepository.save(encuentro);
		return response;
	}
	
	public InicioEncuentoResponse procesarRequerimientoVersionDos(InicioEncuentoRequest request) throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoException {
		ContactoResponse contacto = beneficiarioService.buscarContacto(request.getRunBeneficiario());
		if (contacto.getEmail().equals("")) {
			throw new ProcesarRequerimientoExcepcion(MSG_SIN_DATOS_CONTACTO);
		}
		if (contacto.getTelefono().equals("")) {
			throw new ProcesarRequerimientoExcepcion(MSG_SIN_DATOS_CONTACTO);
		}
		return procesarRequerimiento(request);
	}
}
