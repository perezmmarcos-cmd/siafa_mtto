package finanmadrid.actions.reportes.credito;

import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.credito.RptAvalesService;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.RptAvalesForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;

/** 
 * @author MCHAVEZ
 * @since 30/07/2019
 * @version 1.0 
 * Clase que implementa la funcionalidad para generar el Reporte de Avales
 */

public class ReporteAvalesAction extends MenuSiafaAction{

	//private static Log log = LogFactory.getLog(ReporteDiasDeAtrasoAction.class);
	private RptAvalesService rptAvalesManejador;
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		
		RptAvalesForm forma = (RptAvalesForm) form;
	
		int anio = 0;
		int mes = 0;
		int diaMes = 0;
		Long mesanio = null;
		String separador = "";
		String cada = "";
		String cadm = "";
		String fechaInicio = "";
		String fechaFin = "";
		Long[] propietario;

		if(forma.getMes() != null){
			mesanio = forma.getMes();
			separador = mesanio.toString();
			cadm = separador.substring(4, 6);
			cada = separador.substring(0, 4);
			mes = Integer.parseInt(cadm);
			anio = Integer.parseInt(cada);
			diaMes = FechaUtil.obtenerDiaDeMes(mes, anio);
			fechaFin = diaMes+"/"+cadm+"/"+cada;
			fechaInicio = "01/"+cadm+"/"+cada;
			propietario = new Long[]{forma.getPropietario()};

			List<Long> lstLiqFall = new ArrayList<Long>();
			//lstLiqFall = rptAvalesManejador.listaLiqFallidos(fechaInicio, fechaFin);
			lstLiqFall = rptAvalesManejador.listaLiqFallidos(propietario, mesanio.toString());
			
			forma.setLstAvales(rptAvalesManejador.listaAvales(lstLiqFall, forma.getPropietario()));
			
			generadorExcel.generarArchivo(Archivos.AVALES_VIGENTES, response, forma.getLstAvales());
			forma.setForward(null);
		}

	}
	
	@SuppressWarnings("unchecked")
	public void cargaCombos(Object obj){
		RptAvalesForm forma = (RptAvalesForm)obj;
		try {
			List<CatPeriodosContables> periodosContablesInt = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
			
			List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
			periodosContables.add(periodosContablesInt.get(0));
			periodosContables.add(periodosContablesInt.get(1));
			
			//List<FmatfTCatPropietario> propietarios = (List<FmatfTCatPropietario>) getCatalogosService().findCatalog(FmatfTCatPropietario.class, Order.asc("idPropietario"));
			List<FmatfTCatPropietario> lstPropietarios = new ArrayList<FmatfTCatPropietario>();
			lstPropietarios.add(new FmatfTCatPropietario(1L, "FINANMADRID", null));
			lstPropietarios.add(new FmatfTCatPropietario(2L, "CI BANCO", null));
			lstPropietarios.add(new FmatfTCatPropietario(80L, "MULTIVA", null));
			forma.setPeriodosContables(periodosContables);
			forma.setPropietarios(lstPropietarios);
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
		}
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {
		cargaCombos(form);	
	}

	public void setRptAvalesManejador(RptAvalesService rptAvalesManejador) {
		this.rptAvalesManejador = rptAvalesManejador;
	}
	


}
