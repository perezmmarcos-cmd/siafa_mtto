package finanmadrid.beans.solicitud.moral;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Prospecto;

public class InfJuridicaBean implements ValueObject{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private InfJuridica infJuridica;
	private Prospecto access;
	public InfJuridica getInfJuridica() {
		return infJuridica;
	}
	public void setInfJuridica(InfJuridica infJuridica) {
		this.infJuridica = infJuridica;
	}
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
}
