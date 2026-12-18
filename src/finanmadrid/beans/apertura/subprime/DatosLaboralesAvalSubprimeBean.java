package finanmadrid.beans.apertura.subprime;

import java.util.Date;

public class DatosLaboralesAvalSubprimeBean implements java.io.Serializable {
	private static final long serialVersionUID = 1513202003076332036L;
	
	private Long idRegimenFiscalAval;//FmatfTCatRegimenFiscal FmatfTCatRegimenFiscal;
	private Long cveProfesionAval;//CatProfesiones catProfesiones;
	private Date inicioLaboralAval;
	private Long idClienteEmpleadoAval;//FmatfTCatClienteEmpleado fmatfTCatClienteEmpleado;
	private Long idEmpleoInegiAval;//FmatFtEmpleoInegi fmatFtEmpleoInegi;
	private Long idActividadEcoCnbvAval;//FmatfTCatActividadEcoCnbv fmatfTCatActividadEcoCnbv;
	private Date fechaContratoActualAval;
	private Long cveContratoAval;//CatTiposContrato catTiposContrato;
	private String puestoAval;
	private String empresaAval;
	private Long cveActividadAval;//CatActividades catActividades;
	private Long idCatSectorEmpresaAval;//FmatfTCatSectorEmpresa fmatfTCatSectorEmpresa;
	private String actividadPrincipalAval;
	private String emailAval;
	private Long antiguedadAniosLaboralesAval;
	private Long antiguedadMesesLaboralesAval;
	
	private Long cveTipoCalleLaboralesAval;//CatTiposCalle catTiposCalle;
	private String nombreCalleLaboralesAval;
	private String numExternoLaboralesAval;
	private String numInternoLaboralesAval;

	private String claveCodigoPostalLaboralesAval;
	private String claveEstadoLaboralesAval;
	private String claveCiudadLaboralesAval;
	private String claveColoniaLaboralesAval;
	
	private String ladaOficinaAval;
	private String oficinaNumeroAval;
	private String oficinaExtAval;
	
	
	public DatosLaboralesAvalSubprimeBean() {
		super();
	}

	public DatosLaboralesAvalSubprimeBean(Long idRegimenFiscalAval, Long cveProfesionAval, Date inicioLaboralAval,
			Long idClienteEmpleadoAval, Long idEmpleoInegiAval, Long idActividadEcoCnbvAval,
			Date fechaContratoActualAval, Long cveContratoAval, String puestoAval, String empresaAval,
			Long cveActividadAval, Long idCatSectorEmpresaAval, String actividadPrincipalAval, String emailAval,
			Long antiguedadAniosLaboralesAval, Long antiguedadMesesLaboralesAval, Long cveTipoCalleLaboralesAval,
			String nombreCalleLaboralesAval, String numExternoLaboralesAval, String numInternoLaboralesAval,
			String claveCodigoPostalLaboralesAval, String claveEstadoLaboralesAval, String claveCiudadLaboralesAval,
			String claveColoniaLaboralesAval, String ladaOficinaAval, String oficinaNumeroAval, String oficinaExtAval) {
		super();
		this.idRegimenFiscalAval = idRegimenFiscalAval;
		this.cveProfesionAval = cveProfesionAval;
		this.inicioLaboralAval = inicioLaboralAval;
		this.idClienteEmpleadoAval = idClienteEmpleadoAval;
		this.idEmpleoInegiAval = idEmpleoInegiAval;
		this.idActividadEcoCnbvAval = idActividadEcoCnbvAval;
		this.fechaContratoActualAval = fechaContratoActualAval;
		this.cveContratoAval = cveContratoAval;
		this.puestoAval = puestoAval;
		this.empresaAval = empresaAval;
		this.cveActividadAval = cveActividadAval;
		this.idCatSectorEmpresaAval = idCatSectorEmpresaAval;
		this.actividadPrincipalAval = actividadPrincipalAval;
		this.emailAval = emailAval;
		this.antiguedadAniosLaboralesAval = antiguedadAniosLaboralesAval;
		this.antiguedadMesesLaboralesAval = antiguedadMesesLaboralesAval;
		this.cveTipoCalleLaboralesAval = cveTipoCalleLaboralesAval;
		this.nombreCalleLaboralesAval = nombreCalleLaboralesAval;
		this.numExternoLaboralesAval = numExternoLaboralesAval;
		this.numInternoLaboralesAval = numInternoLaboralesAval;
		this.claveCodigoPostalLaboralesAval = claveCodigoPostalLaboralesAval;
		this.claveEstadoLaboralesAval = claveEstadoLaboralesAval;
		this.claveCiudadLaboralesAval = claveCiudadLaboralesAval;
		this.claveColoniaLaboralesAval = claveColoniaLaboralesAval;
		this.ladaOficinaAval = ladaOficinaAval;
		this.oficinaNumeroAval = oficinaNumeroAval;
		this.oficinaExtAval = oficinaExtAval;
	}

