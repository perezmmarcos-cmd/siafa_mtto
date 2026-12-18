package finanmadrid.actions.apertura.consultas;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.apertura.consultas.AperturaObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.consultas.ObservacionesForm;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ObservacionesAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ObservacionesAction.class);
	
	private AperturaObservacionesService aperturaObservacionesManejador;


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ObservacionesForm forma = (ObservacionesForm) baseForm;
		
		if (forma.getOp() != null) {
			if ("Alta".equals(forma.getOp())) {
				log.info(forma.getUser().getUsuario() +": Guardando observacion en solicitud "+forma.getSolicitud().getIdProsOper());
				aperturaObservacionesManejador.guardarObservacion(forma.getSolicitud().getIdProsOper(), forma.getCliente(), forma.getTxtObservacion(), forma.getUsr());
				forma.setTxtObservacion(SiafaConstantes.VACIO);
				forma.setObservacionesList(aperturaObservacionesManejador.consultarObservaciones(forma.getSolicitud().getIdProsOper()));
				forma.setObservacionesPendientesList(aperturaObservacionesManejador.consultarObservacionesPendientes(forma.getSolicitud().getIdProsOper()));
			} else if ("Limpiar".equals(forma.getOp())) {
				aperturaObservacionesManejador.guardarComoRevisados(forma.getSolicitud().getIdProsOper(), forma.getCliente().getIdPersona(), forma.getUsr());
				forma.setForward("REGRESAR");
			} else {
				forma.setObservacionesList(aperturaObservacionesManejador.consultarObservaciones(forma.getSolicitud().getIdProsOper()));
				forma.setObservacionesPendientesList(aperturaObservacionesManejador.consultarObservacionesPendientes(forma.getSolicitud().getIdProsOper()));
			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setAperturaObservacionesManejador(AperturaObservacionesService aperturaObservacionesManejador) {
		this.aperturaObservacionesManejador = aperturaObservacionesManejador;
	}
}
