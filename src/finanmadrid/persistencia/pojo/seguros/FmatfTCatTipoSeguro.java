package finanmadrid.persistencia.pojo.seguros;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatTipoSeguro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatTipoSeguro implements java.io.Serializable {

	private static final long serialVersionUID = 4807110913498617841L;
	
	// Fields

	private Long idTipoSeguro;
	private String descripcion;
	private Set fmatfTCotizacionSeguros = new HashSet(0);
	private Set fmatfTPolizaSeguroses = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatTipoSeguro() {
	}

	/** minimal constructor */
	public FmatfTCatTipoSeguro(Long idTipoSeguro) {
		this.idTipoSeguro = idTipoSeguro;
	}

	/** full constructor */
	public FmatfTCatTipoSeguro(Long idTipoSeguro, String descripcion,
			Set fmatfTCotizacionSeguros, Set fmatfTPolizaSeguroses) {
		this.idTipoSeguro = idTipoSeguro;
		this.descripcion = descripcion;
		this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
		this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
	}

	// Property accessors

	public Long getIdTipoSeguro() {
		return this.idTipoSeguro;
	}

	public void setIdTipoSeguro(Long idTipoSeguro) {
		this.idTipoSeguro = idTipoSeguro;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set getFmatfTCotizacionSeguros() {
		return this.fmatfTCotizacionSeguros;
	}

	public void setFmatfTCotizacionSeguros(Set fmatfTCotizacionSeguros) {
		this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
	}

	public Set getFmatfTPolizaSeguroses() {
		return this.fmatfTPolizaSeguroses;
	}

	public void setFmatfTPolizaSeguroses(Set fmatfTPolizaSeguroses) {
		this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
	}

}