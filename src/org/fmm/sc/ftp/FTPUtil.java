package org.fmm.sc.ftp;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.SocketException;

import org.apache.commons.net.ftp.FTPClient;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * 
 * @author MCHAVEZ
 *
 */

public class FTPUtil {

	public static void enviarArchivoFTP (String ruta, String nombreArchivo, int procedencia){
		FTPClient ftpClient = new FTPClient();  
		FileInputStream inputStream = null;
		int count = 0;

		try {
			
			String cpFtp = ParametrosSistema.obtenerValor(IndiceParametros.FTP_IP_SERVIDOR);
			String cpUsr = ParametrosSistema.obtenerValor(IndiceParametros.FTP_USUARIO);
			String cpPwd = ParametrosSistema.obtenerValor(IndiceParametros.FTP_PASSWORD);
			String cpPro = ParametrosSistema.obtenerValor(IndiceParametros.FTP_PROVEEDOR);
			String cpCom = ParametrosSistema.obtenerValor(IndiceParametros.FTP_COMISION);
			String cpCon = ParametrosSistema.obtenerValor(IndiceParametros.FTP_CONTABLES);
			String cpScr = ParametrosSistema.obtenerValor(IndiceParametros.FTP_SCREENING);
			
			ftpClient.connect(cpFtp);
			boolean login = ftpClient.login(cpUsr, cpPwd);
			//ftpClient.connect("100.167.2.201");
			//boolean login = ftpClient.login("mchavez", "Mexico08");
			
			if(login){
				boolean uploaded = false;
				if(procedencia == 4){
					inputStream = new FileInputStream(new File(ruta+nombreArchivo+".xls"));
				}else{
					inputStream = new FileInputStream(ruta+nombreArchivo+".txt");
				}
				
				if(procedencia == 1){
					uploaded = ftpClient.storeFile(cpPro+nombreArchivo+".txt", inputStream);
				}else if(procedencia == 2){
					uploaded = ftpClient.storeFile(cpCom+nombreArchivo+".txt", inputStream);
				}else if(procedencia == 3){
					uploaded = ftpClient.storeFile(cpCon+nombreArchivo+".txt", inputStream);
				}else if(procedencia == 4){
					ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
					uploaded = ftpClient.storeFile(cpScr+nombreArchivo+".xls", inputStream);
				}
				
				for(count=1; count<100; count++){
					if(uploaded){
						break;
					}else{
						if(procedencia == 1){
							uploaded = ftpClient.storeFile("//Proveedores//"+nombreArchivo+"("+count+")"+".txt", inputStream);
							count++;
						}else if(procedencia == 2){
							uploaded = ftpClient.storeFile("//Comisionistas//"+nombreArchivo+"("+count+")"+".txt", inputStream);
							count++;
						}else if(procedencia == 3){
							uploaded = ftpClient.storeFile("Archivos_Contables_SIAFA//"+nombreArchivo+"("+count+")"+".txt", inputStream);
							count++;
						}else if(procedencia == 4){
							uploaded = ftpClient.storeFile("Sistemas//Screening//"+nombreArchivo+"("+count+")"+".xls", inputStream);
							count++;
						}
					}
				}
				
				boolean logout = ftpClient.logout();
				if(logout){
					//System.out.println("BYE");
				}else{
					//System.out.println("PFFFT");
				}
				
			}
		}catch (SocketException e){
			e.printStackTrace();
		}catch (IOException e){
			e.printStackTrace();
		}finally{
			try{
				ftpClient.disconnect();
			}catch(IOException e){
				e.printStackTrace();
			}
		}
	}
	
	
	public static void enviarArchivoFtpPLd (String ruta, String nombreArchivo) {
		FTPClient ftpClient = new FTPClient();  
		FileInputStream inputStream = null;

		try {
			
			String cpFtp = ParametrosSistema.obtenerValor(IndiceParametros.FTP_HOST_OMNI);
			String cpUsr = ParametrosSistema.obtenerValor(IndiceParametros.FTP_USUARIO_OMNI);
			String cpPwd = ParametrosSistema.obtenerValor(IndiceParametros.FTP_PASSWORD_OMNI);
			
			ftpClient.connect(cpFtp);
			boolean login = ftpClient.login(cpUsr,cpPwd);
			//Omni//
			//OMNIEnterprise_AML//UPLOAD//DATAUPLOAD//
			if(login){
				inputStream = new FileInputStream(ruta+""+nombreArchivo+".txt");
				ftpClient.storeFile(nombreArchivo+".txt", inputStream);
				ftpClient.logout();
				
			}
		}catch (SocketException e){
			e.printStackTrace();
		}catch (IOException e){
			e.printStackTrace();
		}finally{
			try{
				ftpClient.disconnect();
				
				if (inputStream != null) {
					inputStream.close();
				}
					
			}catch(IOException e){
				e.printStackTrace();
			}
		}
	}
	
	
	public static void enviarArchivoFtpCobros(String ruta, String nombreArchivo
			, String host, String usuario, String password) {
		FTPClient ftpClient = new FTPClient();  
		FileInputStream inputStream = null;

		try {
			//String cpFtp = ParametrosSistema.obtenerValor(IndiceParametros.FTP_HOST_OMNI);
			//String cpUsr = ParametrosSistema.obtenerValor(IndiceParametros.FTP_USUARIO_OMNI);
			//String cpPwd = ParametrosSistema.obtenerValor(IndiceParametros.FTP_PASSWORD_OMNI);
			
			ftpClient.connect(host);
			boolean login = ftpClient.login(usuario,password);
			//Omni//
			//OMNIEnterprise_AML//UPLOAD//DATAUPLOAD//
			if(login){
				inputStream = new FileInputStream(ruta+""+nombreArchivo+".txt");
				ftpClient.storeFile(nombreArchivo+".txt", inputStream);
				ftpClient.logout();
				
			}
		}catch (SocketException e){
			e.printStackTrace();
		}catch (IOException e){
			e.printStackTrace();
		}finally{
			try{
				ftpClient.disconnect();
				
				if (inputStream != null) {
					inputStream.close();
				}
					
			}catch(IOException e){
				e.printStackTrace();
			}
		}
	}
//	public static int enviarArchivoFtpGenerico(String ruta, String pathFtp,String nombreArchivo
//			, String host, String usuario, String password) throws FinanMadridException {
//		FTPClient ftpClient = new FTPClient();  
//		FileInputStream inputStream = null;
//		
//		
//		try {
//			
//			ftpClient.connect(host);
//			boolean login = ftpClient.login(usuario,password);
//			
//			if(login){
//				inputStream = new FileInputStream(ruta+""+nombreArchivo+".txt");
//				ftpClient.storeFile(pathFtp + nombreArchivo+".txt", inputStream);
//				ftpClient.logout();
//				return 0;
//			}else{
//				return 1;
//			}
//		}catch (SocketException e){
//			e.printStackTrace();
//			return 1;
//		}catch (IOException e){
//			e.printStackTrace();
//			return 1;
//		}finally{
//			try{
//				ftpClient.disconnect();
//				
//				if (inputStream != null) {
//					inputStream.close();
//				}
//					
//			}catch(IOException e){
//				e.printStackTrace();
//				return 1;
//			}
//		}
//	}
	
	
//	public boolean CargaArchivoFTP(FormFile Archivo, MessageResources msgScr) {
//		boolean error = false;
//		String server = "", username = "", password = "", remoto = "";
//		int respuesta = 0;
////		MensajeError = "";
//		try {
//			CatParametrosDAO catPar = new CatParametrosDAO();
//			// DOCUMENTUM FTP SERVER
//			server = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_SERVER_DBNDX"))).getValor();
//			// DOCUMENTUM FTP SERVER USR
//			username = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_USR_DBNDX"))).getValor();
//			// DOCUMENTUM FTP SERVER PWD
//			password = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_PWD_DBNDX"))).getValor();
//			// DOCUMENTUM FTP SERVER FOLDER
//			if(catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_FOLDER_DBNDX"))).getValor() != null){
//				remoto = catPar.findById(Long.parseLong(msgScr.getMessage("tablaDoc.FTP_FOLDER_DBNDX"))).getValor() + Archivo.getFileName();
//			}else{
//				remoto = ""+ Archivo.getFileName();
//			}
//			
////			tamanioArchivo = Double.valueOf(Archivo.getFileSize()+"");
//			
//		} catch (RuntimeException e) {
//			e.printStackTrace();
//			error = true;
////			MensajeError += e.getMessage() + "\n";
//		}
//
//		if (!error) {
//			FTPClient ftp = new FTPClient();
//			ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
//			try {
//				ftp.connect(server);
//
//				// Al finalizar la conexion, verificar la respuesta para validar
//				// el exito.
//				respuesta = ftp.getReplyCode();
//
//				if (!FTPReply.isPositiveCompletion(respuesta)) {
//					ftp.disconnect();
//					error = true;
////					MensajeError += "La comunicación con el servidor FTP no puede ser completada" + "\n";
//				}
//			} catch (IOException e) {
//				error = true;
////				MensajeError += e.getMessage() + "\n";
//				if (ftp.isConnected()) {
//					try {
//						ftp.disconnect();
//					} catch (IOException f) {
//						f.printStackTrace();
////						MensajeError += f.getMessage() + "\n";
//					}
//				}
//				e.printStackTrace();
//			}
//
//			if (!error) {
//				try {
//					if (!ftp.login(username, password)) {
//						ftp.logout();
//						error = true;
////						MensajeError += "Error de acceso al servidor FTP" + "\n";
//					}
//					if (!error) {
//						ftp.setFileType(com.oroinc.net.ftp.FTP.BINARY_FILE_TYPE);
//						InputStream input = Archivo.getInputStream();
//
//						if (!ftp.storeFile(remoto, input)) {
//							error = true;
////							MensajeError += "Almacenamiento incompleto del archivo en el servidor FTP" + "\n";
//						}
//						input.close();
//						ftp.logout();
//					}
//				} catch (FTPConnectionClosedException e) {
//					error = true;
//					e.printStackTrace();
////					MensajeError += e.getMessage() + "\n";
//				} catch (IOException e) {
//					error = true;
//					e.printStackTrace();
////					MensajeError += e.getMessage() + "\n";
//				} finally {
//					if (ftp.isConnected()) {
//						try {
//							ftp.disconnect();
//						} catch (IOException f) {
//							error = true;
////							MensajeError += f.getMessage() + "\n";
//						}
//					}
//				}
//			}
//		}
//		return !error;
//	}
	
