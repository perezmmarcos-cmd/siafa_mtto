package finanmadrid.persistencia.pojo.amortizacion;

import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlReciboDetalleProvision extends SqlReciboDetalle {

	private static final long serialVersionUID = 8418009796942487204L;
	
	private Double provision; 

	public SqlReciboDetalleProvision() {
	}

	public SqlReciboDetalleProvision(Long idOper, Long numeroRecibo, Long idAccesorio) {
		super(idOper, numeroRecibo, idAccesorio);
	}

	public SqlReciboDetalleProvision(Long idOper, Long numeroRecibo, Long idAccesorio, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva,
			Double mensualidad, Double provision) {
		super(idOper, numeroRecibo, idAccesorio, fechaInicio, fechaFin, insoluto, capital, interes, iva, mensualidad);
		this.provision = provision;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public Double getProvision() {
		return provision;
	}

	public void setProvision(Double provision) {
		this.provision = provision;
	}

}
