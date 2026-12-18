package finanmadrid.actions.reportes.cobranza;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.contabilidad.ReporteCobranzaForm;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCobranzaSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;
import finanmadrid.xls.procesos.reportes.ReporteCobranzaXLS;


/**
 * Controlador de pantalla "Reporte Cobranza"
 * 
 * Responsable: Crédito 
 * 
 * @author jeanvega
 *
 */
@SuppressWarnings("unchecked")
public class RptCobranzaAction extends MenuSiafaAction {

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteCobranzaForm forma = (ReporteCobranzaForm) form;
			
		// Generar reporte excel cobranza.
		//Long propietario = Long.parseLong(forma.getPropietario());
		Long periodo = Long.parseLong(forma.getPeriodo());
		Long tipoCartera = Long.parseLong(forma.getTipoCartera()); 
		
		CatPeriodosContables cpc = (CatPeriodosContables) getCatalogosService().findUniqueFromCatalog(CatPeriodosContables.class, periodo);
		FmatfTCatTiposCartera ctc = (FmatfTCatTiposCartera)getCatalogosService().findUniqueFromCatalog(FmatfTCatTiposCartera.class, tipoCartera);
		
		SqlFilter filter = new ReporteCobranzaSqlFilter(periodo, tipoCartera,forma.getCboPropietario(), forma.getCboCartera()); 
		List <ReporteCobranza> lista = (List<ReporteCobranza>) getFilterService().findBySqlFilter(filter);			

		if (lista == null || lista.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		String nameArchivo = "COBRANZA_" + ctc.getDescripcion() + "_" + cpc.getPeriodo();
		ReporteCobranzaXLS xls = new ReporteCobranzaXLS(lista);
		xls.setSubirRespons(true);
		xls.setContCol(6);
		xls.generarExcel(request, response, "", "",nameArchivo);
		
		forma.setForward(null);
			
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteCobranzaForm forma = (ReporteCobranzaForm) form;
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		forma.setCmbTipoCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion", Order.desc("idTipoCartera")));
		
		for (Propietario propietario : Propietario.values()) {
			forma.getPropietariosList().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}
		forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"),true,"idPropietario",Propietario.CIBANCO.getClavesCatalogo()));
	}
	

}
