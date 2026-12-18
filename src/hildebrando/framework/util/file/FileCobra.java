package hildebrando.framework.util.file;

import java.io.File;
import java.io.FileWriter;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlAccounts;
import finanmadrid.persistencia.pojo.SqlAddresses;
import finanmadrid.persistencia.pojo.SqlCargaInicialCobranza;
import finanmadrid.persistencia.pojo.SqlDemograficosCobranza;
import finanmadrid.persistencia.pojo.SqlSaldosCobranza;
import finanmadrid.persistencia.pojo.SqlTransactions;

public class FileCobra {
	private static Log log = LogFactory.getLog(FileCobra.class);

	
	
	
	
	
	public static void generarArchivoTxtTotalizador(String encabezado, String ruta, String nombreArchivo,int listaAccountsTamanio,int listaAddressesTamanio,int listaCustomersTamanio,int listaTransactionsTamanio) throws FinanMadridException {
		log.info(""+": generarArchivoTxtTotalizador "+listaAddressesTamanio+" ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			
			StringBuilder registrosSaltoLinea = new StringBuilder();
			
			registrosSaltoLinea.append("ACC|"+listaAccountsTamanio+"|");
			registrosSaltoLinea.append("\r\n");
			
			registrosSaltoLinea.append("CUSTADD|"+listaAddressesTamanio+"|");
			registrosSaltoLinea.append("\r\n");

			registrosSaltoLinea.append("CUST|"+listaCustomersTamanio+"|");
			registrosSaltoLinea.append("\r\n");

			registrosSaltoLinea.append("TXN|"+listaTransactionsTamanio+"|");
			registrosSaltoLinea.append("\r\n");
			
			writer.write(registrosSaltoLinea.toString());
			writer.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generarArchivoTxtTotalizador");
		} 
	}
	
	
	
