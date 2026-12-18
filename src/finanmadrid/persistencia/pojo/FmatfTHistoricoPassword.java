package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatfTHistoricoPassword {
	
	private Long idHistoricoPassword;
	private CatUsuarios catUsuarios;
	private String password;
	private Date fechaVigencia;
	
	
	public Long getIdHistoricoPassword() {
		return idHistoricoPassword;
	}
	public void setIdHistoricoPassword(Long idHistoricoPassword) {
		this.idHistoricoPassword = idHistoricoPassword;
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
	public Date getFechaVigencia() {
		return fechaVigencia;
	}
	public void setFechaVigencia(Date fechaVigencia) {
		this.fechaVigencia = fechaVigencia;
	}
}
