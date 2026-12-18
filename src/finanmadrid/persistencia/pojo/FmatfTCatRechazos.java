package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatRechazos entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatRechazos implements java.io.Serializable {

	// Fields

	private Long idRechazo;
	private FmatfTCatAreasFmm fmatfTCatAreasFmm;
	private String descripcion;
	private Set<FmatfTBitacoraFormatopago> fmatfTBitacoraFormatopagos = new HashSet<FmatfTBitacoraFormatopago>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatRechazos() {
	}
	
	public FmatfTCatRechazos(Long idRechazo) {
		super();
		this.idRechazo = idRechazo;
	}


	public FmatfTCatRechazos(Long idRechazo, String descripcion) {
		super();
		this.idRechazo = idRechazo;
		this.descripcion = descripcion;
	}


	/** full constructor */
	public FmatfTCatRechazos(FmatfTCatAreasFmm fmatfTCatAreasFmm,
			String descripcion, Set fmatfTBitacoraFormatopagos) {
		this.fmatfTCatAreasFmm = fmatfTCatAreasFmm;
		this.descripcion = descripcion;
		this.fmatfTBitacoraFormatopagos = fmatfTBitacoraFormatopagos;
	}

	// Property accessors

	public Long getIdRechazo() {
		return this.idRechazo;
	}

	public void setIdRechazo(Long idRechazo) {
		this.idRechazo = idRechazo;
	}

	public FmatfTCatAreasFmm getFmatfTCatAreasFmm() {
		return this.fmatfTCatAreasFmm;
	}

	public void setFmatfTCatAreasFmm(FmatfTCatAreasFmm fmatfTCatAreasFmm) {
		this.fmatfTCatAreasFmm = fmatfTCatAreasFmm;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set getFmatfTBitacoraFormatopagos() {
		return this.fmatfTBitacoraFormatopagos;
	}

	public void setFmatfTBitacoraFormatopagos(Set fmatfTBitacoraFormatopagos) {
		this.fmatfTBitacoraFormatopagos = fmatfTBitacoraFormatopagos;
	}

}