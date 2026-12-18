package finanmadrid.persistencia.storeProcedure.pld;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class TransactionPldOmniSPCaller extends SPCaller {
	private static final String SP = "P_Get_Contr_Pagos_Consec";
	private String fechaInicial;
	private String fechaFinal;

	public TransactionPldOmniSPCaller(String fechaInicial, String fechaFinal) {
		super();
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}
	
	@Override
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call "+ SP +"(?,?)}");
	}
	
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setString(1, fechaInicial);
		statement.setString(2, fechaFinal);
	}

	@Override
	public void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		return null;
	}

	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

}
