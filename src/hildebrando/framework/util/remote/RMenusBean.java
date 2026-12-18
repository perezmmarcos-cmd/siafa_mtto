package hildebrando.framework.util.remote;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.persistencia.pojo.SqlMenus;


/**
 * Llamadas remotas a elementos de menu
 * 
 * @author amarroqu
 *
 */
public class RMenusBean extends SessionDWR {
	
	private MenusService menusManejador;
	
	public List<SqlMenus> getSubMenu(final String idPantalla, final Long idUsuario){
		
		List<SqlMenus> elementosList = new ArrayList<SqlMenus>();
		try {
			if (Str.tieneValor(idPantalla)){
				elementosList = menusManejador.obtenerElementosMenu(Long.valueOf(idPantalla),idUsuario);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
				
		return elementosList;
		
	}

	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}



}
