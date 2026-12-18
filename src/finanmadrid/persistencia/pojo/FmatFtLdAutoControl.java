package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtLdAutoControl implements java.io.Serializable {
	private static final long serialVersionUID = 7727826897703290081L;
	
	private Long   idLdControl;
	private ProspectoOperaciones prospectoOperaciones;
	private String ldVinculado;
	private Date   fecha;
	private String aseguradoraAutoOrigen;
	private String aseguradoraVidaOrigen;
	private Double seguroAutoOrigen;
	private Double seguroVidaOrigen;
	private Long   plazoOriginal;
	private Double importeFinanciarOrigen;
	private Date   fechaFirma;
	private Long producto; 
	
	public FmatFtLdAutoControl() {
		super();
		this.producto=2L;//auto
	}

	public FmatFtLdAutoControl(Long idLdControl, ProspectoOperaciones prospectoOperaciones, String ldVinculado,
			Date fecha, String aseguradoraAutoOrigen, String aseguradoraVidaOrigen, Double seguroAutoOrigen,
			Double seguroVidaOrigen, Long plazoOriginal, Double importeFinanciarOrigen, Date fechaFirma) {
		super();
		this.idLdControl = idLdControl;
		this.prospectoOperaciones = prospectoOperaciones;
		this.ldVinculado = ldVinculado;
		this.fecha = fecha;
		this.aseguradoraAutoOrigen = aseguradoraAutoOrigen;
		this.aseguradoraVidaOrigen = aseguradoraVidaOrigen;
		this.seguroAutoOrigen = seguroAutoOrigen;
		this.seguroVidaOrigen = seguroVidaOrigen;
		this.plazoOriginal = plazoOriginal;
		this.importeFinanciarOrigen = importeFinanciarOrigen;
		this.fechaFirma = fechaFirma;
	}





	public Long getIdLdControl() {
		return idLdControl;
	}





	public void setIdLdControl(Long idLdControl) {
		this.idLdControl = idLdControl;
	}





	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public String getLdVinculado() {
		return ldVinculado;
	}

	public void setLdVinculado(String ldVinculado) {
		this.ldVinculado = ldVinculado;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}


	public String getAseguradoraAutoOrigen() {
		return aseguradoraAutoOrigen;
	}


	public void setAseguradoraAutoOrigen(String aseguradoraAutoOrigen) {
		this.aseguradoraAutoOrigen = aseguradoraAutoOrigen;
	}


	public String getAseguradoraVidaOrigen() {
		return aseguradoraVidaOrigen;
	}


	public void setAseguradoraVidaOrigen(String aseguradoraVidaOrigen) {
		this.aseguradoraVidaOrigen = aseguradoraVidaOrigen;
	}

	public Long getPlazoOriginal() {
		return plazoOriginal;
	}


	public void setPlazoOriginal(Long plazoOriginal) {
		this.plazoOriginal = plazoOriginal;
	}



	public Double getSeguroAutoOrigen() {
		return seguroAutoOrigen;
	}



	public void setSeguroAutoOrigen(Double seguroAutoOrigen) {
		this.seguroAutoOrigen = seguroAutoOrigen;
	}



	public Double getSeguroVidaOrigen() {
		return seguroVidaOrigen;
	}



	public void setSeguroVidaOrigen(Double seguroVidaOrigen) {
		this.seguroVidaOrigen = seguroVidaOrigen;
	}



	public Double getImporteFinanciarOrigen() {
		return importeFinanciarOrigen;
	}



	public void setImporteFinanciarOrigen(Double importeFinanciarOrigen) {
		this.importeFinanciarOrigen = importeFinanciarOrigen;
	}

	public Date getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public Long getProducto() {
		return producto;
	}

	public void setProducto(Long producto) {
		this.producto = producto;
	}
	
}