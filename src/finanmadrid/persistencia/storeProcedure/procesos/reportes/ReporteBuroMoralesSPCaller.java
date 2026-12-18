package finanmadrid.persistencia.storeProcedure.procesos.reportes;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.ReporteBuroMoralesIntf;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class ReporteBuroMoralesSPCaller extends SPCaller {
	private static final String SP = "FMATF_F_RPT_BURO_MEN_MOR";
	private Date fechaReporte = null;
	private List<ReporteBuroMoralesIntf> registros = new ArrayList<ReporteBuroMoralesIntf>();;

	public ReporteBuroMoralesSPCaller(Date fechaReporte) {
		super();
		this.fechaReporte = fechaReporte;
	}

	@Override
	public CallableStatement prepararLlamado(Connection connection)
			throws SQLException, FinanMadridException {
		return connection.prepareCall("{call " + ReporteBuroMoralesSPCaller.SP
				+ "(?)}");
	}

	@Override
	public void agregarParametrosEntrada(CallableStatement statement)
			throws SQLException, FinanMadridException {
		statement.setObject(0, fechaReporte);
	}

	@Override
	public void definirParametrosSalida(CallableStatement statement)
			throws SQLException, FinanMadridException {
		statement
				.registerOutParameter(1, oracle.jdbc.driver.OracleTypes.CURSOR);
	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement)
			throws SQLException, FinanMadridException {

		ReporteBuroMoralesIntf registro = new ReporteBuroMoralesIntf();

		ResultSet rs = (ResultSet) statement.getObject(1);
		ResultSetMetaData rsm = rs.getMetaData();
		int columnCount = rsm.getColumnCount();
		while (rs.next()) {
			for (int j = 0; j < columnCount; j++) {
				registro = (ReporteBuroMoralesIntf) rs.getObject(j + 1);
			}
			registros.add(registro);
		}
		return registros;
	}
	
	/**
	 * @return the registros
	 */
	public List<ReporteBuroMoralesIntf> getRegistros() {
		return registros;
	}

	/**
	 * @param registros the registros to set
	 */
	public void setRegistros(List<ReporteBuroMoralesIntf> registros) {
		this.registros = registros;
	}

}
