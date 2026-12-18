package finanmadrid.persistencia.storeProcedure.factura;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.storeProcedure.SPCaller;

public class PrevioFacturaFNMSPCaller extends SPCaller {
		private static final String SPFNM = "FMATF_P_CREA_FACTURAS_FM";
		private static final String SPCI1 = "FMATF_P_CREA_FACTURAS_CIB";
		private static final String SPCI2 = "FMATF_P_CREA_FACTURAS_CI_2013";
		private static final String SPCI3 = "FMATF_P_CREA_FACTURAS_CI_2014";
		private static final String SPCI4 = "FMATF_P_CREA_FACTURAS_CI_2014O";
		private static final String SPCI5 = "FMATF_P_CREA_FACTURAS_CI_2014D";
		private static final String SPCI6 = "FMATF_P_CREA_FACTURAS_CI_2015";
		private static final String SPCI7 = "FMATF_P_CREA_FACTURAS_CI_2015N";
		private static final String SPCI8 = "FMATF_P_CREA_FACTURAS_CI_2015D";
		private static final String SPCI9 = "FMATF_P_CREA_FACTURAS_CI_2016J";
		private static final String SPCI10 = "FMATF_P_CREA_FACTURAS_CI_2016D";
		private static final String SPCI11 = "FMATF_P_CREA_FACTURAS_CI_2017M";
		private static final String SPCI12 = "FMATF_P_CREA_FACTURAS_CI_2017J";
		private static final String SPCI13 = "FMATF_P_CREA_FACTURAS_CI_2017A";
		private static final String SPCI14 = "FMATF_P_CREA_FACTURAS_CI_2017S";
		private static final String SPCI15 = "FMATF_P_CREA_FACTURAS_CI_2017O";
		private static final String SPCI16 = "FMATF_P_CREA_FACTURAS_CI_2017N";
		private static final String SPCI17 = "FMATF_P_CREA_FACTURAS_CI_2017D";
		private static final String SPCI18 = "FMATF_P_CREA_FACTURAS_CI_2018F";
		private static final String SPCI19 = "FMATF_P_CREA_FACTURAS_CI_2018M";
		private static final String SPCI20 = "FMATF_P_CREA_FACTURAS_CI_2018J";
		private static final String SPCI21 = "FMATF_P_CREA_FACTURAS_CI_2018U";
		private static final String SPCI22 = "FMATF_P_CREA_FACTURAS_CI_2018S";
		private static final String SPCI23 = "FMATF_P_CREA_FACTURAS_CI_2018O";
		private static final String SPCI24 = "FMATF_P_CREA_FACTURAS_CI_2018N";
		private static final String SPCI25 = "FMATF_P_CREA_FACTURAS_CI_2018D";
		private static final String SPCI26 = "FMATF_P_CREA_FACTURAS_CI_2019M";
		private static final String SPCI27 = "FMATF_P_CREA_FACTURAS_CI_2019A";
		private static final String SPCI28 = "FMATF_P_CREA_FACTURAS_CI_2019J";
		private static final String SPCI29 = "FMATF_P_CREA_FACTURAS_CI_2019U";
		private static final String SPCI30 = "FMATF_P_CREA_FACTURAS_CI_2019G";
		private static final String SPCI31 = "FMATF_P_CREA_FACTURAS_CI_2019O";
		private static final String SPCI32 = "FMATF_P_CREA_FACTURAS_CI_2019N";
		private static final String SPCI33 = "FMATF_P_CREA_FACTURAS_CI_2019D";
		private static final String SPCI34 = "FMATF_P_CREA_FACTURAS_CI_2023N";
		private static final String SPCI35 = "FMATF_P_CREA_FACTURAS_CI_2024J";
		private static final String SPMUL = "FMATF_P_CREA_FACTURAS_MULTIVA";
		private String propietario;
				
		/**
		 * 
		 * @throws FinanMadridException
		 */
		public PrevioFacturaFNMSPCaller() throws FinanMadridException {
			super();			
		}

		public PrevioFacturaFNMSPCaller(String propietario) throws FinanMadridException {
			super();
			this.propietario = propietario;
		}
		
