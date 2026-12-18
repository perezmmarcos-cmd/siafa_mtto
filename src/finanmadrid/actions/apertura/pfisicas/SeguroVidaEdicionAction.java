package finanmadrid.actions.apertura.pfisicas;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.CalcularRFC;

import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.SeguroVidaBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.apertura.SeguroVidaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.SeguroVidaEdicionForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class SeguroVidaEdicionAction extends SiafaBaseAction{

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ActionErrors errores = new ActionErrors();
		SeguroVidaEdicionForm forma = (SeguroVidaEdicionForm) baseForm;
		
		ProspectoOperaciones prospectoOperaciones = 
			(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
		forma.setVisualizarBotones("");
		
		forma.setVisualizarBotones("VISIBLE_IMPRESO");
		if(!EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
			forma.setMensajeValidador("LA CREACION/ELIMINACION DE ESTA PANTALLA ES SOLO PARA OPERACIONES EN IMPRESO...");
			forma.setVisualizarBotones("");
		}

		SeguroVidaManejador seguroVidaManejador = new SeguroVidaManejador();
		seguroVidaManejador.getCatalogaError().setErrores(errores);
		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		String req_uid = (String) session.getAttribute("user");
		Logger.log(Logger.INFO, "USUARIO: " + req_uid + " FECHA: " + new java.util.Date() + " seguroVida.jsp");
	
		SeguroVidaBean bean = new SeguroVidaBean();
		VwClientesProspecto vwClientesProspecto = 
			(VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));

        bean.setTxtIdProsOper(forma.getIdProsOper().toString());
		bean.setTxtIdPersona(vwClientesProspecto.getIdPersona().toString());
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
		
//		MenuAperturaManejador menuManejador = new MenuAperturaManejador();		
//		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(bean.getTxtIdProsOper()), 
//			Parser.mkLong(bean.getTxtIdPersona()),"seguroVida", request.getContextPath(),
//			(String) session.getAttribute("TipoPersona")));		
//		session.setAttribute("subMenu", menuManejador.subMenuFisica(Parser.mkLong(bean.getTxtIdProsOper()), 
//			Parser.mkLong(bean.getTxtIdPersona()), request.getContextPath(),"seguroVida"));
//		
		if (!errores.isEmpty()) {
			saveErrors(request, errores);
		}

	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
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
