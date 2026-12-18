package finanmadrid.persistencia.storeProcedure.autorizaciones;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

/**
 * Ejecuta el procedimiento almacenado (SP) fmatf_p_rpt_det_factura.
 */
public class DetalleFacturacionSPCaller extends SPCaller {
	private static final String SP = "fmatf_p_rpt_det_factura";
	
	private Long idPeriodo;
	private Long idTipoFacturacion;
	private Long idUsuario;
	
	public DetalleFacturacionSPCaller(Long idPeriodo, Long idTipoFacturacion, Long idUsuario) throws FinanMadridException {
		super();
		this.idPeriodo = idPeriodo;
		this.idTipoFacturacion = idTipoFacturacion;
		this.idUsuario = idUsuario;
	}

	@Override
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call "+ SP +"(?,?,?)}");
	}
	
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setLong(1, idPeriodo);
		statement.setLong(2, idTipoFacturacion);
		statement.setLong(3, idUsuario);
	}

	@Override
	public void definirParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
	}

	@Override
	public Object obtenerParametrosSalida(CallableStatement statement) throws SQLException, FinanMadridException {
		return null;
	}

	/**
	 * @return the idTipoFacturacion
	 */
	public Long getIdTipoFacturacion() {
		return idTipoFacturacion;
	}

	/**
	 * @param idTipoFacturacion the idTipoFacturacion to set
	 */
	public void setIdTipoFacturacion(Long idTipoFacturacion) {
		this.idTipoFacturacion = idTipoFacturacion;
	}

	/**
	 * @return the idPeriodo
	 */
	public Long getIdPeriodo() {
		return idPeriodo;
	}

	/**
	 * @param idPeriodo the idPeriodo to set
	 */
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	/**
	 * @return the idUsuario
	 */
	public Long getIdUsuario() {
		return idUsuario;
	}

	/**
	 * @param idUsuario the idUsuario to set
	 */
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	
}
