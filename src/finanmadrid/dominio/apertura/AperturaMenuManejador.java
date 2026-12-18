package finanmadrid.dominio.apertura;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.seguridad.MenusManejador;
import finanmadrid.constantes.AperturaConstantes.EstadoCivil;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.Pantallas;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.clientes.ClienteFisicoService;
import finanmadrid.dominio.solicitud.SolicitudesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.menu.Menu;
import finanmadrid.persistencia.pojo.VariantesConfianza;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisica;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoral;
import finanmadrid.persistencia.pojo.VwMenuAperFisica;
import finanmadrid.persistencia.pojo.VwMenuAperMoral;
import finanmadrid.persistencia.pojo.VwMenuAperOpera;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;
/**
 * 	@version 20140218 - Reigenieria 
 *  @author AMARROQUIN
 *
 */
public class AperturaMenuManejador extends MenusManejador implements  AperturaMenuService {
	private static Log log =  LogFactory.getLog(AperturaMenuManejador.class);
	
	public enum TIPO_MENU{MENU,SUBMENU};
	
	private String MENU_SELECCIONADO = "1";	
	private String MENU_NO_SELECCIONADO = "2";
	private String RUTA_IMAGEN_PALOMA = "/images/paloma.gif";
	private String RUTA_IMAGEN_VERDE = "/images/verde.gif";
	
