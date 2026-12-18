package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class SqlReporte0419_6 implements Serializable {

	/**
	 * 
	 * @author MCHAVEZ
	 * 
	 */
	private static final long serialVersionUID = 529271109251136685L;

	private SqlReporte0419_6Id sqlReporteId;
	private String reserva;

	public SqlReporte0419_6() {
		super();
	}

	public SqlReporte0419_6(SqlReporte0419_6Id sqlReporteId, String reserva) {
		super();
		this.sqlReporteId = sqlReporteId;
		this.reserva = reserva;
	}

	public SqlReporte0419_6Id getSqlReporteId() {
		return sqlReporteId;
	}

	public void setSqlReporteId(SqlReporte0419_6Id sqlReporteId) {
		this.sqlReporteId = sqlReporteId;
	}


	public String getReserva() {
		return reserva;
	}

	public void setReserva(String reserva) {
		this.reserva = reserva;
	}

}
