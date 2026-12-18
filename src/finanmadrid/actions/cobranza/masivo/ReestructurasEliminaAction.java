package finanmadrid.actions.cobranza.masivo;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.cobranza.CobranzaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.masivo.ReestructurasEliminaForm;
import finanmadrid.persistencia.filters.cobranza.ReestructurasEliminaSqlFilter;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.SqlReestructurasElimina;
import finanmadrid.persistencia.servicios.FilterService;

public class ReestructurasEliminaAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ReestructurasEliminaAction.class);
	private FilterService filterService;
	private CobranzaManejador cobranzaManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ReestructurasEliminaForm forma =  (ReestructurasEliminaForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de ReestructurasEliminaAction ...");		
		
		if (forma.getOp() != null){
			if("eliminarCorrespondencia".equals(forma.getOp())){ 
				RegistroTiempos tiempo = new RegistroTiempos("REESTRUCTURA_DESVINCULAR","ELIMINAR");
				tiempo.start();

				FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties
						(FmatFtRelReestructurados.class, "operaciones.idOper = ? ", forma.getIdOperViejoEliminar());
				Long idOper = forma.getIdOperViejoEliminar();		
				Long idProsOper =  fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper();
				cobranzaManejador.guardarCancelacionNuevaReestructurada(idProsOper);
				cobranzaManejador.eliminarVinculoReestructura(idOper);
				forma.setMensajeCobranza("Se retiro la correspondencia entre contrato viejo y solicitud nueva ");
				
				tiempo.detener();
				tiempo.imprimir();
			}
		}
	}
	


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ReestructurasEliminaForm forma =  (ReestructurasEliminaForm)baseForm;
		
		ReestructurasEliminaSqlFilter filter = new ReestructurasEliminaSqlFilter();
		@SuppressWarnings("unchecked")
		List <SqlReestructurasElimina> listaConsulta = (List <SqlReestructurasElimina>) filterService.findBySqlFilter(filter);
		if(!listaConsulta.isEmpty()){
			forma.setListaCandidatosCobranza(listaConsulta);
		}

	}
	
	public void setCobranzaManejador(CobranzaManejador cobranzaManejador) {
		this.cobranzaManejador = cobranzaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
