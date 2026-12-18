package finanmadrid.actions.reportes.cobranza;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.cobranza.ReporteCobrosMoratoriosForm;

public class ReporteCobrosMoratoriosAction extends MenuSiafaAction {

	private CobrosMoratoriosService cobrosMoratoriosManejador;
	
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException{
		
		ReporteCobrosMoratoriosForm forma = (ReporteCobrosMoratoriosForm) form;
		String fechaInicio = "";
		String fechaFin = "";
		
		if(forma.getOp() != null){
			if(!"".equals(forma.getOp())){
				if(!"obtenerPenalizaciones".equals(forma.getOp()) ){
					forma.setListaRecibosPenalizados(cobrosMoratoriosManejador.consultarMoratoriosCobranza());
				}
			}
		}
			
		generadorExcel.generarArchivo(Archivos.COBROS_MORATORIOS, response, forma.getListaRecibosPenalizados(), fechaInicio, fechaFin);
	}
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form,	HttpServletRequest request) throws FinanMadridException, ValidationException {

	}
	
	public void setCobrosMoratoriosManejador(
			CobrosMoratoriosService cobrosMoratoriosManejador) {
		this.cobrosMoratoriosManejador = cobrosMoratoriosManejador;
	}

}
