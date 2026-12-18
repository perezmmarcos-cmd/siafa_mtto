package finanmadrid.actions.apertura.consultas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.consultas.AperturaConsultaService;
import finanmadrid.dominio.clientes.ClienteFisicoService;
import finanmadrid.dominio.comercial.EstructuraVentasService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.consultas.AperturaConsultaForm;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * @author rlezama 20080604 jbalderas 20080610 rgutierrez 20080627 jbalderas
 * 		   amarroquin 20091209 amarroquin 20140123
 * @version
 */
public class AperturaConsultaAction extends SiafaBaseAction {
	
	private static final Log log = LogFactory.getLog(AperturaConsultaAction.class);
	
	private CatalogosService catalogosService;
	private AperturaConsultaService aperturaConsultaManejador;
	private EstructuraVentasService estructuraVentasManejador; 
	private ClienteFisicoService clientesManejador;
	private FacultadesService facultadesManejador;
	private static String facultad_solo_oficina = "APERT_CONS_SOLO_OFIC";
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}
	
	

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		AperturaConsultaForm forma = (AperturaConsultaForm) baseForm;
		if (Str.tieneValor(forma.getOp())) {
			FmatFtRelReestructurados reestructuradosActualizar = null;
			List<FmatfTpldValidacion> fmatfTpldValidacionList = null;
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_APERTURA_REESTRUCTURA);
			switch (AperturaOperaciones.getIdByDescription(forma.getOp())) {
				case CONSULTAR:
					
					if("ACTIVO".equals(catParametros.getValor())){
						if(forma.getSolicitud()!=null){ 
							if(forma.getSolicitud().getIdProsOper()!=null){ 
								reestructuradosActualizar = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							}
						}
						if(reestructuradosActualizar!= null){
							forma.setMensajeReestrctura("la solicitud es reestructurada, no la podes editar...");
							return;
						}					
					}

					if(forma.getSolicitud()!= null){
						if(forma.getSolicitud().getIdProsOper()!= null){
							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							if(prospectoOperaciones != null){
								if(prospectoOperaciones.getCatStatusOperacion() != null){
									if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null){
										if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
											forma.setMensajeBlockEspejo("ACTIVO");
										}
									}
									
								}
							}						
						}
					}
					
					boolean restringeSoloOficina = facultadesManejador.validaFacultades(forma.getUser(), facultad_solo_oficina);
					log.debug(forma.getUsr()+": Consultando solicitudes en modulo Apertura...");
					
					forma.getPaginadorConsulta().setMaxRows(aperturaConsultaManejador.contarConsultaSolicitudes(forma.getSolicitud(), forma.getPrescriptor(), forma.getCliente(),
							forma.getUser().getIdUsuario(),restringeSoloOficina));
					forma.getPaginadorConsulta().updateCurrentPage(request);
					forma.setSolicitudesList(aperturaConsultaManejador.consultarSolicitudes(forma.getSolicitud(), forma.getPrescriptor(), forma.getCliente(),
							forma.getUser().getIdUsuario(),restringeSoloOficina, forma.getPaginadorConsulta().getCurrentIndex(), forma.getPaginadorConsulta().getPageSize()));
					
					if(forma.getPaginadorConsulta().getMaxRows() == 1){
						forma.getSolicitud().setIdProsOper(forma.getSolicitudesList().get(0).getIdProsOper());
						forma.getSolicitud().setEstatusId(forma.getSolicitudesList().get(0).getCveEstatus());
						forma.getCliente().setIdPersona(forma.getSolicitudesList().get(0).getIdPersona());
						forma.getCliente().setTipoPersona(forma.getSolicitudesList().get(0).getTipoPersona());
						cargarSolicitud(forma);
					}
					
					break;
				case ALTA:
					log.debug(forma.getUsr()+": Nuevo para Apertura...");
					if (TipoPersona.FISICA.getId().equals(forma.getCliente().getTipoPersona())) {
						forma.setForward("new");
					} else {
						forma.setForward("newM");
					}
					forma.resetValues();
					break;
				case CARGAR:
					if("ACTIVO".equals(catParametros.getValor())){
						if(forma.getSolicitud()!=null){ 
							if(forma.getSolicitud().getIdProsOper()!=null){ 
								reestructuradosActualizar = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							}
						}
						if(reestructuradosActualizar!= null){
							forma.setMensajeReestrctura("la solicitud es reestructurada, no la podes editar...");
							return;
						}					
					}
					
					
					if(forma.getSolicitud()!= null){
						if(forma.getSolicitud().getIdProsOper()!= null){
							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							if(prospectoOperaciones != null){
								if(prospectoOperaciones.getCatStatusOperacion() != null){
									if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null){
										if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
											forma.setMensajeBlockEspejo("ACTIVO");
										}
									}
									
								}
							}						
						}
					}
					
					if(forma.getCliente()!=null){ 
						if(forma.getCliente().getIdPersona()!=null){ 
							fmatfTpldValidacionList = (List<FmatfTpldValidacion>) siafaManejador.findByProperties(FmatfTpldValidacion.class, "fisicas.idPersona = ? ",forma.getCliente().getIdPersona());
							if(!fmatfTpldValidacionList.isEmpty()){
								for (FmatfTpldValidacion element : fmatfTpldValidacionList) {
									if(element.getBlockP()!= null){
										if("ACTIVO".equals(element.getBlockP())){
											forma.setMensajeBlockP("No podes continuar debido al bloqueo permanente que PLD otorga a la persona vinculada a la solicitud");
											return;
										}										
									}
								}
							}
						}
					}
					
					log.debug( forma.getUsr() + ": Carga de tabla de apertura...");
					cargarSolicitud(forma);										
					break;
					
				case MODIFICAR:
					if("ACTIVO".equals(catParametros.getValor())){
						if(forma.getSolicitud()!=null){ 
							if(forma.getSolicitud().getIdProsOper()!=null){ 
								reestructuradosActualizar = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							}
						}
						if(reestructuradosActualizar!= null){
							forma.setMensajeReestrctura("la solicitud es reestructurada, no la podes editar...");
							return;
						}					
					}

					
					if(forma.getSolicitud()!= null){
						if(forma.getSolicitud().getIdProsOper()!= null){
							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							if(prospectoOperaciones != null){
								if(prospectoOperaciones.getCatStatusOperacion() != null){
									if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null){
										if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
											forma.setMensajeBlockEspejo("ACTIVO");
										}
									}
									
								}
							}						
						}
					}
					
					if(forma.getCliente()!=null){ 
						if(forma.getCliente().getIdPersona()!=null){ 
							fmatfTpldValidacionList = (List<FmatfTpldValidacion>) siafaManejador.findByProperties(FmatfTpldValidacion.class, "fisicas.idPersona = ? ",forma.getCliente().getIdPersona());
							if(!fmatfTpldValidacionList.isEmpty()){
								for (FmatfTpldValidacion element : fmatfTpldValidacionList) {
									if(element.getBlockP()!= null){
										if("ACTIVO".equals(element.getBlockP())){
											forma.setMensajeBlockP("No podes continuar debido al bloqueo permanente que PLD otorga a la persona vinculada a la solicitud");
											return;
										}										
									}
								}
							}
						}
					}

					log.debug( forma.getUsr() + ": Modificar tabla de apertura...");
					if (TipoPersona.FISICA.getId().equals(forma.getCliente().getTipoPersona())) {
						forma.setForward("loadF");
					} else {
						forma.setForward("loadM");
					}
					break;
				case LIMPIAR:
					log.debug( forma.getUsr() + ": Limpiar datos de formulario de apertura...");
					forma.resetValues();
					forma.setMensajeReestrctura("");
					forma.setForward("clean");
					break;
				case OBSERVACIONES:
					if("ACTIVO".equals(catParametros.getValor())){
						if(forma.getSolicitud()!=null){ 
							if(forma.getSolicitud().getIdProsOper()!=null){ 
								reestructuradosActualizar = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							}
						}
						if(reestructuradosActualizar!= null){
							forma.setMensajeReestrctura("la solicitud es reestructurada, no la podes editar...");
							return;
						}					
					}


					if(forma.getSolicitud()!= null){
						if(forma.getSolicitud().getIdProsOper()!= null){
							ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",forma.getSolicitud().getIdProsOper());
							if(prospectoOperaciones != null){
								if(prospectoOperaciones.getCatStatusOperacion() != null){
									if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null){
										if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
											forma.setMensajeBlockEspejo("ACTIVO");
										}
									}
									
								}
							}						
						}
					}
					
					log.debug(forma.getUsr()+": Observaciones en apertura...");

					if (forma.getSolicitud().getIdProsOper() != null) {
						forma.setForward("observaciones");
					} else {
						forma.setForward(SiafaConstantes.FAILED);
					}
					break;
			}
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {

		AperturaConsultaForm aperturaConsultaForm = (AperturaConsultaForm) baseForm;
		
		aperturaConsultaForm.setListEstatus(catalogosService.getCatalogoComoClaveDescripcion(CatStatusOperacion.class, "cveStatus", "descripcion", Order.asc("descripcion"), true, "cveStatus",4L,5L,17L,26L,27L,28L,30L,11L));
		aperturaConsultaForm.setListTipoPersona(catalogosService.getCatalogoComoClaveDescripcion(CatPersonas.class, "tipoPersona", "descripcion", Order.asc("descripcion")));
		
		SolicitudBean solicitudBean = aperturaConsultaForm.getSolicitud();
		if (solicitudBean.getIdProsOper() != null){
			session.setAttribute("idProsOper", solicitudBean.getIdProsOper().toString());
		} else {
			session.setAttribute("idProsOper", "");
		}
		ClienteBean clienteBean = aperturaConsultaForm.getCliente();
		if (clienteBean.getIdPersona() != null){
			session.setAttribute("idPersona", clienteBean.getIdPersona().toString());		
		} else {
			session.setAttribute("idPersona", "");
		}
		
		if (clienteBean.getTipoPersona() != null) {
			session.setAttribute("TipoPersona", clienteBean.getTipoPersona().toString());
		} else {
			session.setAttribute("TipoPersona", "");
		}
	}

	private Boolean validaBotonModificar(SolicitudBean solicitudBean){
		
		if (solicitudBean != null && solicitudBean.getEstatusId() != null){
    		switch(EstatusOperacion.getEstatusOperacionById(solicitudBean.getEstatusId())){
    		case APROBADO:
    		case CONDICIONADA:
    		case INGRESADA:
    		case PARCIAL:
    		case PRE_APROBADA:
    		case RECONCIDERAR:
    			return true;
    		}
		}
		return false;
	}
	
	private void cargarSolicitud(AperturaConsultaForm aperturaConsultaForm) throws FinanMadridException {		
		log.debug("Cargando solicitud en consulta apertura...");
		try {
			SolicitudBean solicitudBean = aperturaConsultaForm.getSolicitud();
			aperturaConsultaForm.setPrescriptor(estructuraVentasManejador.consultarPrescriptor(solicitudBean.getIdProsOper()));
			aperturaConsultaForm.setModificable(validaBotonModificar(solicitudBean));
			ClienteBean clienteBean = aperturaConsultaForm.getCliente();
			aperturaConsultaForm.setCliente(clientesManejador.consultarCliente(clienteBean.getIdPersona(),TipoPersona.getTipoPersonaById(clienteBean.getTipoPersona())));
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al cargar solicitud");
		}
    		
    }
	
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}
	public void setAperturaConsultaManejador(AperturaConsultaService aperturaConsultaManejador) {
		this.aperturaConsultaManejador = aperturaConsultaManejador;
	}
	public void setEstructuraVentasManejador(EstructuraVentasService estructuraVentasManejador) {
		this.estructuraVentasManejador = estructuraVentasManejador;
	}
	public void setClientesManejador(ClienteFisicoService clientesManejador) {
		this.clientesManejador = clientesManejador;
	}
	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}	
}
