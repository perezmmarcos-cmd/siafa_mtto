package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;

public class DepositarioBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Prospecto access;
	private PersonaBean depositario;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public PersonaBean getDepositario() {
		return depositario;
	}
	public void setDepositario(PersonaBean depositario) {
		this.depositario = depositario;
	}
}
