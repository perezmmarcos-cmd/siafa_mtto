package finanmadrid.beans.autorizaciones;

import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;

/**
 * 
 * @author amarroqu
 *
 */
public class AccionistaBean {
	private static final long serialVersionUID = 1L;
	
	private Fisicas personaFisica;
	private FmatfTProspectosAccionistas accionista;
	
	public void reset(){
		personaFisica =null;
		accionista = null;
	}
	public Fisicas getPersonaFisica() {
		return personaFisica;
	}
	public void setPersonaFisica(Fisicas personaFisica) {
		this.personaFisica = personaFisica;
	}
	public FmatfTProspectosAccionistas getAccionista() {
		return accionista;
	}
	public void setAccionista(FmatfTProspectosAccionistas accionista) {
		this.accionista = accionista;
	}
	
	
}
