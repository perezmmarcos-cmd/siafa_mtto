package finanmadrid.beans.apertura.subprime;

import java.util.Date;

public class DatosGeneralesAvalSubprimeBean implements java.io.Serializable {
	
	private static final long serialVersionUID = -4948893922912129420L;
	private Long   cveParentescoAval;
	private String paternoAval;
	private String maternoAval;
	private String nombreAval;
	private Date   fechaNacimientoAval;
	private String rfcAval;
	private String sexoAval;
	private Long cveEdoCivilAval;//CatEstadosCivil catEstadosCivil;
	private String cveNacionalidadAval;//CatNacionalidades catNacionalidades;
	private Long cveGradoEstudiosAval;//CatEstudios catEstudios;
	private Long cveEstadoAval;//CatEstados catEstados;
	private Long dependienteAval;
	private String curpAval;
	private String emailAval;
	private Long cveViviendaAval; //CatSituacionVivienda catSituacionVivienda;
	private String ocupadoCargoSiNoAval;
	private String cargoAval;
	
	private Long cveTipoCalleAval;//CatTiposCalle catTiposCalle;
	private String nombreCalleAval;
	private String numExternoAval;
	private String numInternoAval;
	private Long idTiposDomiciliosAval;//FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	
	private String claveCodigoPostalAval;
	private String claveEstadoAval;
	private String claveCiudadAval;
	private String claveColoniaAval;
	
	private Long antiguedadAniosAval;
	private Long antiguedadMesesAval;
	
	private String ladaCelularAval;
	private String celularNumeroAval;
	
	//private Long   idDatosPerNivel;//DatosPerNiveles datosPerNiveles
	
	
	public DatosGeneralesAvalSubprimeBean() {
		super();
	}

	public DatosGeneralesAvalSubprimeBean(Long cveParentescoAval, String paternoAval, String maternoAval,
			String nombreAval, Date fechaNacimientoAval, String rfcAval, String sexoAval, Long cveEdoCivilAval,
			String cveNacionalidadAval, Long cveGradoEstudiosAval, Long cveEstadoAval, Long dependienteAval,
			String curpAval, String emailAval, Long cveViviendaAval, String ocupadoCargoSiNoAval, String cargoAval,
			Long cveTipoCalleAval, String nombreCalleAval, String numExternoAval, String numInternoAval,
			Long idTiposDomiciliosAval, String claveCodigoPostalAval, String claveEstadoAval, String claveCiudadAval,
			String claveColoniaAval, Long antiguedadAniosAval, Long antiguedadMesesAval, String ladaCelularAval,
			String celularNumeroAval) {
		super();
		this.cveParentescoAval = cveParentescoAval;
		this.paternoAval = paternoAval;
		this.maternoAval = maternoAval;
		this.nombreAval = nombreAval;
		this.fechaNacimientoAval = fechaNacimientoAval;
		this.rfcAval = rfcAval;
		this.sexoAval = sexoAval;
		this.cveEdoCivilAval = cveEdoCivilAval;
		this.cveNacionalidadAval = cveNacionalidadAval;
		this.cveGradoEstudiosAval = cveGradoEstudiosAval;
		this.cveEstadoAval = cveEstadoAval;
		this.dependienteAval = dependienteAval;
		this.curpAval = curpAval;
		this.emailAval = emailAval;
		this.cveViviendaAval = cveViviendaAval;
		this.ocupadoCargoSiNoAval = ocupadoCargoSiNoAval;
		this.cargoAval = cargoAval;
		this.cveTipoCalleAval = cveTipoCalleAval;
		this.nombreCalleAval = nombreCalleAval;
		this.numExternoAval = numExternoAval;
		this.numInternoAval = numInternoAval;
		this.idTiposDomiciliosAval = idTiposDomiciliosAval;
		this.claveCodigoPostalAval = claveCodigoPostalAval;
		this.claveEstadoAval = claveEstadoAval;
		this.claveCiudadAval = claveCiudadAval;
		this.claveColoniaAval = claveColoniaAval;
		this.antiguedadAniosAval = antiguedadAniosAval;
		this.antiguedadMesesAval = antiguedadMesesAval;
		this.ladaCelularAval = ladaCelularAval;
		this.celularNumeroAval = celularNumeroAval;
	}

	public String getPaternoAval() {
		return paternoAval;
	}

	public void setPaternoAval(String paternoAval) {
		this.paternoAval = paternoAval;
	}

	public String getMaternoAval() {
		return maternoAval;
	}

	public void setMaternoAval(String maternoAval) {
		this.maternoAval = maternoAval;
	}

	public String getNombreAval() {
		return nombreAval;
	}

	public void setNombreAval(String nombreAval) {
		this.nombreAval = nombreAval;
	}

	public Date getFechaNacimientoAval() {
		return fechaNacimientoAval;
	}

	public void setFechaNacimientoAval(Date fechaNacimientoAval) {
		this.fechaNacimientoAval = fechaNacimientoAval;
	}

	public String getRfcAval() {
		return rfcAval;
	}

	public void setRfcAval(String rfcAval) {
		this.rfcAval = rfcAval;
	}

	public String getSexoAval() {
		return sexoAval;
	}

