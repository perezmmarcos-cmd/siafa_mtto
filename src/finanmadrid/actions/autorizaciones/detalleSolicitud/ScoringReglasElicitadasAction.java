package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ScoringRelgasElicitadasForm;
import finanmadrid.persistencia.pojo.ScoringReglas;

/**
 * 
 * @author amarroqu
 */
public class ScoringReglasElicitadasAction extends AutorizacionBaseAction {
	private static final Log log = LogFactory.getLog(ScoringReglasElicitadasAction.class);
	

	@SuppressWarnings("unchecked")
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException {		
		ScoringRelgasElicitadasForm scoringRelgasElicitadasForm =  (ScoringRelgasElicitadasForm) autorizacionBaseForm;
		scoringRelgasElicitadasForm.setAction("scoringReglasElicitadas");
		scoringRelgasElicitadasForm.setForward("scoringReglasElicitadas");
		switch (AutorizacionOperaciones.getIdByDescription(autorizacionBaseForm.getOp())) {
		case CONSULTAR:
			log.info("Usuario: " +autorizacionBaseForm.getUser().getUsuario() + "- Consultando Reglas Elicitadas...");
			scoringRelgasElicitadasForm.setScoringReglases((List<ScoringReglas>) siafaManejador.findByProperty("scoringPerfil.idScoringPerfil",scoringRelgasElicitadasForm.getIdScoringPerfil(), ScoringReglas.class));
			break;		
		default:
			log.info("Usuario: " +autorizacionBaseForm.getUser().getUsuario() + "- Consultando Reglas Elicitadas...");
			scoringRelgasElicitadasForm.setScoringReglases((List<ScoringReglas>) siafaManejador.findByProperty("scoringPerfil.idScoringPerfil",scoringRelgasElicitadasForm.getIdScoringPerfil(), ScoringReglas.class));
			break;
		}
		
	}


	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
	}
}
