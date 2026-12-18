package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatFtPanelControl implements java.io.Serializable {
	private static final long serialVersionUID = 3307403330398020052L;
	
	private Long   idPanelControl;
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
	
	public FmatFtPanelControl() {
		super();
	}
	
	

	public FmatFtPanelControl(Long idPanelControl, ProspectoOperaciones prospectoOperaciones, String ldVinculado,
			Date fecha, String aseguradoraAutoOrigen, String aseguradoraVidaOrigen, Double seguroAutoOrigen,
			Double seguroVidaOrigen, Long plazoOriginal) {
		super();
		this.idPanelControl = idPanelControl;
		this.prospectoOperaciones = prospectoOperaciones;
		this.ldVinculado = ldVinculado;
		this.fecha = fecha;
		this.aseguradoraAutoOrigen = aseguradoraAutoOrigen;
		this.aseguradoraVidaOrigen = aseguradoraVidaOrigen;
		this.seguroAutoOrigen = seguroAutoOrigen;
		this.seguroVidaOrigen = seguroVidaOrigen;
		this.plazoOriginal = plazoOriginal;
	}



	public Long getIdPanelControl() {
		return idPanelControl;
	}

	public void setIdPanelControl(Long idPanelControl) {
		this.idPanelControl = idPanelControl;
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
	
}