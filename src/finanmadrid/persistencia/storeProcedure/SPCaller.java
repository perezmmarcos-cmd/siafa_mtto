package finanmadrid.persistencia.storeProcedure;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import org.hibernate.Session;

import finanmadrid.exceptions.FinanMadridException;

/**
 * Clase abstracta que estructura un ejecutator espeficico de un procedimiento almacenado.
 * 
 * @author amarroqu
 */
public abstract class SPCaller {

	/**
	 * Regresa un Query, método principal que construye la consulta del total de registros.
	 * 
	 * @param session
	 * @return
	 * @throws SQLException 
	 */
	public void construirSPCaller(Session session) throws SQLException, FinanMadridException {
		Connection connection = session.connection();
		CallableStatement statement = prepararLlamado(connection);
		agregarParametrosEntrada(statement);
		definirParametrosSalida(statement);
		statement.execute();
		obtenerParametrosSalida(statement);
	}

	/**
	 * 
	 * @param connection
	 * @return
	 * @throws SQLException
	 */
	public abstract CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException;
	
	/**
	 * 
	 * @param statement
	 * @throws SQLException
	 */
	public abstract void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException;
	
	/**
	 * 
	 * @param statement
	 * @throws SQLException
	 */
	public abstract void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException ;
	
	/**
	 * 
	 * @param statement
	 * @throws SQLException
	 */
	public abstract Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException ;
}
