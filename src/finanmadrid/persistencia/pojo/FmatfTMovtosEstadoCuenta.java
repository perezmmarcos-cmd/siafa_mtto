package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTMvtosEstadoCuenta entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTMovtosEstadoCuenta implements java.io.Serializable {

	// Fields

	private Byte idMvtoEstadoCuenta;
	private String descripcion;
	private Set<FmatfTEstadoCuenta> fmatfTEstadoCuentas = new HashSet<FmatfTEstadoCuenta>(0);

	public FmatfTMovtosEstadoCuenta() {
		super();
	}
	
	public FmatfTMovtosEstadoCuenta(Byte idMvtoEstadoCuenta) {
		super();
		this.idMvtoEstadoCuenta = idMvtoEstadoCuenta;
	}

	public FmatfTMovtosEstadoCuenta(Byte idMvtoEstadoCuenta,
			String descripcion, Set<FmatfTEstadoCuenta> fmatfTEstadoCuentas) {
		super();
		this.idMvtoEstadoCuenta = idMvtoEstadoCuenta;
		this.descripcion = descripcion;
		this.fmatfTEstadoCuentas = fmatfTEstadoCuentas;
	}
	
	// Property accessors

	public Byte getIdMvtoEstadoCuenta() {
		return this.idMvtoEstadoCuenta;
	}

	public void setIdMvtoEstadoCuenta(Byte idMvtoEstadoCuenta) {
		this.idMvtoEstadoCuenta = idMvtoEstadoCuenta;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTEstadoCuenta> getFmatfTEstadoCuentas() {
		return this.fmatfTEstadoCuentas;
	}

	public void setFmatfTEstadoCuentas(Set<FmatfTEstadoCuenta> fmatfTEstadoCuentas) {
		this.fmatfTEstadoCuentas = fmatfTEstadoCuentas;
	}



}