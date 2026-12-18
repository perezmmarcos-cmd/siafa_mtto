package finanmadrid.beans.catalogos;

import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

public class PerfilUserBean 
{
	private boolean persiste = true;
	private RelUsuarioPerfiles perfil;
	
	public boolean isPersiste() 
	{
		return persiste;
	}
	public void setPersiste(boolean persiste) {
		this.persiste = persiste;
	}
	public RelUsuarioPerfiles getPerfil() {
		return perfil;
	}
	public void setPerfil(RelUsuarioPerfiles perfil) {
		this.perfil = perfil;
	}
}
