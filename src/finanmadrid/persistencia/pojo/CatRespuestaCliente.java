package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatRespuestaCliente entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatRespuestaCliente implements java.io.Serializable {

	// Fields

	private Short idRespCliente;
	private String descripcion;
	private String estatusConcepto;
	private Set<AccionesCobranza> accionesCobranzas = new HashSet<AccionesCobranza>(0);

	// Constructors

	/** default constructor */
	public CatRespuestaCliente() {
	}

	/** minimal constructor */
	public CatRespuestaCliente(Short idRespCliente) {
		this.idRespCliente = idRespCliente;
	}

	public CatRespuestaCliente(Short idRespCliente, String descripcion,
			String estatusConcepto, Set<AccionesCobranza> accionesCobranzas) {
		super();
		this.idRespCliente = idRespCliente;
		this.descripcion = descripcion;
		this.estatusConcepto = estatusConcepto;
		this.accionesCobranzas = accionesCobranzas;
	}

	/** full constructor */
	public CatRespuestaCliente(Short idRespCliente, String descripcion,
			Set<AccionesCobranza> accionesCobranzas) {
		this.idRespCliente = idRespCliente;
		this.descripcion = descripcion;
		this.accionesCobranzas = accionesCobranzas;
	}

	// Property accessors

	public Short getIdRespCliente() {
		return this.idRespCliente;
	}

	public void setIdRespCliente(Short idRespCliente) {
		this.idRespCliente = idRespCliente;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<AccionesCobranza> getAccionesCobranzas() {
		return this.accionesCobranzas;
	}

	public void setAccionesCobranzas(Set<AccionesCobranza> accionesCobranzas) {
		this.accionesCobranzas = accionesCobranzas;
	}

	public String getEstatusConcepto() {
		return estatusConcepto;
	}

	public void setEstatusConcepto(String estatusConcepto) {
		this.estatusConcepto = estatusConcepto;
	}
	
}