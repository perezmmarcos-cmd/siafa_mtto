package finanmadrid.actions.apertura.pfisicas;

import java.lang.reflect.InvocationTargetException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.InfEconomicaBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.fisicas.InfEconomicaManejador;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pfisicas.InfEconomicaForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;


public class InfEconomicaAction extends SiafaBaseAction{
	private ProcesosService asignacionSolicitudesManejador;
	private ConsultasAutorizacionesManejador consultasAutorizacionesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		InfEconomicaForm forma = (InfEconomicaForm) baseForm;
		
		ActionErrors errores = new ActionErrors();
		InfEconomicaManejador infEconomicaManejador = new InfEconomicaManejador();
		infEconomicaManejador.getCatalogaError().setErrores(errores);

		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());

		InfEconomicaBean bean = new InfEconomicaBean();
		bean.setTxtIdProsOper((String) session.getAttribute("idProsOper"));
		bean.setTxtIdPersona((String) session.getAttribute("idPersona"));
		request.setAttribute("formaEconomica", forma);

		asignaValorFormaBean(bean, forma);
		if (forma.getOp() != null) {
			if (forma.getOp().equals("Alta")) {
				
				if(consultasAutorizacionesManejador.validarCondicionadaTipoReconsideracion(Parser.mkLong(bean.getTxtIdProsOper()),forma.getUser().getUsuario())) {
					throw new ValidationException("error.validacion", "Ingresar observaciones de reconsideracion");
				}
				
				infEconomicaManejador.inserta(bean);
				//Verifica y Actualiza el Estatus de la Operacion
				StatusOperManejador stManage = new StatusOperManejador();
				stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());
			}
		}else{
			infEconomicaManejador.carga(bean);
			asignaValorFormaBean(forma, bean);
		}
			    
	    MenuAperturaManejador menuManejador = new MenuAperturaManejador();
	    
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(new Long(bean.getTxtIdProsOper()), new Long(
			bean.getTxtIdPersona()),"infEconomica", request.getContextPath(),(String) session.getAttribute("TipoPersona")));
		
		session.setAttribute("subMenu", menuManejador.subMenuFisica(new Long(bean.getTxtIdProsOper()), 
			new Long(bean.getTxtIdPersona()), request.getContextPath(),"infEconomica"));
		
		session.setAttribute("cve_vivienda", infEconomicaManejador.getCveVivienda(bean));
		
		CatalogosManejador cat= new CatalogosManejador();
		forma.setListaBanco(cat.lstBancosbyPropertyNotIn("idBanco",cat.obtenIdsBancos()));
		forma.setListaTipoCuenta(cat.listaTipoCuentas());
		
		
		Long estatusFinal = SiafaConstantes.CERO_LONG;
		if(bean.getTxtIdProsOper() != null) {
			if(!"".equals(bean.getTxtIdProsOper())) {
			    ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", Parser.mkLong(bean.getTxtIdProsOper()));
				estatusFinal = prospectoOperaciones.getCatStatusOperacion().getCveStatus();
				asignarFechaAutorizaciones(Parser.mkLong(bean.getTxtIdProsOper()), null, estatusFinal);
			}
		}
		

	
		try {
			forma.setListaOrigenRecursos( cat.listaOrigenRecursos());
		} catch (FinanMadridException e) {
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

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
		
		InfEconomicaForm forma = (InfEconomicaForm) baseForm;

		CatalogosManejador cat= new CatalogosManejador();
		forma.setListaBanco(cat.lstBancosbyPropertyNotIn("idBanco",cat.obtenIdsBancos()));
		forma.setListaTipoCuenta(cat.listaTipoCuentas());
		
//		try {
			forma.setListaOrigenRecursos( cat.listaOrigenRecursos());
//		} catch (FinanMadridException e) {
//			e.printStackTrace();
//		}
	}
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}
	
	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesManejador consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}
}
