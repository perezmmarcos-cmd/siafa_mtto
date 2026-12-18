package hildebrando.framework.util.remote;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.domicilios.DomiciliosService;

/**
 * Validaciones y consulta de catalogos remotos, correspondientes a modulo de Domicilios. 
 * 
 * @author amarroquin
 */
public class RDomiciliosBean {
	protected static final Log log = LogFactory.getLog(RDomiciliosBean.class);
	
	private DomiciliosService domiciliosManejador;
	
	/**
	 * Valida si la cadena es un codigo postal
	 * 
	 * @param cp
	 * @return
	 */
	public Boolean isCodigoPostal(String cp) {
		log.debug("Verifificando si "+cp+" es codigo postal registrado en el sistema.");
		boolean is = false;
		try {
			is = domiciliosManejador.isCodigoPostal(cp);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return is;
	}

	/**
	 * Acceso remoto a ciudades mediante codigo postal
	 * 
	 * @param cp
	 * @return
	 */
	public List<ClaveDescripcion> consultarCiudades(String cp) {
		log.debug("Consultando ciudades dentro del codigo postal "+cp);
		List<ClaveDescripcion> ciudadesList = new ArrayList<ClaveDescripcion>();
		try {
			ciudadesList = domiciliosManejador.consultarCatalogoCiudades(cp);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ciudadesList;
	}

	/**
	 * Acceso remoto a colonias mediante codigo postal
	 * 
	 * @param cp
	 * @return
	 */
	public List<ClaveDescripcion> consultarColonias(String cp) {
		log.debug("Consultando colonias dentro del codigo postal "+cp);
		List<ClaveDescripcion> coloniasList = new ArrayList<ClaveDescripcion>();
		try {
			coloniasList = domiciliosManejador.consultarCatalogoColonias(cp);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return coloniasList;
	}

	/**
	 * Acceso remoto a estados mediante codigo postal
	 * 
	 * @param cp
	 * @return
	 */
	public List<ClaveDescripcion> consultarEstados(String cp) {
		log.debug("Consultando estados dentro del codigo postal "+cp);
		List<ClaveDescripcion> estadosList = new ArrayList<ClaveDescripcion>();
		try {
			estadosList = domiciliosManejador.consultarCatalogoEstados(cp);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estadosList;
	}
	
	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}

	
}