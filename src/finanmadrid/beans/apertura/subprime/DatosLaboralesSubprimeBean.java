package finanmadrid.beans.apertura.subprime;

import java.util.Date;

public class DatosLaboralesSubprimeBean implements java.io.Serializable {
	private static final long serialVersionUID = -1849600870047056142L;
	
	private Long idRegimenFiscal;//FmatfTCatRegimenFiscal FmatfTCatRegimenFiscal;
	private Long cveProfesion;//CatProfesiones catProfesiones;
	private Date inicioLaboral;
	private Long idClienteEmpleado;//FmatfTCatClienteEmpleado fmatfTCatClienteEmpleado;
	private Long idEmpleoInegi;//FmatFtEmpleoInegi fmatFtEmpleoInegi;
	private Long idActividadEcoCnbv;//FmatfTCatActividadEcoCnbv fmatfTCatActividadEcoCnbv;
	private Date fechaContratoActual;
	private Long cveContrato;//CatTiposContrato catTiposContrato;
	private String puesto;
	private String empresa;
	private Long cveActividad;//CatActividades catActividades;
	private Long idCatSectorEmpresa;//FmatfTCatSectorEmpresa fmatfTCatSectorEmpresa;
	private String actividadPrincipal;
	private String emailLaborales;
	private Long antiguedadAniosLaborales;
	private Long antiguedadMesesLaborales;
	
	private Long cveTipoCalleLaborales;//CatTiposCalle catTiposCalle;
	private String nombreCalleLaborales;
	private String numExternoLaborales;
	private String numInternoLaborales;

	private String claveCodigoPostalLaborales;
	private String claveEstadoLaborales;
	private String claveCiudadLaborales;
	private String claveColoniaLaborales;
	
	private String ladaOficina;
	private String oficinaNumero;
	private String oficinaExt;
	
	
	public DatosLaboralesSubprimeBean() {
		super();
	}


	public DatosLaboralesSubprimeBean(Long idRegimenFiscal, Long cveProfesion, Date inicioLaboral,
			Long idClienteEmpleado, Long idEmpleoInegi, Long idActividadEcoCnbv, Date fechaContratoActual,
			Long cveContrato, String puesto, String empresa, Long cveActividad, Long idCatSectorEmpresa,
			String actividadPrincipal, String emailLaborales, Long antiguedadAniosLaborales,
			Long antiguedadMesesLaborales, Long cveTipoCalleLaborales, String nombreCalleLaborales,
			String numExternoLaborales, String numInternoLaborales, String claveCodigoPostalLaborales,
			String claveEstadoLaborales, String claveCiudadLaborales, String claveColoniaLaborales, String ladaOficina,
			String oficinaNumero, String oficinaExt) {
		super();
		this.idRegimenFiscal = idRegimenFiscal;
		this.cveProfesion = cveProfesion;
		this.inicioLaboral = inicioLaboral;
		this.idClienteEmpleado = idClienteEmpleado;
		this.idEmpleoInegi = idEmpleoInegi;
		this.idActividadEcoCnbv = idActividadEcoCnbv;
		this.fechaContratoActual = fechaContratoActual;
		this.cveContrato = cveContrato;
		this.puesto = puesto;
		this.empresa = empresa;
		this.cveActividad = cveActividad;
		this.idCatSectorEmpresa = idCatSectorEmpresa;
		this.actividadPrincipal = actividadPrincipal;
		this.emailLaborales = emailLaborales;
		this.antiguedadAniosLaborales = antiguedadAniosLaborales;
		this.antiguedadMesesLaborales = antiguedadMesesLaborales;
		this.cveTipoCalleLaborales = cveTipoCalleLaborales;
		this.nombreCalleLaborales = nombreCalleLaborales;
		this.numExternoLaborales = numExternoLaborales;
		this.numInternoLaborales = numInternoLaborales;
		this.claveCodigoPostalLaborales = claveCodigoPostalLaborales;
		this.claveEstadoLaborales = claveEstadoLaborales;
		this.claveCiudadLaborales = claveCiudadLaborales;
		this.claveColoniaLaborales = claveColoniaLaborales;
		this.ladaOficina = ladaOficina;
		this.oficinaNumero = oficinaNumero;
		this.oficinaExt = oficinaExt;
	}


	public Long getIdRegimenFiscal() {
		return idRegimenFiscal;
	}


	public void setIdRegimenFiscal(Long idRegimenFiscal) {
		this.idRegimenFiscal = idRegimenFiscal;
	}


	public Long getCveProfesion() {
		return cveProfesion;
	}


	public void setCveProfesion(Long cveProfesion) {
		this.cveProfesion = cveProfesion;
	}


	public Date getInicioLaboral() {
		return inicioLaboral;
	}


	public void setInicioLaboral(Date inicioLaboral) {
		this.inicioLaboral = inicioLaboral;
	}


