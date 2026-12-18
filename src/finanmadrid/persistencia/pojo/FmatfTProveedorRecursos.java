package finanmadrid.persistencia.pojo;

import java.util.Date;


public class FmatfTProveedorRecursos implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	private Long idProveedorRecursos;
	private ProspectoOperaciones prospectoOperaciones; 
	private FmatfTTipoProveeRecursos fmatfTTipoProveeRecursos;
	private String otrosTipoProveesor;
	private String  nombre;
	private String  paterno;
	private String materno;
	private String rfc;
	private String numeroIdentifFiscal;
	private CatNacionalidades catNacionalidades;
	private String efirma;
	private FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	private CatNacionalidades catNacionalidades2;
	private CatTiposCalle catTiposCalle;
	private String calle;
	private String no_ext;
	private String no_int;
	private String CP;
	private CatEstados catEstados;
	private CatCiudades catCiudades;
	private String colonia;
	private FmatFtEmpleoInegi fmatFtEmpleoInegi;
	private FmatfTCatActividadEcoCnbv fmatfTCatActividadEcoCnbv;
	private FmatfTCatParientesConPep fmatfTCatParientesConPep;
	private Date fechaNacimiento;
	private String curp;
	private Long idGenero;
	private Long idDocumentos;
	private Long arraigoAnios;
	private Long arraigoMeses;
	private String telefono;
	private String extension;
	private String lada;
	private String email;
	private Integer idPucDomi;
	private Integer idPucTercero;

	
	public FmatfTProveedorRecursos(Long idProveedorRecursos,
			ProspectoOperaciones prospectoOperaciones,
			FmatfTTipoProveeRecursos fmatfTTipoProveeRecursos,
			String otrosTipoProveesor, String nombre, String paterno,
			String materno, String rfc, String numeroIdentifFiscal,
			CatNacionalidades catNacionalidades, String efirma,
			FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios,
			CatNacionalidades catNacionalidades2, CatTiposCalle catTiposCalle,
			String calle, String noExt, String noInt, String cP,
			CatEstados catEstados, CatCiudades catCiudades, String colonia) {
		super();
		this.idProveedorRecursos = idProveedorRecursos;
		this.prospectoOperaciones = prospectoOperaciones;
		this.fmatfTTipoProveeRecursos = fmatfTTipoProveeRecursos;
		this.otrosTipoProveesor = otrosTipoProveesor;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.rfc = rfc;
		this.numeroIdentifFiscal = numeroIdentifFiscal;
		this.catNacionalidades = catNacionalidades;
		this.efirma = efirma;
		this.fmatfTCatTiposDomicilios = fmatfTCatTiposDomicilios;
		this.catNacionalidades2 = catNacionalidades2;
		this.catTiposCalle = catTiposCalle;
		this.calle = calle;
		no_ext = noExt;
		no_int = noInt;
		CP = cP;
		this.catEstados = catEstados;
		this.catCiudades = catCiudades;
		this.colonia = colonia;
	}



	public FmatfTProveedorRecursos() {
	}

	
	
	
	
	
	
	
	public Integer getIdPucDomi() {
		return idPucDomi;
	}



	public void setIdPucDomi(Integer idPucDomi) {
		this.idPucDomi = idPucDomi;
	}



	public Integer getIdPucTercero() {
		return idPucTercero;
	}



	public void setIdPucTercero(Integer idPucTercero) {
		this.idPucTercero = idPucTercero;
	}



	public String getTelefono() {
		return telefono;
	}



	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}



	public String getExtension() {
		return extension;
	}



	public void setExtension(String extension) {
		this.extension = extension;
	}



	public String getLada() {
		return lada;
	}



	public void setLada(String lada) {
		this.lada = lada;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public Long getArraigoAnios() {
		return arraigoAnios;
	}



	public void setArraigoAnios(Long arraigoAnios) {
		this.arraigoAnios = arraigoAnios;
	}



	public Long getArraigoMeses() {
		return arraigoMeses;
	}



	public void setArraigoMeses(Long arraigoMeses) {
		this.arraigoMeses = arraigoMeses;
	}



	public FmatfTCatParientesConPep getFmatfTCatParientesConPep() {
		return fmatfTCatParientesConPep;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}



	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}



	public String getCurp() {
		return curp;
	}



	public void setCurp(String curp) {
		this.curp = curp;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	public void setFmatfTCatParientesConPep(
			FmatfTCatParientesConPep fmatfTCatParientesConPep) {
		this.fmatfTCatParientesConPep = fmatfTCatParientesConPep;
	}



	public FmatFtEmpleoInegi getFmatFtEmpleoInegi() {
		return fmatFtEmpleoInegi;
	}



	public void setFmatFtEmpleoInegi(FmatFtEmpleoInegi fmatFtEmpleoInegi) {
		this.fmatFtEmpleoInegi = fmatFtEmpleoInegi;
	}



	public CatEstados getCatEstados() {
		return catEstados;
	}

	public void setCatEstados(CatEstados catEstados) {
		this.catEstados = catEstados;
	}

	public Long getIdProveedorRecursos() {
		return idProveedorRecursos;
	}

	public void setIdProveedorRecursos(Long idProveedorRecursos) {
		this.idProveedorRecursos = idProveedorRecursos;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}



	public FmatfTTipoProveeRecursos getFmatfTTipoProveeRecursos() {
		return fmatfTTipoProveeRecursos;
	}

	public void setFmatfTTipoProveeRecursos(
			FmatfTTipoProveeRecursos fmatfTTipoProveeRecursos) {
		this.fmatfTTipoProveeRecursos = fmatfTTipoProveeRecursos;
	}

	public String getOtrosTipoProveesor() {
		return otrosTipoProveesor;
	}

	public void setOtrosTipoProveesor(String otrosTipoProveesor) {
		this.otrosTipoProveesor = otrosTipoProveesor;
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

	public CatNacionalidades getCatNacionalidades() {
		return catNacionalidades;
	}

	public void setCatNacionalidades(CatNacionalidades catNacionalidades) {
		this.catNacionalidades = catNacionalidades;
	}

	public String getEfirma() {
		return efirma;
	}

	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}

	public FmatfTCatTiposDomicilios getFmatfTCatTiposDomicilios() {
		return fmatfTCatTiposDomicilios;
	}

	public void setFmatfTCatTiposDomicilios(
			FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios) {
		this.fmatfTCatTiposDomicilios = fmatfTCatTiposDomicilios;
	}

	public CatNacionalidades getCatNacionalidades2() {
		return catNacionalidades2;
	}

	public void setCatNacionalidades2(CatNacionalidades catNacionalidades2) {
		this.catNacionalidades2 = catNacionalidades2;
	}

	public CatTiposCalle getCatTiposCalle() {
		return catTiposCalle;
	}

	public void setCatTiposCalle(CatTiposCalle catTiposCalle) {
		this.catTiposCalle = catTiposCalle;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getNo_ext() {
		return no_ext;
	}

	public void setNo_ext(String noExt) {
		no_ext = noExt;
	}

	public String getNo_int() {
		return no_int;
	}

	public void setNo_int(String noInt) {
		no_int = noInt;
	}

	public String getCP() {
		return CP;
	}

	public void setCP(String cP) {
		CP = cP;
	}

	public CatCiudades getCatCiudades() {
		return catCiudades;
	}

	public void setCatCiudades(CatCiudades catCiudades) {
		this.catCiudades = catCiudades;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}



	public FmatfTCatActividadEcoCnbv getFmatfTCatActividadEcoCnbv() {
		return fmatfTCatActividadEcoCnbv;
	}



	public void setFmatfTCatActividadEcoCnbv(
			FmatfTCatActividadEcoCnbv fmatfTCatActividadEcoCnbv) {
		this.fmatfTCatActividadEcoCnbv = fmatfTCatActividadEcoCnbv;
	}



	public Long getIdGenero() {
		return idGenero;
	}



	public void setIdGenero(Long idGenero) {
		this.idGenero = idGenero;
	}



	public Long getIdDocumentos() {
		return idDocumentos;
	}



	public void setIdDocumentos(Long idDocumentos) {
		this.idDocumentos = idDocumentos;
	}
	
	
}