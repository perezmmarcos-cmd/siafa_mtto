package finanmadrid.beans.consulta;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ConsultaTasaActualBean implements Serializable {

	private Long idOper;
	private String noContrato;
	private Double tasaActual;
	private Double cat;
	private Double iva;
	private String descripcion;
		
	private String nombreCliente;
	private String fechaActivacion;
	private String tipoPersona;
	private Double importeFinanciado;
	private String tipoCartera;
	
	
	public ConsultaTasaActualBean() {
		super();
	}
	
	
	public ConsultaTasaActualBean(Long idOper, String noContrato,
			Double tasaActual, Double cat, Double iva, String descripcion,
			String nombreCliente, String fechaActivacion, String tipoPersona,
			Double importeFinanciado, String tipoCartera) {
		super();
		this.idOper = idOper;
		this.noContrato = noContrato;
		this.tasaActual = tasaActual;
		this.cat = cat;
		this.iva = iva;
		this.descripcion = descripcion;
		this.nombreCliente = nombreCliente;
		this.fechaActivacion = fechaActivacion;
		this.tipoPersona = tipoPersona;
		this.importeFinanciado = importeFinanciado;
		this.tipoCartera = tipoCartera;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}


	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}


	public String getFechaActivacion() {
		return fechaActivacion;
	}


	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}


	public String getTipoPersona() {
		return tipoPersona;
	}


	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}


	public Double getImporteFinanciado() {
		return importeFinanciado;
	}


	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}


	public String getTipoCartera() {
		return tipoCartera;
	}


	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}


	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Double getTasaActual() {
		return tasaActual;
	}

	public void setTasaActual(Double tasaActual) {
		this.tasaActual = tasaActual;
	}

	public String getNoContrato() {
		return noContrato;
	}

	public void setNoContrato(String noContrato) {
		this.noContrato = noContrato;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Double getCat() {
		return cat;
	}

	public void setCat(Double cat) {
		this.cat = cat;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}
	
}
