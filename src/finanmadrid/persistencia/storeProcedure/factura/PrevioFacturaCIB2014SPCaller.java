package finanmadrid.persistencia.storeProcedure.factura;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class PrevioFacturaCIB2014SPCaller extends SPCaller {
		private static final String SP = "FMATF_P_CREA_FACTURAS_CI_2014";
				
		/**
		 * 
		 * @throws FinanMadridException
		 */
		public PrevioFacturaCIB2014SPCaller() throws FinanMadridException {
			super();			
		}

		/**
		 * 
		 */
		@Override
		
		public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
			return connection.prepareCall("{call "+SP+"()}");
		}
		/**
		 * 
		 */
		@Override
		public void agregarParametrosEntrada(CallableStatement statement) throws SQLException, FinanMadridException {		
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

