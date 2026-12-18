package finanmadrid.actions.cobranza;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.ReporteDemograficosForm;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.reportes.RptCobDemograficosSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.servicios.FilterService;

public class ReporteDemograficosAction extends MenuSiafaAction{

	private FilterService filterService;

	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteDemograficosForm forma = (ReporteDemograficosForm) form;
		
		SqlFilter sqlFilter = new RptCobDemograficosSqlFilter(forma.getCboPropietario(), forma.getCboCartera(), forma.getCboEstatusGrupo());
		Map<String,Filter> contenidoMap = new HashMap<String,Filter>();
		
//		EstatusOperacionGrupos grupo = EstatusOperacionGrupos.getEstatusOperacionById(forma.getCboEstatusGrupo());
//		int grupo =  forma.getCboEstatusGrupo().intValue();
//		switch (grupo) {
//			case 1:
				contenidoMap.put(ArchivosExcelHoja.DEMO_TODOS.getTitulo(),sqlFilter);
//				break;
//			case 2:
//				contenidoMap.put(ArchivosExcelHoja.DEMO_LIQUIDADOS.getTitulo(),sqlFilter);
//				break;
//			case 3:
//				contenidoMap.put(ArchivosExcelHoja.DEMO_FALLIDOS.getTitulo(),sqlFilter);
//				break;
//			default:
//		}
		
		
//		List<RptCobDemografico> contenidoList = (List<RptCobDemografico>) filterService.findBySqlFilter(sqlFilter);
//		
//		if (contenidoList == null || contenidoList.isEmpty()) {
//			throw new ValidationException("msg.rpt.noRegistros");
//		}
		
		generadorExcel.generarArchivo(forma.getIdUsr(), Archivos.DEMOGRAFICOS, response, contenidoMap);
		
		
		forma.setForward(null);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteDemograficosForm forma = (ReporteDemograficosForm) form;
		
//		ClaveDescripcion dato = null;
//		
//		dato = new ClaveDescripcion(1L, "Cartera Viva");		
//		forma.getListaEstatus().add(dato);
//		
//		dato = new ClaveDescripcion(2L, "Liquidados");
//		forma.getListaEstatus().add(dato);
//		
//		dato = new ClaveDescripcion(3L, "Fallidos");
//		forma.getListaEstatus().add(dato);
		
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

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}