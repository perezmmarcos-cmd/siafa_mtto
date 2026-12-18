package finanmadrid.forms.procesos.cierre;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.VwBitacora;

//@SuppressWarnings("unchecked")
public class ProcesoCierreForm extends BaseForm implements ValueObject
{
	private static final long serialVersionUID = 1L;

	private String op;
	private String lblPerCont;
	private String idProceso;
	private String msg;
	
	private List<VwBitacora> lstProcesos;

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getLblPerCont() {
		return lblPerCont;
	}

	public void setLblPerCont(String lblPerCont) {
		this.lblPerCont = lblPerCont;
	}

	public String getIdProceso() {
		return idProceso;
	}

	public void setIdProceso(String idProceso) {
		this.idProceso = idProceso;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public List<VwBitacora> getLstProcesos() {
		return lstProcesos;
	}

	public void setLstProcesos(List<VwBitacora> lstProcesos) {
		this.lstProcesos = lstProcesos;
	}	
}
