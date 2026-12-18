package finanmadrid.actions.cobranza;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.cobranza.CobranzaConsultasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.cobranza.RepartoCarteraCobranzaForm;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.SqlRepartoCobranza;
import finanmadrid.persistencia.pojo.reportes.SqlWelcomeCarteraCobranza;

public class RepartoCarteraCobranzaAction extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(RepartoCarteraCobranzaAction.class);

	private CobranzaConsultasService cobranzaConsultasManejador;
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		RepartoCarteraCobranzaForm form = (RepartoCarteraCobranzaForm) baseForm;	
		log.info(form.getUser().getUsuario() +": Repartiendo Cartera Cobranza ");					

		if (form.getOp() != null){ 
			if ("repartoCobranza".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("REPARTO_COBRANZA","CONSULTAR");
				tiempo.start();
				
				List<SqlRepartoCobranza> lista =  cobranzaConsultasManejador.consultarUniversoRepartoCobranza();
				cobranzaConsultasManejador.guardarRepartoDeCartera(Parser.mkDate(form.getFechaSalidaCartera()),lista);
				
				
				form.setMensajeRepartoCobranza("Reparto de Cobranza finalizo Exitosamente...");
				tiempo.detener();
				tiempo.imprimir();
		}else if ("repartoWelcome".equals(form.getOp())){
				RegistroTiempos tiempo = new RegistroTiempos("REPARTO_WELCOME","CONSULTAR");
				tiempo.start();
				
				FmatfTHistoricoCartera fmatfTHistoricoCartera = (FmatfTHistoricoCartera) siafaManejador.findUniqueByProperties(FmatfTHistoricoCartera.class, "activa = ? ", SiafaConstantes.ACTIVO);
				List<SqlWelcomeCarteraCobranza> lista =  cobranzaConsultasManejador.consultarCurrentUniverso();
				cobranzaConsultasManejador.guardarRepartoCurrent(fmatfTHistoricoCartera.getIdCobranza(),lista);
				
				form.setMensajeRepartoCobranza("Reparto de Cobranza finalizo Exitosamente...");
				tiempo.detener();
				tiempo.imprimir();
			}	
			
			
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}
	
	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}
	
}