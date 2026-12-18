package finanmadrid.forms;

import org.apache.struts.action.ActionMessages;
import org.apache.struts.validator.ValidatorForm;

import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * 
 * @author amarroqu
 */
public class SiafaBaseForm extends ValidatorForm {
	
	private static final long serialVersionUID = 1L;
	
	private CatUsuarios user;
	private String op;
	private String forward;
	private ActionMessages mensajes;
	
	public void reset(){
		user = null;
		op= null;
		forward = null;
		mensajes = null;
	}
	
	public ActionMessages getMensajes() {
		if (mensajes == null){
			mensajes = new ActionMessages();
		}
		return mensajes;
	}
	public void setMensajes(ActionMessages mensajes) {
		this.mensajes = mensajes;
	}
	public CatUsuarios getUser() {
		return user;
	}
	public void setUser(CatUsuarios user) {
		this.user = user;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public String getForward() {
		return forward;
	}
	public void setForward(String forward) {
		this.forward = forward;
	}
}
