package finanmadrid.actions.autorizaciones.detalleSolicitud;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.autorizaciones.consultas.ConsultaSolicitudesPorCriterioAction;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.solsAnteriores.SolicitudesAnterioresService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SolicitudesAnterioresForm;
/**
 * 
 * @author flagunas
 * @author amarroqu
 */
public class SolicitudesAnterioresAction extends DetalleSolicitudAction {
	private static Log log = LogFactory.getLog(SolicitudesAnterioresAction.class);
	
	private static final String FORWARD_SOLICITUDES_ANTERIORES = "solAnteriores";
	private static final String ACTION_SOLICITUDES_ANTERIORES = "solicitudesAnteriores";
	
	private SolicitudesAnterioresService solicitudesAnterioresManejador;


	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
			loadDetalle(autorizacionBaseForm, session, request, response);
		try {
			SolicitudesAnterioresForm solicitudesAnterioresForm = (SolicitudesAnterioresForm) autorizacionBaseForm;
			solicitudesAnterioresForm.setAction(ACTION_SOLICITUDES_ANTERIORES);
			solicitudesAnterioresForm.setForward(FORWARD_SOLICITUDES_ANTERIORES);
			switch (AutorizacionOperaciones.getIdByDescription(solicitudesAnterioresForm.getOp())) {
			case REDIRECCIONAR:
				solicitudesAnterioresForm.setOp("");
				solicitudesAnterioresForm.setForward(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
				break;
			default:			
				Rol rol = Rol.TITULAR;
				if (StringUtils.isEmpty(solicitudesAnterioresForm.getSolicitante().getId().getTipoSolicitante())){
					solicitudesAnterioresForm.setSolicitante(solicitudesAnterioresForm.getCliente());
				} else {
					rol = Rol.valueOf(solicitudesAnterioresForm.getSolicitante().getId().getTipoSolicitante());
				}
				log.info("Usuario:"+autorizacionBaseForm.getUser().getUsuario()+" - Consultando solicitudes anteriores del "+rol.name()+" "+TipoPersona.getTipoPersonaById(solicitudesAnterioresForm.getSolicitante().getTipoPersona()).name()+ " " +solicitudesAnterioresForm.getSolicitante().getIdPersona()+" de la solicitud "+solicitudesAnterioresForm.getSolicitud().getCliente().getIdProsOper()+"...");
				solicitudesAnterioresForm.setSolicitudesAnterioresList(solicitudesAnterioresManejador.consultaSolicitudesAnteriores(solicitudesAnterioresForm.getSolicitud().getCliente().getIdProsOper(), solicitudesAnterioresForm.getSolicitante().getIdPersona(),TipoPersona.getTipoPersonaById( solicitudesAnterioresForm.getSolicitante().getTipoPersona())));
				break;
			}	
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException("error.general", "Error al ejecutar operación "+autorizacionBaseForm.getOp());
		}
		
	}

	public void setSolicitudesAnterioresManejador(SolicitudesAnterioresService solicitudesAnterioresManejador) {
		this.solicitudesAnterioresManejador = solicitudesAnterioresManejador;
	}

}
