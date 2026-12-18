package finanmadrid.actions.apertura;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.RestructurarImpresoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.solicitud.RestructurarImpresoForm;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public class RestructurarImpresoAction extends SiafaBaseAction {
	RestructurarImpresoService restructurarImpresoManejador;
	
	private static Log log = LogFactory.getLog(RestructurarImpresoAction.class);

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
	throws ValidationException, FinanMadridException, Exception {
		RestructurarImpresoForm forma = (RestructurarImpresoForm) form;
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de Reestructura  ...");	
		
		Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
		if(operaciones!=null){
			forma.setNumeroContrato("El contrato a ser reestructurado es: "+operaciones.getNumeroContrato());
		}else{
			forma.setEstatusSolicitud("La Reestructura no se llevara a cabo debido a que el estatus NO es IMPRESO");
		}
		
		if (forma.getOp() != null) {
			if("restructurar".equals(forma.getOp())){
				log.info(forma.getUser().getUsuario() +": RestructurarImpresoAction en solicitud "+ Parser.mkLong((String) session.getAttribute("idProsOper")));					
				
			}
			if("restructurarOperacion".equals(forma.getOp())){
				if(operaciones!=null){
					log.info(forma.getUser().getUsuario() +": RestructurarImpresoAction en solicitud "+ Parser.mkLong((String) session.getAttribute("idProsOper")));					
					
					RegistroTiempos tiempo = new RegistroTiempos("ESPEJO_IMPRESO_APERTURA","ACTUALIZAR");
					tiempo.start();	
					Long solicitudNueva = restructurarImpresoManejador.consultarSolicitudNueva(forma.getIdProsOper());
					ProspectoOperaciones prospectoOperaciones = restructurarImpresoManejador.consultarProspectoOperaciones(forma.getIdProsOper(), solicitudNueva);
					List<Prospecto> prospectoList = restructurarImpresoManejador.consultarProspecto(forma.getIdProsOper(), solicitudNueva);
					restructurarImpresoManejador.guardarSolicitudProspectoOperaciones(prospectoOperaciones,solicitudNueva);
					restructurarImpresoManejador.guardarSolicitudProspecto(prospectoList);
					restructurarImpresoManejador.guardarCancelarOperacion(forma.getIdProsOper());
					restructurarImpresoManejador.guardarCancelarPolizas(forma.getIdProsOper());
					restructurarImpresoManejador.guardarVinculoReestructuraEspejo(operaciones.getProspectoOperaciones().getIdProsOper(),operaciones.getNumeroContrato(),solicitudNueva);
					forma.setMensajeExito("SE GENERO LA SOLICTUD: "+solicitudNueva);
					tiempo.imprimir();
				
				}else{
					forma.setEstatusSolicitud("La Reestructura no se llevara a cabo debido a que todavia no existe un contrato");
					forma.setMensajeExito("");
				}
			}
			
		}
	}

	public void setRestructurarImpresoManejador(
			RestructurarImpresoService restructurarImpresoManejador) {
		this.restructurarImpresoManejador = restructurarImpresoManejador;
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
}