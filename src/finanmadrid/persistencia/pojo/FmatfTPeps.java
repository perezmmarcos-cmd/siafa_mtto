package finanmadrid.persistencia.pojo;

import java.util.Date;

public class FmatfTPeps implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	private Long idPeps;
	private ProspectoOperaciones prospectoOperaciones; 
	
	private String  nombre;
	private String  paterno;
	private String materno;
	private String genero;
	private Date fechaNacimiento;
	private CatNacionalidades catNacionalidades;
	private CatEstados catEstados;
	private String curp;
	private String rfc;
	private String efirma;
	private CatDocumentos catDocumentos;
	private String identifiNumero;
	private Date identifiVencimiento;
	private CatParentescos catParentescos;
	private String actividad;
	private CatNacionalidades catNacionalidades2;
	private CatTiposCalle catTiposCalle;
	private String calle;
	private String no_ext;
	private String no_int;
	private String CP;
	private CatEstados catEstados2;
	private CatCiudades catCiudades;
	private String colonia;
	private Long antiguedadVivienda;
	private FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	private String telefonoDomicilio;
	private String telefonoCelular;
	private String telefonoTrabajo;
	private String telefonoTrabajoExt;
	private String emailPersonal;
	private String emailTrabajo;
	private FmatFtPuestoPepBuc fmatFtPuestoPepBuc;
	
	public FmatfTPeps() {

	}


	public FmatFtPuestoPepBuc getFmatFtPuestoPepBuc() {
		return fmatFtPuestoPepBuc;
	}

	public void setFmatFtPuestoPepBuc(FmatFtPuestoPepBuc fmatFtPuestoPepBuc) {
		this.fmatFtPuestoPepBuc = fmatFtPuestoPepBuc;
	}

	public Long getIdPeps() {
		return idPeps;
	}

	public void setIdPeps(Long idPeps) {
		this.idPeps = idPeps;
	}
	
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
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



	public String getGenero() {
		return genero;
	}



	public void setGenero(String genero) {
		this.genero = genero;
	}



	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}



	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}



	public CatNacionalidades getCatNacionalidades() {
		return catNacionalidades;
	}



	public void setCatNacionalidades(CatNacionalidades catNacionalidades) {
		this.catNacionalidades = catNacionalidades;
	}



	public CatEstados getCatEstados() {
		return catEstados;
	}



	public void setCatEstados(CatEstados catEstados) {
		this.catEstados = catEstados;
	}



	public String getCurp() {
		return curp;
	}



	public void setCurp(String curp) {
		this.curp = curp;
	}



	public String getRfc() {
		return rfc;
	}



	public void setRfc(String rfc) {
		this.rfc = rfc;
	}



	public String getEfirma() {
		return efirma;
	}



	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}


	
	public CatDocumentos getCatDocumentos() {
		return catDocumentos;
	}

	public void setCatDocumentos(CatDocumentos catDocumentos) {
		this.catDocumentos = catDocumentos;
	}

	public String getIdentifiNumero() {
		return identifiNumero;
	}



	public void setIdentifiNumero(String identifiNumero) {
		this.identifiNumero = identifiNumero;
	}



	public Date getIdentifiVencimiento() {
		return identifiVencimiento;
	}



	public void setIdentifiVencimiento(Date identifiVencimiento) {
		this.identifiVencimiento = identifiVencimiento;
	}



	public CatParentescos getCatParentescos() {
		return catParentescos;
	}



	public void setCatParentescos(CatParentescos catParentescos) {
		this.catParentescos = catParentescos;
	}



	public String getActividad() {
		return actividad;
	}



	public void setActividad(String actividad) {
		this.actividad = actividad;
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



	public CatEstados getCatEstados2() {
		return catEstados2;
	}



	public void setCatEstados2(CatEstados catEstados2) {
		this.catEstados2 = catEstados2;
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



	public Long getAntiguedadVivienda() {
		return antiguedadVivienda;
	}



	public void setAntiguedadVivienda(Long antiguedadVivienda) {
		this.antiguedadVivienda = antiguedadVivienda;
	}



	public FmatfTCatTiposDomicilios getFmatfTCatTiposDomicilios() {
		return fmatfTCatTiposDomicilios;
	}



	public void setFmatfTCatTiposDomicilios(
			FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios) {
		this.fmatfTCatTiposDomicilios = fmatfTCatTiposDomicilios;
	}



	public String getTelefonoDomicilio() {
		return telefonoDomicilio;
	}



	public void setTelefonoDomicilio(String telefonoDomicilio) {
		this.telefonoDomicilio = telefonoDomicilio;
	}



	public String getTelefonoCelular() {
		return telefonoCelular;
	}



	public void setTelefonoCelular(String telefonoCelular) {
		this.telefonoCelular = telefonoCelular;
	}



	public String getTelefonoTrabajo() {
		return telefonoTrabajo;
	}



	public void setTelefonoTrabajo(String telefonoTrabajo) {
		this.telefonoTrabajo = telefonoTrabajo;
	}



	public String getTelefonoTrabajoExt() {
		return telefonoTrabajoExt;
	}



	public void setTelefonoTrabajoExt(String telefonoTrabajoExt) {
		this.telefonoTrabajoExt = telefonoTrabajoExt;
	}



	public String getEmailPersonal() {
		return emailPersonal;
	}



	public void setEmailPersonal(String emailPersonal) {
		this.emailPersonal = emailPersonal;
	}



	public String getEmailTrabajo() {
		return emailTrabajo;
	}



	public void setEmailTrabajo(String emailTrabajo) {
		this.emailTrabajo = emailTrabajo;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	

}