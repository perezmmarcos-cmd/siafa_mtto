package finanmadrid.actions.procesos.cobros;

import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.Personable;
import finanmadrid.beans.procesos.cobros.DomiciliadoBean;
import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes.CobrosOperaciones;
import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.cobros.CargaCobrosManejador;
import finanmadrid.dominio.cobros.ConsultaCobrosService;
import finanmadrid.dominio.contabilidad.ExtraccionContableService;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.ConteoCobrosPorAplicarForm;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.VwCriteriosConsulta;
import finanmadrid.xls.procesos.CargaCobroXLS;

/**
 * 
 * @author amarroqu
 */
public class ConteoCobrosPorAplicarAction extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(ConteoCobrosPorAplicarAction.class);

	private ConsultaCobrosService consultaCobrosManejador;	
	private ExtraccionContableService extraccionContableManejador;
	private ReportesContabilidadService reportesContabilidadManejador;
	private CargaCobrosManejador cobrosManejador = new CargaCobrosManejador();
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
//		ConteoCobrosPorAplicarForm conteoCobrosPorAplicarForm = (ConteoCobrosPorAplicarForm) baseForm;
//		List<Cobros> consultalist = (List<Cobros>) siafaManejador.findByProperties(Cobros.class, "idCobro <> ? and rownum <= 100 order by idCobro desc ",SiafaConstantes.CERO_LONG);
//		conteoCobrosPorAplicarForm.setListaArchivosCobros(consultalist);
	
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ConteoCobrosPorAplicarForm conteoCobrosPorAplicarForm = (ConteoCobrosPorAplicarForm) baseForm;
		switch (CobrosOperaciones.getIdByDescription(conteoCobrosPorAplicarForm.getOp())) {
		case CONTEO_COBROS_APLICADOS:
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_CONTEO_COBROS","CONSULTAR");
			conteoCobrosPorAplicarForm.setCobrosAplicadosList(consultaCobrosManejador.consultarConteoCobrosAplicados(Parser.mkDate(conteoCobrosPorAplicarForm.getFechaCobrosAplicados())));			
			tiempo.imprimir();
			break;
		case CONTEO_COBROS_POR_APLICAR:
			RegistroTiempos tiempoa = new RegistroTiempos("PROCESOS_CONTEO_COBROS","CONSULTAR");
			conteoCobrosPorAplicarForm.setCobrosPendientes(consultaCobrosManejador.consultarConteoCobrosPorAplicar(Parser.mkDate(conteoCobrosPorAplicarForm.getFechaCobrosAplicados())));
			tiempoa.imprimir();
			break;
		case EXPORT_FINSUS:
			baseForm.setForward(null);
			RegistroTiempos tiempof = new RegistroTiempos("PROCESOS_CONTEO_COBROS_XLS","CONSULTAR");
             List<DomiciliadoBean> dombncp = cobrosManejador.getCobrosDomFins(conteoCobrosPorAplicarForm.getFilename());

             if (!dombncp.isEmpty()){
            	 
            	 for(DomiciliadoBean elem :dombncp) {
                     VwCriteriosConsulta vwCriteriosConsulta= reportesContabilidadManejador.consultarDatosClienteSTPFinsus(elem.getNumCuenta());
            		 elem.setNombre(vwCriteriosConsulta.getCliente());
            		 elem.setReferenciaUnica(vwCriteriosConsulta.getOperaciones().getReferenciaUnica());
            	 }
 				CargaCobroXLS xls = new CargaCobroXLS(dombncp);
 				//String fileName = reporteContableManejador.mkFileName(contableRptBean, "");
 				xls.generarExcel(request, response, "", "","CargaCobro");
 			} else {
 				throw new ValidationException("error.validacion","No existen registros para generar reporte.");
 			}
 			tiempof.imprimir();
			break;
		case EXPORT_BNCPL:
			baseForm.setForward(null);
			RegistroTiempos tiempobc = new RegistroTiempos("PROCESOS_CONTEO_COBROS_XLS","CONSULTAR");
			//implementar finsus
             List<DomiciliadoBean> domFins = cobrosManejador.getCobrosDomBcpl(conteoCobrosPorAplicarForm.getFilename());

             if (!domFins.isEmpty()){
            	 
            	 for(DomiciliadoBean elem :domFins) {
            		//implementar finsus
                     VwCriteriosConsulta vwCriteriosConsulta= reportesContabilidadManejador.consultarDatosClienteSTPBncpl(elem.getNumCuenta());
            		 elem.setNombre(vwCriteriosConsulta.getCliente());
            		 elem.setReferenciaUnica(vwCriteriosConsulta.getOperaciones().getReferenciaUnica());
            	 }
 				CargaCobroXLS xls = new CargaCobroXLS(domFins);
 				//String fileName = reporteContableManejador.mkFileName(contableRptBean, "");
 				xls.generarExcel(request, response, "", "","CargaCobro");
 			} else {
 				throw new ValidationException("error.validacion","No existen registros para generar reporte.");
 			}
 			tiempobc.imprimir();
 			
			break;
			
		case EXPORT_STP:
			baseForm.setForward(null);
			RegistroTiempos tiempobxs = new RegistroTiempos("PROCESOS_CONTEO_COBROS_XLS","CONSULTAR");
             List<DomiciliadoBean> domstp = cobrosManejador.getCobrosDomSTP(conteoCobrosPorAplicarForm.getFilename());

             if (!domstp.isEmpty()){
            	 
            	 for(DomiciliadoBean elem :domstp) {
                     VwCriteriosConsulta vwCriteriosConsulta= reportesContabilidadManejador.consultarDatosClienteSTP(elem.getNumCuenta());
            		 elem.setNombre(vwCriteriosConsulta.getCliente());
            		 elem.setReferenciaUnica(vwCriteriosConsulta.getOperaciones().getReferenciaUnica());
            	 }
 				CargaCobroXLS xls = new CargaCobroXLS(domstp);
 				//String fileName = reporteContableManejador.mkFileName(contableRptBean, "");
 				xls.generarExcel(request, response, "", "","CargaCobro");
 			} else {
 				throw new ValidationException("error.validacion","No existen registros para generar reporte.");
 			}
 			tiempobxs.imprimir();
 			
			break;
			
		case EXPORT_CEC:
			baseForm.setForward(null);
			RegistroTiempos tiempobx = new RegistroTiempos("PROCESOS_CONTEO_COBROS_XLS","CONSULTAR");
             List<DomiciliadoBean> domsc = cobrosManejador.getCobrosDomCecoban(conteoCobrosPorAplicarForm.getFilename());
			
			if (!domsc.isEmpty()){
				CargaCobroXLS xls = new CargaCobroXLS(domsc);
				//String fileName = reporteContableManejador.mkFileName(contableRptBean, "");
				xls.generarExcel(request, response, "", "","CargaCobro");
			} else {
				throw new ValidationException("error.validacion","No existen registros para generar reporte.");
			}
			tiempobx.imprimir();
			break;
			
		case EXPORT:
			baseForm.setForward(null);
			RegistroTiempos tiempob = new RegistroTiempos("PROCESOS_CONTEO_COBROS_XLS","CONSULTAR");
             List<DomiciliadoBean> doms = cobrosManejador.getCobrosDomScotia(conteoCobrosPorAplicarForm.getFilename());
			
			if (!doms.isEmpty()){
				CargaCobroXLS xls = new CargaCobroXLS(doms);
				//String fileName = reporteContableManejador.mkFileName(contableRptBean, "");
				xls.generarExcel(request, response, "", "","CargaCobro");
			} else {
				throw new ValidationException("error.validacion","No existen registros para generar reporte.");
			}
			tiempob.imprimir();
			break;
		case CONSULTA_COBROS_ACUMULADO:
			baseForm.setForward(null);
			RegistroTiempos tiempoc = new RegistroTiempos("CONCILIACION_COBROS","CONSULTAR");
			
			CatPeriodosContables periodoActivo = (CatPeriodosContables) siafaManejador.findUniqueByProperty("abierto", SiafaConstantes.ACTIVO, CatPeriodosContables.class); 
			ContableRptBean contableRptBean = new ContableRptBean(null, null, ProcesosContables.COBROS.getId(), null, null, null, null, periodoActivo.getIdPeriodo());
			List<VwLayoutContables> vwLayoutContables = extraccionContableManejador.queryLayoutContableTXT(null,contableRptBean,null,null);
			response.setHeader("Content-Disposition", "attachment; filename=" + reportesContabilidadManejador.mkFileName(contableRptBean, "txt"));
			response.setContentType("text/plain");
			PrintWriter out = response.getWriter();
			for (VwLayoutContables conta : vwLayoutContables) {
				out.println(extraccionContableManejador.mkRegister(conta));
			}
			out.close();
			
			tiempoc.imprimir();
			break;
			
		case REMOVER:
			RegistroTiempos tiempoR = new RegistroTiempos("REMOVER_ARCHIVO_COBRO","ELIMINAR");
				
					Cobros consultaCobroArchivo = (Cobros) siafaManejador.findUniqueByProperties(Cobros.class, "idCobro = ? ",conteoCobrosPorAplicarForm.getIdCobro());
					List<DetCobros> consultaDetCobroLista = (List<DetCobros>) siafaManejador.findByProperties(DetCobros.class, "cobros.idCobro = ? ",conteoCobrosPorAplicarForm.getIdCobro());
					for (DetCobros element : consultaDetCobroLista) {
						if(element.getFechaAplicacion()!=null){
							throw new ValidationException("Validación: No se puede eliminar archivo. ");
						}
					}
					for (DetCobros element : consultaDetCobroLista) {
						siafaManejador.eliminar(element);
					}
					
					siafaManejador.eliminar(consultaCobroArchivo);
					
				
					
				tiempoR.imprimir();
				
		case DESCONOCIDA:
			break;
		 
		}

	}
	
	
	
	protected String obtenerNombreUsuario(HttpSession session) throws UserException {
		try {
			String usuario = (String) session.getAttribute("user");
			if (Str.esVacio(usuario)) {
				throw new UserException("error.user.noses", "Caduco la sesión del usuario");
			}
			return usuario;
		} catch (Exception e) {
			throw new UserException("error.user.noses", "Caduco la sesión del usuario");
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ConteoCobrosPorAplicarForm conteoCobrosPorAplicarForm = (ConteoCobrosPorAplicarForm) baseForm;
		List<Cobros> consultalist = (List<Cobros>) siafaManejador.findByProperties(Cobros.class, "idCobro != ? order by idCobro desc ",SiafaConstantes.CERO_LONG);
		conteoCobrosPorAplicarForm.setListaArchivosCobros(consultalist);
	}

	
	public void setConsultaCobrosManejador(ConsultaCobrosService consultaCobrosManejador) {
		this.consultaCobrosManejador = consultaCobrosManejador;
	}

	public void setExtraccionContableManejador(ExtraccionContableService extraccionContableManejador) {
		this.extraccionContableManejador = extraccionContableManejador;
	}

	public void setReportesContabilidadManejador(ReportesContabilidadService reportesContabilidadManejador) {
		this.reportesContabilidadManejador = reportesContabilidadManejador;
	}
	
}
