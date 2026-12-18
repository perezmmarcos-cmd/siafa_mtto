package finanmadrid.beans.autorizaciones;

import finanmadrid.beans.PersonaBean;

public class PrescriptorBean extends PersonaBean{
	
	private String oficinaId;
	
	/**
     * Reinicia todos los atributos a su valor default
     */
	public void reset() {
		super.reset();
		oficinaId = null;
    }

	public String getOficinaId() {
		return oficinaId;
	}

	public void setOficinaId(String oficinaId) {
		this.oficinaId = oficinaId;
	}

}
