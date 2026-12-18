package finanmadrid.persistencia.pojo.pucBuc.creditos;

import java.util.List;

public class Credito implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4284800284465172111L;
	
	
	List <InformacionCredito> informacionCreditos;
	/**
	 * 
	 */


	public List<InformacionCredito> getInformacionCreditos() {
		return informacionCreditos;
	}


	public void setInformacionCreditos(List<InformacionCredito> informacionCreditos) {
		this.informacionCreditos = informacionCreditos;
	}
	
	
}