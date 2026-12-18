package finanmadrid.forms.procesos.contables;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlAmortizacionContable;

//@SuppressWarnings("unchecked")
public class AmortizacionContableForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	
	private String idOper;
	private List<SqlAmortizacionContable> listAmortizacion;

	public void setId_oper(String idOper) {
		this.idOper = idOper;
	}

	public String getId_oper() {
		return idOper;
	}

	public void setListAmortizacion(List<SqlAmortizacionContable> listAmortizacion) {
		this.listAmortizacion = listAmortizacion;
	}

	public List<SqlAmortizacionContable> getListAmortizacion() {
		return listAmortizacion;
	}
}
