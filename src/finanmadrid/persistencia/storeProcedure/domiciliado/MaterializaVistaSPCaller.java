package finanmadrid.persistencia.storeProcedure.domiciliado;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Ejecuta el procedimiento almacenado (SP) ENVSOLPERSONA de AIS. Los valores de salida del SP pueden ser recuperados con las variables outEvaluacion y outException.
 * 
 * @author amarroqu
 */
public class MaterializaVistaSPCaller extends SPCaller {
	
	private String vista;
	
	public MaterializaVistaSPCaller(String vista) throws FinanMadridException {
		super();
		this.vista = vista;
	}

	@Override
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call SP_MATERIALIZA_VISTA(?)}");
	}
	
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setString(1, vista);
	}

	@Override
	public void definirParametrosSalida(CallableStatement statement)
			throws SQLException, FinanMadridException {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement)
			throws SQLException, FinanMadridException {
		// TODO Auto-generated method stub
		return null;
	}

}
