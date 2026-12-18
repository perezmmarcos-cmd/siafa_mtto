package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlFueraRangoMontosSinSeguros implements Serializable {
	
	private Long   idNiveladaRangos;
	private Date   fechaInicio;
	private Date   fechaFin;
	private Date   fechaInicialRangoArranque;
	private Date   fechaInicialRangoTermino;
	private Double pagadoSinSeguros;
	private Long   idOper;
	private Long   numeroRecibo;
	
	public SqlFueraRangoMontosSinSeguros() {
		super();
	}
	
	public SqlFueraRangoMontosSinSeguros(Long idNiveladaRangos, Date fechaInicio, Date fechaFin,
			Date fechaInicialRangoArranque, Date fechaInicialRangoTermino, Double pagadoSinSeguros, Long idOper,
			Long numeroRecibo) {
		super();
		this.idNiveladaRangos = idNiveladaRangos;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.fechaInicialRangoArranque = fechaInicialRangoArranque;
		this.fechaInicialRangoTermino = fechaInicialRangoTermino;
		this.pagadoSinSeguros = pagadoSinSeguros;
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}

	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Date getFechaInicialRangoArranque() {
		return fechaInicialRangoArranque;
	}

	public void setFechaInicialRangoArranque(Date fechaInicialRangoArranque) {
		this.fechaInicialRangoArranque = fechaInicialRangoArranque;
	}

	public Date getFechaInicialRangoTermino() {
		return fechaInicialRangoTermino;
	}

	public void setFechaInicialRangoTermino(Date fechaInicialRangoTermino) {
		this.fechaInicialRangoTermino = fechaInicialRangoTermino;
	}

	public Double getPagadoSinSeguros() {
		return pagadoSinSeguros;
	}

	public void setPagadoSinSeguros(Double pagadoSinSeguros) {
		this.pagadoSinSeguros = pagadoSinSeguros;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	
	
	
}