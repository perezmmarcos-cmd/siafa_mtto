package finanmadrid.actions.apertura.pmorales.aval;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.morales.DatosGeneralesMoralesManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.exceptions.UserException;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.forms.apertura.pmorales.DatosGeneralesMoralesForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class DatosGeneralesAvalMoralesAction extends Action {
	private static final Log log = LogFactory.getLog(DatosGeneralesAvalMoralesAction.class);
	
	private DatosGeneralesMoralesManejador handler = new DatosGeneralesMoralesManejador();
	private StatusOperManejador statusOperManejador = new StatusOperManejador();
	
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		DatosGeneralesMoralesForm datosGeneralesMoralForm = (DatosGeneralesMoralesForm) form;
		datosGeneralesMoralForm.setForward("success");
		handler.getCatalogaError().setErrores(new ActionErrors());
		HttpSession session = request.getSession(true);
		
		try {
			obtenerUsuario(datosGeneralesMoralForm, session);
			obtenerParametrosDelContexto(datosGeneralesMoralForm, session);
			construirObjetosPersistentes(datosGeneralesMoralForm);
			ejecutarOperacion(session, request, datosGeneralesMoralForm);
			asignarValoresACatalogos(datosGeneralesMoralForm, session);
			asignarParametrosAlContexto(datosGeneralesMoralForm, session, request);
			construirMenus(datosGeneralesMoralForm, session, request);
		} catch (UserException e) {
			log.info(e.getMessage());
			datosGeneralesMoralForm.setForward(SiafaConstantes.NOSES);
		} catch (Exception e) {
			if ("success".equals(datosGeneralesMoralForm.getForward())) {
				datosGeneralesMoralForm.setForward(SiafaConstantes.FAILED);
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
	private void obtenerUsuario(AperturaBaseForm datosGeneralesForm, HttpSession session) throws UserException {
		try {
			datosGeneralesForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
			log.info(" user: " + datosGeneralesForm.getUser().getUsuario() + " FECHA: " + new Date());
		} catch (Exception e) {
			throw new UserException("error.user.noses","Caduco la sesión del usuario");
		}
	}
	
	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de las diferentes operaciones
	 * 
	 * @param session
	 * @param datosGeneralesForm
	 */
	private void obtenerParametrosDelContexto(DatosGeneralesMoralesForm datosGeneralesForm, HttpSession session) {
		log.debug("Obteniendo parametros del contexto");
		datosGeneralesForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		datosGeneralesForm.setIdPersona((String) session.getAttribute("idPersona"));
		datosGeneralesForm.setTipoPersona((String) session.getAttribute("TipoPersona"));
		datosGeneralesForm.setIdPersonaAval((String) session.getAttribute("idPersonaAval"));
	}
	
	/**
	 * 
	 * @param datosGeneralesForm
	 */
	private void construirObjetosPersistentes(DatosGeneralesMoralesForm datosGeneralesForm){
		if (Str.tieneValor(datosGeneralesForm.getIdProsOper())){
			datosGeneralesForm.setProspectoOperacion(handler.getProspectoOperacionesById(Parser.mkLong(datosGeneralesForm.getIdProsOper())));
		}
		if (Str.tieneValor(datosGeneralesForm.getIdPersonaAval())){
			datosGeneralesForm.setTitular(handler.getPersonaMoralById(Parser.mkLong(datosGeneralesForm.getIdPersonaAval())));	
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
	private void ejecutarOperacion(HttpSession session, HttpServletRequest request, DatosGeneralesMoralesForm datosGeneralesForm) throws Exception {
		if (datosGeneralesForm.getOp() != null) {
			switch (AperturaOperaciones.getIdByDescription(datosGeneralesForm.getOp())) {
				case GUARDAR:
					if (datosGeneralesForm.getTitular().getIdPersona() == null) {
						log.info("[INICIANDO] Alta de aval...");
						datosGeneralesForm.setTitular(handler.insertar(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), datosGeneralesForm, Rol.AVAL,datosGeneralesForm.getUser().getIdUsuario()));
						log.info("Alta de aval [TERMINADA] ");
					} else {
						log.info("[INICIANDO] Modificacion de aval...");
						 List accesoriosList = handler.consultarMoral(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), Rol.AVAL);
						 datosGeneralesForm.setTitular(handler.actualizar(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), accesoriosList, datosGeneralesForm, Rol.AVAL));
						log.info("Modificacion de aval [TERMINADA]");
					}
					statusOperManejador.verificaOperacion(datosGeneralesForm.getProspectoOperacion(), TipoPersona.getTipoPersonaById(Parser.mkLong(datosGeneralesForm.getTipoPersona())),datosGeneralesForm.getUser().getIdUsuario());
					break;
				case MODIFICAR:
					log.info("[INICIANDO] Consulta de aperturas...");
					 List accesoriosList = handler.consultarMoral(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), Rol.AVAL);
					handler.actualizarDatosForma(datosGeneralesForm.getTitular(), accesoriosList, datosGeneralesForm);
					log.info("Consulta de aperturas [TERMINADA] ");
					break;
				case ALTA:
					log.info("[INICIANDO] Iniciando Alta de Aval...");
					log.info("Alta de Aval [TERMINADO]");
					break;
			}
		}
		else {
			log.info("[INICIANDO] Consulta de aperturas...");
			 List accesoriosList = handler.consultarMoral(datosGeneralesForm.getProspectoOperacion(), datosGeneralesForm.getTitular(), Rol.AVAL);
			handler.actualizarDatosForma(datosGeneralesForm.getTitular(), accesoriosList, datosGeneralesForm);
			log.info("Consulta de aperturas [TERMINADA] ");
		}
	}
	
	/**
	 * Se asignan valores a la forma (DatosGeneralesForm) haciendo consultas a la BD
	 * 
	 * @param session
	 * @param forma
	 * @throws Exception
	 */
	private void asignarValoresACatalogos(DatosGeneralesMoralesForm datosGeneralesMoralForm, HttpSession session) throws Exception {
		//Se asignan valores a la forma
		CatalogosManejador cat = new CatalogosManejador();
		datosGeneralesMoralForm.setListaCalles(cat.mkCalles());
		datosGeneralesMoralForm.setListaTelefonos(cat.mkTelefonos());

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
		
	}
	
	/**
	 * Asigna valores a atributos de session y request
	 * 
	 * @param session
	 * @param request
	 * @param forma
	 */
	private void asignarParametrosAlContexto(DatosGeneralesMoralesForm datosGeneralesForm, HttpSession session, HttpServletRequest request) {
		if (datosGeneralesForm.getTitular().getIdPersona() !=  null){
			datosGeneralesForm.setIdPersonaAval(datosGeneralesForm.getTitular().getIdPersona().toString());
			session.setAttribute("idPersonaAval",datosGeneralesForm.getTitular().getIdPersona().toString());
		} else{
			session.setAttribute("idPersonaAval","");
		}
	}
	
	/**
	 * Construye menu y submenu
	 * 
	 * @param datosGeneralesForm
	 * @param session
	 * @param request
	 */
	private void construirMenus(DatosGeneralesMoralesForm datosGeneralesForm, HttpSession session, HttpServletRequest request){
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(datosGeneralesForm.getProspectoOperacion().getIdProsOper(), Parser.mkLong(datosGeneralesForm.getIdPersona()), "datoGeneralesM", request.getContextPath(), datosGeneralesForm.getTipoPersona()));
		session.setAttribute("subMenu", menuManejador.subMenuMoralAval(datosGeneralesForm.getProspectoOperacion().getIdProsOper(), datosGeneralesForm.getTitular().getIdPersona(), request.getContextPath(), "datoGeneralesM"));
	}
	
}
