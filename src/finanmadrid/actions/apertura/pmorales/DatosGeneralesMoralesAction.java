package finanmadrid.actions.apertura.pmorales;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.SessionManejador;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.NivelesManejador;
import finanmadrid.dominio.apertura.morales.DatosGeneralesMoralesManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.forms.apertura.pmorales.DatosGeneralesTitularForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

//@SuppressWarnings("unchecked")
public class DatosGeneralesMoralesAction extends Action {
	private static final Log log = LogFactory.getLog(DatosGeneralesMoralesAction.class);
	

	private DatosGeneralesMoralesManejador handler = new DatosGeneralesMoralesManejador();
		
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		DatosGeneralesTitularForm datosGeneralesMoralForm = (DatosGeneralesTitularForm) form;
		datosGeneralesMoralForm.setForward("success");
		
		HttpSession session = request.getSession(true);
		
		try {
			obtenerUsuario(datosGeneralesMoralForm, session);
			obtenerParametrosDelContexto(datosGeneralesMoralForm, session);
			construirObjetosPersistentes(datosGeneralesMoralForm);
			ejecutarOperacion(datosGeneralesMoralForm, session, request);
			parsearNivelesAForma(datosGeneralesMoralForm);
			asignarValoresACatalogos(datosGeneralesMoralForm, session);
			asignarParametrosAlContexto(datosGeneralesMoralForm, session, request);
			construirMenus(datosGeneralesMoralForm, session, request);
		} catch (Exception e) {
			if ("success".equals(datosGeneralesMoralForm.getForward())) {
				datosGeneralesMoralForm.setForward("failed");
			}
		}
		
