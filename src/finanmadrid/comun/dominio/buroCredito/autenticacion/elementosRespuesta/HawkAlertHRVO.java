package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AutorizacionesConstantes.HawkAnomalia;
import finanmadrid.constantes.AutorizacionesConstantes.HawkResponsable;

public class HawkAlertHRVO implements Serializable {

	private static final Log log = LogFactory.getLog(HawkAlertHRVO.class);
	private static final long serialVersionUID = -6560854809417128536L;

	public HawkAlertHRVO() {
		super();
	}

	private Date fechadeReporte;
	private String codigodeMensaje;
	private String nombreClave;
	private String descripcion;
	
	private String anomalia;
	private String clave;
	private String responsabilidad;
	private String coincidencia;
	
	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public Date getFechadeReporte() {
		return fechadeReporte;
	}

	public String getResponsabilidad() {
		return responsabilidad;
	}

	public void setResponsabilidad(String responsabilidad) {
		this.responsabilidad = responsabilidad;
	}

	public String getCoincidencia() {
		return coincidencia;
	}

	public void setCoincidencia(String coincidencia) {
		this.coincidencia = coincidencia;
	}

	public void setFechadeReporte(Date fechadeReporte) {
		this.fechadeReporte = fechadeReporte;
	}

	public String getCodigodeMensaje() {
		return codigodeMensaje;
	}

	public void setCodigodeMensaje(String codigodeMensaje) {
		try{
			this.anomalia = HawkAnomalia.valueOf("H"+codigodeMensaje.substring(0, 2)).getTipoMensaje();
			this.clave = HawkAnomalia.valueOf("H"+codigodeMensaje.substring(0, 2)).getClave();
		}catch(Exception e){
			log.info("Warning; parseando alerta Hawk; clave anomalía no existe.");
		}
		try{
			this.responsabilidad = HawkResponsable.valueOf(HawkAnomalia.valueOf(codigodeMensaje.substring(0, 2)).getId()+codigodeMensaje.charAt(2)).getDescripcion();
		}catch(Exception e){
			log.info("Warning; parseando alerta Hawk; clave responsable no existe.");
		}
		this.codigodeMensaje = codigodeMensaje;
	}

	public String getNombreClave() {
		return nombreClave;
	}

	public void setNombreClave(String nombreClave) {
		this.nombreClave = nombreClave;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getAnomalia() {
		return anomalia;
	}
	public void setAnomalia(String anomalia) {
		this.anomalia = anomalia;
	}
	

}
