package finanmadrid.forms.catalogos.tarifas;

import finanmadrid.forms.catalogos.CatalogosSiafaForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20170914
 * 
 */
@SuppressWarnings("serial")
public class TarifaCondicionEdicionForm extends CatalogosSiafaForm {

	private Long idCondicion;

	private Long plazoInicial;
	private Long plazoFinal;

	private Double sobreTasa;
	private Double tasaBase;
	private Double enganche;
	private Double comisionPrescriptor;
	private Double comisionApertura;
	private Double comisionUDI;

	private String tasa;
	private Long cboTasa;

	public Long getIdCondicion() {
		return idCondicion;
	}

	public void setIdCondicion(Long idCondicion) {
		this.idCondicion = idCondicion;
	}

	public Long getPlazoInicial() {
		return plazoInicial;
	}

	public void setPlazoInicial(Long plazoInicial) {
		this.plazoInicial = plazoInicial;
	}

	public Long getPlazoFinal() {
		return plazoFinal;
	}

	public void setPlazoFinal(Long plazoFinal) {
		this.plazoFinal = plazoFinal;
	}

	public Double getSobreTasa() {
		return sobreTasa;
	}

	public void setSobreTasa(Double sobreTasa) {
		this.sobreTasa = sobreTasa;
	}

	public Double getTasaBase() {
		return tasaBase;
	}

	public void setTasaBase(Double tasaBase) {
		this.tasaBase = tasaBase;
	}

	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	public Double getComisionPrescriptor() {
		return comisionPrescriptor;
	}

	public void setComisionPrescriptor(Double comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getComisionUDI() {
		return comisionUDI;
	}

	public void setComisionUDI(Double comisionUDI) {
		this.comisionUDI = comisionUDI;
	}

	public String getTasa() {
		return tasa;
	}

	public void setTasa(String tasa) {
		this.tasa = tasa;
	}

	public Long getCboTasa() {
		return cboTasa;
	}

	public void setCboTasa(Long cboTasa) {
		this.cboTasa = cboTasa;
	}
}
