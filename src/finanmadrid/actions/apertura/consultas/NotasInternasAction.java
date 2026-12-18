package finanmadrid.actions.apertura.consultas;

import hildebrando.framework.util.CalcularRFC;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.DatosGeneralesMoralesService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.solicitud.solicitante.fisico.SolicitantePFService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ObservacionesForm;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;

public class NotasInternasAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(NotasInternasAction.class);
	
	private ObservacionesService observacionesManejador;
	private SolicitantePFService solicitantePFManejador;
	private DatosGeneralesMoralesService datosGeneralesMoralesManejador;
	private CreditoService creditoManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ObservacionesForm observacionesForm = (ObservacionesForm) baseForm;
		
	
		if (observacionesForm.getOp() != null) {
			if ("Guardar".equals(observacionesForm.getOp())) {
				log.info(observacionesForm.getUser().getUsuario() +": Guardando notas internas en solicitud "+observacionesForm.getSolicitud().getIdProsOper());
				
				Long cvePerfil = null;
				List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",observacionesForm.getUser().getIdUsuario());
				if(!consultalist.isEmpty()){
					for (RelUsuarioPerfiles element : consultalist) {
						cvePerfil =element.getId().getCatPerfiles().getCvePerfil();
					}
				}
				
				ProspectoOperaciones prosOpe = (ProspectoOperaciones) siafaManejador.findById(observacionesForm.getIdProsOper(), ProspectoOperaciones.class);
				Prospecto prospecto = new Prospecto();
				
				if (CalcularRFC.isRfcFisico(prosOpe.getRfc())) {
					Fisicas fisica = (Fisicas) solicitantePFManejador.getFisicoByRfc(prosOpe.getRfc());
					prospecto = ProspectoExtDAO.construirProspecto(prosOpe, fisica.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Long.valueOf(Rol.TITULAR
							.getId()), null);
				}
				else
				{
					Morales moral = (Morales) datosGeneralesMoralesManejador.getMoralByRfc(prosOpe.getRfc());
					prospecto = ProspectoExtDAO.construirProspecto(prosOpe, moral.getIdPersona(), TipoPersona.MORAL.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Long.valueOf(Rol.TITULAR
							.getId()), null);
				}
				
				//if(new Long(102L).equals(cvePerfil) || new Long(103L).equals(cvePerfil) || new Long(104L).equals(cvePerfil) 
				//		|| new Long(131L).equals(cvePerfil) || new Long(132L).equals(cvePerfil) 
				//			|| new Long(0L).equals(cvePerfil)){
					guardaObservacion(request, prospecto,"NOTAS_INTERNAS: ");
				//}
				
			} 
		}
	}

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
	
	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ObservacionesForm observacionesForm = (ObservacionesForm) baseForm;
		
		Long cvePerfil = null;
		List<RelUsuarioPerfiles> consultalist = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ",observacionesForm.getUser().getIdUsuario());
		if(!consultalist.isEmpty()){
			for (RelUsuarioPerfiles element : consultalist) {
				cvePerfil =element.getId().getCatPerfiles().getCvePerfil();
			}
		}
		
		List<SqlObservacionPerfil> obsPer = observacionesManejador.consultaObservacionesPerfil(observacionesForm.getIdProsOper(),cvePerfil);
		String completaObservacion ="";
		if(!obsPer.isEmpty()){
			for (SqlObservacionPerfil element : obsPer) {
				SqlObservacionPerfil sqlObservacionPerfil = new SqlObservacionPerfil();
				completaObservacion = element.getObservacion()+"000000000000000";
					if(completaObservacion!= null){
						if(completaObservacion.length() >= 15){
							String cadenaValida = completaObservacion.substring(0, 14);
							if(!"NOTAS_INTERNAS".equals(cadenaValida)){
								continue;
							}
						}
					}
					sqlObservacionPerfil.setFechaObservacion(element.getFechaObservacion());
					sqlObservacionPerfil.setIdObservacionOperacion(element.getIdObservacionOperacion());
					sqlObservacionPerfil.setObservacion(element.getObservacion());
					sqlObservacionPerfil.setPerfil(element.getPerfil());
					sqlObservacionPerfil.setUsuario(element.getUsuario());
					observacionesForm.getObservacionesPerfilNotas().add(sqlObservacionPerfil);
			}
		}
	
	
	}
	
	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}
	
	public void setSolicitantePFManejador(SolicitantePFService solicitantePFManejador) {
		this.solicitantePFManejador = solicitantePFManejador;
	}
	
	public void setDatosGeneralesMoralesManejador(DatosGeneralesMoralesService datosGeneralesMoralesManejador) {
		this.datosGeneralesMoralesManejador = datosGeneralesMoralesManejador;
	}
	
	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	
	
}
