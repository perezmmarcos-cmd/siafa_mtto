package org.fmm.sc.ftp;

import java.io.InputStream;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPReply;
import org.fmm.sc.ServerClient;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.Servicio;

import finanmadrid.constantes.SiafaConstantes;

/**
 * 
 * 
 * 
 * @author AMARROQUIN
 * 
 */
public class FtpSClient extends ServerClient {

	protected List<FolderFTP> folderPathList;
	
	public FtpSClient(Servicio accesoServidor) {
		super(accesoServidor);
	}

	public FtpSClient(Servicio accesoServidor, List<FolderFTP> folderPathList) {
		super(accesoServidor);
		this.folderPathList = folderPathList;
	}

	
	public List<?> obtenerListaArchivos(String folderPath) throws ServerClientException {
		return null;
	}
	
	public byte[] obtenerArchivo(String folderPath, String nombreArchivo) throws ServerClientException {
		return null;
	}
	
	public void enviarArchivo(Long idFolderPath, String nombreArchivo, InputStream inputStream) throws ServerClientException {
		enviarArchivo(obtenerFolderPath(idFolderPath), nombreArchivo, inputStream);
	}

	/**
	 * 
	 * @param folderPath
	 * @param nombreArchivo
	 * @param inputStream
	 * @throws ServerClientException
	 */
	public void enviarArchivo(String folderPath, String nombreArchivo, InputStream inputStream) throws ServerClientException {
		try {
			 FTPClient ftp = new FTPClient();
			 Long cont = SiafaConstantes.CERO_LONG;
			try {
				
				if(servicio.getTimeoutConexion()!=null) {
					ftp.setDefaultTimeout(servicio.getTimeoutConexion());
				}

//				ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
				if(SiafaConstantes.DOS_LONG.equals(servicio.getProveedorServicio().getIdProveedor())){
					ftp.connect(servicio.getUri(),servicio.getPort());
				}else{
					ftp.connect(servicio.getUri());
				}
				
				int respuesta = ftp.getReplyCode();

				if (!FTPReply.isPositiveCompletion(respuesta)) {
					throw new ServerClientException("La comunicación con el servidor FTP no puede ser completada");
				}

				String password = servicio.getPassword();
				if (!ftp.login(servicio.getUsername(), password)) {
					if(servicio.getTimeoutConexion()!=null) {
						ftp.logout();
						cont++;
					}
					throw new ServerClientException("Error de acceso al servidor FTP");
				}
				
				ftp.setFileType(FTP.BINARY_FILE_TYPE);

				String path = "";
				if (StringUtils.isNotBlank(folderPath)) {
					path = folderPath;
				}

				if (!ftp.storeFile(path + nombreArchivo, inputStream)) {
					if(servicio.getTimeoutConexion()!=null) {
						ftp.logout();
						cont++;
					}
					throw new ServerClientException("Almacenamiento incompleto del archivo en el servidor FTP");
				}
				
				ftp.logout();
				if(servicio.getTimeoutConexion()!=null) {
					cont++;
				}

			} finally {
				
				if(servicio.getTimeoutConexion()!=null) {
					if(cont.equals(SiafaConstantes.CERO_LONG)) {
						ftp.logout();
				    }
				}
				
				if (inputStream != null) {
					inputStream.close();
				}
				
				if (ftp != null && ftp.isConnected()) {
					ftp.disconnect();
				}
				
			}
			
		} catch (ServerClientException e) {
			throw e;
		} catch (Exception e) {
			throw new ServerClientException("Error al enviar archivo vía FTP",e);
		}
	}
	
	
	public void enviarArchivo(String folderPath, String nombreArchivo, InputStream inputStream, String passwordClaro) throws ServerClientException {
		try {
			 FTPClient ftp = new FTPClient();
			 Long cont = SiafaConstantes.CERO_LONG;
			try {
				
				if(servicio.getTimeoutConexion()!=null) {
					ftp.setDefaultTimeout(servicio.getTimeoutConexion());
				}

//				ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
				if(SiafaConstantes.DOS_LONG.equals(servicio.getProveedorServicio().getIdProveedor())){
					ftp.connect(servicio.getUri(),servicio.getPort());
				}else{
					ftp.connect(servicio.getUri());
				}
				
				int respuesta = ftp.getReplyCode();

				if (!FTPReply.isPositiveCompletion(respuesta)) {
					throw new ServerClientException("La comunicación con el servidor FTP no puede ser completada");
				}

				String password = passwordClaro;
				if (!ftp.login(servicio.getUsername(), password.trim())) {
					if(servicio.getTimeoutConexion()!=null) {
						ftp.logout();
						cont++;
					}
					throw new ServerClientException("Error de acceso al servidor FTP");
				}
				
				ftp.setFileType(FTP.BINARY_FILE_TYPE);

				String path = "";
				if (StringUtils.isNotBlank(folderPath)) {
					path = folderPath;
				}

				if (!ftp.storeFile(path + nombreArchivo, inputStream)) {
					if(servicio.getTimeoutConexion()!=null) {
						ftp.logout();
						cont++;
					}
					throw new ServerClientException("Almacenamiento incompleto del archivo en el servidor FTP");
				}
				
				ftp.logout();
				if(servicio.getTimeoutConexion()!=null) {
					cont++;
				}

			} finally {
				
				if(servicio.getTimeoutConexion()!=null) {
					if(cont.equals(SiafaConstantes.CERO_LONG)) {
						ftp.logout();
				    }
				}
				
				if (inputStream != null) {
					inputStream.close();
				}
				
				if (ftp != null && ftp.isConnected()) {
					ftp.disconnect();
				}
				
			}
			
		} catch (ServerClientException e) {
			throw e;
		} catch (Exception e) {
			throw new ServerClientException("Error al enviar archivo vía FTP",e);
		}
	}

