package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class SqlConsultaPldRiesgoAlto implements java.io.Serializable {

	private Long idProsOper;
	private String fecha;
	private String usuario;
	private String dictamen;
	private String numeroContrato;
	private String nombre;
	private String estatus;
	private String nivelRiesgo;
	
	
	public SqlConsultaPldRiesgoAlto() {
		super();
	}

	public SqlConsultaPldRiesgoAlto(Long idProsOper, String fecha,
			String usuario, String dictamen, String numeroContrato,
			String nombre) {
		super();
		this.idProsOper = idProsOper;
		this.fecha = fecha;
		this.usuario = usuario;
		this.dictamen = dictamen;
		this.numeroContrato = numeroContrato;
		this.nombre = nombre;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getDictamen() {
		return dictamen;
	}
	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getNivelRiesgo() {
		return nivelRiesgo;
	}

	public void setNivelRiesgo(String nivelRiesgo) {
		this.nivelRiesgo = nivelRiesgo;
	}
	
}