	public Long getIdRegimenFiscalAval() {
		return idRegimenFiscalAval;
	}

	public void setIdRegimenFiscalAval(Long idRegimenFiscalAval) {
		this.idRegimenFiscalAval = idRegimenFiscalAval;
	}

	public Long getCveProfesionAval() {
		return cveProfesionAval;
	}

	public void setCveProfesionAval(Long cveProfesionAval) {
		this.cveProfesionAval = cveProfesionAval;
	}

	public Date getInicioLaboralAval() {
		return inicioLaboralAval;
	}

	public void setInicioLaboralAval(Date inicioLaboralAval) {
		this.inicioLaboralAval = inicioLaboralAval;
	}

	public Long getIdClienteEmpleadoAval() {
		return idClienteEmpleadoAval;
	}

	public void setIdClienteEmpleadoAval(Long idClienteEmpleadoAval) {
		this.idClienteEmpleadoAval = idClienteEmpleadoAval;
	}

	public Long getIdEmpleoInegiAval() {
		return idEmpleoInegiAval;
	}

	public void setIdEmpleoInegiAval(Long idEmpleoInegiAval) {
		this.idEmpleoInegiAval = idEmpleoInegiAval;
	}

	public Long getIdActividadEcoCnbvAval() {
		return idActividadEcoCnbvAval;
	}

	public void setIdActividadEcoCnbvAval(Long idActividadEcoCnbvAval) {
		this.idActividadEcoCnbvAval = idActividadEcoCnbvAval;
	}

	public Date getFechaContratoActualAval() {
		return fechaContratoActualAval;
	}

	public void setFechaContratoActualAval(Date fechaContratoActualAval) {
		this.fechaContratoActualAval = fechaContratoActualAval;
	}

	public Long getCveContratoAval() {
		return cveContratoAval;
	}

	public void setCveContratoAval(Long cveContratoAval) {
		this.cveContratoAval = cveContratoAval;
	}

	public String getPuestoAval() {
		return puestoAval;
	}

	public void setPuestoAval(String puestoAval) {
		this.puestoAval = puestoAval;
	}

	public String getEmpresaAval() {
		return empresaAval;
	}

	public void setEmpresaAval(String empresaAval) {
		this.empresaAval = empresaAval;
	}

	public Long getCveActividadAval() {
		return cveActividadAval;
	}

	public void setCveActividadAval(Long cveActividadAval) {
		this.cveActividadAval = cveActividadAval;
	}

	public Long getIdCatSectorEmpresaAval() {
		return idCatSectorEmpresaAval;
	}

	public void setIdCatSectorEmpresaAval(Long idCatSectorEmpresaAval) {
		this.idCatSectorEmpresaAval = idCatSectorEmpresaAval;
	}

	public String getActividadPrincipalAval() {
		return actividadPrincipalAval;
	}

