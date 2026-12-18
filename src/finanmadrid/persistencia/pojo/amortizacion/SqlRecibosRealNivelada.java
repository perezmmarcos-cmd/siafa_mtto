package finanmadrid.persistencia.pojo.amortizacion;

import java.io.Serializable;
import java.util.Date;

public class SqlRecibosRealNivelada implements Serializable {
	
	private Long identificador;
	private Long idOper;
	private Long numeroRecibo;
	private Long idAccesorio;
	private Date  fechaInicio;
	
	
	public SqlRecibosRealNivelada() {
		super();
	}

	public SqlRecibosRealNivelada(Long identificador, Long idOper, Long numeroRecibo, Long idAccesorio,
			Date fechaInicio) {
		super();
		this.identificador = identificador;
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idAccesorio = idAccesorio;
		this.fechaInicio = fechaInicio;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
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

	public Long getIdAccesorio() {
		return idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	
		
}
