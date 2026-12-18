package finanmadrid.persistencia.storeProcedure.contabilidad;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Ejecuta el procedimiento almacenado (SP) ENVSOLPERSONA de AIS. Los valores de salida del SP pueden ser recuperados con las variables outEvaluacion y outException.
 * 
 * @author amarroqu
 */
public class SaneamientoSPCaller extends SPCaller {
	
	private Long inCasos;
	private Long inIdContabilidad;
	
	
	public SaneamientoSPCaller(Long casos, Long idContabilidad) throws FinanMadridException {
		super();
		this.inCasos = casos;
		this.inIdContabilidad = idContabilidad;
	}

	@Override
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call FMATF_P_SANEA_CARTERA( ?, ?)}");
	}
	
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setLong(1, inCasos);
		statement.setLong(2, inIdContabilidad);
	}

	@Override
	public void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		return null;
	}

}
