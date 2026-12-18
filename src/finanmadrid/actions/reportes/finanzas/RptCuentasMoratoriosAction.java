package finanmadrid.actions.reportes.finanzas;

import hildebrando.framework.util.FechaUtil;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.finanzas.MoratoriosForm;
import finanmadrid.persistencia.filters.procesos.cierre.RptMoratoriosCuentasOrdenSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.SqlRptMoratoriosCtasOrden;

@SuppressWarnings("unchecked")
public class RptCuentasMoratoriosAction extends MenuSiafaAction {
	
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		MoratoriosForm forma = (MoratoriosForm) form;
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findUniqueByProperties(CatPeriodosContables.class , "idPeriodo = ? ",forma.getCboPeriodo());
		List<SqlRptMoratoriosCtasOrden> list = new ArrayList<SqlRptMoratoriosCtasOrden>();
		
		if(forma.getCboPropietario() != null){
			RptMoratoriosCuentasOrdenSqlFilter filter = new RptMoratoriosCuentasOrdenSqlFilter(catPeriodosContables.getIdPeriodo(),forma.getCboPropietario());
			RegistroTiempos tiempo = new RegistroTiempos("INTERESES_MORATORIOS_CUENTAS_ORDEN","CONSULTAR");
			tiempo.start();
				list = (List<SqlRptMoratoriosCtasOrden>) getFilterService().findBySqlFilter(filter);
			tiempo.detener();
			tiempo.imprimir();			
		}else{
			RptMoratoriosCuentasOrdenSqlFilter filter = new RptMoratoriosCuentasOrdenSqlFilter(catPeriodosContables.getIdPeriodo());
			RegistroTiempos tiempo = new RegistroTiempos("INTERESES_MORATORIOS_CUENTAS_ORDEN","CONSULTAR");
			tiempo.start();
				list = (List<SqlRptMoratoriosCtasOrden>) getFilterService().findBySqlFilter(filter);
			tiempo.detener();
			tiempo.imprimir();			
		}
		if(!list.isEmpty()){
			String fecha=new FechaUtil().getFechaHoy();
			response.setHeader("Content-Disposition", "attachment; filename=" + "rptCtasInteresMoratorio"+fecha+".csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out;
			try {
				out = response.getWriter();
				out.println("PERIODO_EXTRACCION,ID_OPER,NUMERO_RECIBO,MORATORIO_TOTAL,MORATORIO_ASIGNADO,IVA_ASIGNADO,PROPIETARO,MORATORIO_COBRADO,IVA_COBRADO,ESTATUS_CONTRATO,MORATORIO_CONTABILIZADO,IVA_CONTABILIZADO,MORATORIO_COB_PERIODO,IVA_COB_PERIODO,ESTATUS_CARTERA,MORATORIO_CTA_ORDEN,IVA_CTA_ORDEN,CONTRATO,FECHA_VENCIMIENTO,FECHA_APLICACION");				
				for (SqlRptMoratoriosCtasOrden elem : list) {
						out.println(elem.toString());
				}
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}else{
			throw new FinanMadridException("No se encontraron registro para el reporte.");
		}
//		generadorExcel.generarArchivo(Archivos.CUENTAS_VENCIDO_IMPAGADO, response, list);
		forma.setForward(null);
	}
//	public String generarFilas(SqlRptMoratoriosCtasOrden bean) throws FinanMadridException {
//		try {
//			
//			StringBuilder fila = new StringBuilder();
//			
//			return fila.toString();
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al generar descripcion Reporte Finanzas moratorios");
//		}	
//	}

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		MoratoriosForm forma = (MoratoriosForm) form;
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		forma.setLstPropietario(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));

	}
	
}
