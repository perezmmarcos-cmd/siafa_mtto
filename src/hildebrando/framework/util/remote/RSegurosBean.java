package hildebrando.framework.util.remote;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.seguros.CampaniasService;
import finanmadrid.persistencia.servicios.CatalogosService;

public class RSegurosBean {
	
	private CatalogosService catalogosService;
	private CampaniasService campaniasManejador;

	public List<ClaveDescripcion> consultarCatContactado() {
		try {
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();
			hand = campaniasManejador.consultarCatalogoContactado();
			return hand;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public List<ClaveDescripcion> consultarCatTipoContacto(String id) {
		try {
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();
			hand = campaniasManejador.consultarCatalogoTipoContacto(new Long(id));
			return hand;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public List<ClaveDescripcion> consultarCatEstatus() {
		try {
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();
			hand = campaniasManejador.consultarCatalogoEstatus();
			return hand;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	public List<ClaveDescripcion> consultarCatMotivos(String id) {
		try {
			List<ClaveDescripcion> hand = new ArrayList<ClaveDescripcion>();
			hand = campaniasManejador.consultarCatalogoMotivos(new Long(id));

			return hand;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}
	public void setCampaniasManejador(CampaniasService campaniasManejador) {
		this.campaniasManejador = campaniasManejador;
	}

	
	
}
