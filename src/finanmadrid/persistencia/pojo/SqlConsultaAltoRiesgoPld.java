package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlConsultaAltoRiesgoPld implements Serializable {

	private static final long serialVersionUID = 1L;

	private String 	contrato;
	private Long 	idProsOper;
	private String 	estatus;
	private String 	nombreCompleto;
	private Date 	fechaActivacion;
	private Date 	fechaVencimiento;
	private String	fechaActivacionFormat;
	private String 	fechaVencimientoFormat;
	private String 	dictamen;
	private String 	idPersona;
	
	
	public SqlConsultaAltoRiesgoPld() {
		super();
	}
	
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public String getFechaActivacionFormat() {
		return fechaActivacionFormat;
	}

	public void setFechaActivacionFormat(String fechaActivacionFormat) {
		this.fechaActivacionFormat = fechaActivacionFormat;
	}

	public String getFechaVencimientoFormat() {
		return fechaVencimientoFormat;
	}

	public void setFechaVencimientoFormat(String fechaVencimientoFormat) {
		this.fechaVencimientoFormat = fechaVencimientoFormat;
	}

	public String getDictamen() {
		return dictamen;
	}

	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}

	public String getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}

}
