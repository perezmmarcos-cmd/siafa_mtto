package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class FmatFtBurosAutentFormaliza implements Serializable {
	
	private Long idAutentFormaliza;
	private CatFormaAutenticacion catFormaAutenticacion;
 	private CatEstatusAutenticacion catEstatusAutenticacion;
 	private Date fechaAutenticacion;
 	private String cadEnviada;
 	private String cadRecibida;
 	private String usuario;
 	private Long numControlBc;
 	
	public FmatFtBurosAutentFormaliza() {
		super();
	}
	
	

	public FmatFtBurosAutentFormaliza(Long idAutentFormaliza, CatFormaAutenticacion catFormaAutenticacion,
			CatEstatusAutenticacion catEstatusAutenticacion, Date fechaAutenticacion, String cadEnviada,
			String cadRecibida, String usuario, Long numControlBc) {
		super();
		this.idAutentFormaliza = idAutentFormaliza;
		this.catFormaAutenticacion = catFormaAutenticacion;
		this.catEstatusAutenticacion = catEstatusAutenticacion;
		this.fechaAutenticacion = fechaAutenticacion;
		this.cadEnviada = cadEnviada;
		this.cadRecibida = cadRecibida;
		this.usuario = usuario;
		this.numControlBc = numControlBc;
	}



	public CatFormaAutenticacion getCatFormaAutenticacion() {
		return catFormaAutenticacion;
	}
	public void setCatFormaAutenticacion(CatFormaAutenticacion catFormaAutenticacion) {
		this.catFormaAutenticacion = catFormaAutenticacion;
	}
	public CatEstatusAutenticacion getCatEstatusAutenticacion() {
		return catEstatusAutenticacion;
	}
	public void setCatEstatusAutenticacion(
			CatEstatusAutenticacion catEstatusAutenticacion) {
		this.catEstatusAutenticacion = catEstatusAutenticacion;
	}
	public Date getFechaAutenticacion() {
		return fechaAutenticacion;
	}
	public void setFechaAutenticacion(Date fechaAutenticacion) {
		this.fechaAutenticacion = fechaAutenticacion;
	}
	public String getCadEnviada() {
		return cadEnviada;
	}
	public void setCadEnviada(String cadEnviada) {
		this.cadEnviada = cadEnviada;
	}
	public String getCadRecibida() {
		return cadRecibida;
	}
	public void setCadRecibida(String cadRecibida) {
		this.cadRecibida = cadRecibida;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Long getNumControlBc() {
		return numControlBc;
	}
	public void setNumControlBc(Long numControlBc) {
		this.numControlBc = numControlBc;
	}
	public Long getIdAutentFormaliza() {
		return idAutentFormaliza;
	}
	public void setIdAutentFormaliza(Long idAutentFormaliza) {
		this.idAutentFormaliza = idAutentFormaliza;
	}
	
}