	public void setActividadPrincipalAval(String actividadPrincipalAval) {
		this.actividadPrincipalAval = actividadPrincipalAval;
	}

	public String getEmailAval() {
		return emailAval;
	}

	public void setEmailAval(String emailAval) {
		this.emailAval = emailAval;
	}

	public Long getAntiguedadAniosLaboralesAval() {
		return antiguedadAniosLaboralesAval;
	}

	public void setAntiguedadAniosLaboralesAval(Long antiguedadAniosLaboralesAval) {
		this.antiguedadAniosLaboralesAval = antiguedadAniosLaboralesAval;
	}

	public Long getAntiguedadMesesLaboralesAval() {
		return antiguedadMesesLaboralesAval;
	}

	public void setAntiguedadMesesLaboralesAval(Long antiguedadMesesLaboralesAval) {
		this.antiguedadMesesLaboralesAval = antiguedadMesesLaboralesAval;
	}

	public Long getCveTipoCalleLaboralesAval() {
		return cveTipoCalleLaboralesAval;
	}

	public void setCveTipoCalleLaboralesAval(Long cveTipoCalleLaboralesAval) {
		this.cveTipoCalleLaboralesAval = cveTipoCalleLaboralesAval;
	}

	public String getNombreCalleLaboralesAval() {
		return nombreCalleLaboralesAval;
	}

	public void setNombreCalleLaboralesAval(String nombreCalleLaboralesAval) {
		this.nombreCalleLaboralesAval = nombreCalleLaboralesAval;
	}

	public String getNumExternoLaboralesAval() {
		return numExternoLaboralesAval;
	}

	public void setNumExternoLaboralesAval(String numExternoLaboralesAval) {
		this.numExternoLaboralesAval = numExternoLaboralesAval;
	}

	public String getNumInternoLaboralesAval() {
		return numInternoLaboralesAval;
	}

	public void setNumInternoLaboralesAval(String numInternoLaboralesAval) {
		this.numInternoLaboralesAval = numInternoLaboralesAval;
	}

	public String getClaveCodigoPostalLaboralesAval() {
		return claveCodigoPostalLaboralesAval;
	}

	public void setClaveCodigoPostalLaboralesAval(String claveCodigoPostalLaboralesAval) {
		this.claveCodigoPostalLaboralesAval = claveCodigoPostalLaboralesAval;
	}

	public String getClaveEstadoLaboralesAval() {
		return claveEstadoLaboralesAval;
	}

	public void setClaveEstadoLaboralesAval(String claveEstadoLaboralesAval) {
		this.claveEstadoLaboralesAval = claveEstadoLaboralesAval;
	}

	public String getClaveCiudadLaboralesAval() {
		return claveCiudadLaboralesAval;
	}

	public void setClaveCiudadLaboralesAval(String claveCiudadLaboralesAval) {
		this.claveCiudadLaboralesAval = claveCiudadLaboralesAval;
	}

	public String getClaveColoniaLaboralesAval() {
		return claveColoniaLaboralesAval;
	}

	public void setClaveColoniaLaboralesAval(String claveColoniaLaboralesAval) {
		this.claveColoniaLaboralesAval = claveColoniaLaboralesAval;
	}

	public String getLadaOficinaAval() {
		return ladaOficinaAval;
	}

	public void setLadaOficinaAval(String ladaOficinaAval) {
		this.ladaOficinaAval = ladaOficinaAval;
	}

	public String getOficinaNumeroAval() {
		return oficinaNumeroAval;
	}

	public void setOficinaNumeroAval(String oficinaNumeroAval) {
		this.oficinaNumeroAval = oficinaNumeroAval;
	}

	public String getOficinaExtAval() {
		return oficinaExtAval;
	}

	public void setOficinaExtAval(String oficinaExtAval) {
		this.oficinaExtAval = oficinaExtAval;
	}
	
}
