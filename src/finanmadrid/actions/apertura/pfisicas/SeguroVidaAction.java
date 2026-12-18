package finanmadrid.actions.apertura.pfisicas;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.CalcularRFC;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.List;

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

import finanmadrid.beans.apertura.SeguroVidaBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.SeguroVidaManejador;
import finanmadrid.forms.apertura.pfisicas.SeguroVidaForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public class SeguroVidaAction extends Action{
	public ActionForward execute(ActionMapping mapping,ActionForm form,HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException{		
		String forward = "NOSES";
		ActionErrors errores = new ActionErrors();
		SeguroVidaForm forma = (SeguroVidaForm) form;
		
		SeguroVidaManejador seguroVidaManejador = new SeguroVidaManejador();
		seguroVidaManejador.getCatalogaError().setErrores(errores);
		HttpSession session = request.getSession(true);
		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		String req_uid = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + req_uid + " FECHA: " + new java.util.Date() + " seguroVida.jsp");
		if(req_uid == null)
			return mapping.findForward(forward);
		forward = "EXITO";
		SeguroVidaBean bean = new SeguroVidaBean();
		
        bean.setTxtIdProsOper((String) session.getAttribute("idProsOper"));
		bean.setTxtIdPersona((String) session.getAttribute("idPersona"));
		request.setAttribute("formaSeguro", forma);

		asignaValorFormaBean(bean, forma);
		if (forma.getOp() != null) 
		{	
			if (forma.getOp().equals("Alta") || forma.getOp().equals("Modificar") ||forma.getOp().equals("Eliminar")){
				if (forma.getOp().equals("Alta")) {
					seguroVidaManejador.inserta(bean);
				}
				else if (forma.getOp().equals("Modificar")){
					seguroVidaManejador.modifica(bean);
				}
				else if (forma.getOp().equals("Eliminar")){
					seguroVidaManejador.elimina(bean);
				}
				//Verifica y Actualiza el Estatus de la Operacion
//				StatusOperManejador stManage = new StatusOperManejador();
//				stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());				
			} else if (forma.getOp().equals("Consulta")){
				seguroVidaManejador.obtenerPersona(bean);
			} else if (forma.getOp().equals("Limpiar")){
				seguroVidaManejador.limpia(bean);
			}  else if (forma.getOp().equals("Rfc")) {
				SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yy");
				try 
				{
					bean.setTxtRFC(CalcularRFC.calcularRFC(bean.getTxtNombre(), bean.getTxtPaterno(), bean.getTxtMaterno(), 
						sFormat.format(Parser.mkDate(bean.getTxtFechaNacimiento()))));
				} catch (Exception e) {
					seguroVidaManejador.catalogaError(e);
				}
			}		
		}
		
		bean.setOp("");
		
		List valores = seguroVidaManejador.ConsultaBeneficiarios(bean);
		request.setAttribute("listaValor", valores);
		
		asignaValorFormaBean(forma, bean);
		
		CatalogosManejador cat= new CatalogosManejador();
		forma.setListaTelefonos(cat.mkTelefonos());
		forma.setListaParentescos(cat.mkParentescos(""));
		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();		
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(bean.getTxtIdProsOper()), 
			Parser.mkLong(bean.getTxtIdPersona()),"seguroVida", request.getContextPath(),
			(String) session.getAttribute("TipoPersona")));		
		session.setAttribute("subMenu", menuManejador.subMenuFisica(Parser.mkLong(bean.getTxtIdProsOper()), 
			Parser.mkLong(bean.getTxtIdPersona()), request.getContextPath(),"seguroVida"));
		
		if (!errores.isEmpty()) 
		{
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
