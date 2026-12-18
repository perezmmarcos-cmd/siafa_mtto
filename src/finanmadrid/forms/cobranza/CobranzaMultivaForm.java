package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlReporteCobranzaMultiva;

public class CobranzaMultivaForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private List<SqlReporteCobranzaMultiva> reporteCobranzaMultivaLista;

	public List<SqlReporteCobranzaMultiva> getReporteCobranzaMultivaLista() {
		if(reporteCobranzaMultivaLista==null){
			reporteCobranzaMultivaLista = new ArrayList<SqlReporteCobranzaMultiva>();
		}
		return reporteCobranzaMultivaLista;
	}

	public void setReporteCobranzaMultivaLista(
			List<SqlReporteCobranzaMultiva> reporteCobranzaMultivaLista) {
		this.reporteCobranzaMultivaLista = reporteCobranzaMultivaLista;
	}

	
}
