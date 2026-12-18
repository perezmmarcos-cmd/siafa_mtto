/**
 * 
 */
package finanmadrid.comun.seguridad;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.menu.Menu;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.seguridad.MenusSqlFilter;
import finanmadrid.persistencia.pojo.CatObjetos;
import finanmadrid.persistencia.pojo.CatPantallas;
import finanmadrid.persistencia.pojo.SqlMenus;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class MenusManejador extends SiafaManejador implements MenusService {
	private final Log log = LogFactory.getLog(MenusManejador.class);
	
	private String RUTA_IMAGEN_TACHE = "/images/tache.gif";
	private String RUTA_IMAGEN_ROJO = "/images/rojo.gif";
	
	public enum OrdenamientoMenu {
		  CLAVE_ASC("co.cve_objeto",SortDirection.ASCENDENTE)
		, CLAVE_DESC("co.cve_objeto",SortDirection.DESCENDENTE)
		, DESCRIPCION_ASC("co.descripcion",SortDirection.ASCENDENTE)
		, DESCRIPCION_DESC("co.descripcion",SortDirection.DESCENDENTE);
		
		private String propiedad;
		private SortDirection orden;
		
		private OrdenamientoMenu(String propiedad, SortDirection orden) {
			this.propiedad = propiedad;
			this.orden = orden;
		}
	
		public String getPropiedad() {
			return propiedad;
		}
		
		public SortDirection getOrden() {
			return orden;
		}
	};
	
	
	public enum TipoObjeto {
		  SIN_CLASIFICACION(0L)
		, BOTON(1L)
		, LIGA(2L)
		, LISTA(3l)
		, PANTALLA_INTERNA(4l);
		
		private final Long clave;

		private TipoObjeto(Long clave) {
			this.clave = clave;
		}

		public Long getClave() {
			return clave;
		}
		
	};
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.seguridad.MenusService#obtenerTituloPantalla(java.lang.Long, java.lang.Long)
	 */
	@Override
	public String obtenerTituloPantalla(Long idPantalla) throws FinanMadridException {
		log.debug("Obteniento nombre de pantalla "+idPantalla + "...");
		try {
			CatPantallas catPantallas = (CatPantallas) findUniqueByProperty("id.cvePantalla", idPantalla, CatPantallas.class);
			return catPantallas.getNombre();			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener elementos de menu");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.seguridad.MenusService#obtenerElementosMenu(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlMenus> obtenerElementosMenu(Long idPantalla, Long idUsuario ) throws FinanMadridException {
		log.debug("Obteniento elementos de menu pantalla "+idPantalla+ " Usuario "+ idUsuario + "...");
		try {
			return obtenerElementosMenu(idPantalla, idUsuario, OrdenamientoMenu.DESCRIPCION_ASC);			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener elementos de menu");
		}
	}
	
	@Override
	public List<SqlMenus> obtenerElementosSubMenu(Long idPantalla, Long idUsuario) throws FinanMadridException {
		log.debug("Obteniento elementos de menu pantalla "+idPantalla+ " Usuario "+ idUsuario + "...");
		try {
			MenusSqlFilter sqlFilter = new MenusSqlFilter(idUsuario,idPantalla,TipoObjeto.PANTALLA_INTERNA.getClave());
			OrdenamientoMenu ordenamientoMenu = OrdenamientoMenu.CLAVE_ASC;
			sqlFilter.setSort(ordenamientoMenu.getPropiedad(), ordenamientoMenu.getOrden());
			
			List<SqlMenus> menu = (List<SqlMenus>) filterService.findBySqlFilter(sqlFilter);
			for (SqlMenus submenu: menu) {
				if (submenu.getCvePantalla() != null) {
					submenu.setSubMenu(obtenerElementosSubMenu(submenu.getCvePantalla(), idUsuario)); 
				}
			}
			return menu;				
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener elementos de menu");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.seguridad.MenusService#obtenerElementosMenu(java.lang.Long, java.lang.Long, finanmadrid.comun.seguridad.MenusManejador.OrdenamientoMenus)
	 */
	@Override
	public List<SqlMenus> obtenerElementosMenu(Long idPantalla, Long idUsuario, OrdenamientoMenu ordenamientoMenu) throws FinanMadridException {
		log.debug("Obteniento elementos de menu pantalla "+idPantalla+ " Usuario "+ idUsuario + "...");
		try {
			
			MenusSqlFilter sqlFilter = new MenusSqlFilter(idUsuario,idPantalla);
			sqlFilter.setSort(ordenamientoMenu.getPropiedad(), ordenamientoMenu.getOrden());
			
			List<SqlMenus> menu = (List<SqlMenus>) filterService.findBySqlFilter(sqlFilter);
			for (SqlMenus submenu: menu) {
				if (submenu.getCvePantalla() != null) {
					submenu.setSubMenu(obtenerElementosMenu(submenu.getCvePantalla(), idUsuario, ordenamientoMenu)); 
				}
			}
			return menu;			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener elementos de menu");
		}
	}
	
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.seguridad.MenusService#obtenerElementoMenu(java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@Override
	public Menu obtenerElementoMenu(final Long idScr, final Long cveObjeto, final String path ) throws FinanMadridException {
		log.debug("Obteniendo elemento menu");
		try {
			Menu mns = new Menu();
			CatObjetos msma = (CatObjetos) findUniqueByProperties(CatObjetos.class, "id.catPantallas.id.cvePantalla = ? and id.cveObjeto = ?",idScr, cveObjeto);
			mns.setDescripcion(msma.getDescripcion());
			mns.setLink(path + msma.getNombre());
			mns.setImagen(path + RUTA_IMAGEN_ROJO);
			mns.setSeleccionado("");
			mns.setTag("0");
			return mns;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener elemento de menu");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.seguridad.MenusService#obtenerElementoSubMenu(java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@Override
	public Menu obtenerElementoSubMenu(final Long idScr, final Long cveObjeto, final String path ) throws FinanMadridException {
		log.debug("Obteniendo elemento sub menu");
		try {
			Menu mns = new Menu();
			CatObjetos msma = (CatObjetos) findUniqueByProperties(CatObjetos.class, "id.catPantallas.id.cvePantalla = ? and id.cveObjeto = ?",idScr, cveObjeto);
			mns.setDescripcion(msma.getDescripcion());
			String param[] = msma.getNombre().split("-");
			mns.setSeleccionado(param[0]);
			mns.setTag(param[1]);
			mns.setLink(path + param[2]);
			mns.setImagen(path + RUTA_IMAGEN_TACHE);
			return mns;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener elemento de menu");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
