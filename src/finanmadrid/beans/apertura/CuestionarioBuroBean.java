package finanmadrid.beans.apertura;

import finanmadrid.bo.VO.ValueObject;

public class CuestionarioBuroBean implements ValueObject {
	
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String radTarjCredito = null;
	
	private String txtTarjCredito = null;
	
	private String radTarjAmerican = null;
	
	private String radTipoAmerican = null;
	
	private String txtTarjAmerican = null;
	
	private String radTarjOtros = null;
	
	private String txtTarjOtros = null;
	
	private String radCreditoHipo = null;
	
	private String radCreditoAuto = null;
	
	private String idProsOper = null;
	private String idPersona = null;

	public String getRadCreditoAuto() {
		return radCreditoAuto;
	}

	public void setRadCreditoAuto(String radCreditoAuto) {
		this.radCreditoAuto = radCreditoAuto;
	}

	public String getRadCreditoHipo() {
		return radCreditoHipo;
	}

	public void setRadCreditoHipo(String radCreditoHipo) {
		this.radCreditoHipo = radCreditoHipo;
	}

	public String getRadTarjAmerican() {
		return radTarjAmerican;
	}

	public void setRadTarjAmerican(String radTarjAmerican) {
		this.radTarjAmerican = radTarjAmerican;
	}

	public String getRadTarjCredito() {
		return radTarjCredito;
	}

	public void setRadTarjCredito(String radTarjCredito) {
		this.radTarjCredito = radTarjCredito;
	}

	public String getRadTarjOtros() {
		return radTarjOtros;
	}

	public void setRadTarjOtros(String radTarjOtros) {
		this.radTarjOtros = radTarjOtros;
	}

	public String getRadTipoAmerican() {
		return radTipoAmerican;
	}

	public void setRadTipoAmerican(String radTipoAmerican) {
		this.radTipoAmerican = radTipoAmerican;
	}

	public String getTxtTarjAmerican() {
		return txtTarjAmerican;
	}

	public void setTxtTarjAmerican(String txtTarjAmerican) {
		this.txtTarjAmerican = txtTarjAmerican;
	}

	public String getTxtTarjCredito() {
		return txtTarjCredito;
	}

	public void setTxtTarjCredito(String txtTarjCredito) {
		this.txtTarjCredito = txtTarjCredito;
	}

	public String getTxtTarjOtros() {
		return txtTarjOtros;
	}

	public void setTxtTarjOtros(String txtTarjOtros) {
		this.txtTarjOtros = txtTarjOtros;
	}

	public String getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}

	public String getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}

}
