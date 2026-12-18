package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlDatosApertura implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   idProsOper;
	private String oficina;
	private String asesor;
	private String tipoProveedor;
	private String otrosTipoProveedor;
	private String nombre;
	private String paterno;
	private String materno;
	private String rfc;
	private String numeroIdentifFiscal;
	private String nacionalidad;
	private String efirma;
	private String calle;
	private String tipoCalle;
	private String noExt;
	private String noInt;
	private String colonia;
	private String ciudad;
	private String estado;
	private String cp;
	private String pais;
	private String nombreCompleto;
	private Date fechaEntrada;
	private String tipo_domicilio;
	
	
	public SqlDatosApertura() {

	}

	
	
	

	public SqlDatosApertura(Long idProsOper, String oficina, String asesor,
			String tipoProveedor, String otrosTipoProveedor, String nombre,
			String paterno, String materno, String rfc,
			String numeroIdentifFiscal, String nacionalidad, String efirma,
			String calle, String tipoCalle, String noExt, String noInt,
			String colonia, String ciudad, String estado, String cp,
			String pais, String nombreCompleto, Date fechaEntrada,
			String tipoDomicilio) {
		super();
		this.idProsOper = idProsOper;
		this.oficina = oficina;
		this.asesor = asesor;
		this.tipoProveedor = tipoProveedor;
		this.otrosTipoProveedor = otrosTipoProveedor;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.rfc = rfc;
		this.numeroIdentifFiscal = numeroIdentifFiscal;
		this.nacionalidad = nacionalidad;
		this.efirma = efirma;
		this.calle = calle;
		this.tipoCalle = tipoCalle;
		this.noExt = noExt;
		this.noInt = noInt;
		this.colonia = colonia;
		this.ciudad = ciudad;
		this.estado = estado;
		this.cp = cp;
		this.pais = pais;
		this.nombreCompleto = nombreCompleto;
		this.fechaEntrada = fechaEntrada;
		tipo_domicilio = tipoDomicilio;
	}





	public String getTipo_domicilio() {
		return tipo_domicilio;
	}

	public void setTipo_domicilio(String tipoDomicilio) {
		tipo_domicilio = tipoDomicilio;
	}

	public Date getFechaEntrada() {
		return fechaEntrada;
	}

	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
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





	public String getRfc() {
		return rfc;
	}





	public void setRfc(String rfc) {
		this.rfc = rfc;
	}





	public String getNumeroIdentifFiscal() {
		return numeroIdentifFiscal;
	}





	public void setNumeroIdentifFiscal(String numeroIdentifFiscal) {
		this.numeroIdentifFiscal = numeroIdentifFiscal;
	}





	public String getNacionalidad() {
		return nacionalidad;
	}





	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}





	public String getEfirma() {
		return efirma;
	}





	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}





	public String getCalle() {
		return calle;
	}





	public void setCalle(String calle) {
		this.calle = calle;
	}





	public String getTipoCalle() {
		return tipoCalle;
	}





	public void setTipoCalle(String tipoCalle) {
		this.tipoCalle = tipoCalle;
	}





	public String getNoExt() {
		return noExt;
	}





	public void setNoExt(String noExt) {
		this.noExt = noExt;
	}





	public String getNoInt() {
		return noInt;
	}





	public void setNoInt(String noInt) {
		this.noInt = noInt;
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





	public String getCp() {
		return cp;
	}





	public void setCp(String cp) {
		this.cp = cp;
	}





	public String getPais() {
		return pais;
	}





	public void setPais(String pais) {
		this.pais = pais;
	}





	public String getTipoProveedor() {
		return tipoProveedor;
	}

	public void setTipoProveedor(String tipoProveedor) {
		this.tipoProveedor = tipoProveedor;
	}

	public String getOtrosTipoProveedor() {
		return otrosTipoProveedor;
	}

	public void setOtrosTipoProveedor(String otrosTipoProveedor) {
		this.otrosTipoProveedor = otrosTipoProveedor;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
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

	
}
