package finanmadrid.forms.cobranza;

import finanmadrid.forms.BaseForm;

public class ReporteAdminCobranzaForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private boolean  tipoReporte = false;
	
	public boolean isTipoReporte() {
		return tipoReporte;
	}
	public void setTipoReporte(boolean tipoReporte) {
		this.tipoReporte = tipoReporte;
	}
	
}
