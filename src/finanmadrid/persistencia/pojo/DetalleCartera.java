package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * DetalleCartera entity. @author MyEclipse Persistence Tools
 */

public class DetalleCartera implements java.io.Serializable 
{
	private static final long serialVersionUID = 1L;

	public Object clone() {
        try 
        {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e.toString());
        }
    }

	private DetalleCarteraId id;
	private Cartera cartera;
	private Double monto;
	private Long impagados;
	private Date fechaVencimiento;
	private Set<RelDetalleCartera> relDetalleCarteras = new HashSet<RelDetalleCartera>(0);

	// Constructors

	/** default constructor */
	public DetalleCartera() {
	}

	/** minimal constructor */
	public DetalleCartera(DetalleCarteraId id, Cartera cartera) 
	{
		this.id = id;
		this.cartera = cartera;
	}

	/** full constructor */
	public DetalleCartera(DetalleCarteraId id,
			Cartera cartera,
			Double monto, Long impagados,
			Date fechaVencimiento, Set<RelDetalleCartera> relDetalleCarteras) {
		this.id = id;
		this.cartera = cartera;
		this.monto = monto;
		this.impagados = impagados;
		this.fechaVencimiento = fechaVencimiento;
		this.relDetalleCarteras = relDetalleCarteras;
	}

	// Property accessors

	public DetalleCartera(Long impagados) {
		this.impagados = impagados;
	}
	
	public DetalleCarteraId getId() {
		return this.id;
	}

	public void setId(DetalleCarteraId id) {
		this.id = id;
	}

	public Cartera getCartera() {
		return this.cartera;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public Double getMonto() {
		return this.monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public Long getImpagados() {
		return this.impagados;
	}

	public void setImpagados(Long impagados) {
		this.impagados = impagados;
	}

	public Date getFechaVencimiento() {
		return this.fechaVencimiento;
	}

	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public Set<RelDetalleCartera> getRelDetalleCarteras() {
		return this.relDetalleCarteras;
	}

	public void setRelDetalleCarteras(Set<RelDetalleCartera> relDetalleCarteras) {
		this.relDetalleCarteras = relDetalleCarteras;
	}

}