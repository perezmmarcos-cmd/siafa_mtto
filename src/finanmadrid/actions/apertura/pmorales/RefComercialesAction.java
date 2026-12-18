package finanmadrid.actions.apertura.pmorales;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.pmorales.RefComercialesBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.morales.RefComercialesManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pmorales.RefComercialesForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RefComerciales;

public class RefComercialesAction extends SiafaBaseAction{
	private ProcesosService asignacionSolicitudesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {

		ActionErrors errores = new ActionErrors();
		RefComercialesForm forma = (RefComercialesForm) baseForm;
		RefComercialesManejador refComercialesManejador = new RefComercialesManejador();
		refComercialesManejador.getCatalogaError().setErrores(errores);
		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());

		RefComercialesBean bean = new RefComercialesBean();
		asignaValorFormaBean(bean, forma);
		bean.setTxtIdProsOper((String) session.getAttribute("idProsOper"));
		forma.setIdProsOper((String) session.getAttribute("idProsOper"));
		bean.setTxtIdPersona((String) session.getAttribute("idPersona"));		
		if (forma.getOp() != null) {
			if (forma.getOp().equals("Alta") || forma.getOp().equals("Eliminar")){
				if (forma.getOp().equals("Alta")) {
					refComercialesManejador.guardar(bean);
				} else if (forma.getOp().equals("Eliminar")){
					refComercialesManejador.eliminar(bean);
				}
				//Verifica y Actualiza el Estatus de la Operacion
				StatusOperManejador stManage = new StatusOperManejador();
				stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());
			} else if (forma.getOp().equals("Consulta")){
				refComercialesManejador.consultarPersona(bean);
			} else if (forma.getOp().equals("Limpiar")){
				refComercialesManejador.limpia(bean);
			}
		}	
		
		List<RefComerciales> valores = refComercialesManejador.ConsultaRefComerciales(bean);
		request.setAttribute("listaValor", valores);
		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(Parser.mkLong(bean.getTxtIdProsOper()), 
			Parser.mkLong(bean.getTxtIdPersona()), "refComerciales", request.getContextPath(), 
			(String) session.getAttribute("TipoPersona")));
		session.setAttribute("subMenu", menuManejador.subMenuMoral(Parser.mkLong(bean.getTxtIdProsOper()), 
			Parser.mkLong(bean.getTxtIdPersona()), request.getContextPath(),"refComerciales"));
			
		bean.setOp("");
		CatalogosManejador cat= new CatalogosManejador();
		bean.setListaCalles(cat.mkCalles());
		bean.setListaTelefonos(cat.mkTelefono(2L));
		bean.setListaRelaciones(cat.mkRelacionesComerciales());
		
		session.setAttribute("msgCP", "");
		if(bean.getTxtCP() != null && !bean.getTxtCP().equals("")){			
			List list[] = cat.mkListCp(bean.getTxtCP()); // 0 Cd	1 Col	2 Edo
			bean.setListCd(list[0]);
			bean.setListCol(list[1]);
			bean.setListEdo(list[2]);
			if (list[0].size()==0){
				session.setAttribute("msgCP", "0");
				bean.setTxtCP("");
			}else{
				session.setAttribute("msgCP", "1");
			}
		}
		
		asignaValorFormaBean(forma, bean);
		
		
		Long estatusFinal = SiafaConstantes.CERO_LONG;
		if(bean.getTxtIdProsOper() != null) {
			if(!"".equals(bean.getTxtIdProsOper())) {
				ProspectoOperaciones prospectoOperacionesFinal = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(bean.getTxtIdProsOper()));
				estatusFinal = prospectoOperacionesFinal.getCatStatusOperacion().getCveStatus();
				asignarFechaAutorizaciones(Parser.mkLong(bean.getTxtIdProsOper()), null, estatusFinal);
			}
		}
		
	}
	
	
	private void asignaValorFormaBean(Object forma, Object bean) {
		try {
			PropertyUtils.copyProperties(forma, bean);
		} catch (IllegalAccessException e) {
			e.printStackTrace();
		} catch (InvocationTargetException e) {
			e.printStackTrace();
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
		}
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

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}
	
}