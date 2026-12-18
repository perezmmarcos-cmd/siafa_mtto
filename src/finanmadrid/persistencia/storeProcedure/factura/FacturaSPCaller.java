package finanmadrid.persistencia.storeProcedure.factura;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class FacturaSPCaller extends SPCaller {
		private static final String SP = "fmatf_p_facturar";
		private Long idPeriodo;
		private Long idPropietario;
				
		/**
		 * 
		 * @throws FinanMadridException
		 */
		public FacturaSPCaller() throws FinanMadridException {
			super();			
		}

		/**
		 * Contructor con parámetros 
		 * @throws FinanMadridException
		 */
		public FacturaSPCaller(Long idPeriodo, Long idPropietario) throws FinanMadridException {
			super();
			this.idPeriodo = idPeriodo;
			this.idPropietario = idPropietario;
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
			statement.setLong(1, idPeriodo);
			statement.setLong(2, idPropietario);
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