	/**
	 * generarArchivoTxtAccounts
	 * @param ruta
	 * @param nombreArchivo
	 * @param lista
	 * @throws FinanMadridException
	 */
	public static void generarArchivoTxtAccounts(String encabezado, String ruta, String nombreArchivo, List<SqlAccounts> lista) throws FinanMadridException {
		log.info(""+": generarArchivoTxtAccounts "+lista.size()+" ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			
			StringBuilder registrosSaltoLinea = new StringBuilder();
			
			if(lista.isEmpty()){
				registrosSaltoLinea.append("");
			}
			if(!lista.isEmpty()){
				registrosSaltoLinea.append(encabezado);
				registrosSaltoLinea.append("\r\n");
			}
			
			writer.write(registrosSaltoLinea.toString());
			
			for (SqlAccounts element : lista) {
				StringBuilder registros = new StringBuilder();
				
				if(element.getDeptno()!=null){
					String auxiliar = element.getDeptno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());

				
				if(element.getBranchCode()!=null){
					String auxiliar = element.getBranchCode().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());

				if(element.getAcctno()!=null){
					String auxiliar = element.getAcctno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getCustcd()!=null){
					String auxiliar = element.getCustcd().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getOpendate()!=null){
					String auxiliar = element.getOpendate().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getStatus()!=null){
					String auxiliar = element.getStatus().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getClosedate()!=null){
					String auxiliar = element.getClosedate().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getCreatedby()!=null){
					String auxiliar = element.getCreatedby().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getSellmgr()!=null){
					String auxiliar = element.getSellmgr().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getPrdcd()!=null){
					String auxiliar = element.getPrdcd().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getUniqueRefNoCr()!=null){
					String auxiliar = element.getUniqueRefNoCr().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getDateOfContract()!=null){
					String auxiliar = element.getDateOfContract().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getActivationDate()!=null){
					String auxiliar = element.getActivationDate().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getNoofmonthsCr()!=null){
					String auxiliar = element.getNoofmonthsCr().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getVehiclePrice()!=null){
					String auxiliar = element.getVehiclePrice().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getVehicleDesc()!=null){
					String auxiliar = element.getVehicleDesc().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getVehicleMod()!=null){
					String auxiliar = element.getVehicleMod().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getVehicleIdentNum()!=null){
					String auxiliar = element.getVehicleIdentNum().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getVehicleEnginNumber()!=null){
					String auxiliar = element.getVehicleEnginNumber().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getVehicleRegNo()!=null){
					String auxiliar = element.getVehicleRegNo().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getVehicleClassification()!=null){
					String auxiliar = element.getVehicleClassification().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				registros.append("\r\n");
				writer.write(registros.toString());
			}
			writer.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generarArchivoTxtAccounts");
		} 
	}
	
	/**
	 * generarArchivoTxtAddresses
	 * @param ruta
	 * @param nombreArchivo
	 * @param lista
	 * @throws FinanMadridException
	 */
	public static void generarArchivoTxtAddresses(String encabezado, String ruta, String nombreArchivo, List<SqlAddresses> lista) throws FinanMadridException {
		log.info(""+": generarArchivoTxtAddresses "+lista.size()+" ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			
			StringBuilder registrosSaltoLinea = new StringBuilder();
			
			if(lista.isEmpty()){
				registrosSaltoLinea.append("");
			}
			if(!lista.isEmpty()){
				registrosSaltoLinea.append(encabezado);
				registrosSaltoLinea.append("\r\n");
			}
			
			writer.write(registrosSaltoLinea.toString());

			for (SqlAddresses element : lista) {
				StringBuilder registros = new StringBuilder();
				
				if(element.getDeptno()!=null){
					String auxiliar = element.getDeptno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getSerialno()!=null){
					String auxiliar = element.getSerialno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getAddressrectype()!=null){
					String auxiliar = element.getAddressrectype().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getCustrectype()!=null){
					String auxiliar = element.getCustrectype().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getCustno()!=null){
					String auxiliar = element.getCustno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getCustname()!=null){
					String auxiliar = element.getCustname().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getUpdatedate()!=null){
					String auxiliar = element.getUpdatedate().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getDob()!=null){
					String auxiliar = element.getDob().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getNationality()!=null){
					String auxiliar = element.getNationality().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getAddr2()!=null){
					String auxiliar = element.getAddr2().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getAddr3()!=null){
					String auxiliar = element.getAddr3().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getNoInt()!=null){
					String auxiliar = element.getNoInt().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getAddr1()!=null){
					String auxiliar = element.getAddr1().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getDelegacion()!=null){
					String auxiliar = element.getDelegacion().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getCity()!=null){
					String auxiliar = element.getCity().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getPobFederalEntity()!=null){
					String auxiliar = element.getPobFederalEntity().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getPinCode()!=null){
					String auxiliar = element.getPinCode().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getState()!=null){
					String auxiliar = element.getState().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getCountry()!=null){
					String auxiliar = element.getCountry().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getItentificationtype1()!=null){
					if("EXTRANJERO".equals(element.getPobFederalEntity())){
						String auxiliar = "PSPRTE";
						registros.append(auxiliar);
					}else{
						String auxiliar = element.getItentificationtype1().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	 
					}
					
  
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getIdentificationval1()!=null){
					String auxiliar = element.getIdentificationval1().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getIdentificationexpiry()!=null){
					String auxiliar = element.getIdentificationexpiry().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getPhoneno()!=null){
					String auxiliar = element.getPhoneno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				if(element.getOfficephoneno()!=null){
					String auxiliar = element.getOfficephoneno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				
				registros.append("\r\n");
				writer.write(registros.toString());
			}
			writer.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generarArchivoTxtAddresses");
		} 
	}
	/**¨
	 * generarArchivoTxtCustomers
	 * @param ruta
	 * @param nombreArchivo
	 * @param lista
	 * @throws FinanMadridException
	 */
	public static int generarArchivoTxt(String encabezado, String ruta, String nombreArchivo,List <SqlSaldosCobranza> lista,boolean completo) throws FinanMadridException {
		log.info(""+": generarArchivoTxtCustomers "+lista.size()+" ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			
			StringBuilder registrosSaltoLinea = new StringBuilder();
			
			if(lista.isEmpty()){
				registrosSaltoLinea.append("");
			}
			
			writer.write(registrosSaltoLinea.toString());
			
			for (SqlSaldosCobranza element : lista) {
				StringBuilder registros = new StringBuilder();
				if(completo)
					registros.append(element.toString());
				else
					registros.append(toStringSaldosVant(element));
				
		    	registros.append("\r\n");
				writer.write(registros.toString());
			}
			writer.close();
			return 0;
		} catch (Exception e) {
			e.printStackTrace();
			return 2;
//			throw new FinanMadridException(e, "error.general", "Error en generar archivo" + nombreArchivo);
		} 
	}
	private static String toStringSaldosVant(SqlSaldosCobranza elemento){
		return  elemento.getContrato() + "|" 
				+ elemento.getEstatus() + "|" 
				+ elemento.getNombreCliente() + "|" 
				+ elemento.getCapitalVencido() + "|" 
				+ elemento.getInteresVencido() + "|" 
				+ elemento.getIvaVencido() + "|" 
				+ elemento.getCargos() + "|" 
				+ elemento.getInteresMoratorio() + "|" 
				+ elemento.getIvaMoratorio() + "|" 
				+ elemento.getTotal()+ "|" 
				+ elemento.getDiasVencido() + "|" 
				+ elemento.getIgual30Dias() + "|" 
				+ elemento.getIgual60Dias() + "|" 
				+ elemento.getIgual90Dias() + "|" 
				+ elemento.getIgual120Dias() + "|" 
				+ elemento.getIgual150Dias() + "|" 
				+ elemento.getIgual1800Dias() + "|" 
				+ elemento.getIgual210Dias() + "|" 
				+ elemento.getIgual240Dias() + "|" 
				+ elemento.getMayor240Dias() + "|" 
				+ elemento.getSaldoInsoluto() + "|" 
				+ elemento.getInteresPeriodo() + "|" 
				+ elemento.getIvaPeriodo() + "|" 
				+ elemento.getFechaUltimoPago()  + "|" 
				+ elemento.getMontoPagado() + "|" 
				+ elemento.getMensualidad() + "|" 
				+ elemento.getTotalInteresCovid() + "|" 
				+ elemento.getTotalIvaCovid() + "|" 
				+ elemento.getTotalCovid() + "|" 
				+ elemento.getPagoMensualInteresCovid() + "|" 
				+ elemento.getPagoMensualdIvaCovid() + "|" 
				+ elemento.getTotalmensualCovid() + "|" 
				+ elemento.getSumaProximoPaoMasCovid()  
				;
	}
	public static int generarArchivoDemoTxt(String encabezado, String ruta, String nombreArchivo,List <SqlDemograficosCobranza> lista /* List<SqlCustomers> lista*/) throws FinanMadridException {
		log.info(""+": generarArchivoTxtCustomers "+lista.size()+" ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			
			StringBuilder registrosSaltoLinea = new StringBuilder();
			
			if(lista.isEmpty()){
				registrosSaltoLinea.append("");
			}
			
			writer.write(registrosSaltoLinea.toString());
			
			for (SqlDemograficosCobranza element : lista) {
				StringBuilder registros = new StringBuilder();
				
				registros.append(element.toString());	   
				
		    	registros.append("\r\n");
				writer.write(registros.toString());
			}
			writer.close();
			return 0;
		} catch (Exception e) {
			e.printStackTrace();
			return 2;
//			throw new FinanMadridException(e, "error.general", "Error en generar archivo" + nombreArchivo);
		} 
	}
	public static int generarArchivoIniTxt(String encabezado, String ruta, String nombreArchivo,List <SqlCargaInicialCobranza> lista /* List<SqlCustomers> lista*/) throws FinanMadridException {
		log.info(""+": generarArchivoTxtCustomers "+lista.size()+" ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			
			StringBuilder registrosSaltoLinea = new StringBuilder();
			
			if(lista.isEmpty()){
				registrosSaltoLinea.append("");
			}
			
			writer.write(registrosSaltoLinea.toString());
			
			for (SqlCargaInicialCobranza element : lista) {
				StringBuilder registros = new StringBuilder();
				
				registros.append(element.toString());	   
				
		    	registros.append("\r\n");
				writer.write(registros.toString());
			}
			writer.close();
			return 0;
		} catch (Exception e) {
			e.printStackTrace();
			return 2;
//			throw new FinanMadridException(e, "error.general", "Error en generar archivo" + nombreArchivo);
		} 
	}
	/**
	 * generarArchivoTxtTransactions
	 * @param ruta
	 * @param nombreArchivo
	 * @param lista
	 * @throws FinanMadridException
	 */
	public static void generarArchivoTxtTransactions(String encabezado, String ruta, String nombreArchivo, List<SqlTransactions> lista) throws FinanMadridException {
		log.info(""+": generarArchivoTxtTransactions "+lista.size()+" ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			
			StringBuilder registrosSaltoLinea = new StringBuilder();
			
			if(lista.isEmpty()){
				registrosSaltoLinea.append("");
			}
			if(!lista.isEmpty()){
				registrosSaltoLinea.append(encabezado);
				registrosSaltoLinea.append("\r\n");
			}
			
			writer.write(registrosSaltoLinea.toString());
			
			for (SqlTransactions element : lista) {
				StringBuilder registros = new StringBuilder();
				registros.append((element.getS0()==null)?"":element.getS0());
				registros.append((element.getTxnno()==null)?"":element.getTxnno());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getTxnamnt()==null)?"":element.getTxnamnt());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getTxdate()==null)?"":element.getTxdate());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getTxtype()==null)?"":element.getTxtype());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getCashflowtype()==null)?"":element.getCashflowtype());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getCurrcd()==null)?"":element.getCurrcd());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getBeneficiaryId()==null)?"":element.getBeneficiaryId());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getTypeopstr()==null)?"":element.getTypeopstr());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getOpinstrstr()==null)?"":element.getOpinstrstr());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getRegion()==null)?"":element.getRegion());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getCustomerno()==null)?"":element.getCustomerno());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getMontlyAmount()==null)?"":element.getMontlyAmount());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getDebitToCustomer()==null)?"":element.getDebitToCustomer());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getUniqueIdentificationNo()==null)?"":element.getUniqueIdentificationNo());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getBankname()==null)?"":element.getBankname());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getAcctno()==null)?"":element.getAcctno());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getNoOfPayments()==null)?"":element.getNoOfPayments());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getBalance()==null)?"":element.getBalance());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getAmortizacionCap()==null)?"":element.getAmortizacionCap());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getAmortizacionInt()==null)?"":element.getAmortizacionInt());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getAmortizacionTax()==null)?"":element.getAmortizacionTax());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getContractDate()==null)?"":element.getContractDate());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getLastpaymnetDate()==null)?"":element.getLastpaymnetDate());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getComisionOpening()==null)?"":element.getComisionOpening());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getComisionAgent()==null)?"":element.getComisionAgent());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getPaymentId()==null)?"":element.getPaymentId());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getPenaltyAmount()==null)?"":element.getPenaltyAmount());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getPenaltyAmountTax()==null)?"":element.getPenaltyAmountTax());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getPenaltyDate()==null)?"":element.getPenaltyDate());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getPenaltyType()==null)?"":element.getPenaltyType());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getIdentificationCharge()==null)?"":element.getIdentificationCharge());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getChargePenalty()==null)?"":element.getChargePenalty());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getChargePenaltyInt()==null)?"":element.getChargePenaltyInt());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getChargePenaltyTax()==null)?"":element.getChargePenaltyTax());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getChargePenaltuNo()==null)?"":element.getChargePenaltuNo());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getIdCharge()==null)?"":element.getIdCharge());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getIdBankCharge()==null)?"":element.getIdBankCharge());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getChargeDate()==null)?"":element.getChargeDate());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getChargeCntrlDate()==null)?"":element.getChargeCntrlDate());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getChargeCollctnType()==null)?"":element.getChargeCollctnType());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getBankRefNo()==null)?"":element.getBankRefNo());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getSortcd()==null)?"":element.getSortcd());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getCustomeryn()==null)?"":element.getCustomeryn());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getExchangeRate()==null)?"":element.getExchangeRate());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getFcyamt()==null)?"":element.getFcyamt());
				registros.append((element.getS02()==null)?"":element.getS02());
				registros.append((element.getCountry()==null)?"":element.getCountry());
				registros.append((element.getS02()==null)?"":element.getS02());
				
				if(element.getAvales()!=null){
					String auxiliar = element.getAvales();
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
						   registros.append("||");	
				}
				
				registros.append("\r\n");
				writer.write(registros.toString());
			}
			writer.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generarArchivoTxtTransactions");
		} 
	}
	
	
	public static void generarArchivoTxtLookUps(String encabezado, String ruta, String nombreArchivo) throws FinanMadridException {
		log.info(""+": generarArchivoTxtLookUps, solo se genera el archivo ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			StringBuilder registro = new StringBuilder("");
			//registro.append(encabezado);
			registro.append("");
			writer.write(registro.toString());
			writer.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generarArchivoTxtLookUps");
		} 
	}
	
	
	public static void generarArchivoTxtBranches(String encabezado, String ruta, String nombreArchivo) throws FinanMadridException {
		log.info(""+": generarArchivoTxtBranches, solo se genera el archivo ...");
		try {
			FileWriter writer = null;	
			writer = new FileWriter(ruta+nombreArchivo+".txt");
			StringBuilder registro = new StringBuilder("");
			//registro.append(encabezado);
			registro.append("");
			writer.write(registro.toString());
			writer.close();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generarArchivoTxtBranches");
		} 
	}
	
	public static void depura(String ruta) {
		try {
			
			String pathArchivos = ruta;
			
			File f = new File(pathArchivos);
			
			File[] ficheros = f.listFiles();
			
			for(int i=0 ; i< ficheros.length;i++){
				if(!ficheros[i].isDirectory())
					ficheros[i].delete();
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
	}
	
}
