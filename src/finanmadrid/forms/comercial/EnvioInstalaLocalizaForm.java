package finanmadrid.forms.comercial;


import finanmadrid.forms.BaseForm;

/**
 * @author MPM
 * @version 1.0 12/02/2014
 *
 */
public class EnvioInstalaLocalizaForm extends BaseForm {

	private static final long serialVersionUID = 1L;
	private String msg;
	private String op;
	private String fechaCaptura; 
	private String fechaActual;
	
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public String getFechaCaptura() {
		return fechaCaptura;
	}
	public void setFechaCaptura(String fechaCaptura) {
		this.fechaCaptura = fechaCaptura;
	}
	public String getFechaActual() {
		return fechaActual;
	}
	public void setFechaActual(String fechaActual) {
		this.fechaActual = fechaActual;
	}	
	
		
}
