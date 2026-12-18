package finanmadrid.persistencia.storeProcedure.factura;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class GenerarXMLFactura extends SPCaller{
	private static final String SP = "FMATF_P_GENERA_XML_FACTURA";
	private Long idFactura;
	private Double cat;	
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public GenerarXMLFactura(Long idFactura, Double cat) throws FinanMadridException {		
		super();		
		this.idFactura=idFactura;
		this.cat=cat;
	}

	/**
	 * 
	 */
	@Override
	
	public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
		return connection.prepareCall("{call "+SP+"(?,?)}");
	}
	/**
	 * 
	 */
	@Override
	public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {
		statement.setLong(1, idFactura);
		statement.setDouble(2, cat);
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
