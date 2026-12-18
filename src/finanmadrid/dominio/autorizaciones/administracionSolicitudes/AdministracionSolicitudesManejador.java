package finanmadrid.dominio.autorizaciones.administracionSolicitudes;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.AsignaSolPrescriptor;

/**
 * @version 2.0.0   
 * @author amarroqu
 * 
 * @version 20140115
 * @author amarroqu Mantenimiento estandarizacion
 */
public class AdministracionSolicitudesManejador extends SiafaManejador implements AdministracionSolicitudesService{

	private static final Logger log = LogManager.getLogger(AdministracionSolicitudesManejador.class);
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.administracionSolicitudes.AdministracionSolicitudesService#reasignarSolicitud(java.lang.Long, java.util.List)
	 */
	@Override
	public void reasignarSolicitud(final Long idDatosPerNivel, List<SolicitudAsignadaBean> solicitudesList) throws FinanMadridException {
		log.debug("Reasignando solicitudes...");
		try {
			AsignaSolPrescriptor asignaSolPrescriptor;
			for (SolicitudAsignadaBean solicitudBean : solicitudesList) {
				asignaSolPrescriptor = (AsignaSolPrescriptor) findUniqueByProperty("prospectoOperaciones.idProsOper",solicitudBean.getIdAsignaSolPres(),AsignaSolPrescriptor.class);			
				asignaSolPrescriptor.getDatosPerNiveles().setIdDatosPerNivel(idDatosPerNivel);
				guardar(asignaSolPrescriptor);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"Error al reasignar solicitudes");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.administracionSolicitudes.AdministracionSolicitudesService#reasignarSolicitud(java.lang.Long, java.lang.Long)
	 */
	@Override
	public void reasignarSolicitud(final Long idDatosPerNivel, Long idAsignaSolPres) throws FinanMadridException {
		log.debug("Reasignando solicitudes...");
		try {
			
			AsignaSolPrescriptor asignaSolPrescriptor;
			asignaSolPrescriptor = (AsignaSolPrescriptor) findUniqueByProperty("prospectoOperaciones.idProsOper",idAsignaSolPres,AsignaSolPrescriptor.class);			
			asignaSolPrescriptor.getDatosPerNiveles().setIdDatosPerNivel(idDatosPerNivel);
			guardar(asignaSolPrescriptor);			
		} catch (Exception e) {
			throw new FinanMadridException(e,"Error al reasignar solicitudes");
		}
	}

}