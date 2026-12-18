package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatFormasPago entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatFormasPago implements java.io.Serializable {

	// Fields

	private Long idFormaPago;
	private String descripcion;
	private Set<PagoComisiones> pagoComisioneses = new HashSet<PagoComisiones>(0);

	// Constructors

	/** default constructor */
	public CatFormasPago() {
	}

	public CatFormasPago(Long idFormaPago) {
		this.idFormaPago = idFormaPago;
	}
	
	/** minimal constructor */
	public CatFormasPago(Long idFormaPago, String descripcion) {
		this.idFormaPago = idFormaPago;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public CatFormasPago(Long idFormaPago, String descripcion,
			Set<PagoComisiones> pagoComisioneses) {
		this.idFormaPago = idFormaPago;
		this.descripcion = descripcion;
		this.pagoComisioneses = pagoComisioneses;
	}

	// Property accessors

	public Long getIdFormaPago() {
		return this.idFormaPago;
	}

	public void setIdFormaPago(Long idFormaPago) {
		this.idFormaPago = idFormaPago;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<PagoComisiones> getPagoComisioneses() {
		return this.pagoComisioneses;
	}

	public void setPagoComisioneses(Set<PagoComisiones> pagoComisioneses) {
		this.pagoComisioneses = pagoComisioneses;
	}

}