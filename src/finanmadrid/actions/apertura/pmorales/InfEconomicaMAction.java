package finanmadrid.actions.apertura.pmorales;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.beanutils.PropertyUtils;
import org.apache.struts.action.ActionErrors;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.pmorales.InfEconomicaMBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.morales.InfEconomicaMManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.pmorales.InfEconomicaMForm;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.ext.dao.InfEconomicaMoralExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class InfEconomicaMAction extends SiafaBaseAction {
	private ProcesosService asignacionSolicitudesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		
		ActionErrors errores = new ActionErrors();
		InfEconomicaMForm forma = (InfEconomicaMForm) baseForm;

		InfEconomicaMManejador infEconomicaMManejador = new InfEconomicaMManejador();
		infEconomicaMManejador.getCatalogaError().setErrores(errores);
		forma.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		InfEconomicaMBean bean = new InfEconomicaMBean();
		bean.setTxtIdProsOper((String) session.getAttribute("idProsOper"));
		bean.setTxtIdPersona((String) session.getAttribute("idPersona"));
		request.setAttribute("formaEconomicaM", forma);
		
		if(forma.getCboRangoEmpleados()!=null){
			bean.setComboRangoEmpleados(Long.parseLong(forma.getCboRangoEmpleados()));
		}
		if(forma.getCboTipoOrganizacion()!=null){
			bean.setComboTipoOrganizacion(Long.parseLong(forma.getCboTipoOrganizacion()));
		}

		asignaValorFormaBean(bean, baseForm);
		if (forma.getOp() != null) 
		{
			if (forma.getOp().equals("Alta")) 
			{
				infEconomicaMManejador.inserta(bean);
				//Verifica y Actualiza el Estatus de la Operacion
				StatusOperManejador stManage = new StatusOperManejador();
				stManage.verificaOperacion(Parser.mkLong((String)session.getAttribute("idProsOper")),forma.getIdUsr());
			}
		} else{
			infEconomicaMManejador.carga(bean);
			
		}
		
		InfEconomicaMoralExtDAO infEconomicaMoralDAO = new InfEconomicaMoralExtDAO();
		InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
		ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();

		List accesorio = prospectoExtDAO.verificaAccesorio((InfEconomicaMBean) bean, new Long("15"));
		if (accesorio!=null && accesorio.size() > 0) {
			infEconomicaMoral = infEconomicaMoralDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());	
		}
		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(new Long(bean.getTxtIdProsOper()), 
			new Long(bean.getTxtIdPersona()), "infEconomicaM", request.getContextPath(), 
			(String) session.getAttribute("TipoPersona")));
		session.setAttribute("subMenu", menuManejador.subMenuMoral(new Long(bean.getTxtIdProsOper()), 
			new Long(bean.getTxtIdPersona()), request.getContextPath(), "infEconomicaM"));
		
		CatalogosManejador cat= new CatalogosManejador();
		if(Parser.isCad(bean.getCboRamoBanxico())) 
		{
			bean.setListRamoBanxico(cat.mkTipoBanxico());
			bean.setListDescBanxico(cat.mkDescBanxico(Parser.mkLong(bean.getCboRamoBanxico())));
		} else {
			bean.setListRamoBanxico(cat.mkTipoBanxico());
		}
		if(bean.getComboRangoEmpleados()!=null){
			forma.setCboRangoEmpleados(bean.getComboRangoEmpleados().toString());
		}		
		if(bean.getComboTipoOrganizacion()!=null){
			forma.setCboTipoOrganizacion(bean.getComboTipoOrganizacion().toString());
		}

		asignaValorFormaBean(baseForm, bean);
		forma.setListaBanco(cat.lstBancosbyPropertyNotIn("idBanco",cat.obtenIdsBancos()));
		forma.setListaTipoCuenta(cat.listaTipoCuentas());
		forma.setListaRangoEmpleados(cat.obtenerCatalogoRangoEmpresas());
		forma.setListaTipoOrganizacion(cat.obtenerCatalogoTipoOrganizacion());
		
		try {
			forma.setListaOrigenRecursos( cat.listaOrigenRecursos());
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		
		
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
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request,
			HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	
	
	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}
}