		return mapping.findForward(datosGeneralesMoralForm.getForward());
	}

	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "user"
	 * 
	 * @param session
	 * @throws Exception
	 */
	private void obtenerUsuario(DatosGeneralesTitularForm datosGeneralesForm, HttpSession session) throws Exception {
		try {
			datosGeneralesForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
			datosGeneralesForm.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
			log.info(" user: " + datosGeneralesForm.getUser().getUsuario() + " FECHA: " + new Date());
		} catch (Exception e) {
			datosGeneralesForm.setForward("NOSES");
			throw e;
		}
	}
	
	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de las diferentes operaciones
	 * 
	 * @param session
	 * @param datosGeneralesForm
	 */
	private void obtenerParametrosDelContexto(DatosGeneralesTitularForm datosGeneralesForm, HttpSession session) {		
		datosGeneralesForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		datosGeneralesForm.setIdPersona((String) session.getAttribute("idPersona"));	
		
	}
	
	/**
	 * 
	 * @param datosGeneralesForm
	 */
	private void construirObjetosPersistentes(DatosGeneralesTitularForm datosGeneralesForm){
		if (Str.tieneValor(datosGeneralesForm.getIdProsOper())){
			datosGeneralesForm.setProspectoOperacion(handler.getProspectoOperacionesById(Parser.mkLong(datosGeneralesForm.getIdProsOper())));
		}
		if (Str.tieneValor(datosGeneralesForm.getIdPersona())){
			datosGeneralesForm.setTitular(handler.getPersonaMoralById(Parser.mkLong(datosGeneralesForm.getIdPersona())));	
		}
	}
	
	
	/**
	 * Ejecuta la operacion que corresponda al atributo op de la forma
	 * 
	 * @param session
	 * @param request
	 * @param datosGeneralesForm
	 * @throws Exception
	 */
	private void ejecutarOperacion(DatosGeneralesTitularForm datosGeneralesForm, HttpSession session, HttpServletRequest request) throws Exception {
		if (datosGeneralesForm.getOp() != null) {
			switch (AperturaOperaciones.getIdByDescription(datosGeneralesForm.getOp())) {
				case GUARDAR:
					if (datosGeneralesForm.getTitular().getIdPersona() == null) {
						log.info("[INICIANDO] Alta de Persona Moral...");
						datosGeneralesForm.setTitular(handler.insertar(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), datosGeneralesForm, Rol.TITULAR, datosGeneralesForm.getUser().getIdUsuario()));
						log.debug("Alta de Persona Moral [TERMINADA] ");
					} else {
						log.info("[INICIANDO] Modificacion de Persona Moral...");
						List accesoriosList = handler.consultarMoral(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), Rol.TITULAR);
						datosGeneralesForm.setTitular(handler.actualizar(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), accesoriosList, datosGeneralesForm, Rol.TITULAR));
						log.debug("Modificacion de Persona Moral [TERMINADA]");
					}
					StatusOperManejador statusOperManejador = new StatusOperManejador();
					statusOperManejador.verificaOperacion(datosGeneralesForm.getProspectoOperacion(), TipoPersona.MORAL, datosGeneralesForm.getUser().getIdUsuario());
					break;
				case MODIFICAR:
					log.info("[INICIANDO] Consulta de Persona Moral...");
					List accesoriosList = handler.consultarMoral(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), Rol.TITULAR);
					handler.actualizarDatosForma(datosGeneralesForm.getTitular(), accesoriosList, datosGeneralesForm);
					log.info("Consulta de Persona Moral [TERMINADA] ");
					break;
				case ALTA:
					log.info("[INICIANDO] Iniciando Carga de pantalla nueva...");
					log.debug("Alta de carga de pantalla nueva [TERMINADO]");
					break;
			}
		} 
		else {
			log.info("[INICIANDO] Consulta de Persona Moral...");
			List accesoriosList = handler.consultarMoral(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), Rol.TITULAR);
			handler.actualizarDatosForma(datosGeneralesForm.getTitular(), accesoriosList, datosGeneralesForm);
			log.info("Consulta de Persona Moral [TERMINADA] ");
		}
	}
	
	private void parsearNivelesAForma(DatosGeneralesTitularForm datosGeneralesMoralForm){
		if (datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles()!= null) {
			if (datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel1() != null) {
				datosGeneralesMoralForm.setCboNivel1(datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel1().getId().getIdNivel1().toString());
			}
			if (datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel2() != null) {
				datosGeneralesMoralForm.setCboNivel2(datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel2().getId().getIdNivel2().toString());
			}
			if (datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel3() != null) {
				CatalogosManejador cata = new CatalogosManejador();
				datosGeneralesMoralForm.setCboNivel3(datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel3().getId().getIdNivel3().toString());
				datosGeneralesMoralForm.setTxtDatos(cata.mkDatos(datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel3()));
			}
			if (datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel4() != null) {
				datosGeneralesMoralForm.setCboNivel4(datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel4().getId().getIdNivel4().toString());
			}
			if (datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel5() != null) {
				datosGeneralesMoralForm.setCboNivel5(datosGeneralesMoralForm.getProspectoOperacion().getDatosPerNiveles().getCatNivel5().getId().getIdNivel5().toString());
			}
		}
	}
	
	/**
	 * Se asignan valores a la forma (DatosGeneralesForm) haciendo consultas a la BD
	 * 
	 * @param session
	 * @param forma
	 * @throws Exception
	 */
	private void asignarValoresACatalogos(DatosGeneralesTitularForm datosGeneralesMoralForm, HttpSession session) throws Exception {
		//Se asignan valores a la forma
		CatalogosManejador cat = new CatalogosManejador();
		cargarCatalogosNiveles(datosGeneralesMoralForm);
		datosGeneralesMoralForm.setListaCalles(cat.mkCalles());
		datosGeneralesMoralForm.setListaTelefonos(cat.mkTelefonos());
		datosGeneralesMoralForm.setListTipoDomicilio(cat.lstTiposDomicilios());
		
		

		if (Str.tieneValor(datosGeneralesMoralForm.getTxtCP())) {
			List list[] = cat.mkListCp(datosGeneralesMoralForm.getTxtCP()); // 0 Cd	1 Col	2 Edo
			datosGeneralesMoralForm.setListCd(list[0]);
			datosGeneralesMoralForm.setListCol(list[1]);
			datosGeneralesMoralForm.setListEdo(list[2]);
			if (list[0].isEmpty()) {
				datosGeneralesMoralForm.setTxtCP("");
			} 
		}
		
		datosGeneralesMoralForm.setListaRegimenFiscal(cat.mkRegimenFiscalMoral());
//		datosGeneralesMoralForm.setListaRegimenCapital(cat.mkRegimenCapital());
		datosGeneralesMoralForm.setListaUsoCfdi(cat.mkUsoCfdi());
		
		
	}
	
	/**
	 * Establece los datos para los niveles asignado al usuario
	 * 
	 * @param datosGeneralesMoralForm
	 */
	private void cargarCatalogosNiveles(DatosGeneralesTitularForm datosGeneralesMoralForm){
		log.debug( "[INICIANDO] Carga de catalogo por nivel...");
		SessionManejador shand = new SessionManejador();
		NivelesManejador nivelesManejador = new NivelesManejador();
		DatosPerNiveles datos = shand.datosByUName(datosGeneralesMoralForm.getUsr());
		if (datos != null) {
			nivelesManejador.startByDatos(datosGeneralesMoralForm, datos);
			nivelesManejador.mkLevels(datosGeneralesMoralForm, datos);
			nivelesManejador.mkDatos(datosGeneralesMoralForm);
		}
		log.debug( "Carga de catalogo por nivel [TERMINADO] ");
	}
	
	/**
	 * Asigna valores a atributos de session y request
	 * 
	 * @param session
	 * @param request
	 * @param forma
	 */
	private void asignarParametrosAlContexto(DatosGeneralesTitularForm datosGeneralesForm, HttpSession session, HttpServletRequest request) {
		if (datosGeneralesForm.getProspectoOperacion()!= null && datosGeneralesForm.getProspectoOperacion().getIdProsOper() !=  null){
			datosGeneralesForm.setIdProsOper(datosGeneralesForm.getProspectoOperacion().getIdProsOper().toString());
			session.setAttribute("idProsOper",datosGeneralesForm.getProspectoOperacion().getIdProsOper().toString());
		} else{
			session.setAttribute("idProsOper","");
		}
		if (datosGeneralesForm.getTitular().getIdPersona() !=  null){
			datosGeneralesForm.setIdPersona(datosGeneralesForm.getTitular().getIdPersona().toString());
			session.setAttribute("idPersona",datosGeneralesForm.getTitular().getIdPersona().toString());
		} else{
			session.setAttribute("idPersona","");
		}
		session.setAttribute("TipoPersona","2");
		
		if (Str.tieneValor(datosGeneralesForm.getTxtCP())) {
			if (datosGeneralesForm.getListCd().isEmpty()){
				session.setAttribute("msgCP", "0");
			} else {
				session.setAttribute("msgCP", "1");
			}	
		} else {
			session.setAttribute("msgCP", "");	
		}
	}
	
	/**
	 * 
	 * @param datosGeneralesForm
	 * @param session
	 * @param request
	 */
	private void construirMenus(DatosGeneralesTitularForm datosGeneralesForm, HttpSession session, HttpServletRequest request){
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(datosGeneralesForm.getProspectoOperacion().getIdProsOper(), Parser.mkLong(datosGeneralesForm.getIdPersona()), "datoGeneralesM", request.getContextPath(), TipoPersona.MORAL.getId().toString()));
		session.setAttribute("subMenu", menuManejador.subMenuMoral(datosGeneralesForm.getProspectoOperacion().getIdProsOper(), datosGeneralesForm.getTitular().getIdPersona(), request.getContextPath(), "datoGeneralesM"));

	}
}
