package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlPagoExtraordinario implements Serializable {

	private static final long serialVersionUID = -6869081127870862606L;

	private Long id;
	private Date fechaPago;
	private Double monto;
	
	public SqlPagoExtraordinario() {
		super();
	}

	public SqlPagoExtraordinario(Long id, Date fechaPago, Double monto) {
		super();
		this.id = id;
		this.fechaPago = fechaPago;
		this.monto = monto;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

}
