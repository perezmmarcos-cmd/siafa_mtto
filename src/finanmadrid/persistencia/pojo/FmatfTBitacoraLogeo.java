package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTBitacoraLogeo implements Serializable{

	private Long 				 idBitacoraLogeo;
	private Long 				 controlConteo;
	private FmatfTCatAccesoLogeo fmatfTCatAccesoLogeo;
	private CatUsuarios 		 catUsuarios;
	private Date                 fecha;
	private Date				 fechaUltimoAcceso;
	private Date				 fechaCambioPassword;
	private FmatfTCatPrimeraVezLogeo fmatfTCatPrimeraVezLogeo;
	private Long                     controlSesiones;
	private Long 					 controlPantallasPassword;	
	private Date                     fechaUltimaSesion;
	private FmatfTCatTipoSesion      fmatfTCatTipoSesion;
	
	public FmatfTBitacoraLogeo() {
	}
	
	public FmatfTBitacoraLogeo(Long idBitacoraLogeo) {
		super();
		this.idBitacoraLogeo = idBitacoraLogeo;
	}
		
	public FmatfTBitacoraLogeo(Long idBitacoraLogeo, Long controlConteo,
			FmatfTCatAccesoLogeo fmatfTCatAccesoLogeo, CatUsuarios catUsuarios,
			Date fecha, Date fechaUltimoAcceso, Date fechaCambioPassword, FmatfTCatPrimeraVezLogeo fmatfTCatPrimeraVezLogeo) {
		super();
		this.idBitacoraLogeo = idBitacoraLogeo;
		this.controlConteo = controlConteo;
		this.fmatfTCatAccesoLogeo = fmatfTCatAccesoLogeo;
		this.catUsuarios = catUsuarios;
		this.fecha = fecha;
		this.fechaUltimoAcceso =fechaUltimoAcceso ;
		this.fechaCambioPassword = fechaCambioPassword;
		this.fmatfTCatPrimeraVezLogeo = fmatfTCatPrimeraVezLogeo;
	}
	
	public Date getFechaUltimaSesion() {
		return fechaUltimaSesion;
	}

	public void setFechaUltimaSesion(Date fechaUltimaSesion) {
		this.fechaUltimaSesion = fechaUltimaSesion;
	}

	public FmatfTCatTipoSesion getFmatfTCatTipoSesion() {
		return fmatfTCatTipoSesion;
	}

	public void setFmatfTCatTipoSesion(FmatfTCatTipoSesion fmatfTCatTipoSesion) {
		this.fmatfTCatTipoSesion = fmatfTCatTipoSesion;
	}

	public Long getControlPantallasPassword() {
		return controlPantallasPassword;
	}

	public void setControlPantallasPassword(Long controlPantallasPassword) {
		this.controlPantallasPassword = controlPantallasPassword;
	}

	public Date getFechaUltimoAcceso() {
		return fechaUltimoAcceso;
	}

	public void setFechaUltimoAcceso(Date fechaUltimoAcceso) {
		this.fechaUltimoAcceso = fechaUltimoAcceso;
	}


	public Long getIdBitacoraLogeo() {
		return idBitacoraLogeo;
	}
	public void setIdBitacoraLogeo(Long idBitacoraLogeo) {
		this.idBitacoraLogeo = idBitacoraLogeo;
	}
	public Long getControlConteo() {
		return controlConteo;
	}
	public void setControlConteo(Long controlConteo) {
		this.controlConteo = controlConteo;
	}
	public FmatfTCatAccesoLogeo getFmatfTCatAccesoLogeo() {
		return fmatfTCatAccesoLogeo;
	}
	public void setFmatfTCatAccesoLogeo(FmatfTCatAccesoLogeo fmatfTCatAccesoLogeo) {
		this.fmatfTCatAccesoLogeo = fmatfTCatAccesoLogeo;
	}
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public FmatfTCatPrimeraVezLogeo getFmatfTCatPrimeraVezLogeo() {
		return fmatfTCatPrimeraVezLogeo;
	}
	public void setFmatfTCatPrimeraVezLogeo(FmatfTCatPrimeraVezLogeo fmatfTCatPrimeraVezLogeo) {
		this.fmatfTCatPrimeraVezLogeo = fmatfTCatPrimeraVezLogeo;
	}
	public Date getFechaCambioPassword() {
		return fechaCambioPassword;
	}
	public void setFechaCambioPassword(Date fechaCambioPassword) {
		this.fechaCambioPassword = fechaCambioPassword;
	}
	public Long getControlSesiones() {
		return controlSesiones;
	}
	public void setControlSesiones(Long controlSesiones) {
		this.controlSesiones = controlSesiones;
	}
		
}
