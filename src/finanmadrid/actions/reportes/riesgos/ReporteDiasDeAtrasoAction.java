package finanmadrid.actions.reportes.riesgos;

import hildebrando.framework.util.FechaUtil;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.riesgos.RptDiasDeAtrasoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.riesgos.RptDiasDeAtrasoForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;

/** 
 * @author MCHAVEZ
 * @since 19/07/2017
 * @version 1.0 
 * Clase que implementa la funcionalidad para generar el Reporte de Días de Atraso
 */

public class ReporteDiasDeAtrasoAction extends MenuSiafaAction{

	//private static Log log = LogFactory.getLog(ReporteDiasDeAtrasoAction.class);
	private RptDiasDeAtrasoService rptDiasDeAtrasoManejador;
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		
		RptDiasDeAtrasoForm forma = (RptDiasDeAtrasoForm) form;
	
		int anio = 0;
		int mes = 0;
		int diaMes = 0;
		Long mesanio = null;
		String separador = "";
		String cada = "";
		String cadm = "";
		String fechaFin = "";

		if(forma.getMes() != null){
			mesanio = forma.getMes();
			separador = mesanio.toString();
			cadm = separador.substring(4, 6);
			cada = separador.substring(0, 4);
			mes = Integer.parseInt(cadm);
			anio = Integer.parseInt(cada);
			diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
			fechaFin = diaMes+"/"+cadm+"/"+cada;

			forma.setLstDiasDeAtraso(rptDiasDeAtrasoManejador.listaDiasDeAtraso(fechaFin, forma.getTipoCartera()));
			
			generadorExcel.generarArchivo(Archivos.DIAS_DE_ATRASO, response, forma.getLstDiasDeAtraso());
			forma.setForward(null);
		}

	}
	
	@SuppressWarnings("unchecked")
	public void cargaCombos(Object obj){
		RptDiasDeAtrasoForm forma = (RptDiasDeAtrasoForm)obj;
		try {
			List<FmatfTCatTiposCartera> tiposCartera = (List<FmatfTCatTiposCartera>) getCatalogosService().findCatalog(FmatfTCatTiposCartera.class, Order.asc("idTipoCartera"));
			List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
			forma.setTiposCartera(tiposCartera);
			forma.setPeriodosContables(periodosContables);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
		}
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		cargaCombos(form);	
	}
	
	public void setRptDiasDeAtrasoManejador(RptDiasDeAtrasoService rptDiasDeAtrasoManejador) {
		this.rptDiasDeAtrasoManejador = rptDiasDeAtrasoManejador;
	}

}
