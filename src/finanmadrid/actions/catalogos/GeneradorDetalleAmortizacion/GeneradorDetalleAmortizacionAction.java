package finanmadrid.actions.catalogos.GeneradorDetalleAmortizacion;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.detalle.AmortizacionHistoricaLoteService;
import finanmadrid.dominio.cobros.historico.CobrosDetalleBatchService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.GeneradorDetalleAmortizacionForm;

public class GeneradorDetalleAmortizacionAction extends MenuSiafaAction {
	private AmortizacionHistoricaLoteService amortizacionHistoricaLoteManejador;
	private CobrosDetalleBatchService cobrosDetalleBatchManejador;
	
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		GeneradorDetalleAmortizacionForm forma = (GeneradorDetalleAmortizacionForm) form;
			
	    Long[] idPropietarioArray = {1L,2l,3l,4l,5l,6l,7l,8l,9l,10l,11l,80l};
	    Long[] idEstatusArray = {7l,8l,19l,20l,23l,25L,58L};
        
	    Date fechaInicio = Parser.mkDate("01012017", "ddMMyyyy");
        
		if ("uno".equals(forma.getSubOp())) {
            amortizacionHistoricaLoteManejador.generarDetalleHistorico(idPropietarioArray, idEstatusArray);
			forma.setMensajeExitoProceso("Se genero con exito el proceso uno..");	
		}else if("dos".equals(forma.getSubOp())){
            amortizacionHistoricaLoteManejador.generarDetalleHistoricoLiquidados(fechaInicio, new Date());
			forma.setMensajeExitoProceso("Se genero con exito el proceso dos..");	
		}else if("tres".equals(forma.getSubOp())){
			cobrosDetalleBatchManejador.generarDetalleHistoricoPorLote(idPropietarioArray, idEstatusArray);
			forma.setMensajeExitoProceso("Se genero con exito el proceso tres..");	
		}else if("cuatro".equals(forma.getSubOp())){
			cobrosDetalleBatchManejador.generarDetalleHistoricoLiquidados(fechaInicio, new Date());
			forma.setMensajeExitoProceso("Se genero con exito el proceso cuatro..");	
		}
	}
	
	
	@Override
	protected void init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {		
		@SuppressWarnings("unused")
		GeneradorDetalleAmortizacionForm forma = (GeneradorDetalleAmortizacionForm) form;
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
	}


	
	public void setAmortizacionHistoricaLoteManejador(
			AmortizacionHistoricaLoteService amortizacionHistoricaLoteManejador) {
		this.amortizacionHistoricaLoteManejador = amortizacionHistoricaLoteManejador;
	}

	public void setCobrosDetalleBatchManejador(
			CobrosDetalleBatchService cobrosDetalleBatchManejador) {
		this.cobrosDetalleBatchManejador = cobrosDetalleBatchManejador;
	}
	
}
