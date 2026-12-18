package finanmadrid.crones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.sc.ftp.FtpSClient;


import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.DiasSemana;
import finanmadrid.constantes.SiafaConstantes.GeneracionArchivosOmni;
import finanmadrid.constantes.SiafaConstantes.ArchivosOmniFinasist;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlAccounts;
import finanmadrid.persistencia.pojo.SqlAddresses;
import finanmadrid.persistencia.pojo.SqlCustomers;
import finanmadrid.persistencia.pojo.SqlTransactions;
import hildebrando.framework.security.CadenaB64;
import hildebrando.framework.util.file.FileOmni;

public class GeneracionArchivosPldCron {
	private static Log log = LogFactory.getLog(GeneracionArchivosPldCron.class);

	private PldService pldManejador;
	private ServerClientLocator serverClientLocator;

	public void river() {
		try {
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			boolean ejecucionCron= true;
			if(DiasSemana.Lunes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(new Date())))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-4));
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-4));
			}else if(DiasSemana.Martes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(new Date())))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-4));
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-4));
			}else if(DiasSemana.Miercoles.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(new Date())))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-4));
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-2));
			}else if(DiasSemana.Jueves.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(new Date())))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-2));
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-2));
			}else if(DiasSemana.Viernes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(new Date())))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-2));
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(new Date())),-2));
			}else if(DiasSemana.Sabado.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(new Date())))){
				log.info("No"+": Se ejecutan procesos de CRON en fin de semana...");
				ejecucionCron =false;
			}else if(DiasSemana.Domingo.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(new Date())))){
				log.info("No"+": Se ejecutan procesos de CRON en fin de semana....");
				ejecucionCron =false;
			}
			
			
			int listaAccountsTamanio = 0;
			int listaAddressesTamanio = 0;
			int listaCustomersTamanio = 0;
			int listaTransactionsTamanio = 0;
			
			
			if(ejecucionCron){
				List<SqlAccounts> listaAccounts=(List<SqlAccounts>)pldManejador.consultaAccounts(fechaInicialCompuesta, fechaFinalCompuesta);
				List<SqlAddresses> listaAddresses =(List<SqlAddresses>)pldManejador.consultaAddresses(fechaInicialCompuesta, fechaFinalCompuesta);
				List<SqlCustomers> listaCustomers = (List<SqlCustomers>)pldManejador.consultaCustomers(fechaInicialCompuesta, fechaFinalCompuesta);
				List<SqlTransactions>listaTransactions = (List<SqlTransactions>)pldManejador.consultaTransactions(fechaInicialCompuesta, fechaFinalCompuesta);
				
				listaAccountsTamanio = listaAccounts.size();
				listaAddressesTamanio = listaAddresses.size();
				listaCustomersTamanio = listaCustomers.size();
				listaTransactionsTamanio = listaTransactions.size();
				
				cargarArchivoAccounts(pldManejador.consultarPathArchivos(), listaAccounts, new Date());
				listaAccountsTamanio = procesaArchivosAcc() ;
				
				
				cargarArchivoAddresses(pldManejador.consultarPathArchivos(), listaAddresses, new Date());
				listaAddressesTamanio = procesaArchivosAddr() ;
				
				cargarArchivoCustomers(pldManejador.consultarPathArchivos(), listaCustomers, new Date());
				listaCustomersTamanio = procesaArchivosCust() ;
				
				cargarArchivoTransactions(pldManejador.consultarPathArchivos(), listaTransactions, new Date());
				listaTransactionsTamanio= procesaArchivosTransac() ;
				
				cargarArchivoLookUps(pldManejador.consultarPathArchivos(), new Date());
				cargarArchivoBranches(pldManejador.consultarPathArchivos(), new Date());
				cargarArchivoTotalizador(pldManejador.consultarPathArchivos(),listaAccountsTamanio,listaAddressesTamanio,listaCustomersTamanio,listaTransactionsTamanio,new Date());
				
			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	protected int procesaArchivosAcc( ) throws FinanMadridException {
		int listaRegistros= 0;
		String NombreArchivoAcc=Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Accounts, new Date())+ ".txt";
		String nombreArchivoAccFinasist =Parser.obtenerNombreArchivoFinasist(ArchivosOmniFinasist.Accounts, new Date())+ ".txt";
		listaRegistros =unirArchivos(pldManejador.consultarPathArchivos(),  NombreArchivoAcc,  nombreArchivoAccFinasist);
		return listaRegistros;
	}
	protected int procesaArchivosAddr( ) throws FinanMadridException {
		int listaRegistros= 0;
		String NombreArchivoAddr=Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses, new Date())+ ".txt";
		String nombreArchivoAddrFinasist =Parser.obtenerNombreArchivoFinasist(ArchivosOmniFinasist.Addresses, new Date())+ ".txt";
		listaRegistros =unirArchivos(pldManejador.consultarPathArchivos(),  NombreArchivoAddr,  nombreArchivoAddrFinasist);
		return listaRegistros;
	}
	protected int procesaArchivosCust( ) throws FinanMadridException {
		int listaRegistros= 0;
		String NombreArchivoAddr=Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers, new Date())+ ".txt";
		String nombreArchivoAddrFinasist =Parser.obtenerNombreArchivoFinasist(ArchivosOmniFinasist.Customers, new Date())+ ".txt";
		listaRegistros =unirArchivos(pldManejador.consultarPathArchivos(),  NombreArchivoAddr,  nombreArchivoAddrFinasist);
		return listaRegistros;
	}
	protected int procesaArchivosTransac( ) throws FinanMadridException {
		int listaRegistros= 0;
		String NombreArchivoAddr=Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions, new Date())+ ".txt";
		String nombreArchivoAddrFinasist =Parser.obtenerNombreArchivoFinasist(ArchivosOmniFinasist.Transactions, new Date())+ ".txt";
		listaRegistros =unirArchivos(pldManejador.consultarPathArchivos(),  NombreArchivoAddr,  nombreArchivoAddrFinasist);
		return listaRegistros;
	}

	
	protected int unirArchivos(String pathCarpeta, String nombreArchivoSiafa, String nombreArchivoFinasist) {
		//REcupera archivo de Finasist
		CadenaB64 cadena = new CadenaB64();
		List<String> registrosFinasist= new ArrayList<String>();
		List<String> registrosSiafa= new ArrayList<String>();
		boolean finasistEncontrado= false;;
		boolean siafaEncontrado=false;
		int noLinea=0;
		try {
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			
			ArrayList<String> archivos = ftpServiceClient.listarArchivos("/CargaOMNI_Finanm/",cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
			//Revisa archivos de ftp
			for(String archivo: archivos) {
				if(nombreArchivoSiafa.equals(archivo)) {
					siafaEncontrado=true;
				}
				if(nombreArchivoFinasist.equals(archivo)) {
					finasistEncontrado=true;
				}
			}
			
			if(finasistEncontrado==true) {
				ftpServiceClient.obtenerArchivo("/CargaOMNI_Finanm/",nombreArchivoFinasist,
						pldManejador.consultarPathArchivos(), nombreArchivoFinasist,
						cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
				//Lee archivo Finasist
				registrosFinasist = recuperaArchivo(pldManejador.consultarPathArchivos(), nombreArchivoFinasist) ;
				
			}else {
				if(registrosFinasist.size() ==0) {
					pldManejador.envioCorreoOmni("No se pudo recuperar archivo finasist del dia:"+ nombreArchivoFinasist);
				}
			}
			
			
			if(siafaEncontrado==true) {
				//Lee archivo siafa
				registrosSiafa = recuperaArchivo(pldManejador.consultarPathArchivos(), nombreArchivoSiafa) ;;
				
//				if(registrosSiafa.size() ==0) {
//					System.out.println("Envia Mail");
//				}
				for(String linea : registrosFinasist) {
//					System.out.println("REgistro:" + linea); 
					
					if(noLinea==0) {
						noLinea++;
						continue;
					}else
						registrosSiafa.add(linea);
					
					
				}
			}else {
				pldManejador.envioCorreoOmni("No se pudo recuperar archivo siafa del dia:"+ nombreArchivoSiafa);
			}
			
			if(siafaEncontrado==true&& finasistEncontrado==true) {
				//Une los archivos SIAFA y Finasist
				guardarConsolidado(pathCarpeta,nombreArchivoSiafa,registrosSiafa);
				enviarArchivoFtp(pldManejador.consultarPathArchivos(), nombreArchivoSiafa);
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			log.info("No se pudo procesar el archivo para unir:" + nombreArchivoFinasist);
			System.out.println("Envia Mail no se pudo realizar el proceso de consolidacion de archivos"+ e.getLocalizedMessage());
			try {
				pldManejador.envioCorreoOmni("Envia Mail no se pudo recuperar archivo Finasist:"+ nombreArchivoFinasist);
			} catch (FinanMadridException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
		if(registrosSiafa.size()> 0)
			return registrosSiafa.size() -1;
		else
			return registrosSiafa.size() ;
	}
	
	protected void guardarConsolidado(String path, String nombreArchivo, List<String> lista){
		FileWriter fArchivo = null;
		PrintWriter pw = null;
		try {
			fArchivo = new FileWriter(path+nombreArchivo);
			pw = new PrintWriter(fArchivo);

			for (String registro : lista) {
				pw.println(registro);
			}
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			if(fArchivo!=null)
				try {
					fArchivo.close();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		}
			
	}
	/**
	 * cargarArchivoAccounts
	 * @param path
	 * @param listaAccounts
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public String enviarArchivoFtp(String path, String nombreArchivo)throws FinanMadridException{
		try {
			log.info("cargarArchivoAccounts"+": Pantalla Generacion Archivos OMNI CRON...");
			
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, nombreArchivo);
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/", 
								nombreArchivo, input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}
			
			return nombreArchivo;
			
		} catch (Exception e) {
			e.printStackTrace();
			log.info("No se pudo recuperar el archivo Finasist:" + nombreArchivo);
			System.out.println("Envia Mail no se pudo recuperar archivo Finasist:"+ nombreArchivo);
			try {
				pldManejador.envioCorreoOmni("Envia Mail no se pudo enviar el archivo SIAFA:"+ nombreArchivo);
			} catch (FinanMadridException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			throw new FinanMadridException(e, "error.general", "cargarArchivoAccounts.");
		}
	}
	
	
	public void cargarArchivoTotalizador(String path,int listaAccountsTamanio,int listaAddressesTamanio,int listaCustomersTamanio,int listaTransactionsTamanio,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			log.info("cargarArchivoTotalizador"+": Pantalla Generacion Archivos OMNI CRON...");
			FileOmni.generarArchivoTxtTotalizador("",path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Totalizador, fechaNombreArchivo),listaAccountsTamanio ,listaAddressesTamanio, listaCustomersTamanio, listaTransactionsTamanio);
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Totalizador,fechaNombreArchivo)+".txt");
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Totalizador,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "cargarArchivoTotalizador.");
		}
	}
		
	/**
	 * cargarArchivoAccounts
	 * @param path
	 * @param listaAccounts
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public String cargarArchivoAccounts(String path, List<SqlAccounts> listaAccounts,Date fechaNombreArchivo)throws FinanMadridException{
		String nombreArchivo=Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Accounts,fechaNombreArchivo)+".txt";
		try {
			log.info("cargarArchivoAccounts"+": Pantalla Generacion Archivos OMNI CRON...");
			FileOmni.generarArchivoTxtAccounts(pldManejador.consultarEncabezadosOmni(SiafaConstantes.Accounts),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Accounts, fechaNombreArchivo), listaAccounts);
			
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, nombreArchivo);
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/", 
								nombreArchivo, input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}
			
			return nombreArchivo;
			
		} catch (Exception e) {
			e.printStackTrace();
			log.info("No se pudo recuperar el archivo Finasist:" + nombreArchivo);
			System.out.println("Envia Mail no se pudo recuperar archivo Finasist:"+ nombreArchivo);
			try {
				pldManejador.envioCorreoOmni("Envia Mail no se pudo enviar el archivo SIAFA:"+ nombreArchivo);
			} catch (FinanMadridException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			throw new FinanMadridException(e, "error.general", "cargarArchivoAccounts.");
		}
	}
	/**
	 * cargarArchivoAddresses
	 * @param path
	 * @param listaAddresses
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoAddresses(String path, List<SqlAddresses> listaAddresses,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			log.info("cargarArchivoAddresses"+": Pantalla Generacion Archivos OMNI CRON...");
			FileOmni.generarArchivoTxtAddresses(pldManejador.consultarEncabezadosOmni(SiafaConstantes.Addresses),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses, fechaNombreArchivo), listaAddresses);
			//FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses,fechaNombreArchivo));
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses,fechaNombreArchivo)+".txt");
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);

			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Addresses,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "cargarArchivoAddresses.");
		}
	}
	/**
	 * cargarArchivoCustomers
	 * @param path
	 * @param listaCustomers
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoCustomers(String path, List<SqlCustomers> listaCustomers,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			log.info("cargarArchivoCustomers"+": Pantalla Generacion Archivos OMNI CRON...");
			FileOmni.generarArchivoTxtCustomers(pldManejador.consultarEncabezadosOmni(SiafaConstantes.Customers),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers, fechaNombreArchivo), listaCustomers);
			//FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers,fechaNombreArchivo));
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers,fechaNombreArchivo)+".txt");
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Customers,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "cargarArchivoCustomers.");
		}
	}
	/**
	 * cargarArchivoTransactions
	 * @param path
	 * @param listaTransactions
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoTransactions(String path, List<SqlTransactions> listaTransactions,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			log.info("cargarArchivoTransactions"+": Pantalla Generacion Archivos OMNI CRON...");
			FileOmni.generarArchivoTxtTransactions(pldManejador.consultarEncabezadosOmni(SiafaConstantes.Transactions),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions, fechaNombreArchivo), listaTransactions);
			//FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions,fechaNombreArchivo));
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions,fechaNombreArchivo)+".txt");
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Transactions,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "cargarArchivoTransactions.");
		}
	}	
	
	/**
	 * cargarArchivoLookUps (se genera vacio)
	 * @param path
	 * @param listaTransactions
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoLookUps(String path,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			log.info("cargarArchivoLookUps"+": Pantalla Generacion Archivos OMNI CRON...");
			FileOmni.generarArchivoTxtLookUps(pldManejador.consultarEncabezadosOmni(SiafaConstantes.LookUp),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.LookUp, fechaNombreArchivo));
			//FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.LookUp,fechaNombreArchivo));
			
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.LookUp,fechaNombreArchivo)+".txt");
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.LookUp,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "cargarArchivoTransactions.");
		}
	}	

	/**
	 * cargarArchivoBranches (se genera vacio)
	 * @param path
	 * @param listaTransactions
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoBranches(String path,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			log.info("cargarArchivoBranches"+": Pantalla Generacion Archivos OMNI CRON...");
			FileOmni.generarArchivoTxtBranches(pldManejador.consultarEncabezadosOmni(SiafaConstantes.Branches),path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Branches, fechaNombreArchivo));
			//FTPUtil.enviarArchivoFtpPLd(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Branches,fechaNombreArchivo));
			InputStream input = null;
			input = ArchivoUtil.obtenerInputStream(path, Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Branches,fechaNombreArchivo)+".txt");
			FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.OMNI, TipoServicio.FTP,ProveedorServicio.CIBANCO);
			
			if(ftpServiceClient != null) {
				if(ftpServiceClient.getAccesoServidor() != null) {
					if(ftpServiceClient.getAccesoServidor().getPassword() != null) {
						CadenaB64 cadena = new CadenaB64();
						ftpServiceClient.enviarArchivo("/CargaOMNI_Finanm/",  Parser.obtenerNombreArchivo(GeneracionArchivosOmni.Branches,fechaNombreArchivo)+ ".txt", input,cadena.descifra(ftpServiceClient.getAccesoServidor().getPassword()));
					}
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "cargarArchivoTransactions.");
		}
	}	
	
	private List<String> recuperaArchivo(String path, String fileName) throws IOException {
		List<String> datosArchivo=new ArrayList<String>();
		try {
			FileReader freader = new FileReader(path + fileName);;
			BufferedReader breader = new BufferedReader(freader);
			String dato = null;
			while ((dato = breader.readLine()) != null) {
				System.out.println("info"+dato);
				datosArchivo.add(dato);
			}
			freader.close();
			breader.close();
		} catch (IOException e) {
//			catalogaSiafaErrorParam(e, getClass().getName(), "abrirArchivo");
			throw new IOException(Parametros.MSJ_ARCHIVO);
		}
		return datosArchivo;
	}
	
	
	
	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

}