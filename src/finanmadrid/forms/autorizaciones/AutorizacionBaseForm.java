package finanmadrid.forms.autorizaciones;

import java.util.Set;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;

/**
 * 
 * @author amarroqu
 */
public class AutorizacionBaseForm extends BaseForm {
	private static final long serialVersionUID = 2908558261048523427L;
	
	private Set<CatPerfiles> perfilesUser;
	private int diasVigenciaPwdBuro;
	private int solicitudesIngresadas;
	private int solicitudesConsiderar;
	private boolean paginaInicio;
	

	public Set<CatPerfiles> getPerfilesUser() {
		return perfilesUser;
	}
	public void setPerfilesUser(Set<CatPerfiles> perfilesUser) {
		this.perfilesUser = perfilesUser;
	}
	public int getDiasVigenciaPwdBuro() {
		return diasVigenciaPwdBuro;
	}
	public void setDiasVigenciaPwdBuro(int diasVigenciaPwdBuro) {
		this.diasVigenciaPwdBuro = diasVigenciaPwdBuro;
	}
	public int getSolicitudesIngresadas() {
		return solicitudesIngresadas;
	}
	public void setSolicitudesIngresadas(int solicitudesIngresadas) {
		this.solicitudesIngresadas = solicitudesIngresadas;
	}
	public int getSolicitudesConsiderar() {
		return solicitudesConsiderar;
	}
	public void setSolicitudesConsiderar(int solicitudesConsiderar) {
		this.solicitudesConsiderar = solicitudesConsiderar;
	}
	public boolean getPaginaInicio() {
		return paginaInicio;
	}
	public void setPaginaInicio(boolean paginaInicio) {
		this.paginaInicio = paginaInicio;
	}
	
}
