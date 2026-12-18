package finanmadrid.forms.consulta;

import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class AmortizacionForm extends ValidatorForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Operaciones oper;
	private VwClientesProspecto client;
	private String msg;
	private String fechaFirmaTxt;
	
	public String getFechaFirmaTxt() {
		return fechaFirmaTxt;
	}

	public void setFechaFirmaTxt(String fechaFirmaTxt) {
		this.fechaFirmaTxt = fechaFirmaTxt;
	}

	private List<SqlAmortizaciones> lstAmortiza;

	public Operaciones getOper() {
		return oper;
	}

	public void setOper(Operaciones oper) {
		this.oper = oper;
	}

	public VwClientesProspecto getClient() {
		return client;
	}

	public void setClient(VwClientesProspecto client) {
		this.client = client;
	}

	public List<SqlAmortizaciones> getLstAmortiza() {
		return lstAmortiza;
	}

	public void setLstAmortiza(List<SqlAmortizaciones> lstAmortiza) {
		this.lstAmortiza = lstAmortiza;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}		
}


