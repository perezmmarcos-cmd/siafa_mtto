package finanmadrid.beans.procesos;

import java.util.List;

import finanmadrid.persistencia.pojo.CatStatusRecibo;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;

public class ProvisionBean extends ContaProcesoBean
{
	private CatStatusRecibo status;
	private List<SqlProvisionIntereses> provisiones;
	
	public CatStatusRecibo getStatus() {
		return status;
	}
	public void setStatus(CatStatusRecibo status) {
		this.status = status;
	}
	public List<SqlProvisionIntereses> getProvisiones() {
		return provisiones;
	}
	public void setProvisiones(List<SqlProvisionIntereses> provisiones) {
		this.provisiones = provisiones;
	}
}
