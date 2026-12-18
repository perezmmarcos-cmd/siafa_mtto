package finanmadrid.persistencia.pojo;

import java.util.Date;


/**
 * FmatfTGarantiaRugm entity. @author MyEclipse Persistence Tools
 */
public class FmatfTRegistroRepuve implements java.io.Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7247361721925206943L;
	
	private FmatfTRegistroRepuveId id;
	private String contrato;
	private Date fechaOperacion;
	private Date fechaMovimiento;
	private String folioInscripcion;
	private Integer tipoMovimiento;
	
	

	public FmatfTRegistroRepuve() {
		super();
	}

	public FmatfTRegistroRepuve(FmatfTRegistroRepuveId id, String contrato,
			Date fechaOperacion, Date fechaMovimiento, Integer tipoMovimiento,String folioInscripcion) {
		super();
		this.id = id;
		this.contrato = contrato;
		this.fechaOperacion = fechaOperacion;
		this.fechaMovimiento = fechaMovimiento;
		this.tipoMovimiento = tipoMovimiento;
		this.folioInscripcion = folioInscripcion;
	}
	
	public FmatfTRegistroRepuveId getId() {
		return id;
	}
	public void setId(FmatfTRegistroRepuveId id) {
		this.id = id;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public Date getFechaOperacion() {
		return fechaOperacion;
	}
	public void setFechaOperacion(Date fechaOperacion) {
		this.fechaOperacion = fechaOperacion;
	}

	public Date getFechaMovimiento() {
		return fechaMovimiento;
	}

	public void setFechaMovimiento(Date fechaMovimiento) {
		this.fechaMovimiento = fechaMovimiento;
	}

	public Integer getTipoMovimiento() {
		return tipoMovimiento;
	}
	public void setTipoMovimiento(Integer tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getFolioInscripcion() {
		return folioInscripcion;
	}

	public void setFolioInscripcion(String folioInscripcion) {
		this.folioInscripcion = folioInscripcion;
	}
	


}
