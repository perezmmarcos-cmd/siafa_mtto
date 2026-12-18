package finanmadrid.persistencia.storeProcedure.estructuraVentas;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import finanmadrid.comun.dominio.Str;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Ejecuta la funcion F_MUEVE_ESTRUCTURA_BIS 
 * 
 * 
 */
public class MueveEstructuraNivSPCaller extends SPCaller {
	private static final String SP = "f_mueve_estructura";
	
	private String usuarioActual;
	private Long idNivel1Actual;
	private Long idNivel2Actual;	
	private Long idNivel3Actual;	
	private Long idNivel4Actual;	
	private Long idNivel5Actual;
	
	private String usuarioNuevo;
	private Long idNivelNuevo;
	private Long idNivel1Nuevo;	
	private Long idNivel2Nuevo;	
	private Long idNivel3Nuevo;	
	private Long idNivel4Nuevo;	
	private Long idNivel5Nuevo;
	
	private String usuarioLog;
	
	private String respuesta;
	
	public MueveEstructuraNivSPCaller( String usuarioActual,
										String usuarioNuevo,
										Long idNivelNuevo,
										Long idNivel1Actual,
										Long idNivel2Actual,
										Long idNivel3Actual,
										Long idNivel4Actual,
										Long idNivel5Actual,
										Long idNivel1Nuevo,
										Long idNivel2Nuevo,
										Long idNivel3Nuevo,
										Long idNivel4Nuevo,
										Long idNivel5Nuevo,
										String usuarioLog) throws FinanMadridException {
		super();
		this.usuarioActual = usuarioActual;
		this.idNivel1Actual =idNivel1Actual;
		this.idNivel2Actual =idNivel2Actual;
		this.idNivel3Actual = idNivel3Actual;
		this.idNivel4Actual = idNivel4Actual;
		this.idNivel5Actual = idNivel5Actual;
		
		this.usuarioNuevo = usuarioNuevo;
		this.idNivelNuevo = idNivelNuevo;
		this.idNivel1Nuevo = idNivel1Nuevo;
		this.idNivel2Nuevo = idNivel2Nuevo;
		this.idNivel3Nuevo = idNivel3Nuevo;
		this.idNivel4Nuevo = idNivel4Nuevo;
		this.idNivel5Nuevo = idNivel5Nuevo;
		this.usuarioLog = usuarioLog;
	}

	@Override
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("begin ?:= "+SP+" (?,?,?,?,?,?,?,?,?,?,?,?,?,?); end;" );
	}
	
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setString(2, usuarioActual);
		statement.setString(3, usuarioNuevo);
		statement.setLong(4, idNivelNuevo);
		statement.setLong(5,idNivel1Actual );
		statement.setLong(6, idNivel2Actual);
		statement.setLong(7, idNivel3Actual);
		statement.setLong(8, idNivel4Actual);
		statement.setLong(9, idNivel5Actual);
		statement.setLong(10, idNivel1Nuevo);
		statement.setLong(11, idNivel2Nuevo);
		statement.setLong(12, idNivel3Nuevo);
		statement.setLong(13, idNivel4Nuevo);
		statement.setLong(14, idNivel5Nuevo);
		statement.setString(15,usuarioLog);
	}

	@Override
	public void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.registerOutParameter(1, Types.VARCHAR);

	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		if (Str.tieneValor(statement.getString(1))){
			respuesta = statement.getString(1);	
		} 
		return null;
	}

	public String getSalida() {
		return respuesta;
	}
}
