package cl.fonasa.bas.logic;

import cl.fonasa.bas.util.Constantes;
import cl.fonasa.jpa.entities.BitacoraEncuentroEntity;
import cl.fonasa.jpa.repositories.BitacoraEncuentroRepository;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BitacoraService {
	@Autowired
	BitacoraEncuentroRepository repository;
	
	private static final Logger log = LoggerFactory.getLogger(BitacoraService.class);


	public void crearRegistro(String idEncuentro, int codigo, String metadata) {
		try {
			BitacoraEncuentroEntity registro = new BitacoraEncuentroEntity();
			UUID uuid = UUID.randomUUID();
			registro.setIdentificador(uuid.toString());
			registro.setEncuentro(idEncuentro);
			registro.setCodigo(codigo);
			registro.setMetadata(metadata);
			registro.setGlosa(Constantes.GLOSAS_ESTADOS[codigo]);
			this.repository.save(registro);
		} catch (Exception exception) {
			log.error("error al crearRegistro");
			// TODO Auto-generated catch block
			exception.printStackTrace();
		}
	}
	
	
	public void crearRegistroError(String idEncuentro, int codigo, String metadata) {
		try {
			BitacoraEncuentroEntity registro = new BitacoraEncuentroEntity();
			UUID uuid = UUID.randomUUID();
			registro.setIdentificador(uuid.toString());
			registro.setEncuentro(idEncuentro);
			registro.setCodigo(codigo);
			registro.setMetadata(metadata);
			registro.setGlosa("ERROR_"+Constantes.GLOSAS_ESTADOS[codigo]);
			this.repository.save(registro);
		} catch (Exception exception) {
			log.error("error al crearRegistro");
			// TODO Auto-generated catch block
			exception.printStackTrace();
		}
	}
	
	public void crearRegistroLibre(String idEncuentro, String glosa, String metadata) {
		try {
			BitacoraEncuentroEntity registro = new BitacoraEncuentroEntity();
			UUID uuid = UUID.randomUUID();
			registro.setIdentificador(uuid.toString());
			registro.setEncuentro(idEncuentro);
			registro.setCodigo(0);
			registro.setMetadata(metadata);
			registro.setGlosa(glosa);
			this.repository.save(registro);
		} catch (Exception exception) {
			log.error("error al crearRegistro");
			// TODO Auto-generated catch block
			exception.printStackTrace();
		}
	}

}
