package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTCredencialesPucBuc implements java.io.Serializable, Cloneable {

	private Long idCredencialesPucBuc;
	private CatUsuarios catUsuarios;
	private String password;
	private String usuario;
	private Date fecha;
	

	/** default constructor */
	public FmatfTCredencialesPucBuc() {
	}


	public FmatfTCredencialesPucBuc(Long idCredencialesPucBuc,
			CatUsuarios catUsuarios, String password, String usuario, Date fecha) {
		super();
		this.idCredencialesPucBuc = idCredencialesPucBuc;
		this.catUsuarios = catUsuarios;
		this.password = password;
		this.usuario = usuario;
		this.fecha = fecha;
	}


	public Long getIdCredencialesPucBuc() {
		return idCredencialesPucBuc;
	}


	public void setIdCredencialesPucBuc(Long idCredencialesPucBuc) {
		this.idCredencialesPucBuc = idCredencialesPucBuc;
	}


	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}


	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getUsuario() {
		return usuario;
	}


	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}


	public Date getFecha() {
		return fecha;
	}


	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	

}