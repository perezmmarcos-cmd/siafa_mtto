package finanmadrid.persistencia.pojo;

import java.util.ArrayList;
import java.util.List;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class SqlMenus implements java.io.Serializable {
	
	private Long cveObjeto;
	private Long cvePantalla;
	private String descripcion;
	private String link;
	private String target;
	private String image;
	private Long pantallaAnt;
	private String seleccionado;

	
	private List<SqlMenus> subMenu = new ArrayList<SqlMenus>();
	
	public SqlMenus() {
	}

	public Long getCveObjeto() {
		return cveObjeto;
	}

	public void setCveObjeto(Long cveObjeto) {
		this.cveObjeto = cveObjeto;
	}

	public Long getCvePantalla() {
		return cvePantalla;
	}

	public void setCvePantalla(Long cvePantalla) {
		this.cvePantalla = cvePantalla;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public Long getPantallaAnt() {
		return pantallaAnt;
	}

	public void setPantallaAnt(Long pantallaAnt) {
		this.pantallaAnt = pantallaAnt;
	}

	public List<SqlMenus> getSubMenu() {
		return subMenu;
	}

	public void setSubMenu(List<SqlMenus> subMenu) {
		this.subMenu = subMenu;
	}

	public String getTarget() {
		return target;
	}

	public void setTarget(String target) {
		this.target = target;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public String getSeleccionado() {
		return seleccionado;
	}

	public void setSeleccionado(String seleccionado) {
		this.seleccionado = seleccionado;
	}
	
}
