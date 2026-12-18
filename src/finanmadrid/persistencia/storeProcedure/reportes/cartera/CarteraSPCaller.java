package finanmadrid.persistencia.storeProcedure.reportes.cartera;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class CarteraSPCaller extends SPCaller{
	private static final String SP = "sp_materializa_vista";
	private String vista;
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public CarteraSPCaller(String vista) throws FinanMadridException {
		super();	
	   this.vista=vista;					
	}

	/**
	 * 
	 */
	@Override
	
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call "+SP+"(?)}");
	}
	/**
	 * 
	 */
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setString(1, vista);
	}
	/**
	 * 
	 */
	@Override
	public void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {		
	}
	/**
	 * 
	 */
	@Override
	public Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {			
		return null;
	}
}
