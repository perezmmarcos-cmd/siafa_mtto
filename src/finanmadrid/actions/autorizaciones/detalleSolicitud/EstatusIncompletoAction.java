package finanmadrid.actions.autorizaciones.detalleSolicitud;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.EstatusIncompletoForm;
import finanmadrid.persistencia.pojo.FmatFtEstatusAnalisis;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

public class EstatusIncompletoAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(EstatusIncompletoAction.class);
	protected FilterService filterService;
	private CreditoService creditoManejador;
	private ObservacionesService observacionesManejador;

	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		EstatusIncompletoForm forma =  (EstatusIncompletoForm) baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - EstatusIncompletoAction...");		
		
		if("Guardar".equals(forma.getOp())){

			  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findById(forma.getIdProsOper(), VwClientesProspecto.class);
			  ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(forma.getIdProsOper(), ProspectoOperaciones.class);

			@SuppressWarnings("unchecked")
			List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
			if(!consultalist.isEmpty()) {
				for (RelUsuarioPerfiles relUsuarioPerfiles : consultalist) {
					if(SiafaConstantes.ASESOR_FMM.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) || 
							SiafaConstantes.COORDINADOR_COMERCIAL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())) {
						
						  FmatFtEstatusAnalisis fmatFtEstatusAnalisis =(FmatFtEstatusAnalisis)siafaManejador.findUniqueByProperties(FmatFtEstatusAnalisis.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
						  if(fmatFtEstatusAnalisis != null) {
							  if(fmatFtEstatusAnalisis.getIncompleto() != null) {
								  
								  creditoManejador.guardarAnalisisIncompleto(forma.getIdProsOper());
								  Prospecto prospectoObservacion = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
							      if(observacionesManejador != null) {
								      ObservacionOperaciones observacionOperacionesSubprime = observacionesManejador.observacionGeneral("INCOMPLETO: "+forma.getComentarios(), forma.getUser().getIdUsuario());
								      observacionesManejador.guardarObservaciones(observacionOperacionesSubprime, prospectoObservacion);
							      }
							      forma.setMensajeExito("Se cambio el estatus.");
								  
							  }else {
								  forma.setMensajeExito("no es valido.");
							  }
						  }else {
							  forma.setMensajeExito("no es valido.");
						  }
							
					}else {
						
						  creditoManejador.guardarAnalisisIncompleto(forma.getIdProsOper());
						  Prospecto prospectoObservacion = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
					      if(observacionesManejador != null) {
						      ObservacionOperaciones observacionOperacionesSubprime = observacionesManejador.observacionGeneral("INCOMPLETO: "+forma.getComentarios(), forma.getUser().getIdUsuario());
						      observacionesManejador.guardarObservaciones(observacionOperacionesSubprime, prospectoObservacion);
					      }
					      forma.setMensajeExito("Se cambio el estatus.");
						
					}
					
				}
			}
		}
		
//		forma.setVisionAnalista(true);	
//		@SuppressWarnings("unchecked")
//		List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
//		if(!consultalist.isEmpty()) {
//			for (RelUsuarioPerfiles relUsuarioPerfiles : consultalist) {
//				if(SiafaConstantes.ASESOR_FMM.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) || 
//						SiafaConstantes.COORDINADOR_COMERCIAL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())) {
//					forma.setVisionAnalista(false);	
//				}
//				
//			}
//		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {

		  EstatusIncompletoForm forma =  (EstatusIncompletoForm) baseForm;	
		  FmatFtEstatusAnalisis fmatFtEstatusAnalisis =(FmatFtEstatusAnalisis)siafaManejador.findUniqueByProperties(FmatFtEstatusAnalisis.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
	
			@SuppressWarnings("unchecked")
			List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
			if(!consultalist.isEmpty()) {
				for (RelUsuarioPerfiles relUsuarioPerfiles : consultalist) {
					if(SiafaConstantes.ASESOR_FMM.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) || 
							SiafaConstantes.COORDINADOR_COMERCIAL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())) {
						 
						if(fmatFtEstatusAnalisis!= null) {
							  if(fmatFtEstatusAnalisis.getIncompleto() != null) {
								  forma.setEstatusIncompletoDescripcion(fmatFtEstatusAnalisis.getIncompleto());
							  }else {
								  forma.setEstatusIncompletoDescripcion("COMPLETO"); 
							  }
						  }else {
							  forma.setEstatusIncompletoDescripcion("COMPLETO"); 
						  }		
					
					
					}else {
						  if(fmatFtEstatusAnalisis!= null) {
							  if(fmatFtEstatusAnalisis.getIncompleto() != null) {
								  forma.setEstatusIncompletoDescripcion(fmatFtEstatusAnalisis.getIncompleto());
							  }else {
								  forma.setEstatusIncompletoDescripcion("COMPLETO");
							  }
						  }		
					}
					
				}
			}
		  

	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		    EstatusIncompletoForm forma =  (EstatusIncompletoForm) baseForm;	
		    forma.setVisionAnalista(true);	
			@SuppressWarnings("unchecked")
			List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",forma.getUser().getIdUsuario());
			if(!consultalist.isEmpty()) {
				for (RelUsuarioPerfiles relUsuarioPerfiles : consultalist) {
					if(SiafaConstantes.ASESOR_FMM.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) || 
							SiafaConstantes.COORDINADOR_COMERCIAL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())) {
						forma.setVisionAnalista(false);	
					}
					
				}
			}
		
	}
	
	
	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
