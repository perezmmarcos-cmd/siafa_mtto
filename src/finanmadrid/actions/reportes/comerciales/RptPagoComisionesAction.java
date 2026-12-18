package finanmadrid.actions.reportes.comerciales;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.comisiones.ConsultaPagoComisionesManejador;
import finanmadrid.dominio.comisiones.ConsultaPagoComisionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.comerciales.RptPagoComisionesForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.SqlRptPagoComisiones;
import finanmadrid.persistencia.pojo.SqlRptPagoComisionistasDetalle;

/**
 * Controlador de pantalla "Reporte Pago Comisiones"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author AMARROQUIN
 *
 */
public class RptPagoComisionesAction extends MenuSiafaAction {
	
	private ConsultaPagoComisionesService consultaPagoComisionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptPagoComisionesForm forma = (RptPagoComisionesForm) form;
		
		if ("PagoComisionistasDetalle".equals(forma.getSubOp())) {
			generaRptPagosComisionistas(mapping, forma, request, response);
		} else if ("PagoComisionistas".equals(forma.getSubOp())) {
			generaRptPagoComisiones(mapping, forma, request, response);
		}
		
		forma.setForward(null);
	}

	/***
	 * Genera reporte reporte "Pago Comisionistas" formato xls.
	 * 
	 */
	private void generaRptPagosComisionistas(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		RptPagoComisionesForm forma = (RptPagoComisionesForm) form;
		
		Propietario propietario = Propietario.getById(forma.getPropietario()); 
		List<SqlRptPagoComisionistasDetalle> contenidoList = consultaPagoComisionesManejador.consultarPagoComisionistasDetalle(Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo(), forma.getTxtContrato(), propietario, forma.getConsumoComercialCombo());
		
		if (contenidoList == null || contenidoList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.PAGOS_COMISIONISTAS_DETALLE, response, contenidoList);
		
	}
	
	/***
	 * Genera reporte reporte "Pago Comisiones" formato xls.
	 * 
	 */
	private void generaRptPagoComisiones(ActionMapping mapping,ActionForm form, HttpServletRequest request,HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		RptPagoComisionesForm forma = (RptPagoComisionesForm) form;
	
		Propietario propietario = Propietario.getById(forma.getPropietario()); 
		List<SqlRptPagoComisiones> contenidoList = consultaPagoComisionesManejador.consultarPagoComisiones(Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo(), forma.getTxtContrato(), propietario, forma.getConsumoComercialCombo());
		
		if (contenidoList == null || contenidoList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.PAGOS_COMISIONISTAS, response, contenidoList);
		
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptPagoComisionesForm forma = (RptPagoComisionesForm) form;
		for (Propietario propietario : Propietario.values()) {
			forma.getLstPropietarios().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}	
		forma.setLstCartera((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));			
		forma.setConsmoComercialList(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion"));
		forma.setLstPeriodos((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		
	}
	
	public void setConsultaPagoComisionesManejador(ConsultaPagoComisionesManejador consultaPagoComisionesManejador) {
		this.consultaPagoComisionesManejador = consultaPagoComisionesManejador;
	}

}
