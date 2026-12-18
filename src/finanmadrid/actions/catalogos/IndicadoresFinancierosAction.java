package finanmadrid.actions.catalogos;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.catalogos.IndicadoresFinancierosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.IndicadoresFinancierosForm;
import finanmadrid.persistencia.pojo.FmatfTIndicadoresFinanci;
import finanmadrid.persistencia.pojo.SqlIndicadorFinancieroCotizacion;

/**
 * 
 * @author AMARROQUIN
 * 
 *
 */

public class IndicadoresFinancierosAction extends MenuSiafaAction {
	{log = LogFactory.getLog(IndicadoresFinancierosAction.class); }
	private IndicadoresFinancierosService indicadoresFinancierosManejador;
	
	/**
	 * 
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		IndicadoresFinancierosForm forma = (IndicadoresFinancierosForm) form;
		RegistroTiempos registriTiempos = new RegistroTiempos("INDICADORES_FINANCIEROS", "CONSULTAR");
		List<SqlIndicadorFinancieroCotizacion> cotizacionesList = indicadoresFinancierosManejador.consultarMercadoFinanciero(forma.getIdIndicador());
		if (cotizacionesList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		forma.setCotizacionesList(cotizacionesList);
		registriTiempos.imprimir();
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		IndicadoresFinancierosForm forma = (IndicadoresFinancierosForm) form;
		if (forma.getCotizacionesList().isEmpty()) {
			forma.setCotizacionesList(indicadoresFinancierosManejador.consultarMercadoFinanciero(new Date()));
		}
		forma.setIndicadoresList((List<ClaveDescripcion>)getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTIndicadoresFinanci.class, "idIndicador", "nombre", Order.asc("nombre"),false,"idIndicador",1L));
	}


	public void setIndicadoresFinancierosManejador(IndicadoresFinancierosService indicadoresFinancierosManejador) {
		this.indicadoresFinancierosManejador = indicadoresFinancierosManejador;
	}
	
}
