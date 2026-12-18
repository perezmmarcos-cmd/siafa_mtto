package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AutorizacionesConstantes.HawkAnomalia;
import finanmadrid.constantes.AutorizacionesConstantes.HawkResponsable;

public class HawkAlertHIVO implements Serializable {

	private static final Log log = LogFactory.getLog(HawkAlertHIVO.class);
	private static final long serialVersionUID = 1536207179418043168L;


	public HawkAlertHIVO() {
		super();
	}
	
	private Date fechadeReporte;
	
	/**
	 * Código para tipificar el tipo de prevención.
	 */
	private String codigodeClave;
	
	/**
	 * Nombre corto (genérico) de la Institución que reporta la anomalía.
	 */
	private String tipodeInstitucion;
	
	/**
	 * Descripción para identificar el dato de coincidencia o evento.
	 */
	private String mensaje;

	private String tipoAnomalia;
	
	private String anomaliaClave;
	
	private String descripcion;
	
	private String responsabilidad;


	public Date getFechadeReporte() {
		return fechadeReporte;
	}

	public void setFechadeReporte(Date fechadeReporte) {
		this.fechadeReporte = fechadeReporte;
	}

	public String getCodigodeClave() {
		return codigodeClave;
	}

	public void setCodigodeClave(String codigodeClave) {
		try{
			this.tipoAnomalia = HawkAnomalia.valueOf("H"+codigodeClave.substring(0, 2)).getTipoMensaje();
			this.anomaliaClave = HawkAnomalia.valueOf("H"+codigodeClave.substring(0, 2)).getClave();
			this.descripcion = HawkAnomalia.valueOf("H"+codigodeClave.substring(0, 2)).getDescripcion();
		}catch(Exception e){
			log.info("Warning; parseando alerta Hawk; clave anomalía no existe.");
		}
		try{
			this.responsabilidad = HawkResponsable.valueOf(((HawkAnomalia.valueOf("H"+codigodeClave.substring(0, 2)).getId())+(codigodeClave.charAt(2)))).getDescripcion();
		}catch(Exception e){
			log.info("Warning; parseando alerta Hawk; clave responsable no existe.");
		}
		this.codigodeClave = codigodeClave;
	}

	public String getTipodeInstitucion() {
		return tipodeInstitucion;
	}

	public void setTipodeInstitucion(String tipodeInstitucion) {
		this.tipodeInstitucion = tipodeInstitucion;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public String getTipoAnomalia() {
		return tipoAnomalia;
	}

	public void setTipoAnomalia(String tipoAnomalia) {
		this.tipoAnomalia = tipoAnomalia;
	}

	public String getAnomaliaClave() {
		return anomaliaClave;
	}

	public void setAnomaliaClave(String anomaliaClave) {
		this.anomaliaClave = anomaliaClave;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getResponsabilidad() {
		return responsabilidad;
	}

	public void setResponsabilidad(String responsabilidad) {
		this.responsabilidad = responsabilidad;
	}

		
}