package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlRsmVenta implements Serializable
{
	private Long id; 
	private DatosPerNiveles datosNivel1;
	private Long operaciones;
	private Double montoFinanciado;
	private Double tasa;
	private Double plazo;
	private Double valorVehiculo;
	private Double enganche;
	public Double getValorVehiculo() {
		return valorVehiculo;
	}

	public void setValorVehiculo(Double valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}

	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}


	
	public Double getPorcentajeEnganche(){
		return (enganche)/operaciones;
		
	}
	
	public SqlRsmVenta() {
		super();
	}
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public SqlRsmVenta(Long id, DatosPerNiveles datosNivel1, Long operaciones,
			Double montoFinanciado, Double tasa, Double plazo) {
		super();
		this.id = id;
		this.datosNivel1 = datosNivel1;
		this.operaciones = operaciones;
		this.montoFinanciado = montoFinanciado;
		this.tasa = tasa;
		this.plazo = plazo;
	}


	public Long getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Long operaciones) {
		this.operaciones = operaciones;
	}
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	public Double getTasa() {
		return tasa;
	}
	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}
	public Double getPlazo() {
		return plazo;
	}
	
	public void setPlazo(Double plazo) {
		this.plazo = plazo;
	}


	public DatosPerNiveles getDatosNivel1() {
		return datosNivel1;
	}


	public void setDatosNivel1(DatosPerNiveles datosNivel1) {
		this.datosNivel1 = datosNivel1;
	} 
}
