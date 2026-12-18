package finanmadrid.persistencia.pojo.tarifas;

import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.Cotizaciones;

/**
 * CondicionesTarifa entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CondicionesTarifa implements java.io.Serializable {

	// Fields

	private Long idCondicion;
	private CatTarifas catTarifas;
	private CatTasas catTasas;
	private Long plazoInicial;
	private Long plazoFinal;
	private Double tasaBase;
	private Double sobreTasa;
	private Double enganche;
	private Double comisionPrescriptor;
	private Double comisionApertura;
	private Double comisionUDI;
	private Set<Cotizaciones> cotizacioneses = new HashSet<Cotizaciones>(0);

	// Constructors

	/** default constructor */
	public CondicionesTarifa() {
	}

	public CondicionesTarifa(Long idCondicion) {
		this.idCondicion = idCondicion;
	}

	// Property accessors

	public CondicionesTarifa(Long idCondicion, CatTarifas catTarifas,
			CatTasas catTasas, Long plazoInicial, Long plazoFinal,
			Double tasaBase, Double sobreTasa, Double enganche,
			Double comisionPrescriptor, Double comisionApertura,
			Double comisionUDI, Set<Cotizaciones> cotizacioneses) {
		super();
		this.idCondicion = idCondicion;
		this.catTarifas = catTarifas;
		this.catTasas = catTasas;
		this.plazoInicial = plazoInicial;
		this.plazoFinal = plazoFinal;
		this.tasaBase = tasaBase;
		this.sobreTasa = sobreTasa;
		this.enganche = enganche;
		this.comisionPrescriptor = comisionPrescriptor;
		this.comisionApertura = comisionApertura;
		this.comisionUDI = comisionUDI;
		this.cotizacioneses = cotizacioneses;
	}



	public Double getComisionUDI() {
		return comisionUDI;
	}



	public void setComisionUDI(Double comisionUDI) {
		this.comisionUDI = comisionUDI;
	}



	public Long getIdCondicion() {
		return this.idCondicion;
	}

	public void setIdCondicion(Long idCondicion) {
		this.idCondicion = idCondicion;
	}

	public CatTarifas getCatTarifas() {
		return this.catTarifas;
	}

	public void setCatTarifas(CatTarifas catTarifas) {
		this.catTarifas = catTarifas;
	}

	public CatTasas getCatTasas() {
		return this.catTasas;
	}

	public void setCatTasas(CatTasas catTasas) {
		this.catTasas = catTasas;
	}

	public Long getPlazoInicial() {
		return this.plazoInicial;
	}

	public void setPlazoInicial(Long plazoInicial) {
		this.plazoInicial = plazoInicial;
	}

	public Long getPlazoFinal() {
		return this.plazoFinal;
	}

	public void setPlazoFinal(Long plazoFinal) {
		this.plazoFinal = plazoFinal;
	}

	public Double getTasaBase() {
		return this.tasaBase;
	}

	public void setTasaBase(Double tasaBase) {
		this.tasaBase = tasaBase;
	}

	public Double getSobreTasa() {
		return this.sobreTasa;
	}

	public void setSobreTasa(Double sobreTasa) {
		this.sobreTasa = sobreTasa;
	}

	public Double getEnganche() {
		return this.enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	public Double getComisionPrescriptor() {
		return this.comisionPrescriptor;
	}

	public void setComisionPrescriptor(Double comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}

	public Double getComisionApertura() {
		return this.comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Set<Cotizaciones> getCotizacioneses() {
		return this.cotizacioneses;
	}

	public void setCotizacioneses(Set<Cotizaciones> cotizacioneses) {
		this.cotizacioneses = cotizacioneses;
	}

}