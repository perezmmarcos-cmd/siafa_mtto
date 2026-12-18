package finanmadrid.forms.soporte;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.catalogos.CatalogosSiafaForm;
import finanmadrid.persistencia.pojo.soporte.SqlProcesosActivos;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class ProcesosActivosForm extends CatalogosSiafaForm {
	
	private static final String PAGE_PARAMETER = "d-16525-p";
	
	private Long id;
	private Long idProceso;
	private String descripcion;
	private String activo;
	
	private List<ClaveDescripcion> catProcesosList = new ArrayList<ClaveDescripcion>();
	private List<NombreValor> catActivoList = new ArrayList<NombreValor>();
	
	private Boolean guardarExito;
	
	
	private Paginador pagProcesos = new Paginador(PAGE_PARAMETER,20);
	private List<SqlProcesosActivos> procesosList = new ArrayList<SqlProcesosActivos>();
	
	public ProcesosActivosForm() {
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public Paginador getPagProcesos() {
		return pagProcesos;
	}

	public void setPagProcesos(Paginador pagProcesos) {
		this.pagProcesos = pagProcesos;
	}

	public List<SqlProcesosActivos> getProcesosList() {
		return procesosList;
	}

	public void setProcesosList(List<SqlProcesosActivos> procesosList) {
		this.procesosList = procesosList;
	}

	public static String getPageParameter() {
		return PAGE_PARAMETER;
	}

	public Long getIdProceso() {
		return idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}

	public List<ClaveDescripcion> getCatProcesosList() {
		return catProcesosList;
	}

	public void setCatProcesosList(List<ClaveDescripcion> catProcesosList) {
		this.catProcesosList = catProcesosList;
	}

	public List<NombreValor> getCatActivoList() {
		return catActivoList;
	}

	public void setCatActivoList(List<NombreValor> catActivoList) {
		this.catActivoList = catActivoList;
	}

	
}

