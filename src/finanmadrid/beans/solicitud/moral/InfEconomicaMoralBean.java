package finanmadrid.beans.solicitud.moral;

import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.Prospecto;

public class InfEconomicaMoralBean 
{
	private Prospecto access;
	private InfEconomicaMoral infEconimicaMoral;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public InfEconomicaMoral getInfEconimicaMoral() {
		return infEconimicaMoral;
	}
	public void setInfEconimicaMoral(InfEconomicaMoral infEconimicaMoral) {
		this.infEconimicaMoral = infEconimicaMoral;
	}
}