	private SolicitudesService solicitudesManejador;
	private ClienteFisicoService clientesManejador; 
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.MenuAperturaService#menuPrincipal(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public List<Menu> menuPrincipal(Long idProsOper, Long idPersona, String pageId, String path, String tipo) throws FinanMadridException {
		log.debug("Consultanto menu principal apertura");
		try {
			
			List<Menu> valores = null;
			if (TipoPersona.FISICA.getId().toString().equals(tipo)) {
				valores = menuPrincipalFisicas(idProsOper, idPersona, pageId, path, tipo);
				
			} else if (TipoPersona.MORAL.getId().toString().equals(tipo)) {
				valores = menuPrincipalMorales(idProsOper, idPersona, pageId, path, tipo);
				
			}
			return valores;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al consultar menu principal");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.MenuAperturaService#subMenuFisica(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public List<Menu> subMenuFisica(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException {
		
		List<Menu> valores = new ArrayList<Menu>();

		Menu menu1 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAF.getClave(), 180L, path);
		Menu menu2 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAF.getClave(), 181L, path);
		Menu menu3 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAF.getClave(), 182L, path);
		Menu menu4 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAF.getClave(), 183L, path);
		Menu menu5 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAF.getClave(), 184L, path);
		Menu menu6 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAF.getClave(), 185L, path);
		Menu menu7 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAF.getClave(), 186L, path);

		verificaTagsFisica(pageId,menu1,menu2,menu3,menu4,menu5,menu6,menu7);
		
		if (idProsOper == null) {
			
			menu2.setSeleccionado(MENU_NO_SELECCIONADO);
			menu3.setSeleccionado(MENU_NO_SELECCIONADO);
			menu4.setSeleccionado(MENU_NO_SELECCIONADO);
			menu6.setSeleccionado(MENU_NO_SELECCIONADO);
			menu7.setSeleccionado(MENU_NO_SELECCIONADO);
			
		} else {
			
			verificaPantallasFisica(idProsOper, path,menu2,menu3,menu4,menu5,menu6,menu7);
			menu1.setImagen(path + RUTA_IMAGEN_PALOMA);
			
		}
		
		valores.add(menu1);
		valores.add(menu2);
		valores.add(menu3);
		valores.add(menu4);
		
		if (idProsOper != null && idPersona != null) {
			SqlProspectosFisicos prospectosFisicos = clientesManejador.consultarProspectoFisico(idProsOper, idPersona, Rol.TITULAR);				
			Long edoCivil = prospectosFisicos.getCveEdoCivil();			
			if (EstadoCivil.CASADO_BIENES_MANCOMUNADOS.getCveEdoCivil().equals(edoCivil) || EstadoCivil.CASADO_SEPARACION_DE_BIENES.getCveEdoCivil().equals(edoCivil)) {
				valores.add(menu5);
			}
		}		
		
		valores.add(menu6);
		valores.add(menu7);
		return valores;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.MenuAperturaService#subMenuFisicaAval(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public List<Menu> subMenuFisicaAval(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException {
		List<Menu> valores = new ArrayList<Menu>();
		
		Menu menu1 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAAF.getClave(), 195L, path);
		Menu menu2 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAAF.getClave(), 196L, path);
		Menu menu3 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAAF.getClave(), 197L, path);
		Menu menu4 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAAF.getClave(), 198L, path);
		
		verificaTagsFisicaAval(pageId,menu1,menu2,menu3,menu4);
		
		if (idProsOper != null && idPersona != null) {
			
			verificaPantallasFisicaAval(idProsOper, idPersona, path,menu2,menu3,menu4);
			menu1.setImagen(path + RUTA_IMAGEN_PALOMA);
			
		} else {
			
			menu2.setSeleccionado(MENU_NO_SELECCIONADO);
			menu3.setSeleccionado(MENU_NO_SELECCIONADO);
			menu4.setSeleccionado(MENU_NO_SELECCIONADO);
		}
		
		valores.add(menu1);
		valores.add(menu2);
		valores.add(menu3);
		valores.add(menu4);

		return valores;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.MenuAperturaService#subMenuMoral(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public List<Menu> subMenuMoral(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException{
		List<Menu> valores = new ArrayList<Menu>();

		Menu menu1 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAM.getClave(), 187L, path);
		Menu menu2 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAM.getClave(), 188L, path);
		Menu menu3 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAM.getClave(), 189L, path);
		Menu menu4 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAM.getClave(), 190L, path);

		verificaTagsMoral(pageId,menu1,menu2,menu3);		
		if (idProsOper == null) {
			menu2.setSeleccionado(MENU_NO_SELECCIONADO);
			menu3.setSeleccionado(MENU_NO_SELECCIONADO);
			menu4.setSeleccionado(MENU_NO_SELECCIONADO);
		} else {
			verificaPantallasMoral(idProsOper, path,menu2,menu3);
			menu1.setImagen(path + RUTA_IMAGEN_PALOMA);
		}
		valores.add(menu1);
		valores.add(menu2);
		valores.add(menu3);
		valores.add(menu4);

		return valores;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.MenuAperturaService#subMenuOperacion(java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public List<Menu> subMenuOperacion(Long idProsOper, String path, String pageId) throws FinanMadridException {
		List<Menu> valores = new ArrayList<Menu>();
		
		Menu menu1 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMDO.getClave(), 191L, path);
		Menu menu2 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMDO.getClave(), 192L, path);
		Menu menu3 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMDO.getClave(), 193L, path);
		Menu menu4 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMDO.getClave(), 194L, path);
		
		verificaTagsOperacion(pageId,menu1,menu2,menu3);
		verificaPantallasOperacion(idProsOper, path,menu1,menu2,menu3,menu4);
		valores.add(menu1);
		valores.add(menu2);
		valores.add(menu3);
		if (validaConfianza(idProsOper)) {
			valores.add(menu4);
		}
		return valores;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.MenuAperturaService#subMenuMoralAval(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public List<Menu> subMenuMoralAval(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException {
		List<Menu> valores = new ArrayList<Menu>();
		
		Menu menu1 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAAM.getClave(), 199L, path);
		Menu menu2 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAAM.getClave(), 200L, path);
		Menu menu3 = obtenerElementoSubMenu(Pantallas.PAN_MENU_SMAAM.getClave(), 201L, path);
		
		
		verificaTagsMoralAval(pageId,menu1,menu2);
		
		if (idProsOper != null && idPersona != null) {
			verificaPantallasMoral(idProsOper, idPersona,path,menu2);
			menu1.setImagen(path + RUTA_IMAGEN_PALOMA);
		} else {
			menu2.setSeleccionado(MENU_NO_SELECCIONADO);
			menu3.setSeleccionado(MENU_NO_SELECCIONADO);
		}
		valores.add(menu1);
		valores.add(menu2);
		valores.add(menu3);

		return valores;
	}

	
	private List<Menu> menuPrincipalFisicas(Long idProsOper, Long idPersona, String pageId, String path, String tipo) throws FinanMadridException {
		
		List<Menu> valores = new ArrayList<Menu>();
		Menu menuP1 = obtenerElementoMenu(Pantallas.PAN_MENU_FIS.getClave(), 202L, path);
		Menu menuP2 = obtenerElementoMenu(Pantallas.PAN_MENU_FIS.getClave(), 203L, path);
		Menu menuP3 = obtenerElementoMenu(Pantallas.PAN_MENU_FIS.getClave(), 204L, path);
		
		if (idProsOper == null) {
			menuP1.setTag("1");
			menuP2.setTag("1");
			menuP3.setTag("1");				
		} else {
			verificaInfTitularFisica(idProsOper, path, menuP1);
			verificaFiadorAvalista(idProsOper, path, menuP2);
			verificaDatosOperacion(idProsOper, path, menuP3);
		}
		verificaPrincipal(pageId,menuP1,null,menuP2,menuP3);
		valores.add(menuP1);
		valores.add(menuP2);
		valores.add(menuP3);
		return valores;
	}
	
	private List<Menu> menuPrincipalMorales(Long idProsOper, Long idPersona, String pageId, String path, String tipo) throws FinanMadridException {
		List<Menu> valores = new ArrayList<Menu>();
		
		Menu menuP1 = obtenerElementoMenu(Pantallas.PAN_MENU_MORA.getClave(), 205L, path);
		Menu menuP2 = obtenerElementoMenu(Pantallas.PAN_MENU_MORA.getClave(), 206L, path);
		Menu menuP3 = obtenerElementoMenu(Pantallas.PAN_MENU_MORA.getClave(), 207L, path);
		Menu menuP4 = obtenerElementoMenu(Pantallas.PAN_MENU_MORA.getClave(), 208L, path);
		
		if (idProsOper == null) {
			menuP1.setTag("1");
			menuP2.setTag("1");
			menuP3.setTag("1");
			menuP4.setTag("1");
		} else {
			verificaInfTitularMoral(idProsOper, path,menuP1);
			verificaInfAccionistas(idProsOper, path, menuP2);
			verificaFiadorAvalista(idProsOper, path, menuP3);
			verificaDatosOperacion(idProsOper, path, menuP4);
		}
		verificaPrincipal(pageId,menuP1,menuP2,menuP3,menuP4);
		valores.add(menuP1);
		valores.add(menuP2);
		valores.add(menuP3);
		valores.add(menuP4);
		return valores;
	}
	

	private void verificaPrincipal(String pageId, Menu menuP1, Menu menuP2, Menu menuP3, Menu menuP4) {

		if (pageId.equals("datoGenerales") || pageId.equals("infLaboral") || pageId.equals("infEconomica") || pageId.equals("refPersonales") || pageId.equals("datosConyuge") || pageId.equals("seguroVida") || pageId.equals("cuestionarioBuro") || pageId.equals("datoGeneralesM") || pageId.equals("infEconomicaM") || pageId.equals("refComerciales")) {
			menuP1.setSeleccionado("current");
		} else if (pageId.equals("menuAccionistas")) {
			menuP2.setSeleccionado("current");	
		} else if (pageId.equals("menuAvales") || pageId.equals("datoGeneralesAval") || pageId.equals("infLaboralAval") || pageId.equals("infEconomicaAval") || pageId.equals("datoGeneralesMAval") || pageId.equals("infEconomicaMAval") || pageId.equals("cuestionarioBuroAv")) {
			menuP3.setSeleccionado("current");
		} else if (pageId.equals("documentos") || pageId.equals("datosVehiculo") || pageId.equals("cotizador")) {
			menuP4.setSeleccionado("current");
		}

	}
	
	private void verificaPantallasMoral(Long idProsOper, String path, Menu menu2, Menu menu3) {
		
		VwMenuAperMoral vwMenuAperMoral = (VwMenuAperMoral) findUniqueByProperty("id.idProsOper", idProsOper, VwMenuAperMoral.class);
		if (vwMenuAperMoral != null ){
			if (vwMenuAperMoral.getId().getImeco() > 0) {
				menu2.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperMoral.getId().getRcom() >= 3) {
				menu3.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
		}
	}
	
	private void verificaPantallasMoral(Long idProsOper, Long idPersona, String path, Menu menu2) throws FinanMadridException {
		
		VwMenuAperAvalMoral vwMenuAperAvalMoral = (VwMenuAperAvalMoral) findUniqueByProperties(VwMenuAperAvalMoral.class, "id.idProsOper = ? and id.idPersona = ? ", idProsOper,idPersona);
		
		if (vwMenuAperAvalMoral != null && vwMenuAperAvalMoral.getId().getIfecm() > 0) {
			menu2.setImagen(path + RUTA_IMAGEN_PALOMA);
			menu2.setTag("u");
		}
	}
	
	private void verificaPantallasFisica(Long idProsOper, String path, Menu menu2, Menu menu3, Menu menu4, Menu menu5, Menu menu6, Menu menu7) {
		
		VwMenuAperFisica vwMenuAperFisica = (VwMenuAperFisica) findUniqueByProperty("id.idProsOper", idProsOper, VwMenuAperFisica.class);
		if (vwMenuAperFisica != null){
			if (vwMenuAperFisica.getId().getEmp() > 0) {
				menu2.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperFisica.getId().getIfeco() > 0) {
				menu3.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperFisica.getId().getRper() >= 2) {
				menu4.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperFisica.getId().getCony() > 0) {
				menu5.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperFisica.getId().getBene() > 0) {
				menu6.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperFisica.getId().getRburo() > 0) {
				menu7.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
		}
	}

	private void verificaPantallasOperacion(Long idProsOper, String path, Menu menu1, Menu menu2, Menu menu3, Menu menu4) {
		
		VwMenuAperOpera vwMenuAperOpera = (VwMenuAperOpera) findUniqueByProperty("id.idProsOper", idProsOper, VwMenuAperOpera.class);
		
		if (vwMenuAperOpera != null){
			if (vwMenuAperOpera.getId().getDocu() > 0) {
				menu1.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperOpera.getId().getVehi() > 0) {
				menu2.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperOpera.getId().getCoti() > 0) {
				menu3.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
		}
		menu4.setImagen(path + RUTA_IMAGEN_PALOMA);
	}

	private void verificaPantallasFisicaAval(Long idProsOper, Long idPersona, String path, Menu menu2, Menu menu3, Menu menu4) throws FinanMadridException {
		
		VwMenuAperAvalFisica vwMenuAperAvalFisica = (VwMenuAperAvalFisica) findUniqueByProperties(VwMenuAperAvalFisica.class, "id.idProsOper = ? and id.idPersona = ? ", idProsOper,idPersona); 
		if (vwMenuAperAvalFisica != null){
			if (vwMenuAperAvalFisica.getId().getEmp() > 0) {
				menu2.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperAvalFisica.getId().getIfeco() > 0) {
				menu3.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
			if (vwMenuAperAvalFisica.getId().getRburo() > 0) {
				menu4.setImagen(path + RUTA_IMAGEN_PALOMA);
			}
		}
	}

	private void verificaTagsFisica(String pagId, Menu menu1, Menu menu2, Menu menu3, Menu menu4, Menu menu5, Menu menu6, Menu menu7) {
		if ("datoGenerales".equals(pagId)) {
			menu1.setSeleccionado(MENU_SELECCIONADO);
		} else if ("infLaboral".equals(pagId)) {
			menu2.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("infEconomica")) {
			menu3.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("refPersonales")) {
			menu4.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("datosConyuge")) {
			menu5.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("seguroVida")) {
			menu6.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("cuestionarioBuro")) {
			menu7.setSeleccionado(MENU_SELECCIONADO);
		}
	}

	private void verificaTagsMoral(String pagId, Menu menu1, Menu menu2, Menu menu3) {
		if (pagId.equals("datoGeneralesM")) {
			menu1.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("infEconomicaM")) {
			menu2.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("refComerciales")) {
			menu3.setSeleccionado(MENU_SELECCIONADO);
		}
	}

	private void verificaTagsOperacion(String pagId, Menu menu1, Menu menu2, Menu menu3) {
		if (pagId.equals("documentos")) {
			menu1.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("datosVehiculo")) {
			menu2.setSeleccionado(MENU_SELECCIONADO);
		} else if (pagId.equals("cotizador")) {
			menu3.setSeleccionado(MENU_SELECCIONADO);
		}
	}

	private void verificaTagsFisicaAval(String pagId, Menu menu1, Menu menu2, Menu menu3, Menu menu4) {
		if (pagId.equals("datoGeneralesAval")) {
			menu1.setSeleccionado(MENU_SELECCIONADO);
		}
		else if (pagId.equals("infLaboralAval")) {
			menu2.setSeleccionado(MENU_SELECCIONADO);
		}
		else if (pagId.equals("infEconomicaAval")) {
			menu3.setSeleccionado(MENU_SELECCIONADO);
		}
		else if (pagId.equals("cuestionarioBuroAv")) {
			menu4.setSeleccionado(MENU_SELECCIONADO);
		}
	}

	private void verificaTagsMoralAval(String pagId, Menu menu1, Menu menu2) {
		if (pagId.equals("datoGeneralesMAval")) {
			menu1.setSeleccionado(MENU_SELECCIONADO);
			
		} else if (pagId.equals("infEconomicaMAval")) {
			menu2.setSeleccionado(MENU_SELECCIONADO);
		}
	}


	private void verificaInfTitularFisica(Long idProsOper, String path, Menu menu) throws FinanMadridException {
		
		if (solicitudesManejador.verificaInfTitularFisica(idProsOper)) {
			menu.setImagen(path + RUTA_IMAGEN_VERDE);
		}
	}

	private void verificaInfTitularMoral(Long idProsOper, String path, Menu menu) throws FinanMadridException  {
		
		if (solicitudesManejador.verificaInfTitularMoral(idProsOper)) {
			menu.setImagen(path + RUTA_IMAGEN_VERDE);
		}
	}
	
	/**
	 * Verifica que el número mínimo de accionistas agregados se ha cumplido
	 * 
	 * @param idProsOper
	 * @param path
	 * @author amarroquin
	 */
	private void verificaInfAccionistas(Long idProsOper, String path, Menu menu) throws FinanMadridException {
		  
		if (solicitudesManejador.verificaInfAccionistas(idProsOper)) {
			menu.setImagen(path + RUTA_IMAGEN_VERDE);
		}
 	}
	
	/**
	 * Verifica que el número mínimo de avales se hayan agregago, para que sea aceptada la solicitud.
	 * 
	 * @param idProsOper
	 * @param path
	 */
	private void verificaFiadorAvalista(Long idProsOper, String path, Menu menu) throws FinanMadridException  {
		
		if (solicitudesManejador.verificaFiadorAvalista(idProsOper)) {
			menu.setImagen(path + RUTA_IMAGEN_VERDE);
		} 
	}
	
	/**
	 * Verifica que los datos de la operacion esten completos, en caso afirmativo asigna verde.gif a menuP4
	 * 
	 * @param idProsOper
	 * @param path
	 */
	private void verificaDatosOperacion(Long idProsOper, String path, Menu menu) throws FinanMadridException  {
		if (solicitudesManejador.verificaDatosOperacion(idProsOper)) {
			menu.setImagen(path + RUTA_IMAGEN_VERDE);
		}
	}
	
	private boolean validaConfianza(Long idProsOper) {
		
		VwProsVehiculoCotizacion vwProsVehCot = (VwProsVehiculoCotizacion) findById(idProsOper, VwProsVehiculoCotizacion.class);
		if (vwProsVehCot != null && vwProsVehCot.getCotizaciones() != null) {
			VariantesConfianza variantesConfianza = (VariantesConfianza) findById(vwProsVehCot.getCotizaciones().getIdCotizacion(), VariantesConfianza.class);
			if (variantesConfianza != null){
				return true;
			}
		}
		return false;
	}

	public void setSolicitudesManejador(SolicitudesService solicitudesManejador) {
		this.solicitudesManejador = solicitudesManejador;
	}

	public void setClientesManejador(ClienteFisicoService clientesManejador) {
		this.clientesManejador = clientesManejador;
	}

}
