package finanmadrid.actions.seguros;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.seguros.ConsultarTrazasSegurosForm;
import finanmadrid.persistencia.pojo.seguros.FmatfTtrazaServiciosSeguros;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;



public class ConsultarTrazasSegurosAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ConsultarTrazasSegurosAction.class);
	
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		
	}

	@SuppressWarnings("unchecked")
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {

		ConsultarTrazasSegurosForm forma = (ConsultarTrazasSegurosForm) baseForm;		

		if (forma.getOp() != null){
			if("consultarTraza".equals(forma.getOp())){
				log.info(forma.getUsr()+": ConsultarTrazasSegurosAction...");
				
				RegistroTiempos tiempo = new RegistroTiempos("COTIZACION_TRAZAS_SEGUROS","CONSULTAR");
				tiempo.start();
				
				List<FmatfTtrazaServiciosSeguros> fmatfTtrazaServiciosSegurosList = (List<FmatfTtrazaServiciosSeguros>) siafaManejador.findByProperties(FmatfTtrazaServiciosSeguros.class, "prospectoOperaciones.idProsOper = ? and fmatfTcatTipoTrazaSeguros.idTipoTraza = ?  ",forma.getIdProsOper(), forma.getComboTipoTraza());
				if(!fmatfTtrazaServiciosSegurosList.isEmpty()) {
					for (FmatfTtrazaServiciosSeguros element : fmatfTtrazaServiciosSegurosList) {
							forma.setTrazaEntrada((element.getCadenaEntrada()==null?"":element.getCadenaEntrada()));
							forma.setTrazaSalida((element.getCadenaSalida()==null?"":element.getCadenaSalida()));
							forma.setTrazaSalidaComplemento((element.getCadenaSalidaComplemento()==null?"":element.getCadenaSalidaComplemento()));
						
					}
				}
				forma.setMensajeExito("Se consulto con exito");
				tiempo.detener();
				tiempo.imprimir();
				
				
				
			}
		}
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	
	
}
