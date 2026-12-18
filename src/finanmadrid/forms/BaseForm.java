package finanmadrid.forms;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;

import finanmadrid.beans.menu.PantallaBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlMenus;

/**
 * 
 * @author amarroqu
 */
@SuppressWarnings("serial")
public class BaseForm extends ActionForm {
	
	private CatUsuarios user;
	private Set<CatPerfiles> perfilesUser;
	
	private String op;
	private String subOp;
	private String forward = SiafaConstantes.EXITO;
	private String action;
	private ActionMessages mensajes = new ActionMessages();
	private ActionErrors errores = new ActionErrors();
	private String titulo;
	
	private List<SqlMenus> menu = new ArrayList<SqlMenus>(); 
	
	private Long cvePantalla;
	private Long cveSubPantalla;
	private String nombreSubPantalla;
	private Long cvePantallaActiva;
	private String nombrePantallaActiva;
	private PantallaBean pantallaBean = new PantallaBean();

	private Long idEntidad;
	
	public void reset() {
		user = null;
		op = null;
		action = null;
		forward = null;
		mensajes = null;
		perfilesUser = null;
		cvePantalla = null;
	}

	public String getForward() {
		return forward;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public void setForward(String forward) {
		this.forward = forward;
	}

	public CatUsuarios getUser() {
		return user;
	}

	public void setUser(CatUsuarios user) {
		this.user = user;
	}

	public Set<CatPerfiles> getPerfilesUser() {
		return perfilesUser;
	}

	public void setPerfilesUser(Set<CatPerfiles> perfilesUser) {
		this.perfilesUser = perfilesUser;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getSubOp() {
		return subOp;
	}

	public void setSubOp(String subOp) {
		this.subOp = subOp;
	}

	public void addMessage(String key) {
		getMensajes();
		mensajes.add(ActionMessages.GLOBAL_MESSAGE, new ActionMessage(key));
	}

	public ActionMessages getMensajes() {
		if (mensajes == null) {
			mensajes = new ActionMessages();
		}
		return mensajes;
	}

	public ActionErrors getErrores() {
		if (errores == null) {
			errores = new ActionErrors();
		}
		return errores;
	}

	public void setErrores(ActionErrors errores) {
		this.errores = errores;
	}

	public void setMensajes(ActionMessages mensajes) {
		this.mensajes = mensajes;
	}

	public Long getIdUsr() {
		if (user == null)
			return null;
		return user.getIdUsuario();
	}

	public String getUsr() {
		if (user == null || user.getUsuario() == null)
			return "";
		return user.getUsuario();
	}

	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		
		this.titulo = titulo;
	}
	
	public Long getCvePantalla() {
		return cvePantalla;
	}

	public void setCvePantalla(Long cvePantalla) {
		this.cvePantalla = cvePantalla;
	}

	public PantallaBean getPantallaBean() {
		return pantallaBean;
	}

	public void setPantallaBean(PantallaBean pantallaBean) {
		this.pantallaBean = pantallaBean;
	}

	public List<SqlMenus> getMenu() {
		return menu;
	}

	public void setMenu(List<SqlMenus> menu) {
		this.menu = menu;
	}

	public Long getCveSubPantalla() {
		return cveSubPantalla;
	}

	public void setCveSubPantalla(Long cveSubPantalla) {
		this.cveSubPantalla = cveSubPantalla;
	}

	public Long getCvePantallaActiva() {
		return cvePantallaActiva;
	}

	public void setCvePantallaActiva(Long cvePantallaActiva) {
		this.cvePantallaActiva = cvePantallaActiva;
	}

	public Long getIdEntidad() {
		return idEntidad;
	}

	public void setIdEntidad(Long idEntidad) {
		this.idEntidad = idEntidad;
	}

	public String getNombreSubPantalla() {
		return nombreSubPantalla;
	}

	public void setNombreSubPantalla(String nombreSubPantalla) {
		this.nombreSubPantalla = nombreSubPantalla;
	}

	public String getNombrePantallaActiva() {
		return nombrePantallaActiva;
	}

	public void setNombrePantallaActiva(String nombrePantallaActiva) {
		this.nombrePantallaActiva = nombrePantallaActiva;
	}

}
