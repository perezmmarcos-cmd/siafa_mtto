package org.fmm.sc.ftp;

import hildebrando.framework.security.CadenaB64;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang.StringUtils;
import org.fmm.sc.ServerClientException;
import org.fmm.sc.Servicio;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;

/**
 * 
 * 
 * 
 * @author AMARROQUIN
 * 
 */
public class SftpSClient extends FtpSClient {

	
	public SftpSClient(Servicio accesoServidor) {
		super(accesoServidor);
	}
	
	public SftpSClient(Servicio accesoServidor, List<FolderFTP> folderPathList) {
		super(accesoServidor, folderPathList);
	}
	
	
	public void enviarArchivo(Long idFolderPath, String nombreArchivo, InputStream inputStream) throws ServerClientException {
		enviarArchivo(obtenerFolderPath(idFolderPath), nombreArchivo, inputStream);
	}


	
	@SuppressWarnings("unchecked")
	public List<?> obtenerListaArchivos(String folderPath) throws ServerClientException {		
		
		Session session = null;
		ChannelSftp sftp = null;
		try {
			
			session = obtenerSesionSegura();
			sftp = obtenerCanal(session);
			
			String[] directorios = folderPath.split("/");
			for (String directorio: directorios) {
				if (StringUtils.isNotBlank(directorio)) {
					sftp.cd(directorio);
				}
			}
			
			Vector<ChannelSftp.LsEntry> archivosVector = sftp.ls(folderPath);
			List<ChannelSftp.LsEntry> newList = new ArrayList<ChannelSftp.LsEntry>(archivosVector);
			return newList;
		} catch (Exception e) {
			throw new ServerClientException("Error al obtener lista de archivos en directorio " + folderPath + " vía SFTP",e);
		} finally {
			if (sftp != null && sftp.isConnected()) {
				sftp.exit();
				sftp.disconnect();
				if (session != null && session.isConnected()) {
					session.disconnect();	
				}
			}
		}
	}
	
	public byte[] obtenerArchivo(String folderPath, String nombreArchivo) throws ServerClientException {		
		Session session = null;
		ChannelSftp sftp = null;
		try {
			
			session = obtenerSesionSegura();
			sftp = obtenerCanal(session);
			
			String[] directorios = folderPath.split("/");
			for (String directorio: directorios) {
				if (StringUtils.isNotBlank(directorio)) {
					sftp.cd(directorio);
				}
			}
			InputStream input = sftp.get(nombreArchivo);
			if (input == null) {
				throw new FileNotFoundException("Archivo"+nombreArchivo+" no encontrado");
			}
			return IOUtils.toByteArray(input);
		} catch (Exception e) {
			throw new ServerClientException("Error al obtener archivo " + nombreArchivo + " en directorio " + folderPath + " vía SFTP",e);
		} finally {
			if (sftp != null && sftp.isConnected()) {
				sftp.exit();
				sftp.disconnect();
				if (session != null && session.isConnected()) {
					session.disconnect();	
				}
			}
		}
	}
	
	
	public void enviarArchivo(String folderPath, String nombreArchivo, InputStream inputStream) throws ServerClientException {
		
		Session session = null;
		ChannelSftp sftp = null;
		try {
			
			session = obtenerSesionSegura();
			sftp = obtenerCanal(session);
			
			String[] directorios = folderPath.split("/");
			for (String directorio: directorios) {
				if (StringUtils.isNotBlank(directorio)) {
					sftp.cd(directorio);
				}
			}
			sftp.put(inputStream, nombreArchivo);
		} catch (Exception e) {
			throw new ServerClientException("Error al preparar envio de archivo vía FTP",e);
		} finally {
			if (sftp != null && sftp.isConnected()) {
				sftp.exit();
				sftp.disconnect();
				if (session != null && session.isConnected()) {
					session.disconnect();	
				}
			}
		}
	}
	
	private ChannelSftp obtenerCanal(Session session) throws ServerClientException {
		try {
			Channel channel = session.openChannel("sftp");
			ChannelSftp sftp = (ChannelSftp) channel;
			if (servicio.getTimeoutConexion() != null) {
				sftp.connect(servicio.getTimeoutConexion());
			} else {
				sftp.connect();
			}
			return sftp;
		} catch (Exception e) {
			throw new ServerClientException("Error al canal SFTP",e);
		}
	}
	
	private Session obtenerSesionSegura() throws ServerClientException {
		try {
			JSch jsch = new JSch();
			Integer port = servicio.getPort();
			if (port == null) {
				port = 1443;
			}
			
			Session session = jsch.getSession(servicio.getUsername(), servicio.getUri(), port);
 			session.setConfig("PreferredAuthentications", "password");
			
			CadenaB64 cadena = new CadenaB64();	
			String password = cadena.descifra(servicio.getPassword());
			session.setPassword(password);
			
			java.util.Properties config = new java.util.Properties(); 
			config.put("StrictHostKeyChecking", "no");
			session.setConfig(config);
			
			if (servicio.getTimeoutConexion() != null) {
				session.connect(servicio.getTimeoutConexion());
			} else {
				session.connect();
			}
			return session;
		} catch (Exception e) {
			throw new ServerClientException("Error al establecer sesion SFTP",e);
		}
	}

}