	public static void enviarArchivoFTPCsv(String ruta, String nombreArchivo, int procedencia){
		FTPClient ftpClient = new FTPClient();  
		FileInputStream inputStream = null;
		int count = 0;

		try {
			
			String cpFtp = ParametrosSistema.obtenerValor(IndiceParametros.FTP_IP_SERVIDOR);
			String cpUsr = ParametrosSistema.obtenerValor(IndiceParametros.FTP_USUARIO);
			String cpPwd = ParametrosSistema.obtenerValor(IndiceParametros.FTP_PASSWORD);
			String cpPro = ParametrosSistema.obtenerValor(IndiceParametros.FTP_PROVEEDOR);
			String cpCom = ParametrosSistema.obtenerValor(IndiceParametros.FTP_COMISION);
			String cpCon = ParametrosSistema.obtenerValor(IndiceParametros.FTP_CONTABLES);
			String cpScr = ParametrosSistema.obtenerValor(IndiceParametros.FTP_SCREENING);
			
			ftpClient.connect(cpFtp);
			boolean login = ftpClient.login(cpUsr, cpPwd);
			//ftpClient.connect("100.167.2.201");
			//boolean login = ftpClient.login("mchavez", "Mexico08");
			
			if(login){
				boolean uploaded = false;
				if(procedencia == 4){
					inputStream = new FileInputStream(new File(ruta+nombreArchivo+".xls"));
				}else{
					inputStream = new FileInputStream(ruta+nombreArchivo+".csv");
				}
				
				if(procedencia == 1){
					uploaded = ftpClient.storeFile(cpPro+nombreArchivo+".csv", inputStream);
				}else if(procedencia == 2){
					uploaded = ftpClient.storeFile(cpCom+nombreArchivo+".csv", inputStream);
				}else if(procedencia == 3){
					uploaded = ftpClient.storeFile(cpCon+nombreArchivo+".csv", inputStream);
				}else if(procedencia == 4){
					ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
					uploaded = ftpClient.storeFile(cpScr+nombreArchivo+".xls", inputStream);
				}
				
				for(count=1; count<100; count++){
					if(uploaded){
						break;
					}else{
						if(procedencia == 1){
							uploaded = ftpClient.storeFile("//Proveedores//"+nombreArchivo+"("+count+")"+".csv", inputStream);
							count++;
						}else if(procedencia == 2){
							uploaded = ftpClient.storeFile("//Comisionistas//"+nombreArchivo+"("+count+")"+".csv", inputStream);
							count++;
						}else if(procedencia == 3){
							uploaded = ftpClient.storeFile("Archivos_Contables_SIAFA//"+nombreArchivo+"("+count+")"+".csv", inputStream);
							count++;
						}else if(procedencia == 4){
							uploaded = ftpClient.storeFile("Sistemas//Screening//"+nombreArchivo+"("+count+")"+".csv", inputStream);
							count++;
						}
					}
				}
				
				boolean logout = ftpClient.logout();
				if(logout){
					//System.out.println("BYE");
				}else{
					//System.out.println("PFFFT");
				}
				
			}
		}catch (SocketException e){
			e.printStackTrace();
		}catch (IOException e){
			e.printStackTrace();
		}finally{
			try{
				ftpClient.disconnect();
			}catch(IOException e){
				e.printStackTrace();
			}
		}
	}
	
	
}
