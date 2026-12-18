package finanmadrid.forms.reportes;

import finanmadrid.constantes.ReportesConstantes.PantallasReportes;
import finanmadrid.forms.BaseForm;


/**
 * 
 * @author amarroqu
 *
 */
public class ReportesSiafaForm extends BaseForm {

	private static final long serialVersionUID = 1L;

	{setCvePantalla(PantallasReportes.MENU_REPORTES.getClave());}
	
	private String nombreReporte;

	
	public String getNombreReporte() {
		return nombreReporte;
	}

	public void setNombreReporte(String nombreReporte) {
		this.nombreReporte = nombreReporte;
	}
	
}
