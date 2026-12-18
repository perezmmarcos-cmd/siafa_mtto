package finanmadrid.persistencia.storeProcedure.autorizaciones;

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
public class ScoringSPCaller extends SPCaller {
	//private static final String SP = "envsolpersona";
	
	private Long inIdProsOper;
	private Long inIdProducto;
	
	private boolean outEvaluacion;
	private String outException;
	
	public ScoringSPCaller(Long idProsOper, Long idProducto) throws FinanMadridException {
		super();
		this.inIdProsOper = idProsOper;
		this.inIdProducto = idProducto;
	}

	@Override
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call ENVSOLPERSONA(?,?,?,?)}");
	}
	
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setLong(1, inIdProducto);
		statement.setLong(2, inIdProsOper);
	}

	@Override
	public void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.registerOutParameter(3, Types.INTEGER);
		statement.registerOutParameter(4, Types.VARCHAR);
	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		if (statement.getInt(3) == 1){
			outEvaluacion = true;	
		} else if (statement.getInt(3) == 0){
			outEvaluacion = false;
			outException = statement.getString(4);
		}	else {
			throw new FinanMadridException("Valor de retorno inesperado al ejecutar el SP ENVSOLPERSONA");
		} 				
		return null;
	}

	public boolean isOutEvaluacion() {
		return outEvaluacion;
	}

	public String getOutException() {
		return outException;
	}
}
