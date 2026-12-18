
package finanmadrid.actions.cobranza.masivo;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.consultas.AperturaObservacionesService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.cobranza.masivo.ObservacionesCobranzaForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwObservaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class ObservacionesCobranzaAction extends MenuSiafaAction {
	private static Log log = LogFactory.getLog(ObservacionesCobranzaAction.class);
	protected FilterService filterService;
	private ObservacionesService observacionesManejador;
	@SuppressWarnings("unused")
	private AperturaObservacionesService aperturaObservacionesManejador;

	public void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		ObservacionesCobranzaForm forma = (ObservacionesCobranzaForm) form;
		log.info(forma.getUsr() +": ObservacionesCobranzaAction..");
	}
	
	public void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		ObservacionesCobranzaForm forma = (ObservacionesCobranzaForm) form;
		log.info(forma.getUsr() +": ObservacionesCobranzaAction..");
	
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", forma.getIdProsOper());
		ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(forma.getIdProsOper(), ProspectoOperaciones.class);

		Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
				SiafaConstantes.ACTIVO);
	
		
		ObservacionOperaciones observacionOperaciones = observacion(
				forma.getTxtObservacion(), forma.getUser(), "", "", "", "", "", "");

		observacionOperaciones.setObservacion("COMENTARIO_REESTRUCTURADO_NUEVO: "+forma.getTxtObservacion());
		observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);	
		forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","ObservacionesCobranzaAction"));
	
	
	}	
	
	
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ObservacionesCobranzaForm forma = (ObservacionesCobranzaForm) form;
		forma.setObservacionesList(consultarObservaciones(forma.getIdProsOper()));
//		forma.setNotasList(consultarNotas(forma.getIdProsOper()));
	}
	
//	@SuppressWarnings("unchecked")
//	public List<VwObservaciones> consultarNotas(final Long idProsOper) throws FinanMadridException {
//		log.debug("Consultando notas de solicitud "+idProsOper+"...");
//		try {
//			List<VwObservaciones> observacionList3 = new ArrayList<VwObservaciones>();
//			List<VwObservaciones> observacionList = (List<VwObservaciones>) siafaManejador.findByProperty("idProsOper", idProsOper, VwObservaciones.class, Order.desc("fechaObservacion"));			
//			String completaObservacion ="";
//
//			for (VwObservaciones element : observacionList) {
//				if(element.getObservacion()!= null){
//					completaObservacion = element.getObservacion()+"000000000000000";
//					if(completaObservacion.length() >= 15){
//						String cadenaValida = completaObservacion.substring(0, 14);
//						if(!"NOTAS_INTERNAS".equals(cadenaValida)){
//							continue;
//						}
//					}
//				}
//				
//				if(element != null){
//					VwObservaciones vwObservaciones = new VwObservaciones();
//					vwObservaciones =element;
//					observacionList3.add(vwObservaciones);
//				}				
//			}
//			
//			return observacionList3;
//			
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "Al consultar observaciones ");
//		}
//		
//	}

	@SuppressWarnings("unchecked")
	public List<VwObservaciones> consultarObservaciones(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando observaciones de solicitud "+idProsOper+"...");
		try {
			List<VwObservaciones> observacionList2 = new ArrayList<VwObservaciones>();
			List<VwObservaciones> observacionList = (List<VwObservaciones>) siafaManejador.findByProperty("idProsOper", idProsOper, VwObservaciones.class, Order.desc("fechaObservacion"));			
			String completaObservacion ="";

			for (VwObservaciones element : observacionList) {
				if(element !=null){
					if(element.getObservacion()!= null){
						completaObservacion = element.getObservacion()+"000000000000000";

						if(completaObservacion.length() >= 15){
							String cadenaValida = completaObservacion.substring(0, 14);
							if("NOTAS_INTERNAS".equals(cadenaValida)){
								continue;
							}
						}
					}
					
					if(element != null){
						VwObservaciones vwObservaciones = new VwObservaciones();
						vwObservaciones =element;
						observacionList2.add(vwObservaciones);
					}						
				}
			}
			
			return observacionList2;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar observaciones ");
		}
		
	}
	private ObservacionOperaciones observacion(String observacion, final CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) throws FinanMadridException{
		log.debug("Construyendo una observación según la naturaleza de la calificación...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario.getUsuario());
			StringBuffer stringBuffer = new StringBuffer();
			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales(referenciasPersonales);
			observacionOperaciones.setReferenciasLaborales(referenciasLaborales);
			observacionOperaciones.setReferenciasAval(referenciasAval);
			observacionOperaciones.setResultadoEstudioSocio(referenciasEstudio);
			observacionOperaciones.setResultadoBuroMoral(resultadoBuroMoral);
			observacionOperaciones.setResultadoTelefonicoMoral(resultadoTelefonicoMoral);
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observación de la calificación.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setAperturaObservacionesManejador(
			AperturaObservacionesService aperturaObservacionesManejador) {
		this.aperturaObservacionesManejador = aperturaObservacionesManejador;
	}

	
	
}