package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.credito.ReporteCatalogoUnicoProductosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.ReporteCatalogoUnicoProductosForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlProductosBaseOperativa;
import finanmadrid.persistencia.pojo.SqlProductosCreditosNoRevolventes;
import finanmadrid.persistencia.pojo.SqlProductosGeneral;

/**
 * Controlador de pantalla "Reporte Catalogo Unico de Productos"
 * 
 * @author MCHAVEZ
 *
 */

public class RptCatalogoUnicoProductosAction extends MenuSiafaAction {

	private ReporteCatalogoUnicoProductosService reporteCatalogoUnicoProductosManejador; 
	
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteCatalogoUnicoProductosForm forma = (ReporteCatalogoUnicoProductosForm) form;
		
		if(forma.getSubOp().equals("1")){
			List<SqlProductosGeneral> lstProductosGeneral = reporteCatalogoUnicoProductosManejador.lstProductosGeneral(forma.getCboPeriodo());
			generadorExcel.generarArchivo(Archivos.PRODUCTOS_GENERAL, response, lstProductosGeneral);
		}else if (forma.getSubOp().equals("2")){
			List<SqlProductosBaseOperativa> lstProductosBaseOperativa = reporteCatalogoUnicoProductosManejador.lstProductosBaseOperativa(forma.getCboPeriodo());
			generadorExcel.generarArchivo(Archivos.PRODUCTOS_BASE_OPERATIVA, response, lstProductosBaseOperativa);
		}else{
			List<SqlProductosCreditosNoRevolventes> lstProductosCnr = reporteCatalogoUnicoProductosManejador.lstProductosCreditosNoRevolventes(forma.getCboPeriodo());
			generadorExcel.generarArchivo(Archivos.PRODUCTOS_CNR, response, lstProductosCnr);			
		}
		
		forma.setForward(null);
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteCatalogoUnicoProductosForm forma = (ReporteCatalogoUnicoProductosForm) form;
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
	}

	public void setReporteCatalogoUnicoProductosManejador(ReporteCatalogoUnicoProductosService reporteCatalogoUnicoProductosManejador) {
		this.reporteCatalogoUnicoProductosManejador = reporteCatalogoUnicoProductosManejador;
	}

	
	
}
