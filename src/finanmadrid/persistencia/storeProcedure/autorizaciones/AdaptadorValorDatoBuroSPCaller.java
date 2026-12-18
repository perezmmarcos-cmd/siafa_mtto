package finanmadrid.persistencia.storeProcedure.autorizaciones;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import finanmadrid.comun.dominio.Str;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Ejecuta el procedimiento almacenado (SP) ENVSOLPERSONA de AIS. Los valores de salida del SP pueden ser recuperados con las variables outEvaluacion y outException.
 * 
 * @author amarroqu
 */
public class AdaptadorValorDatoBuroSPCaller extends SPCaller {
	private static final String SP = "CONVER_VALORDATOBURO";
	
	private Long inIdProsOper;	
	private String outException;
	
	public AdaptadorValorDatoBuroSPCaller(Long idProsOper) throws FinanMadridException {
		super();
		this.inIdProsOper = idProsOper;
	}

	@Override
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call "+SP+"(?,?)}");
	}
	
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setLong(1, inIdProsOper);

	}

	@Override
	public void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.registerOutParameter(2, Types.VARCHAR);

	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		if (Str.tieneValor(statement.getString(2))){
			outException = statement.getString(2);	
		} 
		
		return null;
	}

	public String getOutException() {
		return outException;
	}
}
