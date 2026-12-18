package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlContratosNiveladosResiduales implements Serializable {

	private Long   idNiveladaRangos;
	private Long   plazoRemanente;
	private Long   reciboInicial;
	private Long   reciboFinal;
	private Date   fechaVencimientoInicio;
	private Date   fechaVencimientoFinal;
	private String numeroContrato;
	private Date   fechaVencimientoTabla;
	
	public SqlContratosNiveladosResiduales() {
		super();
	}

	public SqlContratosNiveladosResiduales(Long idNiveladaRangos, Long plazoRemanente, Long reciboInicial,
			Long reciboFinal, Date fechaVencimientoInicio, Date fechaVencimientoFinal, String numeroContrato) {
		super();
		this.idNiveladaRangos = idNiveladaRangos;
		this.plazoRemanente = plazoRemanente;
		this.reciboInicial = reciboInicial;
		this.reciboFinal = reciboFinal;
		this.fechaVencimientoInicio = fechaVencimientoInicio;
		this.fechaVencimientoFinal = fechaVencimientoFinal;
		this.numeroContrato = numeroContrato;
	}

	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}

	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}

	public Long getPlazoRemanente() {
		return plazoRemanente;
	}

	public void setPlazoRemanente(Long plazoRemanente) {
		this.plazoRemanente = plazoRemanente;
	}

	public Long getReciboInicial() {
		return reciboInicial;
	}

	public void setReciboInicial(Long reciboInicial) {
		this.reciboInicial = reciboInicial;
	}

	public Long getReciboFinal() {
		return reciboFinal;
	}

	public void setReciboFinal(Long reciboFinal) {
		this.reciboFinal = reciboFinal;
	}

	public Date getFechaVencimientoInicio() {
		return fechaVencimientoInicio;
	}

	public void setFechaVencimientoInicio(Date fechaVencimientoInicio) {
		this.fechaVencimientoInicio = fechaVencimientoInicio;
	}

	public Date getFechaVencimientoFinal() {
		return fechaVencimientoFinal;
	}

	public void setFechaVencimientoFinal(Date fechaVencimientoFinal) {
		this.fechaVencimientoFinal = fechaVencimientoFinal;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Date getFechaVencimientoTabla() {
		return fechaVencimientoTabla;
	}

	public void setFechaVencimientoTabla(Date fechaVencimientoTabla) {
		this.fechaVencimientoTabla = fechaVencimientoTabla;
	}
		
	
}