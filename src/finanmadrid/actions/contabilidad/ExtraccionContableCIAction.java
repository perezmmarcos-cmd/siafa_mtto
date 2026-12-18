package finanmadrid.actions.contabilidad;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.MapeoCatProcesos;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.contabilidad.AsientosTxtService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.contabilidad.ExtraccionContableForm;
/**
 * Controla la extraccion de contabilidad en sus diferentes formatos
 * 
 * 
 * @author jbalderas
 * @version inicial
 * 
 * @author amarroqu
 * @version 20130109 - Se modifica de SiafaBaseAction a SiafaAction. Se reestructura la generacion de reportes.
 *
 */
public class ExtraccionContableCIAction extends ExtraccionContableAction {
	private static Log log = LogFactory.getLog(ExtraccionContableCIAction.class);
	
	private AsientosTxtService asientosTxtManejador;
	
	{
		propietario = Propietario.CIBANCO;
	}

	/**
	 * Genera Reporte Contabl en formato TXT
	 */
	public ActionForward guardarAsientosEnTXT(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ExtraccionContableForm forma = (ExtraccionContableForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("EXTRACCION_CONTABLE_CIBANCO","GUARDAR");
		try {
			getUsuario(forma, request.getSession());
			log.info(forma.getUsr() + ": Generando archivo TXT contables");
			
			if(MapeoCatProcesos.TRASPASO_QUITA.getId().equals(forma.getCboTipoProceso()) || MapeoCatProcesos.TRASPASO_CASTIGO.getId().equals(forma.getCboTipoProceso()) || 
					MapeoCatProcesos.TRASPASO_ELIMINACION.getId().equals(forma.getCboTipoProceso()) || MapeoCatProcesos.TRASPASO_ROBO_IDENTIDAD.getId().equals(forma.getCboTipoProceso())) {
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.proceso"));
			}else {
				ContableRptBean vo = new ContableRptBean(forma.getCboTransaccion(), forma.getTxtContrato(), forma.getCboTipoProceso(), forma.getCboBanco(), forma.getCboTipoCobro(), Parser.mkDate(forma.getTxtFechaInicio()), Parser.mkDate(forma.getTxtFechaFin()), forma.getCboPeriodo());			
				asientosTxtManejador.guardarAsientosEnTxt(vo, forma.getCboCartera(), forma.getCveTipoPersnoa(), forma.getConsumoComercialCombo(), forma.getUsr());
				forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.proceso"));
				
			}
			
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			SiafaHandlerException.handler(e,forma);
			registrarErrores(request, forma.getErrores());
		} finally {
			actualizarMenu(forma, request.getSession(), PantallasReportes.EXTRACCION_CONTABLES.getClave());
			llenaCombos(forma,request);
			registrarMensajes(request, forma.getMensajes());
		}
		
		return mapping.findForward(forma.getForward());	
	}
	
	public void setAsientosTxtManejador(AsientosTxtService asientosTxtManejador) {
		this.asientosTxtManejador = asientosTxtManejador;
	}
	
}