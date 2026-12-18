package finanmadrid.actions.apertura.consultas;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.consultas.MenuAvalesManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.consultas.MenuAvalesForm;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import hildebrando.framework.logging.Logger;

public class MenuAvalesAction extends SiafaBaseAction {		
	
	private StatusOperManejador statusOperManejador = new StatusOperManejador();	
	private MenuAvalesManejador menuAvalesManejador = new MenuAvalesManejador();	
	private ProcesosService asignacionSolicitudesManejador;

	
//	@Override
//	protected void preOperacion(AperturaBaseForm aperturaform, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
//		MenuAvalesForm menuAvalesForm = (MenuAvalesForm) aperturaform;
//		obtenerParametrosDelContexto(menuAvalesForm, session);
//		if (Str.tieneValor(menuAvalesForm.getIdPersonaAval())){
//			if (TipoPersona.FISICA.getId().toString().equals(menuAvalesForm.getCboTipoPersona())) {
//				menuAvalesForm.setAval(menuAvalesManejador.getPersonaFisicaById(Parser.mkLong(menuAvalesForm.getIdPersonaAval())));
//			} else if (TipoPersona.MORAL.getId().toString().equals(menuAvalesForm.getCboTipoPersona())) {
//				menuAvalesForm.setAval(menuAvalesManejador.getPersonaMoralById(Parser.mkLong(menuAvalesForm.getIdPersonaAval())));
//			}
//		}
//	}


//
//	@Override
//	protected void postOperacion(AperturaBaseForm aperturaform, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
//		MenuAvalesForm menuAvalesForm = (MenuAvalesForm) aperturaform;
//		for (int i = 0; i < TipoPersona.values().length; i++) {
//			menuAvalesForm.getListTipoPersona().add(TipoPersona.values()[i]);
//		}
//		asignarVariablesAContexto(menuAvalesForm.getProspectoOperacion(), session, request, menuAvalesForm);
//		construirMenus(menuAvalesForm, session, request);
//	}


	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de las diferentes operaciones
	 * 
	 * @param menuAvalesForm
	 * @param session
	 */
	private void obtenerParametrosDelContexto(MenuAvalesForm menuAvalesForm, HttpSession session) throws Exception{
		menuAvalesForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		menuAvalesForm.setIdPersona((String) session.getAttribute("idPersona"));
		menuAvalesForm.setTipoPersona((String) session.getAttribute("TipoPersona"));
		
		menuAvalesForm.setProspectoOperacion(menuAvalesManejador.getProspectoOperacionesById(Parser.mkLong(menuAvalesForm.getIdProsOper())));
		
	}
	
	/**
	 * Asigna valores a variables de la sesion de struts para que esten disponibles en futuras peticiones
	 * 
	 * @param session
	 * @param request
	 * @param bean
	 * @param forma
	 */
	private void asignarVariablesAContexto(ProspectoOperaciones prospectoOperacion, HttpSession session, HttpServletRequest request, MenuAvalesForm forma){
		// Asigna un mensaje a la sesion para mostrarse en la salida del JSP
		session.setAttribute("idPersonaAval", forma.getIdPersonaAval());
		request.setAttribute("listaValor", menuAvalesManejador.ConsultaAvales(prospectoOperacion.getIdProsOper()));
	}

	/**
	 * Asigna los valores de Sesion para construir el menuPrincipal y el subMenu
	 * 
	 * @param datosGeneralesForm
	 * @param session
	 * @param request
	 */
	private void construirMenus(MenuAvalesForm menuAvalesForm, HttpSession session, HttpServletRequest request){		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(menuAvalesForm.getProspectoOperacion().getIdProsOper(), Parser.mkLong(menuAvalesForm.getIdPersona()), "menuAvales", request.getContextPath(), menuAvalesForm.getTipoPersona()));
		session.setAttribute("subMenu", new ArrayList<Object>());
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		
		MenuAvalesForm menuAvalesForm = (MenuAvalesForm) baseForm;
		obtenerParametrosDelContexto(menuAvalesForm, session);
		if (Str.tieneValor(menuAvalesForm.getIdPersonaAval())){
			if (TipoPersona.FISICA.getId().toString().equals(menuAvalesForm.getCboTipoPersona())) {
				menuAvalesForm.setAval(menuAvalesManejador.getPersonaFisicaById(Parser.mkLong(menuAvalesForm.getIdPersonaAval())));
			} else if (TipoPersona.MORAL.getId().toString().equals(menuAvalesForm.getCboTipoPersona())) {
				menuAvalesForm.setAval(menuAvalesManejador.getPersonaMoralById(Parser.mkLong(menuAvalesForm.getIdPersonaAval())));
			}
		}		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		
		//HttpSession session = request.getSession(true);
		MenuAvalesForm menuAvalesForm = (MenuAvalesForm) baseForm;
		menuAvalesForm.setForward(SiafaConstantes.EXITO);		
				
