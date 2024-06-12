package cl.fonasa.bas.logic;

import java.util.Date;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.fonasa.bas.api.model.PrestacionValorizada;
import cl.fonasa.bas.api.model.ValorizacionV2Response;
import cl.fonasa.jpa.entities.DetalleBasEntity;
import cl.fonasa.jpa.repositories.DetalleBasRepository;

/**
 * @author Pedro Carrasco
 * @date 06-10-2021
 */
@Service
public class DetallePrestacionesService {
	
	@Autowired
	DetalleBasRepository detalleBasRepository;
	
	
	private static final Logger log = LoggerFactory.getLogger(DetallePrestacionesService.class);

	
	public void registrarDetalleBAS(ValorizacionV2Response respuestaValorizada, String idEncuentro,
			String rutMedicoTratante) {
		log.debug("INICIO:registrarDetalleBAS");

		try {

			log.debug("ELIMINA_DET:"+idEncuentro);
			detalleBasRepository.deleteByIdEncuentro(idEncuentro);
			log.debug("ELIMINA_DET_OK:"+idEncuentro);

			for (PrestacionValorizada item : respuestaValorizada.getBonoValorizado().getPrestacionesValorizadas()) {
				DetalleBasEntity entity = new DetalleBasEntity();
				UUID uuid = UUID.randomUUID();
				entity.setIdBasDetalle(uuid.toString());
				entity.setCantidad(item.getCantidad());
				entity.setEstado(item.getEstado());
				entity.setCodigoPrestacion(item.getCodigo());
				entity.setGlosa(item.getGlosa());
				// entity.setItemPrestacion(item.get);
				entity.setMontoBonificado(item.getMontoBonificado());
				entity.setMontoCopago(item.getMontoCopago());
				entity.setMontoPrestacion(item.getMontoTotal());
				entity.setMontoPrestamo(item.getMontoPrestamo());
				entity.setMontoSeguro(item.getMontoSeguro());
				entity.setRecargoHorario(item.getRecargo());
				entity.setCreacion(new Date());
				entity.setRutTratante(rutMedicoTratante);
				entity.setIdEncuentro(idEncuentro);
				// entity.setFolioBas(Integer.parseInt(bono.getFolio()));
				detalleBasRepository.save(entity);
			}
			log.debug("FIN:registrarDetalleBAS");

		} catch (Exception e) {
			log.debug("error al intentar guardar el detalle del bas");
			log.debug(e.getLocalizedMessage());
		}

	}

}
