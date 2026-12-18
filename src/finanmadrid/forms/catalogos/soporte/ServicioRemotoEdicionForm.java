
package finanmadrid.forms.catalogos.soporte;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.catalogos.CatalogosSiafaForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20170922
 * 
 */
@SuppressWarnings("serial")
public class ServicioRemotoEdicionForm extends CatalogosSiafaForm {

	private Long idServicio;
	private Long idTipoServicio;
	private Long idAmbiente;
	private Long idProveedor;

	private String uri;
	private String descripcion;

	private String usuario;
	private String password;
	private String keyStorePath;
	private Integer timeoutConexion;
	private Integer port;
	private String alias;

	private List<ClaveDescripcion> tipoServicioList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> ambienteList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> provedoresList = new ArrayList<ClaveDescripcion>();

	private Boolean guardarExito;
	
	public void reset() {
		this.idServicio = null;
		this.idTipoServicio = null;
		this.idAmbiente = null;
		this.idProveedor = null;
		this.uri = null;
		this.descripcion = null;
		this.keyStorePath = null;
		this.timeoutConexion = null;
		this.port = null;

		this.tipoServicioList = new ArrayList<ClaveDescripcion>();
		this.ambienteList = new ArrayList<ClaveDescripcion>();
		this.provedoresList = new ArrayList<ClaveDescripcion>();

		this.guardarExito = null;
	}

	public Long getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(Long idServicio) {
		this.idServicio = idServicio;
	}

	public Long getIdTipoServicio() {
		return idTipoServicio;
	}

	public void setIdTipoServicio(Long idTipoServicio) {
		this.idTipoServicio = idTipoServicio;
	}

	public Long getIdAmbiente() {
		return idAmbiente;
	}

	public void setIdAmbiente(Long idAmbiente) {
		this.idAmbiente = idAmbiente;
	}

	public Long getIdProveedor() {
		return idProveedor;
	}

	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}

	public String getUri() {
		return uri;
	}

	public void setUri(String uri) {
		this.uri = uri;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getKeyStorePath() {
		return keyStorePath;
	}

	public void setKeyStorePath(String keyStorePath) {
		this.keyStorePath = keyStorePath;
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

	public List<ClaveDescripcion> getTipoServicioList() {
		return tipoServicioList;
	}

	public void setTipoServicioList(List<ClaveDescripcion> tipoServicioList) {
		this.tipoServicioList = tipoServicioList;
	}

	public List<ClaveDescripcion> getAmbienteList() {
		return ambienteList;
	}

	public void setAmbienteList(List<ClaveDescripcion> ambienteList) {
		this.ambienteList = ambienteList;
	}

	public List<ClaveDescripcion> getProvedoresList() {
		return provedoresList;
	}

	public void setProvedoresList(List<ClaveDescripcion> provedoresList) {
		this.provedoresList = provedoresList;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

}
