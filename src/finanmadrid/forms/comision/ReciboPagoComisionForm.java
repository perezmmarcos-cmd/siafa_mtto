package finanmadrid.forms.comision;

import finanmadrid.forms.BaseForm;
/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class ReciboPagoComisionForm extends BaseForm {

	private Long idOper;
	private Long idComisionista;
	private Long idPagoComision;

	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdComisionista() {
		return idComisionista;
	}
	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}
	public Long getIdPagoComision() {
		return idPagoComision;
	}
	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}
	
}
