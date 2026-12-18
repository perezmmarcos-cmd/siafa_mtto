package finanmadrid.beans.cliente;

import finanmadrid.beans.PersonaBean;

public class ClienteBean extends PersonaBean {
	private Long tipoPersona;
	private Long cveParentesco;
	
	/**
     * Reinicia todos los atributos a su valor default
     */
	public void reset(){
		super.reset();
		tipoPersona = null;		
    }
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipo) {
		this.tipoPersona = tipo;
	}
	public Long getCveParentesco() {
		return cveParentesco;
	}
	public void setCveParentesco(Long cveParentesco) {
		this.cveParentesco = cveParentesco;
	}
	
}
