package finanmadrid.persistencia.pojo.reportes;

public class SqlConsultaIndicadorVenta implements java.io.Serializable {
	private static final long serialVersionUID = 4459673525317096183L;
	
	private Long   idPropietario;
	private Long   idPeriodo;
	private String propietario;
	private String periodo;
	
	public SqlConsultaIndicadorVenta() {
		super();
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	

}
