package finanmadrid.forms.reportes.comerciales;

import finanmadrid.forms.reportes.ReportesSiafaForm;

public class RptVentaForm extends ReportesSiafaForm {
	private static final long serialVersionUID = 1L;

	private String txtFechaInicio;
	private String txtFechaFin;

	{
		setNombreSubPantalla("Venta Coordinaciones");
	}
	
	public String getTxtFechaInicio() {
		return txtFechaInicio;
	}

	public void setTxtFechaInicio(String txtFechaInicio) {
		this.txtFechaInicio = txtFechaInicio;
	}

	public String getTxtFechaFin() {
		return txtFechaFin;
	}

	public void setTxtFechaFin(String txtFechaFin) {
		this.txtFechaFin = txtFechaFin;
	}
}
