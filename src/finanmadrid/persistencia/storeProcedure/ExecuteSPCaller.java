package finanmadrid.persistencia.storeProcedure;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;

public class ExecuteSPCaller extends SPCaller {
		private   String sp = "";
				
		/**
		 * 
		 * @throws FinanMadridException
		 */
		public ExecuteSPCaller(String procedure) throws FinanMadridException {
			super();	
			sp=procedure;					
		}

		/**
		 * 
		 */
		@Override
		
		public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {
			return connection.prepareCall("{call "+sp+"()}");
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
