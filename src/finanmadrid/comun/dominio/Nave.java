package finanmadrid.comun.dominio;

import java.util.List;

import finanmadrid.comun.dominio.recursos.AccesoRecurso;
import finanmadrid.persistencia.ext.dao.RelPerfilObjetosExtDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.RelPerfilObjetos;

/**
 * 
 * @author jbaldera
 * 
 */
public class Nave {
	
	public static enum Pantallas {
		PAN_MENU(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU"))), PAN_MENU_SMAF(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU_SMAF"))), // menu
																																							// SubMenuAaperturaFisica
		PAN_MENU_SMAM(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU_SMAM"))), // Submenu
																						// APERTURA
																						// Moral
		PAN_MENU_SMDO(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU_SMDO"))), // Submenu
																						// Datos
																						// Operacion
		PAN_MENU_SMAAF(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU_SMAAF"))), // Submenu
																						// Apertura
																						// Aval
																						// Fisico
		PAN_MENU_SMAAM(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU_SMAAM"))), // Submenu
																						// Apertura
																						// Aval
																						// Moral
		PAN_MENU_FIS(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU_FIS"))), // Menu
																					// Principal
																					// Fisicas
		PAN_MENU_MORA(new Long(AccesoRecurso.pantallas.getMessage("PAN_MENU_MORA")));// Menu
																						// Principal
																						// Moral

		private Long clave;

		private Pantallas(Long clave) {
			this.clave = new Long(clave);
		}

		public Long getClave() {
			return clave;
		}
	}

	// screens
	public static List<RelPerfilObjetos> mkOpsScr(Long idScr, List<CatPerfiles> perfiles) {
		RelPerfilObjetosExtDAO rpodao = new RelPerfilObjetosExtDAO();
		return rpodao.findByPerfiles(idScr, perfiles);
	}

	/**
	 * 
	 * @param idScr
	 * @param perfil
	 * @return
	 */
//	public static List<RelPerfilObjetos> mkOpsScr(Long idScr, Set<CatPerfiles> perfiles) {
//		RelPerfilObjetosExtDAO rpodao = new RelPerfilObjetosExtDAO();
//		return rpodao.findByPerfiles(idScr, perfiles);
//	}
}
