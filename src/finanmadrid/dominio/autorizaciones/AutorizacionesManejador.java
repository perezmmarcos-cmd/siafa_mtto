package finanmadrid.dominio.autorizaciones;



import java.util.HashSet;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.ParametrosBD;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

/**
 * @author amarroqu
 * @version 1.0.0 28-06-2010
 */
public class AutorizacionesManejador extends SiafaManejador implements AutorizacionesService {
	private static final Log log = LogFactory.getLog(AutorizacionesManejador.class);
		
	@Override
	public Set<CatPerfiles> getPerfilesFromUser(CatUsuarios usuario) throws FinanMadridException{
		log.debug("Obteniendo los perfiles del usuario...");
		usuario = (CatUsuarios) findById(usuario.getIdUsuario(),CatUsuarios.class);
		Set<CatPerfiles> perfilesSet = new HashSet<CatPerfiles>();
		for (Object rel : usuario.getRelUsuarioPerfileses()) {
			RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) rel;
			perfilesSet.add(relUsuarioPerfiles.getId().getCatPerfiles());
		}
		return perfilesSet;
	}
	
	@Override
	public CatParametros getFechaBuro() throws FinanMadridException{
		log.debug("Obteniendo fecha de password de BC");
		return (CatParametros) findById(ParametrosBD.BURO_PASSWORD_FECHA.getId(),CatParametros.class);
	}
	
}
