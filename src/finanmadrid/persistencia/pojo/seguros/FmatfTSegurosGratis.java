package finanmadrid.persistencia.pojo.seguros;

import java.util.Date;

import finanmadrid.persistencia.pojo.ProspectoOperaciones;


/**
 * FmatfTCotizacionSeguro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTSegurosGratis implements java.io.Serializable {

	private static final long serialVersionUID = -9136332627165086357L;

	private Long idSegGratis;
	private ProspectoOperaciones prospectoOperaciones;
	private Date fechaInicioSeguroGratis;
	private Date fechaFinalSeguroGratis;
	private Double montoSeguroGratis;
	private Long esSeguroGratis;

	public FmatfTSegurosGratis() {
		super();
		// TODO Auto-generated constructor stub
	}

	public FmatfTSegurosGratis(Long idSegGratis,
			ProspectoOperaciones prospectoOperaciones,
			Date fechaInicioSeguroGratis, Date fechaFinalSeguroGratis,
			Double montoSeguroGratis, Long esSeguroGratis) {
		super();
		this.idSegGratis = idSegGratis;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fechaInicioSeguroGratis = fechaInicioSeguroGratis;
		this.fechaFinalSeguroGratis = fechaFinalSeguroGratis;
		this.montoSeguroGratis = montoSeguroGratis;
		this.esSeguroGratis = esSeguroGratis;
	}

	public Long getIdSegGratis() {
		return idSegGratis;
	}
	
	public void setIdSegGratis(Long idSegGratis) {
		this.idSegGratis = idSegGratis;
	}
	
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	
	public Date getFechaInicioSeguroGratis() {
		return fechaInicioSeguroGratis;
	}
	
	public void setFechaInicioSeguroGratis(Date fechaInicioSeguroGratis) {
		this.fechaInicioSeguroGratis = fechaInicioSeguroGratis;
	}
	
	public Date getFechaFinalSeguroGratis() {
		return fechaFinalSeguroGratis;
	}
	
	public void setFechaFinalSeguroGratis(Date fechaFinalSeguroGratis) {
		this.fechaFinalSeguroGratis = fechaFinalSeguroGratis;
	}
	
	public Double getMontoSeguroGratis() {
		return montoSeguroGratis;
	}
	
	public void setMontoSeguroGratis(Double montoSeguroGratis) {
		this.montoSeguroGratis = montoSeguroGratis;
	}
	
	public Long getEsSeguroGratis() {
		return esSeguroGratis;
	}
	
	public void setEsSeguroGratis(Long esSeguroGratis) {
		this.esSeguroGratis = esSeguroGratis;
	}

}