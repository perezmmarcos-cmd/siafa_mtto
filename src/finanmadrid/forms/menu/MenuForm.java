package finanmadrid.forms.menu;

import hildebrando.framework.util.xml.PictureNode;

import java.util.List;
import java.util.Set;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.SqlMenus;

public class MenuForm extends BaseForm  {
	private static final long serialVersionUID = 1L;
	
	private String idScr;
	private List<SqlMenus> listaOpciones;
	private List<PictureNode> nodosList;
	private String perfil[];
	private CatPerfiles catPerfiles[];
	private Set<CatPerfiles> perfiles;
	private boolean limpiaSesiones = false;
	private boolean validaPopup = false;
	
	public boolean isValidaPopup() {
		return validaPopup;
	}

	public void setValidaPopup(boolean validaPopup) {
		this.validaPopup = validaPopup;
	}

	public boolean isLimpiaSesiones() {
		return limpiaSesiones;
	}

	public void setLimpiaSesiones(boolean limpiaSesiones) {
		this.limpiaSesiones = limpiaSesiones;
	}
	public String[] getPerfil() {
		return perfil;
	}

	public void setPerfil(String[] perfil) {
		this.perfil = perfil;
	}

	public List<PictureNode> getNodosList() {
		return nodosList;
	}

	public void setNodosList(List<PictureNode> nodosList) {
		this.nodosList = nodosList;
	}

	public List<SqlMenus> getListaOpciones() {
		return listaOpciones;
	}

	public void setListaOpciones(List<SqlMenus> listaOpciones) {
		this.listaOpciones = listaOpciones;
	}

	public CatPerfiles[] getCatPerfiles() {
		return catPerfiles;
	}

	public void setCatPerfiles(CatPerfiles[] catPerfiles) {
		this.catPerfiles = catPerfiles;
	}

	public String getIdScr() {
		return idScr;
	}

	public void setIdScr(String idScr) {
		this.idScr = idScr;
	}

	public Set<CatPerfiles> getPerfiles() {
		return perfiles;
	}

	public void setPerfiles(Set<CatPerfiles> perfiles) {
		this.perfiles = perfiles;
	}

}