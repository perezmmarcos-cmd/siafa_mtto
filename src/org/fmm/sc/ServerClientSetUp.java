package org.fmm.sc;

import java.util.ArrayList;
import java.util.List;

import org.fmm.sc.ftp.FolderFTP;
import org.fmm.sc.ws.SoapAction;

import finanmadrid.dominio.serverClients.ws.WSConfiguracion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public abstract class ServerClientSetUp {

	private Long ambiente = WSConfiguracion.DESARROLLO;
	
	private List<Servicio> accesosServidorList = new ArrayList<Servicio>();
	
	private List<SoapAction> soapActionList = new ArrayList<SoapAction>();
	private List<FolderFTP> folderPathList = new ArrayList<FolderFTP>();
	
	
	public ServerClientSetUp(Long ambiente) {
		this.ambiente = ambiente;
		
	}
	
	public ServerClientSetUp(Long ambiente, List<Servicio> accesosServidorList) {
		this.ambiente = ambiente;
		this.accesosServidorList = accesosServidorList;
		
	}
	
	public void initSetUp() {
		configurarAccesos();
	}
	
	public ServerClientSetUp(List<Servicio> accesosServidorList) {
		this.accesosServidorList = accesosServidorList;
	}
	
	protected abstract void configurarAccesos() ;
	
	protected void agregarWebService(Long id, Long ambiente, String uri) {
		Servicio scConfig = new Servicio(id,ambiente, WSConfiguracion.WEB_SERVICE,uri);
		accesosServidorList.add(scConfig);
	}
	
	protected void agregarWebService(Long id, Long ambiente, String uri, Integer timeout) {
		Servicio scConfig = new Servicio(id,ambiente, WSConfiguracion.WEB_SERVICE,uri,timeout);
		accesosServidorList.add(scConfig);
	}
	
	protected void agregarWebService(Long id, Long ambiente, String uri, String keyStorePath) {
		Servicio scConfig = new Servicio(id,ambiente, WSConfiguracion.WEB_SERVICE,uri, keyStorePath);
		accesosServidorList.add(scConfig);
	}
	
	protected void agregarFTP(Long id, Long ambiente, String uri, String username, String password) {
		Servicio scConfig = new Servicio(id,ambiente, WSConfiguracion.FTP, uri, username, password);
		accesosServidorList.add(scConfig);
	}
	
	protected void agregarFTP(Long id, Long ambiente, String uri, String username, String password, Integer timeout) {
		Servicio scConfig = new Servicio(id,ambiente, WSConfiguracion.FTP, uri, username, password,timeout);
		accesosServidorList.add(scConfig);
	}
	
	protected void agregarFTP(Long id, Long ambiente, String uri, String username, String password, String keyStorePath) {
		Servicio scConfig = new Servicio(id,ambiente, WSConfiguracion.FTP, uri, username, password,keyStorePath);
		accesosServidorList.add(scConfig);
	}
	
	protected void agregarSoapAction(Long idSoapAction, Servicio accesoServidor, String action){
		SoapAction soapAction = new SoapAction(idSoapAction, accesoServidor, action);
		soapActionList.add(soapAction);
	}
	
	protected void agregarFolderPath(Long idFolder, String folder, String descripcion){
		FolderFTP folderPath = new FolderFTP(idFolder, folder, descripcion);
		folderPathList.add(folderPath);
	}
	
	public Long getAmbiente() {
		return ambiente;
	}

	public void setAmbiente(Long ambiente) {
		this.ambiente = ambiente;
	}

	public List<Servicio> getAccesosServidorList() {
		return accesosServidorList;
	}

	public void setAccesosServidorList(List<Servicio> accesosServidorList) {
		this.accesosServidorList = accesosServidorList;
	}

}
