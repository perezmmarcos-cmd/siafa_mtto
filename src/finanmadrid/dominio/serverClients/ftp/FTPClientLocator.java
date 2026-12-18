package finanmadrid.dominio.serverClients.ftp;

import java.util.Map;

import org.fmm.sc.ftp.FtpSClient;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class FTPClientLocator {

	
	
	public final static String FTP_EXPEDIENTES = "expedientes";
	public final static String FTP_FINANMADRID = "finanmadrid";
	public final static String FTP_PLD = "pld";
	
	
	private Map<String,FtpSClient> ftpMap;


	public  FtpSClient getCliente(String idFtp) {
		return ftpMap.get(idFtp);
	}
	
	
	public void setServiciosMap(Map<String, FtpSClient> ftpMap) {
		this.ftpMap = ftpMap;
	}
	
	
}
