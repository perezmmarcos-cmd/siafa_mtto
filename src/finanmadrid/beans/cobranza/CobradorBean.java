package finanmadrid.beans.cobranza;

import finanmadrid.persistencia.pojo.Cobradores;

public class CobradorBean 
{
	private Cobradores cobrador;
	private Long asignadas;
	
	public Cobradores getCobrador() {
		return cobrador;
	}
	public void setCobrador(Cobradores cobrador) {
		this.cobrador = cobrador;
	}
	public Long getAsignadas() {
		return asignadas;
	}
	public void setAsignadas(Long asignadas) {
		this.asignadas = asignadas;
	}
}
