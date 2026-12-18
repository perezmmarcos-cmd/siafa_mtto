package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlReestructurasElimina implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long   operacionVieja;
	private String estatusOperacionVieja;
	private Long   claveEstatusOperacionVieja;
	
	
	private Long   solicitudNueva;
	private String estatusSolicitudNueva;
	private Long   claveEstatusSolicitudNueva;

	private Date   fechaAplicacionReestructura;
	
	public SqlReestructurasElimina() {

	}

	public SqlReestructurasElimina(Long operacionVieja,
			String estatusOperacionVieja, Long claveEstatusOperacionVieja,
			Long solicitudNueva, String estatusSolicitudNueva,
			Long claveEstatusSolicitudNueva, Date fechaAplicacionReestructura) {
		super();
		this.operacionVieja = operacionVieja;
		this.estatusOperacionVieja = estatusOperacionVieja;
		this.claveEstatusOperacionVieja = claveEstatusOperacionVieja;
		this.solicitudNueva = solicitudNueva;
		this.estatusSolicitudNueva = estatusSolicitudNueva;
		this.claveEstatusSolicitudNueva = claveEstatusSolicitudNueva;
		this.fechaAplicacionReestructura = fechaAplicacionReestructura;
	}

	public Long getOperacionVieja() {
		return operacionVieja;
	}

	public void setOperacionVieja(Long operacionVieja) {
		this.operacionVieja = operacionVieja;
	}

	public String getEstatusOperacionVieja() {
		return estatusOperacionVieja;
	}

	public void setEstatusOperacionVieja(String estatusOperacionVieja) {
		this.estatusOperacionVieja = estatusOperacionVieja;
	}

	public Long getClaveEstatusOperacionVieja() {
		return claveEstatusOperacionVieja;
	}

	public void setClaveEstatusOperacionVieja(Long claveEstatusOperacionVieja) {
		this.claveEstatusOperacionVieja = claveEstatusOperacionVieja;
	}

	public Long getSolicitudNueva() {
		return solicitudNueva;
	}

	public void setSolicitudNueva(Long solicitudNueva) {
		this.solicitudNueva = solicitudNueva;
	}

	public String getEstatusSolicitudNueva() {
		return estatusSolicitudNueva;
	}

	public void setEstatusSolicitudNueva(String estatusSolicitudNueva) {
		this.estatusSolicitudNueva = estatusSolicitudNueva;
	}

	public Long getClaveEstatusSolicitudNueva() {
		return claveEstatusSolicitudNueva;
	}

	public void setClaveEstatusSolicitudNueva(Long claveEstatusSolicitudNueva) {
		this.claveEstatusSolicitudNueva = claveEstatusSolicitudNueva;
	}

	public Date getFechaAplicacionReestructura() {
		return fechaAplicacionReestructura;
	}

	public void setFechaAplicacionReestructura(Date fechaAplicacionReestructura) {
		this.fechaAplicacionReestructura = fechaAplicacionReestructura;
	}

	
}
