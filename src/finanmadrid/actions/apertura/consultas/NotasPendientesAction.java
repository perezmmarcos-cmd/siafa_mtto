package finanmadrid.actions.apertura.consultas;

import hildebrando.framework.util.CalcularRFC;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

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
import finanmadrid.persistencia.pojo.FmatfCatNotasPendientes;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;

public class NotasPendientesAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(NotasPendientesAction.class);
	
	private ObservacionesService observacionesManejador;
	private SolicitantePFService solicitantePFManejador;
	private DatosGeneralesMoralesService datosGeneralesMoralesManejador;
	@SuppressWarnings("unused")
	private CreditoService creditoManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ObservacionesForm observacionesForm = (ObservacionesForm) baseForm;
		observacionesForm.setFmatfCatNotasPendientesList(catalogosService.getCatalogoComoClaveDescripcion(FmatfCatNotasPendientes.class, "idNotasPendientes", "descripcion"));
	}
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ObservacionesForm observacionesForm = (ObservacionesForm) baseForm;
		
	
		if (observacionesForm.getOp() != null) {
			if ("Guardar".equals(observacionesForm.getOp())) {
				
				RegistroTiempos tiempo = new RegistroTiempos("NOTAS_PENDIENTES","GUARDAR");
				tiempo.start();

				log.info(observacionesForm.getUser().getUsuario() +": Guardando notas internas en solicitud "+observacionesForm.getSolicitud().getIdProsOper());
				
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
				
				FmatfCatNotasPendientes fmatfCatNotasPendientes = null;
				String descripciones = "";
				
				for (int i = 0; i < observacionesForm.getComboPendientes().length; i++) {
					fmatfCatNotasPendientes = (FmatfCatNotasPendientes) siafaManejador.findUniqueByProperties(FmatfCatNotasPendientes.class, "idNotasPendientes = ? ", new Long(observacionesForm.getComboPendientes()[i]));
					descripciones = descripciones + fmatfCatNotasPendientes.getDescripcion()+" / ";
				}
				
				guardaObservacion(request, prospecto,"NOTAS_PENDIENTES: "+descripciones);
				
				tiempo.detener();
				tiempo.imprimir();

				
			} 
		}
	}

	/**
	 * GUARDA LA INFO DE LA OBSERVACION
	 * @param request
	 * @param prospecto
	 * @param notasPendientes
	 * @return
	 */
	private boolean guardaObservacion(HttpServletRequest request, Prospecto prospecto,String notasPendientes){
		HttpSession session = request.getSession(true);
		ObservacionOperaciones obsOper = new ObservacionOperaciones();
		String notasPendientesOtros = "";
		notasPendientesOtros = request.getParameter("obs");
		
		if(!"".equals(notasPendientesOtros)){
			notasPendientesOtros = "OTROS: "+notasPendientesOtros;
		}
		
		obsOper.setUsuario((String) session.getAttribute("user"));
		obsOper.setObservacion(notasPendientes+notasPendientesOtros);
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
						if(completaObservacion.length() >= 17){
							String cadenaValida = completaObservacion.substring(0, 16);
							if(!"NOTAS_PENDIENTES".equals(cadenaValida)){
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
