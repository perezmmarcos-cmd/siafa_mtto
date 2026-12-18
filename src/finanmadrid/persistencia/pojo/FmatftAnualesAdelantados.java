package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatftAnualesAdelantados implements java.io.Serializable {
	private static final long serialVersionUID = -2561523018388050602L;
	
	private Long idAnualesAdelantados;
	private ProspectoOperaciones prospectoOperaciones;
	private Long anualidades;
	private Double seguroAuto;
	private Double seguroVida;
	private Date fecha;
	
	public FmatftAnualesAdelantados() {
		super();
	}

	public FmatftAnualesAdelantados(Long idAnualesAdelantados, ProspectoOperaciones prospectoOperaciones,
			Long anualidades, Double seguroAuto, Double seguroVida, Date fecha) {
		super();
		this.idAnualesAdelantados = idAnualesAdelantados;
		this.prospectoOperaciones = prospectoOperaciones;
		this.anualidades = anualidades;
		this.seguroAuto = seguroAuto;
		this.seguroVida = seguroVida;
		this.fecha = fecha;
	}

	public Long getIdAnualesAdelantados() {
		return idAnualesAdelantados;
	}

	public void setIdAnualesAdelantados(Long idAnualesAdelantados) {
		this.idAnualesAdelantados = idAnualesAdelantados;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Long getAnualidades() {
		return anualidades;
	}

	public void setAnualidades(Long anualidades) {
		this.anualidades = anualidades;
	}

	public Double getSeguroAuto() {
		return seguroAuto;
	}

	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}

	public Double getSeguroVida() {
		return seguroVida;
	}

	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
}