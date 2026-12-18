package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

public class SqlConsultaLocalizadores implements Serializable {
	private static final long serialVersionUID = 2358475541733718111L;
	
	private Long idOper;
	private String numeroContrato;
	private Date fechaActivacion;
	private String estatus;
	private Date fechaFirma;
	private Long plazo;
	private Double insoluto;
	private Double localizador;
	private String localizadorFinanciado;
	private String fisicoMoral;
	private String cliente;
	private String rfc;
	private String domicilioInstalado;
	private String oficina;
	private String asesor;
	private String coordinador;
	private String marca;
	private String tipo;
	private String vehiculo;
	private Long  modelo;
	private String serie;
	private String correo;
	private String telefono; 
	private Date fechaCaptura;
	private Date fechaInstalacion;
	private String nombreContacto; 
	private String estatusInstalacion;
	private String colonia;
	private String ciudad;
	private String estado;
	private String horaInstalacion;
	private String plazoLocalizador;
	private String contratoEspejo;
	private String usuario;
	private String acceso;
	
	public SqlConsultaLocalizadores() {
		super();
	}

	public SqlConsultaLocalizadores(Long idOper, String numeroContrato, Date fechaActivacion, String estatus,
			Date fechaFirma, Long plazo, Double insoluto, Double localizador, String localizadorFinanciado,
			String fisicoMoral, String cliente, String rfc, String domicilioInstalado, String oficina, String asesor,
			String coordinador, String marca, String tipo, String vehiculo, Long modelo, String serie, String correo,
			String telefono, Date fechaCaptura, Date fechaInstalacion, String nombreContacto, String estatusInstalacion,
			String colonia, String ciudad, String estado, String horaInstalacion, String plazoLocalizador,
			String contratoEspejo, String usuario, String acceso) {
		super();
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.fechaActivacion = fechaActivacion;
		this.estatus = estatus;
		this.fechaFirma = fechaFirma;
		this.plazo = plazo;
		this.insoluto = insoluto;
		this.localizador = localizador;
		this.localizadorFinanciado = localizadorFinanciado;
		this.fisicoMoral = fisicoMoral;
		this.cliente = cliente;
		this.rfc = rfc;
		this.domicilioInstalado = domicilioInstalado;
		this.oficina = oficina;
		this.asesor = asesor;
		this.coordinador = coordinador;
		this.marca = marca;
		this.tipo = tipo;
		this.vehiculo = vehiculo;
		this.modelo = modelo;
		this.serie = serie;
		this.correo = correo;
		this.telefono = telefono;
		this.fechaCaptura = fechaCaptura;
		this.fechaInstalacion = fechaInstalacion;
		this.nombreContacto = nombreContacto;
		this.estatusInstalacion = estatusInstalacion;
		this.colonia = colonia;
		this.ciudad = ciudad;
		this.estado = estado;
		this.horaInstalacion = horaInstalacion;
		this.plazoLocalizador = plazoLocalizador;
		this.contratoEspejo = contratoEspejo;
		this.usuario = usuario;
		this.acceso = acceso;
	}

	public String getCoordinador() {
		return coordinador;
	}
	public void setCoordinador(String coordinador) {
		this.coordinador = coordinador;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Date getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public Double getInsoluto() {
		return insoluto;
	}
	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public String getLocalizadorFinanciado() {
		return localizadorFinanciado;
	}
	public void setLocalizadorFinanciado(String localizadorFinanciado) {
		this.localizadorFinanciado = localizadorFinanciado;
	}
	public String getFisicoMoral() {
		return fisicoMoral;
	}
	public void setFisicoMoral(String fisicoMoral) {
		this.fisicoMoral = fisicoMoral;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getDomicilioInstalado() {
		return domicilioInstalado;
	}
	public void setDomicilioInstalado(String domicilioInstalado) {
		this.domicilioInstalado = domicilioInstalado;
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
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}
	public Long getModelo() {
		return modelo;
	}
	public void setModelo(Long modelo) {
		this.modelo = modelo;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public Date getFechaCaptura() {
		return fechaCaptura;
	}
	public void setFechaCaptura(Date fechaCaptura) {
		this.fechaCaptura = fechaCaptura;
	}
	public Date getFechaInstalacion() {
		return fechaInstalacion;
	}
	public void setFechaInstalacion(Date fechaInstalacion) {
		this.fechaInstalacion = fechaInstalacion;
	}
	public String getNombreContacto() {
		return nombreContacto;
	}
	public void setNombreContacto(String nombreContacto) {
		this.nombreContacto = nombreContacto;
	}
	public String getEstatusInstalacion() {
		return estatusInstalacion;
	}
	public void setEstatusInstalacion(String estatusInstalacion) {
		this.estatusInstalacion = estatusInstalacion;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getHoraInstalacion() {
		return horaInstalacion;
	}
	public void setHoraInstalacion(String horaInstalacion) {
		this.horaInstalacion = horaInstalacion;
	}

	public String getPlazoLocalizador() {
		return plazoLocalizador;
	}

	public void setPlazoLocalizador(String plazoLocalizador) {
		this.plazoLocalizador = plazoLocalizador;
	}

	public String getContratoEspejo() {
		return contratoEspejo;
	}

	public void setContratoEspejo(String contratoEspejo) {
		this.contratoEspejo = contratoEspejo;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getAcceso() {
		return acceso;
	}

	public void setAcceso(String acceso) {
		this.acceso = acceso;
	}
		
}