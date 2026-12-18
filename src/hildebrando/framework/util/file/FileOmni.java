package hildebrando.framework.util.file;

import java.io.FileWriter;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlAccounts;
import finanmadrid.persistencia.pojo.SqlAddresses;
import finanmadrid.persistencia.pojo.SqlCustomers;
import finanmadrid.persistencia.pojo.SqlTransactions;

public class FileOmni {
	private static Log log = LogFactory.getLog(FileOmni.class);

	
	
	
	
	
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
	public static void generarArchivoTxtCustomers(String encabezado, String ruta, String nombreArchivo, List<SqlCustomers> lista) throws FinanMadridException {
		log.info(""+": generarArchivoTxtCustomers "+lista.size()+" ...");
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
			
			for (SqlCustomers element : lista) {
				StringBuilder registros = new StringBuilder();
				
				if(element.getDeptno()!=null){
					String auxiliar = element.getDeptno().replace('|', ' ');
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
				
				if(element.getCusttype()!=null){
					String auxiliar = element.getCusttype().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getCustStatus()!=null){
					String auxiliar = element.getCustStatus().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getBrcd()!=null){
					String auxiliar = element.getBrcd().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getIntroductorymgr()!=null){
					String auxiliar = element.getIntroductorymgr().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getCurrentmgr()!=null){
					String auxiliar = element.getCurrentmgr().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getCustOpendt()!=null){
					String auxiliar = element.getCustOpendt().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getTypeofnusiness()!=null){
					String auxiliar = element.getTypeofnusiness().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("9999999");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getTypeofnusiness2()!=null){
//					String auxiliar = element.getTypeofnusiness2().replace('|', ' ');
//						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
//						   registros.append("");	   
//				}else{
					registros.append("");	 
				}else{
					registros.append("");
				}
				
				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getGender()!=null){
					String auxiliar = element.getGender().replace('|', ' ');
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
				if(element.getPobFederalEntity()!=null){
					String auxiliar = element.getPobFederalEntity().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getResidencia()!=null){
					
					String residencia = element.getResidencia();
						   //residencia = element.getResidencia().substring(0, 15);
					
					String auxiliar = residencia.replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getPob()!=null){
					String auxiliar = element.getPob().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getNationalitytype()!=null){
					String auxiliar = element.getNationalitytype().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getEmployeeyn()!=null){
					String auxiliar = element.getEmployeeyn().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getRfcNif()!=null){
					String auxiliar = element.getRfcNif().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getCurp()!=null){
					String auxiliar = element.getCurp().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getCompanycat()!=null){
					String auxiliar = element.getCompanycat().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getDesignation()!=null){
					String auxiliar = element.getDesignation().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getOccupation()!=null){
					String auxiliar = element.getOccupation().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getMonthlyIncome()!=null){
					String auxiliar = element.getMonthlyIncome().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getEmplyersname1()!=null){
					String auxiliar = element.getEmplyersname1().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getEmailid()!=null){
					String auxiliar = element.getEmailid().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getIncomesource()!=null){
					String auxiliar = element.getIncomesource().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getMannualrisk()!=null){
					String auxiliar = element.getMannualrisk().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getPep()!=null){
					String auxiliar = element.getPep().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getPepaffinity()!=null){
					String auxiliar = element.getPepaffinity().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getLinkto()!=null){
					String auxiliar = element.getLinkto().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getReferedby()!=null){
					String auxiliar = element.getReferedby().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}
				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getReferedby2()!=null){
					String auxiliar = element.getReferedby2().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getComments1()!=null){
					String auxiliar = element.getComments1().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getComments2()!=null){
					String auxiliar = element.getComments2().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getOrganisationType()!=null){
					String auxiliar = element.getOrganisationType().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getNoofemployees()!=null){
					String auxiliar = element.getNoofemployees().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getTotalasset()!=null){
					String auxiliar = element.getTotalasset().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getCompCapital()!=null){
					String auxiliar = element.getCompCapital().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getTotalSales()!=null){
					String auxiliar = element.getTotalSales().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getCorpregno()!=null){
					String auxiliar = element.getCorpregno().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getDateOfreg()!=null){
					String auxiliar = element.getDateOfreg().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getFolioRfc()!=null){
					String auxiliar = element.getFolioRfc().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getPlaceRegistration()!=null){
					String auxiliar = element.getPlaceRegistration().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
						   registros.append("");
				}	

				
				registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getShareholderName1()!=null){
					  String auxiliar = element.getShareholderName1();
					         auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						     registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
				
				if(element.getName()!=null){
					String auxiliar = element.getName().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
		    	registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getLastName()!=null){
					String auxiliar = element.getLastName().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
		    	registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getSecondLastName()!=null){
					String auxiliar = element.getSecondLastName().replace('|', ' ');
						   auxiliar = auxiliar.replace(String.valueOf('\n'), " ");
						   registros.append(auxiliar);	   
				}else{
					registros.append("");	 
				}

				
		    	registros.append((element.getS01()==null)?"":element.getS01());
				if(element.getSecondName()!=null){
					String auxiliar = element.getSecondName().replace('|', ' ');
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
			throw new FinanMadridException(e, "error.general", "Error en generarArchivoTxtCustomers");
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
	
	
	
}
