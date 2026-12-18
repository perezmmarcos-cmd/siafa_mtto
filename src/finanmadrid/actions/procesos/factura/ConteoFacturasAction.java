package finanmadrid.actions.procesos.factura;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.SiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.procesos.factura.FacturaService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.procesos.factura.ConteoFacturasForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.SqlConteoFacturas;
import finanmadrid.persistencia.pojo.SqlReporteFacturas;

/**
 * 
 * @author MCHAVEZ
 * @since 20/03/2018
 * @version 1.0
 */
public class ConteoFacturasAction extends SiafaAction {

	private static final Log log = LogFactory.getLog(ConteoFacturasAction.class);
	
	private FacturaService facturaManejador;
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Previo de Facturación");
		ConteoFacturasForm forma = (ConteoFacturasForm) form;
		try {
			forma.reset();

			//Periodo Actual
			Long periodo = null;
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			//Periodos
			List<CatPeriodosContables> periodos = new ArrayList<CatPeriodosContables>();
			periodos = (List<CatPeriodosContables>) facturaManejador.findAll(CatPeriodosContables.class);
			
			List<FmatfTCatPropietario> propietarios = new ArrayList<FmatfTCatPropietario>();
			propietarios = (List<FmatfTCatPropietario>) facturaManejador.findAll(FmatfTCatPropietario.class, "idPropietario");
			
			List<SqlConteoFacturas> facturasTotal = new ArrayList<SqlConteoFacturas>();
			facturasTotal = (List<SqlConteoFacturas>) facturaManejador.facturasTotal(periodo);
			forma.setFacturasTotal(facturasTotal);
			
			List<SqlConteoFacturas> facturasEmitidas = new ArrayList<SqlConteoFacturas>();
			facturasEmitidas = (List<SqlConteoFacturas>) facturaManejador.facturasEmitidas(periodo);
			forma.setFacturasEmitidas(facturasEmitidas);
			
			List<SqlConteoFacturas> facturasNoEmitidas = new ArrayList<SqlConteoFacturas>();
			facturasNoEmitidas = (List<SqlConteoFacturas>) facturaManejador.facturasNoEmitidas(periodo);
			forma.setFacturasNoEmitidas(facturasNoEmitidas);
			
			if(propietarios.size() != 0){
				forma.setPropietarios(propietarios);
			}

			if(periodos.size() != 0){
				forma.setPeriodos(periodos);
			}
			
			forma.setForward("EXITO");
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	public ActionForward generarReporte(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Conteo de Facturas: Generar Reporte en Excel");
		ConteoFacturasForm forma = (ConteoFacturasForm) form;
		
		try {
		
			//Periodo Actual
			Long periodo = null;
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			List<SqlReporteFacturas> reporteFacturas = new ArrayList<SqlReporteFacturas>();
			forma.setLstFacturas(facturaManejador.lstFacturas(periodo));
			
			generadorExcel.generarArchivo(Archivos.CONTEO_FACTURAS, response, forma.getLstFacturas());
			forma.setForward(null);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	public void setFacturaManejador(FacturaService facturaManejador) {
		this.facturaManejador = facturaManejador;
	}
	
}
