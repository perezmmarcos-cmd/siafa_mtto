package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlConsultaListasNegras implements Serializable {
	
	private Long idListasNegras;
	private Long idProsOper ;
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;
	private String rol;
	private String tipoCarga;
	private String institucionBancaria;
	private String identificacion;
	private String comprobanteIngresos;
	private String comprobanteDomicilio;
	private String estudioVisita;
	private String comentariosRelevantes;
	private String presuntamente;
	private Date fecha;
	private String estatus;
	private String tipoBusqueda;
	
	public SqlConsultaListasNegras() {
		super();
	}

	public SqlConsultaListasNegras(Long idListasNegras, Long idProsOper, String rfc, String nombre, String paterno,
			String materno, String rol, String tipoCarga, String institucionBancaria, String identificacion,
			String comprobanteIngresos, String comprobanteDomicilio, String estudioVisita, String comentariosRelevantes,
			String presuntamente, Date fecha, String estatus, String tipoBusqueda) {
		super();
		this.idListasNegras = idListasNegras;
		this.idProsOper = idProsOper;
		this.rfc = rfc;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.rol = rol;
		this.tipoCarga = tipoCarga;
		this.institucionBancaria = institucionBancaria;
		this.identificacion = identificacion;
		this.comprobanteIngresos = comprobanteIngresos;
		this.comprobanteDomicilio = comprobanteDomicilio;
		this.estudioVisita = estudioVisita;
		this.comentariosRelevantes = comentariosRelevantes;
		this.presuntamente = presuntamente;
		this.fecha = fecha;
		this.estatus = estatus;
		this.tipoBusqueda = tipoBusqueda;
	}



	public Long getIdListasNegras() {
		return idListasNegras;
	}

	public void setIdListasNegras(Long idListasNegras) {
		this.idListasNegras = idListasNegras;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	}

	public String getTipoCarga() {
		return tipoCarga;
	}

	public void setTipoCarga(String tipoCarga) {
		this.tipoCarga = tipoCarga;
	}

	public String getInstitucionBancaria() {
		return institucionBancaria;
	}

	public void setInstitucionBancaria(String institucionBancaria) {
		this.institucionBancaria = institucionBancaria;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}

	public String getComprobanteIngresos() {
		return comprobanteIngresos;
	}

	public void setComprobanteIngresos(String comprobanteIngresos) {
		this.comprobanteIngresos = comprobanteIngresos;
	}

	public String getComprobanteDomicilio() {
		return comprobanteDomicilio;
	}

	public void setComprobanteDomicilio(String comprobanteDomicilio) {
		this.comprobanteDomicilio = comprobanteDomicilio;
	}

	public String getEstudioVisita() {
		return estudioVisita;
	}

	public void setEstudioVisita(String estudioVisita) {
		this.estudioVisita = estudioVisita;
	}

	public String getComentariosRelevantes() {
		return comentariosRelevantes;
	}

	public void setComentariosRelevantes(String comentariosRelevantes) {
		this.comentariosRelevantes = comentariosRelevantes;
	}

	public String getPresuntamente() {
		return presuntamente;
	}

	public void setPresuntamente(String presuntamente) {
		this.presuntamente = presuntamente;
	}
	
	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public String getTipoBusqueda() {
		return tipoBusqueda;
	}

	public void setTipoBusqueda(String tipoBusqueda) {
		this.tipoBusqueda = tipoBusqueda;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	
	
}