		try {
			//obtenerUsuario(aperturaBaseForm, session);
			
			ActionMessages mensajes = new ActionMessages();
			ActionErrors errores = new ActionErrors();
			try {
				preOperacion(menuAvalesForm, session, request, response);
				try {
					ejecutarOperacion(menuAvalesForm, session, request, response);
				} catch (ValidationException ve) {
					if (ve.isExito()){
						mensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(ve.getKey(),ve.getArgs()));
					} else  {
						errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(ve.getKey(),ve.getArgs()));
					}
				}
				postOperacion(menuAvalesForm, session, request, response);
			} catch (FinanMadridException e) {
				Logger.log(Logger.ERROR, "USUARIO: " + menuAvalesForm.getUser().getUsuario() + " ERROR:" + "Error general en Apertura.");			
				e.printStackTrace();
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(e.getKey(),e.getArgs()));
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "USUARIO: " + menuAvalesForm.getUser().getUsuario() + " ERROR:" + e.getMessage());
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general"));				
			}
			if (!mensajes.isEmpty()){
				saveMessages(request, mensajes);			
			}
			if (!errores.isEmpty()){
				saveErrors(request, errores);			
			}
			
		} catch (Exception ue) {			
			Logger.log(Logger.ERROR,"Error en Usuario: " + ue.getMessage());
			menuAvalesForm.setForward(SiafaConstantes.NOSES);
		}
		
		//return mapping.findForward(aperturaBaseForm.getForward());
	}

	
	
	protected void ejecutarOperacion(MenuAvalesForm menuAvalesForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		//MenuAvalesForm menuAvalesForm = (MenuAvalesForm) aperturaform;
		menuAvalesForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
		switch (AperturaOperaciones.getIdByDescription(menuAvalesForm.getOp())) {
			case ALTA:
				if (TipoPersona.FISICA.getId().toString().equals(menuAvalesForm.getCboTipoPersona())){
					menuAvalesForm.setForward("NUEVOF");
				} else if (TipoPersona.MORAL.getId().toString().equals(menuAvalesForm.getCboTipoPersona())){
					menuAvalesForm.setForward("NUEVOM");
				}
				menuAvalesForm.setIdPersona("");
				menuAvalesForm.resetValues();
				break;
			case MODIFICAR:
				if (menuAvalesForm.getAval() instanceof Fisicas) {
					menuAvalesForm.setForward("MODIFICAF");
				} else if (menuAvalesForm.getAval() instanceof Morales) {
					menuAvalesForm.setForward("MODIFICAM");
				}
				break;
			case CONSULTAR:
				menuAvalesManejador.actualizarForma(menuAvalesForm, menuAvalesForm.getAval());
				break;
			case ESTATUS:
				if (menuAvalesForm.getAval() instanceof Fisicas) {
					Fisicas avalFisico = (Fisicas) menuAvalesForm.getAval(); 
					menuAvalesManejador.modificarEstatusAvalFisico(menuAvalesForm.getProspectoOperacion(), avalFisico);
				} else if (menuAvalesForm.getAval() instanceof Morales) {
					Morales avalMoral = (Morales) menuAvalesForm.getAval();
					menuAvalesManejador.modificarEstatusAvalMoral(menuAvalesForm.getProspectoOperacion(), avalMoral);
				}
				statusOperManejador.verificaOperacion(menuAvalesForm.getProspectoOperacion().getIdProsOper(),menuAvalesForm.getUser().getIdUsuario());
				
				Long estatusFinal = SiafaConstantes.CERO_LONG;
				if(menuAvalesForm.getProspectoOperacion().getIdProsOper() != null) {
					    ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", menuAvalesForm.getProspectoOperacion().getIdProsOper());
						estatusFinal = prospectoOperaciones.getCatStatusOperacion().getCveStatus();
						asignarFechaAutorizaciones(menuAvalesForm.getProspectoOperacion().getIdProsOper(), null, estatusFinal);
				}
				
 				break;
			case LIMPIAR:
				menuAvalesForm.resetValues();
				break;
		}
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		MenuAvalesForm menuAvalesForm = (MenuAvalesForm) baseForm;
		for (int i = 0; i < TipoPersona.values().length; i++) {
			menuAvalesForm.getListTipoPersona().add(TipoPersona.values()[i]);
		}
		asignarVariablesAContexto(menuAvalesForm.getProspectoOperacion(), session, request, menuAvalesForm);
		construirMenus(menuAvalesForm, session, request);		
	}
	
	private void asignarFechaAutorizaciones(Long idProsOper, Long estatusAnterior, Long estatusActual)  throws FinanMadridException{
		try {
					if(EstatusOperacion.INGRESADA.getClave().equals(estatusActual) || EstatusOperacion.RECONCIDERAR.getClave().equals(estatusActual)  ) {
							CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_ASIGNACION_INDIVIDUAL);
							if("ACTIVO".equals(catParametros.getValor())) {
								asignacionSolicitudesManejador.guardarAsignacionDeSolicitudesProcessDetalle(idProsOper);	
							}
					}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error setearNumeroCuentaAgencia");
		}
	}
	
	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}
}
