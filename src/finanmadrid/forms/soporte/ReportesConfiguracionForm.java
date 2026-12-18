package finanmadrid.forms.soporte;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.catalogos.SqlColonias;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class ReportesConfiguracionForm extends SoporteSiafaForm {
	
	private static final String PAGE_PARAMETER = "d-5431-p";
	
	private Long idProceso;
	private String descripcion;
	private String activo;
	
	private Boolean guardarExito;
	
	
	private Paginador pagProcesos = new Paginador(PAGE_PARAMETER);
	private List<SqlColonias> procesosList = new ArrayList<SqlColonias>();
	
	public ReportesConfiguracionForm() {
		super();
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

	public List<SqlColonias> getProcesosList() {
		return procesosList;
	}

	public void setProcesosList(List<SqlColonias> procesosList) {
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

	
}

