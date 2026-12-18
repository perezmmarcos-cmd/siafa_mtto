package org.fmm.sc;

import java.io.Serializable;

/**
 * 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class Servicio implements Serializable {
	
	private static final long serialVersionUID = -5295239406119993881L;
	
	protected Long idServicio;
	protected TipoServicio tipoServicio;
    protected ProveedorServicio proveedorServicio;
	protected Ambiente ambiente;

	protected String descripcion;
	
	protected String uri;
	protected String keyStorePath;
	
	protected String username;
	protected String password;
	
	protected Integer timeoutConexion;
	
	protected Integer port;
	protected String alias;
			
	
	public Servicio() {
		super();
	}

	
	
	public Servicio(Long idServicio, TipoServicio tipoServicio, ProveedorServicio proveedorServicio, Ambiente ambiente) {
		super();
		this.idServicio = idServicio;
		this.tipoServicio = tipoServicio;
		this.proveedorServicio = proveedorServicio;
		this.ambiente = ambiente;
	}



	public Servicio(Long idServicio, Long ambiente, Long tipoServidor, String uri) {
		super();
		this.idServicio = idServicio;
		this.ambiente = new Ambiente(ambiente);
		this.tipoServicio = new TipoServicio(tipoServidor);
		this.uri = uri;
	}
	
	/**
	 * 
	 * @param uri
	 * @param actionMap
	 */
	public Servicio(Long idAcceso, Long ambiente, Long tipoServidor, String uri, Integer timeoutConexion) {
		super();
		this.idServicio = idAcceso;
		this.ambiente = new Ambiente(ambiente);
		this.tipoServicio = new TipoServicio(tipoServidor);
		this.uri = uri;
		this.timeoutConexion = timeoutConexion;
	}
	
	/**
	 * 
	 * @param idAcceso
	 * @param ambiente
	 * @param tipoServidor
	 * @param uri
	 * @param keyStorePath
	 */
	public Servicio(Long idAcceso, Long ambiente, Long tipoServidor, String uri, String keyStorePath) {
		super();
		this.idServicio = idAcceso;
		this.ambiente = new Ambiente(ambiente);
		this.tipoServicio = new TipoServicio(tipoServidor);
		this.uri = uri;
		this.keyStorePath = keyStorePath;
	}
	
	/**
	 * 
	 * @param idAcceso
	 * @param ambiente
	 * @param tipoServidor
	 * @param uri
	 * @param timeoutConexion
	 * @param keyStorePath
	 */
	public Servicio(Long idAcceso, Long ambiente, Long tipoServidor, String uri, Integer timeoutConexion, String keyStorePath) {
		super();
		this.idServicio = idAcceso;
		this.ambiente = new Ambiente(ambiente);
		this.tipoServicio = new TipoServicio(tipoServidor);
		this.uri = uri;
		this.timeoutConexion = timeoutConexion;
		this.keyStorePath = keyStorePath;
	}

	
	/**
	 * 
	 * @param uri
	 * @param actionMap
	 * @param username
	 * @param password
	 */
	public Servicio(Long idAcceso, Long ambiente, Long tipoServidor, String uri, String username, String password) {
		super();
		this.idServicio = idAcceso;
		this.ambiente = new Ambiente(ambiente);
		this.uri = uri;
		this.username = username;
		this.password = password;
		this.tipoServicio = new TipoServicio(tipoServidor);
	}
	
	public Servicio(Long idAcceso, Long ambiente, Long tipoServidor, String uri, String username, String password, Integer timeoutConexion) {
		super();
		this.idServicio = idAcceso;
		this.ambiente = new Ambiente(ambiente);
		this.uri = uri;
		this.username = username;
		this.password = password;
		this.tipoServicio = new TipoServicio(tipoServidor);
		this.timeoutConexion = timeoutConexion;
	}
	
	public Servicio(Long idAcceso, Long ambiente, Long tipoServidor, String uri, String username, String password, String keyStorePath) {
		super();
		this.idServicio = idAcceso;
		this.ambiente = new Ambiente(ambiente);
		this.uri = uri;
		this.username = username;
		this.password = password;
		this.tipoServicio = new TipoServicio(tipoServidor);
		this.keyStorePath = keyStorePath;
	}

	public Servicio(Long idAcceso, Long ambiente, Long tipoServidor, String uri, String username, String password, Integer timeoutConexion, String keyStorePath) {
		super();
		this.idServicio = idAcceso;
		this.ambiente = new Ambiente(ambiente);
		this.uri = uri;
		this.username = username;
		this.password = password;
		this.tipoServicio = new TipoServicio(tipoServidor);
		this.timeoutConexion = timeoutConexion;
		this.keyStorePath = keyStorePath;
	}
	
	public Servicio(Long idServicio, TipoServicio tipoServicio, ProveedorServicio proveedorServicio, Ambiente ambiente, String descripcion, String uri, String keyStorePath, String username,
			String password, Integer timeoutConexion, Integer port, String alias) {
		super();
		this.idServicio = idServicio;
		this.tipoServicio = tipoServicio;
		this.proveedorServicio = proveedorServicio;
		this.ambiente = ambiente;
		this.descripcion = descripcion;
		this.uri = uri;
		this.keyStorePath = keyStorePath;
		this.username = username;
		this.password = password;
		this.timeoutConexion = timeoutConexion;
		this.port = port;
		this.alias = alias;
	}


	public Long getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(Long idServicio) {
		this.idServicio = idServicio;
	}

	public TipoServicio getTipoServicio() {
		return tipoServicio;
	}

	public void setTipoServicio(TipoServicio tipoServicio) {
		this.tipoServicio = tipoServicio;
	}

	public String getUri() {
		return uri;
	}

	public void setUri(String uri) {
		this.uri = uri;
	}

	public String getKeyStorePath() {
		return keyStorePath;
	}

	public void setKeyStorePath(String keyStorePath) {
		this.keyStorePath = keyStorePath;
	}

	public Ambiente getAmbiente() {
		return ambiente;
	}

	public void setAmbiente(Ambiente ambiente) {
		this.ambiente = ambiente;
	}
	
	public ProveedorServicio getProveedorServicio() {
		return proveedorServicio;
	}

	public void setProveedorServicio(ProveedorServicio proveedorServicio) {
		this.proveedorServicio = proveedorServicio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Integer getTimeoutConexion() {
		return timeoutConexion;
	}

	public void setTimeoutConexion(Integer timeoutConexion) {
		this.timeoutConexion = timeoutConexion;
	}

	public Integer getPort() {
		return port;
	}

	public void setPort(Integer port) {
		this.port = port;
	}



	public String getAlias() {
		return alias;
	}



	public void setAlias(String alias) {
		this.alias = alias;
	}


}
