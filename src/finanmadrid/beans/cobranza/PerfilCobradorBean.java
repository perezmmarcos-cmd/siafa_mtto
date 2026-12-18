package finanmadrid.beans.cobranza;

import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

public class PerfilCobradorBean 
{
	private Cobradores cobrador;
	private RelUsuarioPerfiles perfil;
	
	public Cobradores getCobrador() {
		return cobrador;
	}
	public void setCobrador(Cobradores cobrador) {
		this.cobrador = cobrador;
	}
	public RelUsuarioPerfiles getPerfil() {
		return perfil;
	}
	public void setPerfil(RelUsuarioPerfiles perfil) {
		this.perfil = perfil;
	}
	
}
