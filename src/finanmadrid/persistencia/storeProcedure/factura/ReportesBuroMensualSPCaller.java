package finanmadrid.persistencia.storeProcedure.factura;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class ReportesBuroMensualSPCaller extends SPCaller {
		private static final String SPRBM = "FMATF_P_GENERACION_BURO_MENS";

				
		/**
		 * 
		 * @throws FinanMadridException
		 */
		public ReportesBuroMensualSPCaller() throws FinanMadridException {
			super();			
		}

		/**
		 * 
		 */
		@Override
		
		public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {

			return connection.prepareCall("{call "+SPRBM+"()}");
			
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

