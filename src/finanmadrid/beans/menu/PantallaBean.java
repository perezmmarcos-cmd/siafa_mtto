package finanmadrid.beans.menu;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.SqlMenus;

/**
 * Objeto utilizado para almacenar en sesion datos de una pantalla.
 * 
 * @author AMARROQUIN
 * 
 */
public class PantallaBean {

	private Long clave;
	private String titulo;
	private List<SqlMenus> menu = new ArrayList<SqlMenus>();
	private List<SqlMenus> submenu = new ArrayList<SqlMenus>();

	public Long getClave() {
		return clave;
	}

	public void setClave(Long clave) {
		this.clave = clave;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public List<SqlMenus> getMenu() {
		return menu;
	}

	public void setMenu(List<SqlMenus> menu) {
		this.menu = menu;
	}

	public List<SqlMenus> getSubmenu() {
		return submenu;
	}

	public void setSubmenu(List<SqlMenus> submenu) {
		this.submenu = submenu;
	}

}
