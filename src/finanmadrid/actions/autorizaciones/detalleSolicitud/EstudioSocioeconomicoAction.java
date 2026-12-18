package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.EstudioSocioeconomicoForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfCatClasificaSocioeconomico;
import finanmadrid.persistencia.pojo.FmatfTEstudioSocioeconomico;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class EstudioSocioeconomicoAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(EstudioSocioeconomicoAction.class);
	protected FilterService filterService;
	private CreditoService creditoManejador;
	private ObservacionesService observacionesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		EstudioSocioeconomicoForm forma =  (EstudioSocioeconomicoForm) baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Estudio Socioeconomico  ...");		
		
		if("Guardar".equals(forma.getOp())){
			
				  RegistroTiempos tiempo = new RegistroTiempos("ESTUDIO_SOCIOECONOMICO","GUARDAR");
				  tiempo.start();

				  FmatfTEstudioSocioeconomico fmatfTEstudioSocio = new FmatfTEstudioSocioeconomico();
				  fmatfTEstudioSocio.setFecha(new Date());
				  fmatfTEstudioSocio.setFmatfCatClasificaSocioeconomico(new FmatfCatClasificaSocioeconomico(forma.getComboClasificacionEstudio()));
				  
				  if(forma.getComboCasaOpcion() != null){
					  fmatfTEstudioSocio.setCasaOpcion(forma.getComboCasaOpcion());
				  }
				  if(forma.getComboCasaFinanmadrid() != null){
					  fmatfTEstudioSocio.setCasaFinanmadrid(forma.getComboCasaFinanmadrid());
				  }
				  if(forma.getComboCasaProspecto() != null){
					  fmatfTEstudioSocio.setCasaProspecto(forma.getComboCasaProspecto());
				  }
				  if(forma.getComboEmpleoOpcion() != null){
					  fmatfTEstudioSocio.setEmpleoOpcion(forma.getComboEmpleoOpcion());
				  }
				  if(forma.getComboEmpleoFinanmadrid() != null){
					  fmatfTEstudioSocio.setEmpleoFinanmadrid(forma.getComboEmpleoFinanmadrid());
				  }
				  if(forma.getComboEmpleoProspecto() != null){
					  fmatfTEstudioSocio.setEmpleoProspecto(forma.getComboEmpleoProspecto());
				  }
				  if(forma.getObservacionesAnalisis() != null){
					  fmatfTEstudioSocio.setObservacionesAnalisis(forma.getObservacionesAnalisis());
				  }
				  
				  fmatfTEstudioSocio.setCatUsuarios(new CatUsuarios(forma.getUser().getIdUsuario()));
				  fmatfTEstudioSocio.setProspectoOperaciones(new ProspectoOperaciones(forma.getIdProsOper()));
				  siafaManejador.guardar(fmatfTEstudioSocio);
				  forma.setMensajeEstudio("Se Guardo Estudio Socioeconomico ");

				  tiempo.imprimir();
			  
		}
	}
	


	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		EstudioSocioeconomicoForm forma =  (EstudioSocioeconomicoForm) baseForm;

		List<FmatfTEstudioSocioeconomico> fmatfTEstudioSocioeconomicoList = (List<FmatfTEstudioSocioeconomico>) siafaManejador.findByProperties(FmatfTEstudioSocioeconomico.class, "prospectoOperaciones.idProsOper = ? order by idEstudioSocioeconomico desc ",forma.getIdProsOper());
		if(!fmatfTEstudioSocioeconomicoList.isEmpty()){
			for (FmatfTEstudioSocioeconomico element : fmatfTEstudioSocioeconomicoList) {
				
				if(element.getCasaOpcion() != null){
					forma.setComboCasaOpcion(element.getCasaOpcion());
				}
				if(element.getCasaFinanmadrid() != null){
					forma.setComboCasaFinanmadrid(element.getCasaFinanmadrid());
				}
				if(element.getCasaProspecto() != null){
					forma.setComboCasaProspecto(element.getCasaProspecto());
				}
				
				if(element.getEmpleoOpcion() != null){
					forma.setComboEmpleoOpcion(element.getEmpleoOpcion());
				}
				if(element.getEmpleoFinanmadrid() != null){
					forma.setComboEmpleoFinanmadrid(element.getEmpleoFinanmadrid());
				}
				if(element.getEmpleoProspecto() != null){
					forma.setComboEmpleoProspecto(element.getEmpleoProspecto());
				}
				
				if(element.getObservacionesAnalisis() != null){
					forma.setObservacionesAnalisis(element.getObservacionesAnalisis());
				}				
				
				
			}
			forma.setListaEstudioSocioeconomico(fmatfTEstudioSocioeconomicoList);
			
		}
		
	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		EstudioSocioeconomicoForm forma =  (EstudioSocioeconomicoForm) baseForm;
		
		VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
		forma.setNombreCliente((vwClientesProspecto.getNombreCompletoN()==null?"":vwClientesProspecto.getNombreCompletoN()));
		
		forma.setIdProsOper((vwClientesProspecto.getProspectoOperaciones()==null?0:vwClientesProspecto.getProspectoOperaciones().getIdProsOper()));
		
		forma.setListaClasificacion(catalogosService.getCatalogoComoClaveDescripcion(FmatfCatClasificaSocioeconomico.class, "idClasificaSocioeconomico", "descripcion"));
	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
