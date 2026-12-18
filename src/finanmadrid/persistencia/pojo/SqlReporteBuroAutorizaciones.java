package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlReporteBuroAutorizaciones implements Serializable {

	private static final long serialVersionUID = -4635345975428334051L;
	
	private Long   idAutenticacion;
	private Long   idProsOper;
	private String fecha;
	private String numControl;
	private String usuario;
	private String cliente;
	private String tipoProspecto;
	private String formaAutenticacion;
	private String estatus;
	private String oficina;
	private String asesor;
	private String estatusOper;
	private String vendedor;
	private String sucursalCi;
	private String regionalCi;
	
	
	public SqlReporteBuroAutorizaciones() {
		super();
	}

	public SqlReporteBuroAutorizaciones(Long idAutenticacion, Long idProsOper, String fecha, String numControl, String usuario, String cliente, String tipoProspecto, String formaAutenticacion,
			String estatus, String oficina, String asesor, String estatusOper) {
		super();
		this.idAutenticacion = idAutenticacion;
		this.idProsOper = idProsOper;
		this.fecha = fecha;
		this.numControl = numControl;
		this.usuario = usuario;
		this.cliente = cliente;
		this.tipoProspecto = tipoProspecto;
		this.formaAutenticacion = formaAutenticacion;
		this.estatus = estatus;
		this.oficina = oficina;
		this.asesor = asesor;
		this.estatusOper = estatusOper;
	}
	
	
	public String getSucursalCi() {
		return sucursalCi;
	}

	public void setSucursalCi(String sucursalCi) {
		this.sucursalCi = sucursalCi;
	}

	public String getRegionalCi() {
		return regionalCi;
	}

	public void setRegionalCi(String regionalCi) {
		this.regionalCi = regionalCi;
	}

	public String getVendedor() {
		return vendedor;
	}

	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}

	public Long getIdAutenticacion() {
		return idAutenticacion;
	}

	public void setIdAutenticacion(Long idAutenticacion) {
		this.idAutenticacion = idAutenticacion;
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

	public String getNumControl() {
		return numControl;
	}

	public void setNumControl(String numControl) {
		this.numControl = numControl;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getTipoProspecto() {
		return tipoProspecto;
	}

	public void setTipoProspecto(String tipoProspecto) {
		this.tipoProspecto = tipoProspecto;
	}

	public String getFormaAutenticacion() {
		return formaAutenticacion;
	}

	public void setFormaAutenticacion(String formaAutenticacion) {
		this.formaAutenticacion = formaAutenticacion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesor() {
		return asesor;
	}

	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}

	public String getEstatusOper() {
		return estatusOper;
	}

	public void setEstatusOper(String estatusOper) {
		this.estatusOper = estatusOper;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
}
