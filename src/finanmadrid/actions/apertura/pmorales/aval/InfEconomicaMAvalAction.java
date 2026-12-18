package finanmadrid.actions.apertura.pmorales.aval;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.apertura.pmorales.aval.InfEconomicaMAvalBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.morales.aval.InfEconomicaAvalMoralesManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.pmorales.aval.InfEconomicaMAvalForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class InfEconomicaMAvalAction extends Action {
	
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException{

		
		String forward = "EXITO";
		ActionErrors errores = new ActionErrors();
		InfEconomicaMAvalForm forma = (InfEconomicaMAvalForm) form;

		InfEconomicaAvalMoralesManejador infEconomicaMAvalManejador = new InfEconomicaAvalMoralesManejador();
		infEconomicaMAvalManejador.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		String req_uid = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + req_uid + " - FECHA: "
				+ new java.util.Date()
				+ " - autorizaciones - infEconomicaMAval.jsp");
		
		InfEconomicaMAvalBean bean = new InfEconomicaMAvalBean();
		bean.setTxtIdProsOper((String) session.getAttribute("idProsOper"));
		bean.setTxtIdPersona((String) session.getAttribute("idPersona"));
		bean.setTxtIdPersonaAval((String) session.getAttribute("idPersonaAval"));
		request.setAttribute("formaEconomicaMAval", forma);
		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		asignaValorFormaBean(bean, form);
		if (forma.getOp() != null) {
			if (forma.getOp().equals("Alta")) {
				infEconomicaMAvalManejador.inserta(bean);
				//Verifica y Actualiza el Estatus de la Operacion
				StatusOperManejador stManage = new StatusOperManejador();
				stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());
			}		
			
		} else {
			infEconomicaMAvalManejador.carga(bean);
		}
		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(
				new Long(bean.getTxtIdProsOper()), new Long(bean
						.getTxtIdPersona()),
				"infEconomicaMAval", request.getContextPath(), (String) session
						.getAttribute("TipoPersona")));
//		session.setAttribute("subMenu", menuManejador.subMenuMoralAval(
//				new Long(bean.getTxtIdProsOper()), new Long(bean
//						.getTxtIdPersonaAval()), request.getContextPath(),
//				"infEconomicaMAval"));
		
		CatalogosManejador cat= new CatalogosManejador();
		if (bean.getCboRamoBanxico() != null
				&& !bean.getCboRamoBanxico().equals("")) {
			bean.setListRamoBanxico(cat.mkTipoBanxico());
			bean.setListDescBanxico(cat.mkDescBanxico(new Long(bean.getCboRamoBanxico())));
		}
		else {
			bean.setListRamoBanxico(cat.mkTipoBanxico());
		}
		
		asignaValorFormaBean(form, bean);
		forma.setListaBanco(cat.lstBancosbyPropertyNotIn("idBanco",cat.obtenIdsBancos()));
		forma.setListaTipoCuenta(cat.listaTipoCuentas());
		forma.setListaRangoEmpleados(cat.obtenerCatalogoRangoEmpresas());
		forma.setListaTipoOrganizacion(cat.obtenerCatalogoTipoOrganizacion());
		
		try {
			forma.setListaOrigenRecursos( cat.listaOrigenRecursos());
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (!errores.isEmpty()) {
			saveErrors(request, errores);
			forward = "FALLA";

		}
		return mapping.findForward(forward);
	}

	private void asignaValorFormaBean(Object forma, Object bean) {
		try {
			PropertyUtils.copyProperties(forma, bean);
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
