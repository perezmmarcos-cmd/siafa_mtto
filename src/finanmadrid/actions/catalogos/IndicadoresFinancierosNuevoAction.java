package finanmadrid.actions.catalogos;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.catalogos.IndicadoresFinancierosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.IndicadoresFinancierosForm;
import finanmadrid.persistencia.pojo.FmatfTIndicadoresFinanci;

/**
 * 
 * @author AMARROQUIN
 * 
 *
 */
public class IndicadoresFinancierosNuevoAction extends MenuSiafaAction {
	
	private IndicadoresFinancierosService indicadoresFinancierosManejador;
	
	/**
	 * 
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException,ValidationException {
		IndicadoresFinancierosForm forma = (IndicadoresFinancierosForm) form;
		RegistroTiempos registriTiempos = new RegistroTiempos("INDICADORES_FINANCIEROS", "GUARDAR");
		indicadoresFinancierosManejador.guardarCotizacionInicador(forma.getIdIndicador(), forma.getValor(), Parser.mkDate(forma.getFechaCotizacion()), forma.getIdUsr());
		forma.setGuardarExito(true);
		registriTiempos.imprimir();
	}
	

	public void setIndicadoresFinancierosManejador(IndicadoresFinancierosService indicadoresFinancierosManejador) {
		this.indicadoresFinancierosManejador = indicadoresFinancierosManejador;
	}

	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		IndicadoresFinancierosForm forma = (IndicadoresFinancierosForm) form;
		FmatfTIndicadoresFinanci indicadorFinancieroM = (FmatfTIndicadoresFinanci) getSiafaManejador().findById(forma.getIdIndicador(), FmatfTIndicadoresFinanci.class);
		forma.setIndicadorFinancieroM(indicadorFinancieroM);;

		
	}

	
}
