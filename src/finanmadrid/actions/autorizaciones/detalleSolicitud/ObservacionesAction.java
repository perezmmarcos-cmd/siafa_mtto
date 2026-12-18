package finanmadrid.actions.autorizaciones.detalleSolicitud;

import hildebrando.framework.util.CalcularRFC;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.autorizaciones.consultas.ConsultaSolicitudesPorCriterioAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes.AccionesCredito;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.AutorizacionesConstantes.ModuloCredito;
import finanmadrid.constantes.SiafaConstantes.NuevoIdEstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ConsultaDocumentosService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ObservacionesForm;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsDeposDom;

/**
 * 
 * @author flagunas
 * @author amarroqu
 */
public class ObservacionesAction extends DetalleSolicitudAction {
	private static final Log log = LogFactory.getLog(ObservacionesAction.class);	

	private ConsultaDocumentosService consultaDocumentosManejador;
	private SolicitantePFService solicitantePFManejador;
	private ObservacionesService observacionesManejador;
	private DatosGeneralesMoralesService datosGeneralesMoralesManejador;
	private CreditoService creditoManejador;


	@SuppressWarnings("unchecked")
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,
			ValidationException {
		loadDetalle(autorizacionBaseForm, session, request, response);
		ObservacionesForm observacionesForm = (ObservacionesForm) autorizacionBaseForm;
		observacionesForm.setAction("obsAutorizaciones");
		observacionesForm.setForward("obsAutorizaciones");
		Long idProsOper = observacionesForm.getSolicitud().getCliente().getIdProsOper();
		ProspectoOperaciones prosOpe = (ProspectoOperaciones) siafaManejador.findById(idProsOper, ProspectoOperaciones.class);
		Long idPersona = 0L;
		Prospecto prospecto = new Prospecto();
		
		if (CalcularRFC.isRfcFisico(prosOpe.getRfc())) {
			Fisicas fisica = (Fisicas) solicitantePFManejador.getFisicoByRfc(prosOpe.getRfc());
			prospecto = ProspectoExtDAO.construirProspecto(prosOpe, fisica.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Long.valueOf(Rol.TITULAR
					.getId()), null);
			idPersona = fisica.getIdPersona();
			
		}
		else
		{
			Morales moral = (Morales) datosGeneralesMoralesManejador.getMoralByRfc(prosOpe.getRfc());
			prospecto = ProspectoExtDAO.construirProspecto(prosOpe, moral.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Long.valueOf(Rol.TITULAR
					.getId()), null);
			idPersona = moral.getIdPersona();
		}
		observacionesForm.setObservacionRegistrada("");
		switch (AutorizacionOperaciones.getIdByDescription(observacionesForm.getOp())) {
		case GUARDAR:
        
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario()+ " - Guardar observaciones...");
						
			if(validarObservacionMesaDcontrol(autorizacionBaseForm.getIdUsr())){
			
			Operaciones operaciones =(Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", observacionesForm.getSolicitud().getIdProsOper());
			if(operaciones != null){
				ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", observacionesForm.getSolicitud().getIdProsOper());

				if(NuevoIdEstatusOperacion.IMPRESO.getId().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ||
						NuevoIdEstatusOperacion.VIGENTE.getId().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())
				){
						if(operaciones.getFmatfTCatValidaExpediente() == null){
								fillDataObservaciones(request, observacionesForm, autorizacionBaseForm, prosOpe, idProsOper, prospecto, idPersona);
								observacionesForm.setMensajeAutorizacionDenegada(true);
								break;
						}
						
						if(SiafaConstantes.EXPEDIENTE_NO_VALIDADO.equals(operaciones.getFmatfTCatValidaExpediente().getIdValidaExpediente()) ){
								fillDataObservaciones(request, observacionesForm, autorizacionBaseForm, prosOpe, idProsOper, prospecto, idPersona);
								observacionesForm.setMensajeAutorizacionDenegada(true);
								break;
						}
						
				}else{
					fillDataObservaciones(request, observacionesForm, autorizacionBaseForm, prosOpe, idProsOper, prospecto, idPersona);
					break;
				}
			}else if(operaciones == null){
				fillDataObservaciones(request, observacionesForm, autorizacionBaseForm, prosOpe, idProsOper, prospecto, idPersona);
				observacionesForm.setMensajeAutorizacionDenegada(true);
				break;
			}
		}
			observacionesForm.setOp("");
			
			RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_OBSERVACIONES","GUARDAR");
			tiempo.start();
			
			if("Nota".equals(observacionesForm.getNota())){
				
				
				Long cvePerfil = null;
				List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",autorizacionBaseForm.getUser().getIdUsuario());
				if(!consultalist.isEmpty()){
					for (RelUsuarioPerfiles element : consultalist) {
						cvePerfil =element.getId().getCatPerfiles().getCvePerfil();
					}
				}
				
				if(new Long(102L).equals(cvePerfil) || new Long(103L).equals(cvePerfil) || new Long(104L).equals(cvePerfil) 
						|| new Long(131L).equals(cvePerfil) || new Long(132L).equals(cvePerfil) 
							|| new Long(0L).equals(cvePerfil)){
					if(guardaObservacion(request, prospecto,"NOTAS_INTERNAS: ")){
						observacionesForm.setObservacionRegistrada("true");
					}else{
						observacionesForm.setObservacionRegistrada("false");
					}
				}
								
				
			}else{
				if(guardaObservacion(request, prospecto,"")){
					observacionesForm.setObservacionRegistrada("true");
				}else{
					observacionesForm.setObservacionRegistrada("false");
				}
				
			}
			
		
			
			fillDataObservaciones(request, observacionesForm, autorizacionBaseForm, prosOpe, idProsOper, prospecto, idPersona);
			tiempo.detener();
			tiempo.imprimir();
			
			break;
		case REDIRECCIONAR:

			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario()
					+ " - Consultando Observaciones)...");
			observacionesForm.setOp("");
			observacionesForm.setForward(ConsultaSolicitudesPorCriterioAction.FORWARD_CONSULTA_POR_CRITERIO);
		default:
			log.info("Usuario: " + autorizacionBaseForm.getUser().getUsuario()
					+ " - Observaciones...");
			observacionesForm.setOp("");
			RegistroTiempos tiemp = new RegistroTiempos("AUTORIZACIONES_OBSERVACIONES","CONSULTAR");
			tiemp.start();
			fillDataObservaciones(request, observacionesForm, autorizacionBaseForm, prosOpe, idProsOper, prospecto, idPersona);
			tiemp.detener();
			tiemp.imprimir();
			break;
		}
	}

	@SuppressWarnings("unchecked")
	private void fillDataObservaciones(HttpServletRequest request, ObservacionesForm observacionesForm, AutorizacionBaseForm autorizacionBaseForm, ProspectoOperaciones prosOpe, Long idProsOper, Prospecto prospecto, Long idPersona) 
	{
		try {
			observacionesForm.setDocumentosTitular(consultaDocumentosTitular(autorizacionBaseForm, idProsOper, prosOpe, idPersona));
			observacionesForm.setDocumentosAval(consultaDocumentosAval(idProsOper));		
			
			
			Long cvePerfil = null;
			List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",autorizacionBaseForm.getUser().getIdUsuario());
			if(!consultalist.isEmpty()){
				for (RelUsuarioPerfiles element : consultalist) {
					cvePerfil =element.getId().getCatPerfiles().getCvePerfil();
				}
			}
			
			
			List<SqlObservacionPerfil> obsPer = observacionesManejador.consultaObservacionesPerfil(prosOpe.getIdProsOper(),cvePerfil);
			
			
			List<ObservacionOperaciones> obsOper = observacionesManejador.consultaObservaciones(prosOpe.getIdProsOper());
			observacionesForm.setObservaciones(obsOper);
			
			String completaObservacion2 ="";
			if(!obsPer.isEmpty()){
				for (SqlObservacionPerfil element : obsPer) {
					SqlObservacionPerfil sqlObservacionPerfil = new SqlObservacionPerfil();
					completaObservacion2 = element.getObservacion()+"000000000000000";
						if(completaObservacion2!= null){
							if(completaObservacion2.length() >= 15){
								String cadenaValida = completaObservacion2.substring(0, 14);
								if("NOTAS_INTERNAS".equals(cadenaValida)){
									continue;
								}
							}
						}
						if(completaObservacion2!= null){
							if(completaObservacion2.length() >= 16){
								String cadenaValida = completaObservacion2.substring(0, 16);
								if("NOTAS_PENDIENTES".equals(cadenaValida)){
									continue;
								}
							}
						}
						
						sqlObservacionPerfil.setFechaObservacion(element.getFechaObservacion());
						sqlObservacionPerfil.setIdObservacionOperacion(element.getIdObservacionOperacion());
						sqlObservacionPerfil.setObservacion(element.getObservacion());
						sqlObservacionPerfil.setPerfil(element.getPerfil());
						sqlObservacionPerfil.setUsuario(element.getUsuario());
						observacionesForm.getObservacionesPerfil().add(sqlObservacionPerfil);
				}
			}
			
			//observacionesForm.setObservacionesPerfil(obsPer);
			
			observacionesForm.setAval(consultaAval(idProsOper));
			observacionesForm.setDepositario((VwProsDeposDom) siafaManejador.findById(idProsOper, VwProsDeposDom.class));
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	@SuppressWarnings("unchecked")
	private List<CatDocumentos> consultaDocumentosAval(Long idProsOper) throws FinanMadridException {
		List<CatDocumentos> documentosList = new ArrayList<CatDocumentos>();
		List<VwConsultaAvales> avales = (List<VwConsultaAvales>) siafaManejador.findByProperty("id.idProsOper", idProsOper, VwConsultaAvales.class);
		if(!avales.isEmpty()){
			documentosList = consultaDocumentosManejador.consultaDocumentos(idProsOper, avales.get(0).getId().getIdPersona(), Rol.AVAL.getIdLong());
		}
		return documentosList;
	}

	/**
	 * 
	 * @param autorizacionBaseForm
	 * @param idProsOper
	 * @param prosOpe
	 * @param idPersona
	 * @return
	 */
	private List<CatDocumentos> consultaDocumentosTitular(AutorizacionBaseForm autorizacionBaseForm, Long idProsOper, ProspectoOperaciones prosOpe, Long idPersona)
	{
		try{
			List<CatDocumentos> catDocumentos = consultaDocumentosManejador.consultaDocumentos(idProsOper, idPersona, Rol.TITULAR.getIdLong());
			return catDocumentos;
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException 
	 */
	@SuppressWarnings("unchecked")
	private VwConsultaAvales consultaAval (Long idProsOper) throws FinanMadridException{
		try{
			List<VwConsultaAvales> avales = (List<VwConsultaAvales>) siafaManejador.findByProperty("id.idProsOper", idProsOper, VwConsultaAvales.class);
			VwConsultaAvales vwConsultaAvales = null;
			if(avales.size() > 0 ){
				for(Object o : avales)
					vwConsultaAvales = (VwConsultaAvales) o;
			}
			return vwConsultaAvales;
		}
		catch(Exception e){
			throw new FinanMadridException("error.general","Error en consulta de avales. Modulo: Observaciones");
		}
	}
	
	/**
	 * 
	 * @param request
	 * @param prospecto
	 */
	private boolean guardaObservacion(HttpServletRequest request, Prospecto prospecto,String NOTAS_INTERNAS){
		HttpSession session = request.getSession(true);
		ObservacionOperaciones obsOper = new ObservacionOperaciones();
		obsOper.setUsuario((String) session.getAttribute("user"));
		obsOper.setObservacion(NOTAS_INTERNAS+request.getParameter("obs"));
		try{
			observacionesManejador.guardarObservaciones(obsOper, prospecto);
			//creditoManejador.guardarCreditoBitacora(prospecto.getId().getProspectoOperaciones().getIdProsOper(), ModuloCredito.AUTORIZACIONES.getClave(),AccionesCredito.OBSERVACIONES.getClave());

			return true;
		}
		catch(Exception ex){
			ex.printStackTrace();
			return false;
		}
	}
	
	/**
	 * Determinar si el tipo de usuario es perfil de mesa de control
	 * @param idUsuario
	 * @return
	 */
	private boolean validarObservacionMesaDcontrol(Long idUsuario){
		try {
			RelUsuarioPerfiles relUsuarioPerfiles =(RelUsuarioPerfiles)siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", idUsuario);
			CatPerfiles catPerfiles =(CatPerfiles) siafaManejador.findUniqueByProperties(CatPerfiles.class, "cvePerfil = ? ", relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil());
			
			CatParametros perfilesMesa = (CatParametros)siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_MESA_DE_CONTROL);
			final String[] fragmento = perfilesMesa.getValor().toString().split(",");
			String salida ="";
			boolean contador = false; 
			salida = fragmento[0];
			
			for (int i = 0; i < fragmento.length; i++) {
				salida = fragmento[i];
				if(Long.valueOf(salida).equals(catPerfiles.getCvePerfil())){
					contador=true;
				}
			}
			
			return contador;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		
		
	}
	
	
	
	public void setConsultaDocumentosManejador(ConsultaDocumentosService consultaDocumentosManejador) {
		this.consultaDocumentosManejador = consultaDocumentosManejador;
	}

	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setSolicitantePFManejador(SolicitantePFService solicitantePFManejador) {
		this.solicitantePFManejador = solicitantePFManejador;
	}

	public void setDatosGeneralesMoralesManejador(DatosGeneralesMoralesService datosGeneralesMoralesManejador) {
		this.datosGeneralesMoralesManejador = datosGeneralesMoralesManejador;
	}
	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}
	
}
