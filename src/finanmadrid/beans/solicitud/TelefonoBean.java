package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Telefonos;

public class TelefonoBean implements ValueObject {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Telefonos telefono = null;
	private Prospecto access = null;
	private int status = 1; //1 store 0 erase
	private boolean saved = false;
	
	public Telefonos getTelefono() {
		if (telefono == null){
			telefono = new Telefonos();
		}
		return telefono;
	}
	public void setTelefono(Telefonos telefono) {
		this.telefono = telefono;
	}
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public boolean isSaved() {
		return saved;
	}
	public void setSaved(boolean saved) {
		this.saved = saved;
	}

}
