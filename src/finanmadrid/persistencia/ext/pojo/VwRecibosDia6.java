package finanmadrid.persistencia.ext.pojo;

/**
 * VwRecibosDia6 entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VwRecibosDia6 implements java.io.Serializable {

	private Double montoVencido;
	private Double montoVigente;
	private Double interes;
	private Double iva;
	// Fields

	private VwRecibosDia6Id id;

	// Constructors

	/** default constructor */
	public VwRecibosDia6() {
	}

	/** full constructor */
	public VwRecibosDia6(VwRecibosDia6Id id) {
		this.id = id;
	}

	// Property accessors

	public VwRecibosDia6Id getId() {
		return this.id;
	}

	public void setId(VwRecibosDia6Id id) {
		this.id = id;
	}

	public Double getMontoVencido() {
		return montoVencido;
	}

	public void setMontoVencido(Double montoVencido) {
		this.montoVencido = montoVencido;
	}

	public Double getMontoVigente() {
		return montoVigente;
	}

	public void setMontoVigente(Double montoVigente) {
		this.montoVigente = montoVigente;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return iva;
	}

	public VwRecibosDia6(Double montoVencido, Double montoVigente,
			Double interes, Double iva, VwRecibosDia6Id id) {
		super();
		this.montoVencido = montoVencido;
		this.montoVigente = montoVigente;
		this.interes = interes;
		this.iva = iva;
		this.id = id;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

}