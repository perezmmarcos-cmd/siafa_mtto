package finanmadrid.persistencia.pojo.tarifas;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlCondicionesTarifa implements java.io.Serializable {


	private Long idCondicion;
	private Long cveTarifa;
	private Long cveTasa;
	private Long plazoInicial;
	private Long plazoFinal;
	private Double tasaBase;
	private Double sobreTasa;
	private Double enganche;
	private Double comisionPrescriptor;
	private Double comisionApertura;
	private Double comisionUDI;

	public SqlCondicionesTarifa() {
	}
	
	public SqlCondicionesTarifa(Long idCondicion, Long cveTarifa, Long cveTasa, Long plazoInicial, Long plazoFinal, Double tasaBase, Double sobreTasa, Double enganche, Double comisionPrescriptor,
			Double comisionApertura, Double comisionUDI) {
		super();
		this.idCondicion = idCondicion;
		this.cveTarifa = cveTarifa;
		this.cveTasa = cveTasa;
		this.plazoInicial = plazoInicial;
		this.plazoFinal = plazoFinal;
		this.tasaBase = tasaBase;
		this.sobreTasa = sobreTasa;
		this.enganche = enganche;
		this.comisionPrescriptor = comisionPrescriptor;
		this.comisionApertura = comisionApertura;
		this.comisionUDI = comisionUDI;
	}

	@Id
	@Column(name="ID_CONDICION")
	public Long getIdCondicion() {
		return idCondicion;
	}

	public void setIdCondicion(Long idCondicion) {
		this.idCondicion = idCondicion;
	}

	@Column(name="CVE_TARIFA")
	public Long getCveTarifa() {
		return cveTarifa;
	}

	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}

	@Column(name="CVE_TASA")
	public Long getCveTasa() {
		return cveTasa;
	}

	public void setCveTasa(Long cveTasa) {
		this.cveTasa = cveTasa;
	}

	@Column(name="PLAZO_INICIAL")
	public Long getPlazoInicial() {
		return plazoInicial;
	}

	public void setPlazoInicial(Long plazoInicial) {
		this.plazoInicial = plazoInicial;
	}

	@Column(name="PLAZO_FINAL")
	public Long getPlazoFinal() {
		return plazoFinal;
	}

	public void setPlazoFinal(Long plazoFinal) {
		this.plazoFinal = plazoFinal;
	}

	@Column(name="TASA_BASE")
	public Double getTasaBase() {
		return tasaBase;
	}

	public void setTasaBase(Double tasaBase) {
		this.tasaBase = tasaBase;
	}

	@Column(name="SOBRE_TASA")
	public Double getSobreTasa() {
		return sobreTasa;
	}

	public void setSobreTasa(Double sobreTasa) {
		this.sobreTasa = sobreTasa;
	}

	@Column(name="ENGANCHE")
	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	@Column(name="COMISION_PRESCRIPTOR")
	public Double getComisionPrescriptor() {
		return comisionPrescriptor;
	}

	public void setComisionPrescriptor(Double comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}

	@Column(name="COMISION_APERTURA")
	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	@Column(name="COMISION_UDI")
	public Double getComisionUDI() {
		return comisionUDI;
	}

	public void setComisionUDI(Double comisionUDI) {
		this.comisionUDI = comisionUDI;
	}

}