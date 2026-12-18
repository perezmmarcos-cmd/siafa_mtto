package finanmadrid.forms.catalogos.soporte;

import java.util.ArrayList;
import java.util.List;

import org.fmm.sc.Servicio;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.catalogos.CatalogosSiafaForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20180531
 * 
 */
@SuppressWarnings("serial")
public class ServiciosRemotosForm extends CatalogosSiafaForm {

	private Long idServicio;
	
	private Long idTipoServicio;
	private Long idAmbiente;
	private Long idProveedor;
	
	private String uri;
	private String descripcion;
	
	private List<ClaveDescripcion> tipoServicioList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> ambienteList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> provedoresList = new ArrayList<ClaveDescripcion>();
	
	private List<Servicio> serviciosList = new ArrayList<Servicio>();
	
	
	public void reset(){
		this.idServicio = null;
		this.idTipoServicio = null;
		this.idAmbiente = null;
		this.idProveedor = null;
		this.uri = null;
		this.descripcion = null;

		this.tipoServicioList = new ArrayList<ClaveDescripcion>();
		this.ambienteList = new ArrayList<ClaveDescripcion>();
		this.provedoresList = new ArrayList<ClaveDescripcion>();
		
		this.serviciosList = new ArrayList<Servicio>();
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

	public List<Servicio> getServiciosList() {
		return serviciosList;
	}

	public void setServiciosList(List<Servicio> serviciosList) {
		this.serviciosList = serviciosList;
	}

}
