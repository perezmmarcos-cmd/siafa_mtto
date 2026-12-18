package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlRptPagoComisionistasDetalleId implements Serializable {
	private static final long serialVersionUID = 3581420969220164968L;

	private Long contrato;
	private Long referencia;
	private Date fechaPago;
	
	
	public SqlRptPagoComisionistasDetalleId() {
		super();
	}

	public SqlRptPagoComisionistasDetalleId(Long contrato, Long referencia) {
		super();
		this.contrato = contrato;
		this.referencia = referencia;
	}

	public SqlRptPagoComisionistasDetalleId(Long contrato, Long referencia, Date fechaPago) {
		super();
		this.contrato = contrato;
		this.referencia = referencia;
		this.fechaPago = fechaPago;
	}

	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}

	public Long getReferencia() {
		return referencia;
	}

	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}

	public Date getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}
	
}
