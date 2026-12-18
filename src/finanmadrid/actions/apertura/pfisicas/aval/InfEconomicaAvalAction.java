package finanmadrid.actions.apertura.pfisicas.aval;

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

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.pfisicas.aval.InfEconomicaAvalBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.fisicas.aval.InfEconomicaAvalManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.InfEconomicaForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class InfEconomicaAvalAction extends SiafaBaseAction{
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		
	}

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		
		ActionErrors errores = new ActionErrors();
		InfEconomicaForm forma = (InfEconomicaForm) baseForm;
		InfEconomicaAvalManejador infEconomicaAvalManejador = new InfEconomicaAvalManejador();
		infEconomicaAvalManejador.getCatalogaError().setErrores(errores);
		String req_uid = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + req_uid + " - FECHA: "
				+ new java.util.Date()
				+ " - autorizaciones - infEconomicaAval.jsp");
		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		InfEconomicaAvalBean bean = new InfEconomicaAvalBean();
		bean.setTxtIdProsOper((String) session.getAttribute("idProsOper"));
		bean.setTxtIdPersona((String) session.getAttribute("idPersona"));
		bean.setTxtIdPersonaAval((String) session.getAttribute("idPersonaAval"));
		request.setAttribute("formaEconomica", forma);

		asignaValorFormaBean(bean, baseForm);
		if (forma.getOp() != null) {			
			if (forma.getOp().equals("Alta")) {
				infEconomicaAvalManejador.inserta(bean);
				//Verifica y Actualiza el Estatus de la Operacion
				//StatusOperManejador stManage = new StatusOperManejador();
				//stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());
			}
		}else{
			infEconomicaAvalManejador.carga(bean);			
		}
			    
	    MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(new Long(bean
				.getTxtIdProsOper()), new Long(bean
						.getTxtIdProsOper()),
				"infEconomicaAval", request.getContextPath(), (String) session
						.getAttribute("TipoPersona")));
		
		session.setAttribute("subMenu", menuManejador.subMenuFisicaAval(new Long(bean
				.getTxtIdProsOper()), new Long(bean
						.getTxtIdPersonaAval()), request.getContextPath(),
				"infEconomicaAval"));
		
		session.setAttribute("cve_vivienda", infEconomicaAvalManejador
				.getCveVivienda(bean));
		
		asignaValorFormaBean(forma, bean);
		
		CatalogosManejador cat= new CatalogosManejador();
		forma.setListaBanco(cat.lstBancosbyPropertyNotIn("idBanco",cat.obtenIdsBancos()));
		forma.setListaTipoCuenta(cat.listaTipoCuentas());
		forma.setListaRangoEmpleados(cat.obtenerCatalogoRangoEmpresas());
		forma.setListaTipoOrganizacion(cat.obtenerCatalogoTipoOrganizacion());
		
		try {
			forma.setListaOrigenRecursos( cat.listaOrigenRecursos());
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		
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