		/**
		 * 
		 */
		@Override
		
		public CallableStatement prepararLlamado(Connection connection) throws SQLException, FinanMadridException {

			if(propietario.equals("1")){
				return connection.prepareCall("{call "+SPFNM+"()}");
			}else if(propietario.equals("2")){
				return connection.prepareCall("{call "+SPCI1+"()}");
			}/*else if(propietario.equals("3")){
				return connection.prepareCall("{call "+SPCI2+"()}");
			}else if(propietario.equals("4")){
				return connection.prepareCall("{call "+SPCI3+"()}");
			}else if(propietario.equals("5")){
				return connection.prepareCall("{call "+SPCI4+"()}");
			}else if(propietario.equals("6")){
				return connection.prepareCall("{call "+SPCI5+"()}");
			}else if(propietario.equals("7")){
				return connection.prepareCall("{call "+SPCI6+"()}");
			}else if(propietario.equals("8")){
				return connection.prepareCall("{call "+SPCI7+"()}");
			}else if(propietario.equals("9")){
				return connection.prepareCall("{call "+SPCI8+"()}");
			}else if(propietario.equals("10")){
				return connection.prepareCall("{call "+SPCI9+"()}");
			}else if(propietario.equals("11")){
				return connection.prepareCall("{call "+SPCI10+"()}");
			}else if(propietario.equals("12")){
				return connection.prepareCall("{call "+SPCI11+"()}");
			}else if(propietario.equals("13")){
				return connection.prepareCall("{call "+SPCI12+"()}");
			}else if(propietario.equals("14")){
				return connection.prepareCall("{call "+SPCI13+"()}");
			}else if(propietario.equals("15")){
				return connection.prepareCall("{call "+SPCI14+"()}");
			}else if(propietario.equals("16")){
				return connection.prepareCall("{call "+SPCI15+"()}");
			}else if(propietario.equals("17")){
				return connection.prepareCall("{call "+SPCI16+"()}");
			}else if(propietario.equals("18")){
				return connection.prepareCall("{call "+SPCI17+"()}");
			}else if(propietario.equals("19")){
				return connection.prepareCall("{call "+SPCI18+"()}");
			}else if(propietario.equals("20")){
				return connection.prepareCall("{call "+SPCI19+"()}");
			}else if(propietario.equals("21")){
				return connection.prepareCall("{call "+SPCI20+"()}");
			}else if(propietario.equals("22")){
				return connection.prepareCall("{call "+SPCI21+"()}");
			}else if(propietario.equals("23")){
				return connection.prepareCall("{call "+SPCI22+"()}");
			}else if(propietario.equals("24")){
				return connection.prepareCall("{call "+SPCI23+"()}");
			}else if(propietario.equals("25")){
				return connection.prepareCall("{call "+SPCI24+"()}");
			}else if(propietario.equals("26")){
				return connection.prepareCall("{call "+SPCI25+"()}");
			}else if(propietario.equals("27")){
				return connection.prepareCall("{call "+SPCI26+"()}");
			}else if(propietario.equals("28")){
				return connection.prepareCall("{call "+SPCI27+"()}");
			}else if(propietario.equals("29")){
				return connection.prepareCall("{call "+SPCI28+"()}");
			}else if(propietario.equals("30")){
				return connection.prepareCall("{call "+SPCI29+"()}");
			}else if(propietario.equals("31")){
				return connection.prepareCall("{call "+SPCI30+"()}");
			}else if(propietario.equals("32")){
				return connection.prepareCall("{call "+SPCI31+"()}");
			}else if(propietario.equals("33")){
				return connection.prepareCall("{call "+SPCI32+"()}");
			}else if(propietario.equals("34")){
				return connection.prepareCall("{call "+SPCI33+"()}");
			}else if(propietario.equals("35")){
				return connection.prepareCall("{call "+SPCI34+"()}");
			}else if(propietario.equals("36")){
				return connection.prepareCall("{call "+SPCI35+"()}");
			}*/else if(propietario.equals("3")){
				return connection.prepareCall("{call "+SPMUL+"()}");
			}else{
				return null;
			}
			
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