	public void setSexoAval(String sexoAval) {
		this.sexoAval = sexoAval;
	}

	public Long getCveEdoCivilAval() {
		return cveEdoCivilAval;
	}

	public void setCveEdoCivilAval(Long cveEdoCivilAval) {
		this.cveEdoCivilAval = cveEdoCivilAval;
	}

	public String getCveNacionalidadAval() {
		return cveNacionalidadAval;
	}

	public void setCveNacionalidadAval(String cveNacionalidadAval) {
		this.cveNacionalidadAval = cveNacionalidadAval;
	}

	public Long getCveGradoEstudiosAval() {
		return cveGradoEstudiosAval;
	}

	public void setCveGradoEstudiosAval(Long cveGradoEstudiosAval) {
		this.cveGradoEstudiosAval = cveGradoEstudiosAval;
	}

	public Long getCveEstadoAval() {
		return cveEstadoAval;
	}

	public void setCveEstadoAval(Long cveEstadoAval) {
		this.cveEstadoAval = cveEstadoAval;
	}

	public Long getDependienteAval() {
		return dependienteAval;
	}

	public void setDependienteAval(Long dependienteAval) {
		this.dependienteAval = dependienteAval;
	}

	public String getCurpAval() {
		return curpAval;
	}

	public void setCurpAval(String curpAval) {
		this.curpAval = curpAval;
	}

	public String getEmailAval() {
		return emailAval;
	}

	public void setEmailAval(String emailAval) {
		this.emailAval = emailAval;
	}

	public Long getCveViviendaAval() {
		return cveViviendaAval;
	}

	public void setCveViviendaAval(Long cveViviendaAval) {
		this.cveViviendaAval = cveViviendaAval;
	}

	public String getOcupadoCargoSiNoAval() {
		return ocupadoCargoSiNoAval;
	}

	public void setOcupadoCargoSiNoAval(String ocupadoCargoSiNoAval) {
		this.ocupadoCargoSiNoAval = ocupadoCargoSiNoAval;
	}

	public String getCargoAval() {
		return cargoAval;
	}

	public void setCargoAval(String cargoAval) {
		this.cargoAval = cargoAval;
	}

	public Long getCveTipoCalleAval() {
		return cveTipoCalleAval;
	}

	public void setCveTipoCalleAval(Long cveTipoCalleAval) {
		this.cveTipoCalleAval = cveTipoCalleAval;
	}

	public String getNombreCalleAval() {
		return nombreCalleAval;
	}

	public void setNombreCalleAval(String nombreCalleAval) {
		this.nombreCalleAval = nombreCalleAval;
	}

	public String getNumExternoAval() {
		return numExternoAval;
	}

	public void setNumExternoAval(String numExternoAval) {
		this.numExternoAval = numExternoAval;
	}

	public String getNumInternoAval() {
		return numInternoAval;
	}

	public void setNumInternoAval(String numInternoAval) {
		this.numInternoAval = numInternoAval;
	}

	public Long getIdTiposDomiciliosAval() {
		return idTiposDomiciliosAval;
	}

	public void setIdTiposDomiciliosAval(Long idTiposDomiciliosAval) {
		this.idTiposDomiciliosAval = idTiposDomiciliosAval;
	}

	public String getClaveCodigoPostalAval() {
		return claveCodigoPostalAval;
	}

	public void setClaveCodigoPostalAval(String claveCodigoPostalAval) {
		this.claveCodigoPostalAval = claveCodigoPostalAval;
	}

	public String getClaveEstadoAval() {
		return claveEstadoAval;
	}

	public void setClaveEstadoAval(String claveEstadoAval) {
		this.claveEstadoAval = claveEstadoAval;
	}

	public String getClaveCiudadAval() {
		return claveCiudadAval;
	}

	public void setClaveCiudadAval(String claveCiudadAval) {
		this.claveCiudadAval = claveCiudadAval;
	}

	public String getClaveColoniaAval() {
		return claveColoniaAval;
	}

	public void setClaveColoniaAval(String claveColoniaAval) {
		this.claveColoniaAval = claveColoniaAval;
	}

	public Long getAntiguedadAniosAval() {
		return antiguedadAniosAval;
	}

	public void setAntiguedadAniosAval(Long antiguedadAniosAval) {
		this.antiguedadAniosAval = antiguedadAniosAval;
	}

	public Long getAntiguedadMesesAval() {
		return antiguedadMesesAval;
	}

	public void setAntiguedadMesesAval(Long antiguedadMesesAval) {
		this.antiguedadMesesAval = antiguedadMesesAval;
	}

	public String getLadaCelularAval() {
		return ladaCelularAval;
	}

	public void setLadaCelularAval(String ladaCelularAval) {
		this.ladaCelularAval = ladaCelularAval;
	}

	public String getCelularNumeroAval() {
		return celularNumeroAval;
	}

	public void setCelularNumeroAval(String celularNumeroAval) {
		this.celularNumeroAval = celularNumeroAval;
	}

	public Long getCveParentescoAval() {
		return cveParentescoAval;
	}

	public void setCveParentescoAval(Long cveParentescoAval) {
		this.cveParentescoAval = cveParentescoAval;
	}
	
}
