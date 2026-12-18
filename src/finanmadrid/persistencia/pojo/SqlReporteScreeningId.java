package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlReporteScreeningId implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Long solicitud;
	private String tipoRelacion;
	
	
	public SqlReporteScreeningId(){
		
	}
	
	public SqlReporteScreeningId(Long solicitud){
		this.solicitud = solicitud;
	}
	
	public SqlReporteScreeningId(Long solicitud, String tipoRelacion){
		this.solicitud = solicitud;
		this.tipoRelacion = tipoRelacion;
	}

	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getTipoRelacion() {
		return tipoRelacion;
	}

	public void setTipoRelacion(String tipoRelacion) {
		this.tipoRelacion = tipoRelacion;
	}

}