	protected String obtenerFolderPath(Long idFolderPath) throws ServerClientException {
		try {			
			String folderPath = "";
			if (folderPathList != null && !folderPathList.isEmpty()) {
				
				for (FolderFTP folderFTP : folderPathList) {
					if(folderFTP.getIdFolder().equals(idFolderPath)) {
						folderPath = folderFTP.getFolder();
					}
				}
			} else {
				throw new ServerClientException("No se ha configurado la tabla FolderPath..");
			}	
			return folderPath;
		} catch (Exception e) {
			throw new ServerClientException("Error al obtener la ruta de la carpeta de la tabla de configuración FolderPath..");
		}
	}

	public void setFolderPathList(List<FolderFTP> folderPathList) {
		this.folderPathList = folderPathList;
	}
	
	public void obtenerArchivo(String folderPath, String nombreArchivo, String folderPathDest, String nombreArchivoDest,  String passwordClaro) throws ServerClientException {
		try {
			 FTPClient ftp = new FTPClient();
			 Long cont = SiafaConstantes.CERO_LONG;
			 OutputStream os=null;
			 
			try {
				
				if(servicio.getTimeoutConexion()!=null) {
					ftp.setDefaultTimeout(servicio.getTimeoutConexion());
				}

//				ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
				if(SiafaConstantes.DOS_LONG.equals(servicio.getProveedorServicio().getIdProveedor())){
					ftp.connect(servicio.getUri(),servicio.getPort());
				}else{
					ftp.connect(servicio.getUri());
				}
				
				int respuesta = ftp.getReplyCode();

				if (!FTPReply.isPositiveCompletion(respuesta)) {
					throw new ServerClientException("La comunicación con el servidor FTP no puede ser completada");
				}

				String password = passwordClaro;
				if (!ftp.login(servicio.getUsername(), password.trim())) {
					if(servicio.getTimeoutConexion()!=null) {
						ftp.logout();
						cont++;
					}
					throw new ServerClientException("Error de acceso al servidor FTP");
				}
				
				ftp.setFileType(FTP.BINARY_FILE_TYPE);

				String path = "";
				if (StringUtils.isNotBlank(folderPath)) {
					path = folderPath;
				}//ftp.listFiles()
				os = new BufferedOutputStream(new FileOutputStream(folderPathDest +nombreArchivoDest));
//				if (!ftp.storeFile(path + nombreArchivo, inputStream)) {
				if (!ftp.retrieveFile(path+nombreArchivo, os)) {
					String strRespuesta= "Error al recuperar archivo:"+ftp.getReplyString()+"-" +ftp.getReplyCode() ;
					if(servicio.getTimeoutConexion()!=null) {
						ftp.logout();
						cont++;
					}
					throw new ServerClientException(strRespuesta);
				}
				
				ftp.logout();
				if(servicio.getTimeoutConexion()!=null) {
					cont++;
				}

			} finally {
				
				if(servicio.getTimeoutConexion()!=null) {
					if(cont.equals(SiafaConstantes.CERO_LONG)) {
						ftp.logout();
				    }
				}
				
				if (os != null) {
					os.close();
				}
				if (ftp != null && ftp.isConnected()) {
					ftp.disconnect();
				}
				
			}
			
		} catch (ServerClientException e) {
			throw e;
		} catch (Exception e) {
			throw new ServerClientException("Error al enviar archivo vía FTP",e);
		}
	}
	public ArrayList<String> listarArchivos(String folderPath,String passwordClaro) throws ServerClientException {
		ArrayList<String> archivos = new  ArrayList<String>();
		try {
			 FTPClient ftp = new FTPClient();
			 Long cont = SiafaConstantes.CERO_LONG;
			 OutputStream os=null;
			 
			try {
				
				if(servicio.getTimeoutConexion()!=null) {
					ftp.setDefaultTimeout(servicio.getTimeoutConexion());
				}

//				ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
				if(SiafaConstantes.DOS_LONG.equals(servicio.getProveedorServicio().getIdProveedor())){
					ftp.connect(servicio.getUri(),servicio.getPort());
				}else{
					ftp.connect(servicio.getUri());
				}
				
				int respuesta = ftp.getReplyCode();

				if (!FTPReply.isPositiveCompletion(respuesta)) {
					throw new ServerClientException("La comunicación con el servidor FTP no puede ser completada");
				}

				String password = passwordClaro;
				if (!ftp.login(servicio.getUsername(), password.trim())) {
					if(servicio.getTimeoutConexion()!=null) {
						ftp.logout();
						cont++;
					}
					throw new ServerClientException("Error de acceso al servidor FTP");
				}
				
				ftp.setFileType(FTP.BINARY_FILE_TYPE);

				String path = "";
				if (StringUtils.isNotBlank(folderPath)) {
					path = folderPath;
				}
				
				ftp.changeWorkingDirectory(path);
				
				FTPFile[] files = ftp.listFiles();
				for(FTPFile ftpFile: files) {
					archivos.add(ftpFile.getName());
		            System.out.println(ftpFile.getName());
		        }
				
				ftp.logout();
				if(servicio.getTimeoutConexion()!=null) {
					cont++;
				}

			} finally {
				
				if(servicio.getTimeoutConexion()!=null) {
					if(cont.equals(SiafaConstantes.CERO_LONG)) {
						ftp.logout();
				    }
				}
				
				if (os != null) {
					os.close();
				}
				if (ftp != null && ftp.isConnected()) {
					ftp.disconnect();
				}
			}
			return archivos;
		} catch (ServerClientException e) {
			throw e;
		} catch (Exception e) {
			throw new ServerClientException("Error al enviar archivo vía FTP",e);
		}
	}

	
}
