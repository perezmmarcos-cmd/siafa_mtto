package finanmadrid.actions.reportes.regulatorios;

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
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.regulatorios.eprc.consumo.ConsultasEPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.regulatorios.ReporteBaseEPRCForm;
import finanmadrid.persistencia.filters.regulatorios.eprc.RptBaseEPRCComercialSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercialRpt;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseConsumo;
import finanmadrid.xls.procesos.ReporteComercialEPRCXLS;
import finanmadrid.xls.procesos.ReporteEPRCXLS;

/**
 * Controlador de pantalla "Reporte Base EPRC"
 * 
 * Responsable: Crédito 
 * 
 * @author AMARROQUIN
 * @author Daniel Hernandez
 *
 */
@SuppressWarnings("unchecked")
public class ReporteBaseEPRCAction extends MenuSiafaAction {
	
	private ConsultasEPRCConsumoService consultasEPRCConsumoManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteBaseEPRCForm forma = (ReporteBaseEPRCForm) form;
		
		if ("BaseEPRCConsumo".equals(forma.getSubOp())) {
			generarEPRCM1(mapping, forma, request, response);
		} else if ("BaseEPRCComercial".equals(forma.getSubOp())) {
			generarComercialM2(mapping, forma, request, response);
		}
		
		forma.setForward(null);
	}
	
	/**
	 * Genera reporte base EPRC metodologia enterior a 2014 
	 */
	private void generarEPRCM1(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteBaseEPRCForm forma = (ReporteBaseEPRCForm) form;
		
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo(), CatPeriodosContables.class);
		List<SqlEPRCBaseConsumo> eprcList =  consultasEPRCConsumoManejador.consultarBaseCalculoConsumo(FechaUtil.obtenerFechaPeriodo(catPeriodosContables.getPeriodo()), forma.getCboPropietario(), forma.getCboTipoCartera(), forma.getCboEstatusGrupo());
		ReporteEPRCXLS xls = new ReporteEPRCXLS(eprcList);		
		xls.generarExcel(request, response, "", "", "EPRCbase_"+catPeriodosContables.getPeriodo());
		
		
	}
	
	/**
	 * Genera reporte base EPRC cartera comercial parametrico
	 *  
	 */
	private void generarComercialM2(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException, ArchivoException {
		ReporteBaseEPRCForm forma = (ReporteBaseEPRCForm) form;
		
		CatPeriodosContables catPeriodosContables = (CatPeriodosContables) getSiafaManejador().findById(forma.getCboPeriodo2(), CatPeriodosContables.class);
		RptBaseEPRCComercialSqlFilter filter = new RptBaseEPRCComercialSqlFilter(forma.getCboPeriodo2());
		List<SqlEPRCBaseComercialRpt> eprcList = (List<SqlEPRCBaseComercialRpt>) getFilterService().findBySqlFilter(filter);
		
		if (eprcList == null || eprcList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		ReporteComercialEPRCXLS xls = new ReporteComercialEPRCXLS(eprcList);		
		xls.generarExcel(request, response, "", "", "EPRCbase_m2014_Comercial_"+catPeriodosContables.getPeriodo());
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteBaseEPRCForm forma = (ReporteBaseEPRCForm) form;
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
//		forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario")));
		forma.setTipoPersonaList(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatTiposCartera.class, "idTipoCartera", "descripcion"));
		
		List<ClaveDescripcion> estatusGruposList = new ArrayList<ClaveDescripcion>();
		for (EstatusOperacionGrupos estatusOperacionGrupo : EstatusOperacionGrupos.values()) {
			estatusGruposList.add(new ClaveDescripcion(estatusOperacionGrupo.getClave(),estatusOperacionGrupo.getDescripcion()));
		}
		forma.setEstatusGruposList(estatusGruposList);
		
		for (Propietario propietario : Propietario.values()) {
			forma.getPropietariosList().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}
	}

	public void setConsultasEPRCConsumoManejador(ConsultasEPRCConsumoService consultasEPRCConsumoManejador) {
		this.consultasEPRCConsumoManejador = consultasEPRCConsumoManejador;
	}

}