	public Long getIdClienteEmpleado() {
		return idClienteEmpleado;
	}


	public void setIdClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}


	public Long getIdEmpleoInegi() {
		return idEmpleoInegi;
	}


	public void setIdEmpleoInegi(Long idEmpleoInegi) {
		this.idEmpleoInegi = idEmpleoInegi;
	}


	public Long getIdActividadEcoCnbv() {
		return idActividadEcoCnbv;
	}


	public void setIdActividadEcoCnbv(Long idActividadEcoCnbv) {
		this.idActividadEcoCnbv = idActividadEcoCnbv;
	}


	public Date getFechaContratoActual() {
		return fechaContratoActual;
	}


	public void setFechaContratoActual(Date fechaContratoActual) {
		this.fechaContratoActual = fechaContratoActual;
	}


	public Long getCveContrato() {
		return cveContrato;
	}


	public void setCveContrato(Long cveContrato) {
		this.cveContrato = cveContrato;
	}


	public String getPuesto() {
		return puesto;
	}


	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}


	public String getEmpresa() {
		return empresa;
	}


	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}


	public Long getCveActividad() {
		return cveActividad;
	}


	public void setCveActividad(Long cveActividad) {
		this.cveActividad = cveActividad;
	}


	public Long getIdCatSectorEmpresa() {
		return idCatSectorEmpresa;
	}


	public void setIdCatSectorEmpresa(Long idCatSectorEmpresa) {
		this.idCatSectorEmpresa = idCatSectorEmpresa;
	}


	public String getActividadPrincipal() {
		return actividadPrincipal;
	}


	public void setActividadPrincipal(String actividadPrincipal) {
		this.actividadPrincipal = actividadPrincipal;
	}


	public String getEmailLaborales() {
		return emailLaborales;
	}


	public void setEmailLaborales(String emailLaborales) {
		this.emailLaborales = emailLaborales;
	}


	public Long getAntiguedadAniosLaborales() {
		return antiguedadAniosLaborales;
	}


	public void setAntiguedadAniosLaborales(Long antiguedadAniosLaborales) {
		this.antiguedadAniosLaborales = antiguedadAniosLaborales;
	}


	public Long getAntiguedadMesesLaborales() {
		return antiguedadMesesLaborales;
	}


	public void setAntiguedadMesesLaborales(Long antiguedadMesesLaborales) {
		this.antiguedadMesesLaborales = antiguedadMesesLaborales;
	}


	public Long getCveTipoCalleLaborales() {
		return cveTipoCalleLaborales;
	}


	public void setCveTipoCalleLaborales(Long cveTipoCalleLaborales) {
		this.cveTipoCalleLaborales = cveTipoCalleLaborales;
	}


	public String getNombreCalleLaborales() {
		return nombreCalleLaborales;
	}


	public void setNombreCalleLaborales(String nombreCalleLaborales) {
		this.nombreCalleLaborales = nombreCalleLaborales;
	}


	public String getNumExternoLaborales() {
		return numExternoLaborales;
	}


	public void setNumExternoLaborales(String numExternoLaborales) {
		this.numExternoLaborales = numExternoLaborales;
	}


	public String getNumInternoLaborales() {
		return numInternoLaborales;
	}


	public void setNumInternoLaborales(String numInternoLaborales) {
		this.numInternoLaborales = numInternoLaborales;
	}


	public String getClaveCodigoPostalLaborales() {
		return claveCodigoPostalLaborales;
	}


	public void setClaveCodigoPostalLaborales(String claveCodigoPostalLaborales) {
		this.claveCodigoPostalLaborales = claveCodigoPostalLaborales;
	}


	public String getClaveEstadoLaborales() {
		return claveEstadoLaborales;
	}


	public void setClaveEstadoLaborales(String claveEstadoLaborales) {
		this.claveEstadoLaborales = claveEstadoLaborales;
	}


	public String getClaveCiudadLaborales() {
		return claveCiudadLaborales;
	}


	public void setClaveCiudadLaborales(String claveCiudadLaborales) {
		this.claveCiudadLaborales = claveCiudadLaborales;
	}


	public String getClaveColoniaLaborales() {
		return claveColoniaLaborales;
	}


	public void setClaveColoniaLaborales(String claveColoniaLaborales) {
		this.claveColoniaLaborales = claveColoniaLaborales;
	}


	public String getLadaOficina() {
		return ladaOficina;
	}


	public void setLadaOficina(String ladaOficina) {
		this.ladaOficina = ladaOficina;
	}


	public String getOficinaNumero() {
		return oficinaNumero;
	}


	public void setOficinaNumero(String oficinaNumero) {
		this.oficinaNumero = oficinaNumero;
	}


	public String getOficinaExt() {
		return oficinaExt;
	}


	public void setOficinaExt(String oficinaExt) {
		this.oficinaExt = oficinaExt;
	}
	
	
	
}
