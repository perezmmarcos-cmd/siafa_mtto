package finanmadrid.forms.calidad;

import finanmadrid.forms.BaseForm;

public class CalidadCalendarioForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private String fechaCapturaCalendario;
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getFechaCapturaCalendario() {
		return fechaCapturaCalendario;
	}
	public void setFechaCapturaCalendario(String fechaCapturaCalendario) {
		this.fechaCapturaCalendario = fechaCapturaCalendario;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
	

}