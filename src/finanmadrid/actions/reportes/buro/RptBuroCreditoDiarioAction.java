package finanmadrid.actions.reportes.buro;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.reportes.comercial.ReportesBuroCreditoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.reportes.ReportesBuroForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaExcel;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioMoralExcel;

/**
 * Controlador de pantalla "Reportes Buro de Credito"
 * 
 * Responsable: Crédito
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class RptBuroCreditoDiarioAction extends MenuSiafaAction {
	{log = LogFactory.getLog(RptBuroCreditoDiarioAction.class);}
	
	public ReportesBuroCreditoService reporteBuroManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		
		if ("reporteDiarioXLS".equals(forma.getSubOp())) {
			reporteDiarioXLS(mapping, forma, request, response);
		} else if ("reporteDiarioINTF".equals(forma.getSubOp())) {
			reporteDiarioINTF(mapping, forma, request, response);
		}
	}
	
	
	/**
	 * Método que se ejecuta para la generacion del Reporte Diario de Buro de Credito, en formato Excel (XLS).
	 * 
	 */
	private void reporteDiarioXLS(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		
		forma.setOp("diaXLS");
		String dreporte = forma.getTxtFechaReporte();
		String tpersona = forma.getCboTipoPersona();

		if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
			List<SqlBuroDiarioFisicaExcel> xls = reporteBuroManejador.rptBuroFisicasDiario(dreporte, forma.getCboCartera().toString());
			request.getSession().setAttribute("Lista", xls);

		} else if (TipoPersona.MORAL.getId().toString().equals(tpersona)) {
			List<SqlBuroDiarioMoralExcel> xls = reporteBuroManejador.rptBuroMoralesDiario(dreporte, forma.getCboCartera().toString());
			request.getSession().setAttribute("Lista", xls);
		}
		request.getSession().setAttribute("diaXLS", forma);
		request.getSession().setAttribute("Tpersona", tpersona);
		request.getSession().setAttribute("fecha", dreporte);
	}

	/**
	 * Método que se ejecuta para la generacion del Reporte Diario de Buro de Credito, en formato INTF (txt).
	 * 
	 */
	private void reporteDiarioINTF(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)   throws FinanMadridException, ValidationException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		
		forma.setOp("diaINTF");
		String dreporte = forma.getTxtFechaReporte();
		String tpersona = forma.getCboTipoPersona();

		if (TipoPersona.FISICA.getId().toString().equals(tpersona)) {
			//List<SpBuroDiarioFisicaIntf> xls = reporteBuroManejador.rptBuroFisicasDiarioIntf(dreporte, forma.getCboCartera().toString());
			List<SqlBuroDiarioIntf> xls = reporteBuroManejador.reporteBuroFisicasDiarioIntf(dreporte, forma.getCboCartera().toString());
			request.getSession().setAttribute("Lista", xls);

		} else if (TipoPersona.MORAL.getId().toString().equals(tpersona)) {
			//List<SpBuroDiarioMoralIntf> xls = reporteBuroManejador.rptBuroMoralesDiarioIntf(dreporte, forma.getCboCartera().toString());
			List<SqlBuroDiarioIntf> xls = reporteBuroManejador.reporteBuroMoralesDiarioIntf(dreporte, forma.getCboCartera().toString());
			request.getSession().setAttribute("Lista", xls);
		}
		
		request.getSession().setAttribute("diaINTF", forma);
		request.getSession().setAttribute("Tpersona", tpersona);
		request.getSession().setAttribute("fecha", dreporte);
	}


	protected void limpiar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException {
		ReportesBuroForm forma = (ReportesBuroForm) form;

		forma.setCboTipoPersona("");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReportesBuroForm forma = (ReportesBuroForm) form;
		
		forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("idPropietario"), true, "idPropietario", Propietario.FINANMADRID.getId(), Propietario.CIBANCO.getId(), 39L, 40L));
		
		// Cargamos combos para la vista de Reportes de Buró Diario y Mensual.
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		listaDatos.add(new NombreValor(SiafaConstantes.TipoPersona.FISICA.name(), SiafaConstantes.TipoPersona.FISICA.getId()));
		listaDatos.add(new NombreValor(SiafaConstantes.TipoPersona.MORAL.name(), SiafaConstantes.TipoPersona.MORAL.getId()));
		forma.setLstTipoPersona(listaDatos);
		
		if("mensual".equals(forma.getTipoReporte())) {
			// Para los reportes mensuales solo se muestran las opciones Finanmadrid y CI Banco
			forma.setLstCartera(getCatalogosService().getCatalogoComoClaveDescripcion(
					FmatfTCatPropietario.class, "idPropietario", "descripcion", Order.asc("descripcion"), 
						true, "idPropietario", Propietario.FINANMADRID.getId(),Propietario.CIBANCO.getId()));
			
			// Si se tiene que cargar los combos para el Reporte Mensual
			// se debe carga el combo de periodos
			List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
			forma.setPeriodosContables(periodosContables);

		}
	}
	

	public void setReporteBuroManejador(ReportesBuroCreditoService reporteBuroManejador) {
		this.reporteBuroManejador = reporteBuroManejador;
	}


}