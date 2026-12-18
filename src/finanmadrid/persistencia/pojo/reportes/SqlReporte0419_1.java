package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class SqlReporte0419_1 implements Serializable {

	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */
	private static final long serialVersionUID = 529271109251136685L;

	private SqlReporte0419_1Id sqlReporteId;
	private String reservaAnterior;
	private String reserva;
	private String comparar;
	
	public SqlReporte0419_1() {
		super();
	}


	public SqlReporte0419_1(SqlReporte0419_1Id sqlReporteId, String reservaAnterior, String reserva, String comparar) {
		super();
		this.sqlReporteId = sqlReporteId;
		this.reservaAnterior = reservaAnterior;
		this.reserva = reserva;
		this.comparar = comparar;
	}

	public SqlReporte0419_1Id getSqlReporteId() {
		return sqlReporteId;
	}

	public void setSqlReporteId(SqlReporte0419_1Id sqlReporteId) {
		this.sqlReporteId = sqlReporteId;
	}

	public String getReserva() {
		return reserva;
	}

	public void setReserva(String reserva) {
		this.reserva = reserva;
	}

	public String getReservaAnterior() {
		return reservaAnterior;
	}

	public void setReservaAnterior(String reservaAnterior) {
		this.reservaAnterior = reservaAnterior;
	}

	public String getComparar() {
		return comparar;
	}

	public void setComparar(String comparar) {
		this.comparar = comparar;
	}
	
}
