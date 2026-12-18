package finanmadrid.dominio.apertura.consultas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.VwObservaciones;

/**
 * 
 * 
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 26/07/2007
 * 
 * @author Aristides MS
 * @version 20140124 - Reigenieria para manejo de transacciones
 * 
 * 
 */

@SuppressWarnings("unchecked")
public class AperturaObservacionesManejador extends SiafaManejador implements AperturaObservacionesService {
	private static final Log log = LogFactory.getLog(AperturaObservacionesManejador.class);
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.consultas.AperturaObservacionesService#guardarObservacion(java.lang.Long, finanmadrid.beans.autorizaciones.ClienteBean, java.lang.String, java.lang.String)
	 */
	@Override
	public void guardarObservacion(final Long idProsOper, final ClienteBean cliente, final String observacion, final String nombreUsuario) throws FinanMadridException {
		log.debug("Guardando observacion a solicitud...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setFechaObservacion(new Date());
			observacionOperaciones.setObservacion(observacion);
			observacionOperaciones.setUsuario(nombreUsuario);
			guardar(observacionOperaciones);
			
			Prospecto prospecto = new Prospecto(idProsOper, cliente.getIdPersona(), cliente.getTipoPersona(), observacionOperaciones.getIdObservacionOperacion(), TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(), SiafaConstantes.NO_ACTIVO);
			guardar(prospecto);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guardar observacion a solicitud");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.consultas.AperturaObservacionesService#guardarComoRevisados(java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarComoRevisados(final Long idProsOper, final Long idPersonaTitular, final String usuario) throws FinanMadridException {
		log.debug("Guardando estatus observacion a solicitud...");
		try {
			
			List<Prospecto> accesorio = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? and id.catAccesorios.tipoAccesorio = ?", idProsOper,idPersonaTitular,TipoAccesorio.OBSERVACIONES.getIdLong());
			for (Prospecto prospecto : accesorio) {
				if (SiafaConstantes.NO_ACTIVO.equals(prospecto.getStatusActivo())) {
					ObservacionOperaciones observacionOperaciones = (ObservacionOperaciones) findById (prospecto.getId().getIdAccesorio(),ObservacionOperaciones.class);
					if (!usuario.equals(observacionOperaciones.getUsuario())) {
						prospecto.setStatusActivo(SiafaConstantes.ACTIVO);
						guardar(prospecto);
					}
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guardar observacion a solicitud");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.consultas.AperturaObservacionesService#consultarObservaciones(java.lang.Long)
	 */
	@Override
	public List<VwObservaciones> consultarObservaciones(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando observaciones de solicitud "+idProsOper+"...");
		try {
			List<VwObservaciones> observacionList2 = new ArrayList<VwObservaciones>();
			List<VwObservaciones> observacionList = (List<VwObservaciones>) findByProperty("idProsOper", idProsOper, VwObservaciones.class, Order.desc("fechaObservacion"));			
			String completaObservacion ="";

			for (VwObservaciones element : observacionList) {
				if(element != null){
					
					if(element.getObservacion()!= null){
						completaObservacion = element.getObservacion()+"000000000000000";
						
						if(completaObservacion.length() >= 15){
							String cadenaValida = completaObservacion.substring(0, 14);
							if("NOTAS_INTERNAS".equals(cadenaValida)){
								continue;
							}
						}
						if(completaObservacion.length() >= 17){
							String cadenaValida = completaObservacion.substring(0, 16);
							if("NOTAS_PENDIENTES".equals(cadenaValida)){
								continue;
							}
						}
						
						
					}
					
					VwObservaciones vwObservaciones = new VwObservaciones();
					vwObservaciones =element;
					observacionList2.add(vwObservaciones);
				}				
			}
			
			return observacionList2;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar observaciones ");
		}
		
	}
	
	
	public List<VwObservaciones> consultarObservacionesPendientes(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando observaciones de solicitud "+idProsOper+"...");
		try {
			List<VwObservaciones> observacionList2 = new ArrayList<VwObservaciones>();
			List<VwObservaciones> observacionList = (List<VwObservaciones>) findByProperty("idProsOper", idProsOper, VwObservaciones.class, Order.desc("fechaObservacion"));			
			String completaObservacion ="";

			for (VwObservaciones element : observacionList) {
				if(element != null){
					
					if(element.getObservacion()!= null){
						completaObservacion = element.getObservacion()+"000000000000000";
						
//						if(completaObservacion.length() >= 15){
//							String cadenaValida = completaObservacion.substring(0, 14);
//							if("NOTAS_INTERNAS".equals(cadenaValida)){
//								continue;
//							}
//						}
						if(completaObservacion.length() >= 16){
							String cadenaValida = completaObservacion.substring(0, 16);
							if(!"NOTAS_PENDIENTES".equals(cadenaValida)){
								continue;
							}
						}
						
					}
					
					VwObservaciones vwObservaciones = new VwObservaciones();
					vwObservaciones =element;
					observacionList2.add(vwObservaciones);
				}				
			}
			
			return observacionList2;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar observaciones ");
		}
		
	}
	
	

}
