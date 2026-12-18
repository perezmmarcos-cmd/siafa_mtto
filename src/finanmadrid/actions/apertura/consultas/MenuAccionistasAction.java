package finanmadrid.actions.apertura.consultas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.consultas.MenuAccionistasManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.consultas.MenuAccionistasForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;

@SuppressWarnings("unchecked")
public class MenuAccionistasAction extends SiafaBaseAction {
	
	private MenuAccionistasManejador accionistasManejador = new MenuAccionistasManejador();
	/**
	 * Obtiene del contexto los parametros necesarios para el funcinamiento de las diferentes operaciones
	 * 
	 * @param menuAccionistasForm
	 * @param session
	 */
	private void obtenerParametrosDelContexto(MenuAccionistasForm menuAccionistasForm, HttpSession session){		
		
		menuAccionistasForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		menuAccionistasForm.setIdPersona((String) session.getAttribute("idPersona"));
		menuAccionistasForm.setTipoPersona((String) session.getAttribute("TipoPersona"));
				
		if (Str.tieneValor(menuAccionistasForm.getIdProsOper())){
			menuAccionistasForm.setProspectoOperacion(accionistasManejador.getProspectoOperacionesById(Parser.mkLong(menuAccionistasForm.getIdProsOper())));
		}
		if (Str.tieneValor(menuAccionistasForm.getIdPersona())){
			menuAccionistasForm.setTitular(accionistasManejador.getPersonaMoralById(Parser.mkLong(menuAccionistasForm.getIdPersona())));	
		}
		if (Str.tieneValor(menuAccionistasForm.getIdPersonaAccionista())){
			menuAccionistasForm.setAccionista(accionistasManejador.getPersonaFisicaById(Parser.mkLong(menuAccionistasForm.getIdPersonaAccionista())));	
		}
	}
	
	/**
	 * Asigna valores a variables de la sesion de struts para que esten disponibles en futuras peticiones
	 * 
	 * @param session
	 * @param request
	 * @param bean
	 * @param forma
	 */
	private void asignarVariablesAContexto(MenuAccionistasForm menuAccionistasForm, HttpSession session, HttpServletRequest request){		
		request.setAttribute("accionistasList",menuAccionistasForm.getAccionistasList());
		
	}
	
	/**
	 * Construye menu y submenu
	 * 
	 * @param datosGeneralesForm
	 * @param session
	 * @param request
	 */
	private void construirMenus(MenuAccionistasForm menuAccionistasForm, HttpSession session, HttpServletRequest request){		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(menuAccionistasForm.getProspectoOperacion().getIdProsOper(), Parser.mkLong(menuAccionistasForm.getIdPersona()), "menuAccionistas", request.getContextPath(), menuAccionistasForm.getTipoPersona()));
		session.setAttribute("subMenu", new ArrayList());
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		MenuAccionistasForm menuAccionistasForm = (MenuAccionistasForm) baseForm;
		menuAccionistasForm.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		String rfcEvaluacion = "";
		if(menuAccionistasForm.getTxtRFC() != null){
			if(!"".equals(menuAccionistasForm.getTxtRFC())){
				rfcEvaluacion = menuAccionistasForm.getTxtRFC();
			}
		}
		
		if (menuAccionistasForm.getOp() != null) {
			menuAccionistasForm.resetValues();
			switch (AperturaOperaciones.getIdByDescription(menuAccionistasForm.getOp())) {
				
				case ALTA:
					accionistasManejador.validarAccionistaNuevo(menuAccionistasForm.getProspectoOperacion().getIdProsOper());
					menuAccionistasForm.setForward("NUEVO");
					break;
				case MODIFICAR:
					accionistasManejador.actualizarForma(menuAccionistasForm, menuAccionistasForm.getAccionista());
					menuAccionistasForm.setForward("MODIFICA");
					break;
				case CONSULTAR:
					accionistasManejador.actualizarForma(menuAccionistasForm, menuAccionistasForm.getAccionista());
					break;
				case ELIMINAR:
					if(13 == rfcEvaluacion.length()){
						accionistasManejador.elimina(menuAccionistasForm.getProspectoOperacion(), menuAccionistasForm.getAccionista());
					}else if(12 == rfcEvaluacion.length()){
						accionistasManejador.eliminaMorales(menuAccionistasForm.getProspectoOperacion(), menuAccionistasForm.getAccionista());
					}

					List<FmatfTFormatoUnicoMoral> listaAnexoUnico = (List<FmatfTFormatoUnicoMoral>) siafaManejador.findByProperties
					(FmatfTFormatoUnicoMoral.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? ",menuAccionistasForm.getProspectoOperacion().getIdProsOper(),menuAccionistasForm.getAccionista().getIdPersona());
					if(!listaAnexoUnico.isEmpty()){
						for (FmatfTFormatoUnicoMoral element : listaAnexoUnico) {
							siafaManejador.eliminar(element);
						}
					}
					
					List<FmatfTSoliciExtranjero> listaExtranjero = (List<FmatfTSoliciExtranjero>) siafaManejador.findByProperties
					(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = 'ACCIONISTA' ",menuAccionistasForm.getProspectoOperacion().getIdProsOper(),menuAccionistasForm.getAccionista().getIdPersona());
					if(!listaExtranjero.isEmpty()){
						for (FmatfTSoliciExtranjero element : listaExtranjero) {
							siafaManejador.eliminar(element);
						}
					}
					
					//estatusOperManejador.verificaOperacion(menuAccionistasForm.getProspectoOperacion().getIdProsOper(),menuAccionistasForm.getIdUsr());
					break;	
				case REGIMEN:
					accionistasManejador.elimina(menuAccionistasForm.getProspectoOperacion(), menuAccionistasForm.getAccionista());
					//estatusOperManejador.verificaOperacion(menuAccionistasForm.getProspectoOperacion().getIdProsOper(),menuAccionistasForm.getIdUsr());
					break;	
				case LIMPIAR:					
					break;
			}
		}		
		
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {

		MenuAccionistasForm menuAccionistasForm = (MenuAccionistasForm) baseForm;
		List accesorioList = accionistasManejador.consultarAccionistas(menuAccionistasForm.getProspectoOperacion().getIdProsOper());
		accesorioList.addAll(accionistasManejador.consultarAccionistasMorales(menuAccionistasForm.getProspectoOperacion().getIdProsOper()));
		
		menuAccionistasForm.setAccionistasList(accesorioList);
		asignarVariablesAContexto(menuAccionistasForm, session, request);
		construirMenus(menuAccionistasForm, session, request);
		
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		MenuAccionistasForm menuAccionistasForm = (MenuAccionistasForm) baseForm;
		obtenerParametrosDelContexto(menuAccionistasForm, session);
		
	}
}

