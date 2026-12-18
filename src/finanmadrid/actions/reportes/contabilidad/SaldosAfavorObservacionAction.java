package finanmadrid.actions.reportes.contabilidad;

import hildebrando.framework.util.mail.SMTPTempPLD;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.SaldosAfavorForm;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.FmatfTestatusSaldos;

public class SaldosAfavorObservacionAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(SaldosAfavorObservacionAction.class);

	@SuppressWarnings("unused")
	private ReportesContabilidadService reportesContabilidadManejador;
	@SuppressWarnings("unused")
	private ExpedientesService expedientesManejador;

	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": consultar SaldosAfavorObservacionAction ");
		
		if(forma.getObservacionAdmin() != null){
			if(!"".equals(forma.getObservacionAdmin()) ){
				FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones = 
					(FmatfTSaldosDevoluciones) getSiafaManejador().findUniqueByProperties(FmatfTSaldosDevoluciones.class, "idSaldosDevolucion = ? ", forma.getIdSaldosDevolucion());
				
				if(SiafaConstantes.POR_VALIDAR.equals(fmatfTSaldosDevoluciones.getFmatfTestatusSaldos().getIdEstatusSaldos())){
					fmatfTSaldosDevoluciones.setObservacion(forma.getObservacionAdmin());
					fmatfTSaldosDevoluciones.setFmatfTestatusSaldos(new FmatfTestatusSaldos(SiafaConstantes.NOTIFICADO));
					
					SMTPTempPLD smtp = new SMTPTempPLD();
					String direccion= "saguirre@finanmadrid.com.mx";
					String [] ccp = {"iretana@cibanco.com","vgalindo@finanmadrid.com.mx","asesor24@finanmadrid.com.mx","asesor16@finanmadrid.com.mx","salejandro@finanmadrid.com.mx","maguirre@finanmadrid.com.mx","itinajeros@finanmadrid.com.mx"}; 
					
					try {
						smtp.sendSaldosAfavorObservacion
						("Creditos con observaciones por documentación"
								, direccion
								, ccp
								, null
								, null
								, false
								, null
								, null
								, "Nombre: "+fmatfTSaldosDevoluciones.getNombre()+" "+fmatfTSaldosDevoluciones.getPaterno()+" "+fmatfTSaldosDevoluciones.getMaterno()+" Contrato: "+fmatfTSaldosDevoluciones.getOperaciones().getNumeroContrato()+" Saldo a Favor: "+Parser.toMoneda(fmatfTSaldosDevoluciones.getSaldoAfavor())+ "OBSERVACIÓN: "+forma.getObservacionAdmin()
								, ""
								,null
								,new Long(0L));
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					siafaManejador.guardar(fmatfTSaldosDevoluciones);
					forma.setMensajeGuardarCatalogo("Se guardo la observación");
					
					
				}else{
					forma.setMensajeGuardarCatalogo("El estatus es diferente a (por validar)");
				}
			}
		}
	
	}
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		SaldosAfavorForm forma = (SaldosAfavorForm) form;
		log.info(forma.getUser().getUsuario()+": consultar obtenerDatosInicilizacionPantalla ");
				FmatfTSaldosDevoluciones fmatfTSaldosDevoluciones = 
					(FmatfTSaldosDevoluciones) getSiafaManejador().findUniqueByProperties(FmatfTSaldosDevoluciones.class, "idSaldosDevolucion = ? ", forma.getIdSaldosDevolucion());
				if(fmatfTSaldosDevoluciones.getObservacion()!= null){
					if(!"".equals(fmatfTSaldosDevoluciones.getObservacion())){
						forma.setObservacionAdmin(fmatfTSaldosDevoluciones.getObservacion());
					}
				}
			
	}

	
	
	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}


	public void setReportesContabilidadManejador(
			ReportesContabilidadService reportesContabilidadManejador) {
		this.reportesContabilidadManejador = reportesContabilidadManejador;
	}
	

}
