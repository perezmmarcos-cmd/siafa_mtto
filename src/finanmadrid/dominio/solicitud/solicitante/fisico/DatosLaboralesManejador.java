package finanmadrid.dominio.solicitud.solicitante.fisico;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.Telefonos;

/**
 * 
 * @author jesusechn
 */
public class DatosLaboralesManejador extends SiafaManejador implements DatosLaboralesService {
	private static Log log = LogFactory.getLog(DatosLaboralesManejador.class);
	
	private ProspectoService prospectoManejador;	
	private DomiciliosService domicilioManejador;
	private TelefonosService telefonosManejador;


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.DatosLaboralesService#getEmpleo(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long)
	 */
	@Override
	public Map<Integer, EmpleoBean> getEmpleo(final ProspectoOperaciones prospectoOpe, final Long idPersona, final TipoPersona tipoPersona, final Long idRol) throws FinanMadridException {
		log.debug("Consultando empleos del solicitante "+idPersona+" en la solicitud "+prospectoOpe.getIdProsOper()+"...");
		
		try {
			Map<Integer, EmpleoBean> empleosMap = new HashMap<Integer, EmpleoBean>();
			Prospecto prospecto = new Prospecto(prospectoOpe, idPersona, tipoPersona.getId(),null , TipoAccesorio.EMPLEO.getIdLong(), idRol, null);
			List<Prospecto> valores = prospectoManejador.findByEntity(prospecto);
			for (Iterator<Prospecto> iter = valores.iterator(); iter.hasNext();) {
				Prospecto element = (Prospecto) iter.next();
				Empleos empleos = (Empleos) findById(element.getId().getIdAccesorio(), Empleos.class);
				EmpleoBean empleoBean = new EmpleoBean();
				empleoBean.setPEmp(element);
				empleoBean.setEmpleo(empleos);
				if (empleos != null) {
					
					// Obtenemos los domicilios
					empleoBean.setDoms((ArrayList<SqlConsultaDomicilios>)domicilioManejador.consultarDomiciliosColonia(prospectoOpe.getIdProsOper(), Rol.EMPLEO.getIdLong(), empleos.getIdEmpleo(), TipoPersona.MORAL));
					
					// Obtenemos los telefonos					
					empleoBean.setTels((ArrayList<Telefonos>) telefonosManejador.consultarTelefonos(prospectoOpe.getIdProsOper(), empleos.getIdEmpleo(), TipoPersona.MORAL, Rol.EMPLEO.getIdLong()));
					Integer tipoEmpleo = null;
					if (SiafaConstantes.ACTIVO.equals(empleoBean.getPEmp().getStatusActivo())) {
						tipoEmpleo = AperturaConstantes.EMPLEO_ACTUAL;
					} else if (SiafaConstantes.NO_ACTIVO.equals(empleoBean.getPEmp().getStatusActivo())) {
						tipoEmpleo = AperturaConstantes.EMPLEO_ANTERIOR;
					}
					if (tipoEmpleo != null) {
						empleosMap.put(tipoEmpleo, empleoBean);
					}
				}
			}
			return empleosMap;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener los empleos del solicitante "+idPersona+" en la solicitud "+prospectoOpe.getIdProsOper()+e.getMessage());
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.DatosLaboralesService#getEmpleo(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long, java.lang.String)
	 */
	@Override
	public EmpleoBean getEmpleo(Long idProsOper, Long idPersona, TipoPersona tipoPersona, Long idRol, String actual) throws FinanMadridException {
		log.debug("Consultando empleo del solicitante "+idPersona+" en la solicitud "+idProsOper+"...");
		try {
			EmpleoBean empleoBean = null;
			Prospecto prospecto = new Prospecto(idProsOper, idPersona, tipoPersona.getId(),null , TipoAccesorio.EMPLEO.getIdLong(), idRol, actual);
			List<Prospecto> valores = prospectoManejador.findByEntity(prospecto);
			if (valores.size() == 1){
				Prospecto element = (Prospecto) valores.get(0);
				Empleos empleos = (Empleos) findById(element.getId().getIdAccesorio(), Empleos.class);
				empleoBean = new EmpleoBean();
				empleoBean.setPEmp(element);
				empleoBean.setEmpleo(empleos);
				if (empleos != null) {
					// Obtenemos los domicilios
					empleoBean.setDoms((ArrayList<SqlConsultaDomicilios>)domicilioManejador.consultarDomiciliosColonia(idProsOper, Rol.EMPLEO.getIdLong(), empleos.getIdEmpleo(), TipoPersona.MORAL));
					
					// Obtenemos los telefonos					
					empleoBean.setTels((ArrayList<Telefonos>) telefonosManejador.consultarTelefonos(idProsOper, empleos.getIdEmpleo(), TipoPersona.MORAL, Rol.EMPLEO.getIdLong()));
				}
			} 
			return empleoBean;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener el empleo del solicitante "+idPersona+" en la solicitud "+idProsOper+e.getMessage());
		}
	}
	
	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}
	
	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}

	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}


	

}
