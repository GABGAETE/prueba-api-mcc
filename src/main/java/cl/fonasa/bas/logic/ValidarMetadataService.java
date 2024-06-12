package cl.fonasa.bas.logic;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.SuperRequest;
import cl.fonasa.bas.excepciones.ProcesarRequerimientoExcepcion;
import cl.fonasa.bas.excepciones.RUNInvalidoException;
import cl.fonasa.bas.excepciones.RegistroNoEncontradoExcepcion;
import cl.fonasa.bas.util.RUNHelper;
import cl.fonasa.jpa.entities.EncuentroEntity;
import cl.fonasa.jpa.repositories.EncuentroRepository;

@Service
public class ValidarMetadataService implements ValidarGenericoService {
	@Autowired
	EncuentroRepository encuentroRepository;
	private static final Logger log = LoggerFactory.getLogger(cl.fonasa.bas.logic.ValidarMetadataService.class);

	public void validarRequest(SuperRequest request)
			throws ProcesarRequerimientoExcepcion, RegistroNoEncontradoExcepcion, RUNInvalidoException {
		Optional<EncuentroEntity> encuentro = this.encuentroRepository.findById(request.getIdEncuentroMedico());

		if (encuentro.isPresent()) {

			boolean correspondeBeneficiario = request.getRunBeneficiario()
					.equals(((EncuentroEntity) encuentro.get()).getBeneficiario());
			boolean correspondeSucursal = request.getCodigoSucursal()
					.equals(((EncuentroEntity) encuentro.get()).getSucursal());
			boolean correspondePrestador = request.getRutPrestador()
					.equals(((EncuentroEntity) encuentro.get()).getPrestador());
			boolean correspondeUsuario = request.getRutUsuarioAplicacion()
					.equals(((EncuentroEntity) encuentro.get()).getUsuario());

			if (!correspondeBeneficiario) {
				throw new ProcesarRequerimientoExcepcion("No corresponde Beneficiario:" + request.getRunBeneficiario());
			}
//			if (!correspondeSucursal) {
//				throw new ProcesarRequerimientoExcepcion(
//						"No Corresponde Codigo de Sucursal:" + request.getCodigoSucursal());
//			}
			if (!correspondePrestador) {
				throw new ProcesarRequerimientoExcepcion("No Corresponde Prestador:" + request.getRutPrestador());
			}
			if (!correspondeUsuario) {
				throw new ProcesarRequerimientoExcepcion("No Corresponde usuario:" + request.getRutUsuarioAplicacion());
			}
		} else {
			throw new RegistroNoEncontradoExcepcion(
					"No existe el encuentro médico asociado a la petición :" + request.getIdEncuentroMedico());
		}

		log.debug(((EncuentroEntity) encuentro.get()).getCreacion() + "");
	}

	public void validarRutsEnRequest(SuperRequest request) throws RUNInvalidoException {
		RUNHelper.validarRUN(request.getRunBeneficiario());
		RUNHelper.validarRUN(request.getRutPrestador());
		RUNHelper.validarRUN(request.getRutUsuarioAplicacion());
	}
}
