package finanmadrid.actions.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.reportes.ReporteValorFacturaForm;
import finanmadrid.persistencia.filters.reportes.ReporteVFacturaSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.ReporteVFactura;
import finanmadrid.xls.procesos.reportes.ReporteVFacturaXLS;

/**
 * Controlador de pantalla "Valor Factura"
 * 
 * Responsable: Crédito
 * 
 * @author jevega
 *
 */
public class RptValorFacturaAction extends MenuSiafaAction {
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteValorFacturaForm forma = (ReporteValorFacturaForm) form;
			
		ReporteVFacturaSqlFilter filter = new ReporteVFacturaSqlFilter(forma.getCboPropietario(), forma.getCboCartera(), forma.getTipoCartera(), forma.getCboEstatusGrupo()); 
		List <ReporteVFactura> lista = (List<ReporteVFactura>) getFilterService().findBySqlFilter(filter);
	
		if ( lista == null || lista.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
			
		ReporteVFacturaXLS xls = new ReporteVFacturaXLS(lista);
		xls.generarExcel(request, response, "", "",construirNombreArchivo(forma.getCboPropietario(), forma.getTipoCartera()));
				
		forma.setForward(null);
	}
	
	private String construirNombreArchivo(Long[] propietario, long tipoCartera) throws FinanMadridException {
		String nameArchivo = "";
		FmatfTCatTiposCartera ctc = (FmatfTCatTiposCartera) getCatalogosService().findUniqueFromCatalog(FmatfTCatTiposCartera.class, tipoCartera);
		nameArchivo = "ValorFactura_" + ctc.getDescripcion();
		return nameArchivo;
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteValorFacturaForm forma = (ReporteValorFacturaForm) form;
		
		forma.setCmbTipoCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion", Order.desc("idTipoCartera")));
		
		List<ClaveDescripcion> estatusGruposList = new ArrayList<ClaveDescripcion>();
		for (EstatusOperacionGrupos estatusOperacionGrupo : EstatusOperacionGrupos.values()) {
			estatusGruposList.add(new ClaveDescripcion(estatusOperacionGrupo.getClave(),estatusOperacionGrupo.getDescripcion()));
		}
		forma.setEstatusGruposList(estatusGruposList);
		
		for (Propietario propietario : Propietario.values()) {
			forma.getPropietariosList().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}
		forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"),true,"idPropietario",Propietario.CIBANCO.getClavesCatalogo()));
		
	}

}
