/**
 * 
 */
package finanmadrid.forms.catalogos;

import org.apache.struts.action.ActionForm;

public class CondicionesTarifaForm extends ActionForm 
{
	private static final long serialVersionUID = 1L;

	private String idCondicion;
	private String idCatTarifas;
	private String idCatTasas;
	private String plazoInicial;
	private String plazoFinal;
	private String tasaBase;
	private String sobreTasa;
	private String enganche;
	private String comisionPrescriptor;
	private String comisionApertura;
	/**
	 * 
	 */
	public CondicionesTarifaForm() {
		// TODO Auto-generated constructor stub
	}
	/**
	 * @return the idCondicion
	 */
	public String getIdCondicion() {
		return idCondicion;
	}
	/**
	 * @param idCondicion the idCondicion to set
	 */
	public void setIdCondicion(String idCondicion) {
		this.idCondicion = idCondicion;
	}
	/**
	 * @return the catTarifas
	 */
	public String getIdCatTarifas() {
		return idCatTarifas;
	}
	/**
	 * @param catTarifas the catTarifas to set
	 */
	public void setIdCatTarifas(String catTarifas) {
		this.idCatTarifas = catTarifas;
	}
	/**
	 * @return the catTasas
	 */
	public String getIdCatTasas() {
		return idCatTasas;
	}
	/**
	 * @param catTasas the catTasas to set
	 */
	public void setIdCatTasas(String catTasas) {
		this.idCatTasas = catTasas;
	}
	/**
	 * @return the plazoInicial
	 */
	public String getPlazoInicial() {
		return plazoInicial;
	}
	/**
	 * @param plazoInicial the plazoInicial to set
	 */
	public void setPlazoInicial(String plazoInicial) {
		this.plazoInicial = plazoInicial;
	}
	/**
	 * @return the plazoFinal
	 */
	public String getPlazoFinal() {
		return plazoFinal;
	}
	/**
	 * @param plazoFinal the plazoFinal to set
	 */
	public void setPlazoFinal(String plazoFinal) {
		this.plazoFinal = plazoFinal;
	}
	/**
	 * @return the tasaBase
	 */
	public String getTasaBase() {
		return tasaBase;
	}
	/**
	 * @param tasaBase the tasaBase to set
	 */
	public void setTasaBase(String tasaBase) {
		this.tasaBase = tasaBase;
	}
	/**
	 * @return the sobreTasa
	 */
	public String getSobreTasa() {
		return sobreTasa;
	}
	/**
	 * @param sobreTasa the sobreTasa to set
	 */
	public void setSobreTasa(String sobreTasa) {
		this.sobreTasa = sobreTasa;
	}
	/**
	 * @return the enganche
	 */
	public String getEnganche() {
		return enganche;
	}
	/**
	 * @param enganche the enganche to set
	 */
	public void setEnganche(String enganche) {
		this.enganche = enganche;
	}
	/**
	 * @return the comisionPrescriptor
	 */
	public String getComisionPrescriptor() {
		return comisionPrescriptor;
	}
	/**
	 * @param comisionPrescriptor the comisionPrescriptor to set
	 */
	public void setComisionPrescriptor(String comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}
	/**
	 * @return the comisionApertura
	 */
	public String getComisionApertura() {
		return comisionApertura;
	}
	/**
	 * @param comisionApertura the comisionApertura to set
	 */
	public void setComisionApertura(String comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

}
