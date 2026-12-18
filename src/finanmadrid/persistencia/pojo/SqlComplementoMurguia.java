package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlComplementoMurguia implements Serializable {

	private static final long serialVersionUID = 1L;
 
	  private Long    idProsOper;
	  private String  tipoPersona;
	  private Date fechaNacimiento;
	  private String  curp;
	  private String nacionalidad;
	  private Long  paisNacimiento;
	  private Long  profesionId;
	  private Long  giroId;
	  private Long  ocupacionId;
	  private String  segundoeMail;
	  private Long  regimenFiscal;
	  private Long  regimenCapital;
	  private Long  tipoIdentificacionId;
	  private String numeroIdentificacion;
	  
	  private Long  tipoDomicilioExtranjero;
	  private String  domicilioExtranjero;
	  private String trabajoGobiernoAsegurado;
	  private String descripcionCargoGobiernoAsegurado;
	  private String actoObjetoSocial;
	  private String apoderadoLegal;
	  private String apoderadoLegalRfc;
	  private String nacionalidadAdministrador;
	  
	  private Long paisNacimientoAdministrador;
	  private Date  fechaNacimientoApoderado;
	  private String folioMercantil;
	  private String razonSocialCorta;
	  private String  usoCfdi;
	  
	  private String  correo;
	  private String  telefonoCelular;
	  
	  
	public SqlComplementoMurguia() {
		super();
	  }
	




	public SqlComplementoMurguia(Long idProsOper, String tipoPersona,
			Date fechaNacimiento, String curp, String nacionalidad,
			Long paisNacimiento, Long profesionId, Long giroId,
			Long ocupacionId, String segundoeMail, Long regimenFiscal,
			Long regimenCapital, Long tipoIdentificacionId,
			String numeroIdentificacion, Long tipoDomicilioExtranjero,
			String domicilioExtranjero, String trabajoGobiernoAsegurado,
			String descripcionCargoGobiernoAsegurado, String actoObjetoSocial,
			String apoderadoLegal, String apoderadoLegalRfc,
			String nacionalidadAdministrador, Long paisNacimientoAdministrador,
			Date fechaNacimientoApoderado, String folioMercantil,
			String razonSocialCorta, String usoCfdi, String correo,
			String telefonoCelular) {
		super();
		this.idProsOper = idProsOper;
		this.tipoPersona = tipoPersona;
		this.fechaNacimiento = fechaNacimiento;
		this.curp = curp;
		this.nacionalidad = nacionalidad;
		this.paisNacimiento = paisNacimiento;
		this.profesionId = profesionId;
		this.giroId = giroId;
		this.ocupacionId = ocupacionId;
		this.segundoeMail = segundoeMail;
		this.regimenFiscal = regimenFiscal;
		this.regimenCapital = regimenCapital;
		this.tipoIdentificacionId = tipoIdentificacionId;
		this.numeroIdentificacion = numeroIdentificacion;
		this.tipoDomicilioExtranjero = tipoDomicilioExtranjero;
		this.domicilioExtranjero = domicilioExtranjero;
		this.trabajoGobiernoAsegurado = trabajoGobiernoAsegurado;
		this.descripcionCargoGobiernoAsegurado = descripcionCargoGobiernoAsegurado;
		this.actoObjetoSocial = actoObjetoSocial;
		this.apoderadoLegal = apoderadoLegal;
		this.apoderadoLegalRfc = apoderadoLegalRfc;
		this.nacionalidadAdministrador = nacionalidadAdministrador;
		this.paisNacimientoAdministrador = paisNacimientoAdministrador;
		this.fechaNacimientoApoderado = fechaNacimientoApoderado;
		this.folioMercantil = folioMercantil;
		this.razonSocialCorta = razonSocialCorta;
		this.usoCfdi = usoCfdi;
		this.correo = correo;
		this.telefonoCelular = telefonoCelular;
	}





	public String getCorreo() {
		return correo;
	}





	public void setCorreo(String correo) {
		this.correo = correo;
	}





	public String getTelefonoCelular() {
		return telefonoCelular;
	}





	public void setTelefonoCelular(String telefonoCelular) {
		this.telefonoCelular = telefonoCelular;
	}





	public Long getIdProsOper() {
		return idProsOper;
	}



	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}



	public String getTipoPersona() {
		return tipoPersona;
	}



	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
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



	public String getNacionalidad() {
		return nacionalidad;
	}



	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}



	public Long getPaisNacimiento() {
		return paisNacimiento;
	}



	public void setPaisNacimiento(Long paisNacimiento) {
		this.paisNacimiento = paisNacimiento;
	}



	public Long getProfesionId() {
		return profesionId;
	}



	public void setProfesionId(Long profesionId) {
		this.profesionId = profesionId;
	}



	public Long getGiroId() {
		return giroId;
	}



	public void setGiroId(Long giroId) {
		this.giroId = giroId;
	}



	public Long getOcupacionId() {
		return ocupacionId;
	}



	public void setOcupacionId(Long ocupacionId) {
		this.ocupacionId = ocupacionId;
	}



	public String getSegundoeMail() {
		return segundoeMail;
	}



	public void setSegundoeMail(String segundoeMail) {
		this.segundoeMail = segundoeMail;
	}



	public Long getRegimenFiscal() {
		return regimenFiscal;
	}



	public void setRegimenFiscal(Long regimenFiscal) {
		this.regimenFiscal = regimenFiscal;
	}



	public Long getRegimenCapital() {
		return regimenCapital;
	}



	public void setRegimenCapital(Long regimenCapital) {
		this.regimenCapital = regimenCapital;
	}



	public Long getTipoIdentificacionId() {
		return tipoIdentificacionId;
	}



	public void setTipoIdentificacionId(Long tipoIdentificacionId) {
		this.tipoIdentificacionId = tipoIdentificacionId;
	}



	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}



	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}



	public Long getTipoDomicilioExtranjero() {
		return tipoDomicilioExtranjero;
	}



	public void setTipoDomicilioExtranjero(Long tipoDomicilioExtranjero) {
		this.tipoDomicilioExtranjero = tipoDomicilioExtranjero;
	}



	public String getDomicilioExtranjero() {
		return domicilioExtranjero;
	}



	public void setDomicilioExtranjero(String domicilioExtranjero) {
		this.domicilioExtranjero = domicilioExtranjero;
	}



	public String getTrabajoGobiernoAsegurado() {
		return trabajoGobiernoAsegurado;
	}



	public void setTrabajoGobiernoAsegurado(String trabajoGobiernoAsegurado) {
		this.trabajoGobiernoAsegurado = trabajoGobiernoAsegurado;
	}



	public String getDescripcionCargoGobiernoAsegurado() {
		return descripcionCargoGobiernoAsegurado;
	}



	public void setDescripcionCargoGobiernoAsegurado(
			String descripcionCargoGobiernoAsegurado) {
		this.descripcionCargoGobiernoAsegurado = descripcionCargoGobiernoAsegurado;
	}



	public String getActoObjetoSocial() {
		return actoObjetoSocial;
	}



	public void setActoObjetoSocial(String actoObjetoSocial) {
		this.actoObjetoSocial = actoObjetoSocial;
	}



	public String getApoderadoLegal() {
		return apoderadoLegal;
	}



	public void setApoderadoLegal(String apoderadoLegal) {
		this.apoderadoLegal = apoderadoLegal;
	}



	public String getApoderadoLegalRfc() {
		return apoderadoLegalRfc;
	}



	public void setApoderadoLegalRfc(String apoderadoLegalRfc) {
		this.apoderadoLegalRfc = apoderadoLegalRfc;
	}



	public String getNacionalidadAdministrador() {
		return nacionalidadAdministrador;
	}



	public void setNacionalidadAdministrador(String nacionalidadAdministrador) {
		this.nacionalidadAdministrador = nacionalidadAdministrador;
	}





	public Long getPaisNacimientoAdministrador() {
		return paisNacimientoAdministrador;
	}




	public void setPaisNacimientoAdministrador(Long paisNacimientoAdministrador) {
		this.paisNacimientoAdministrador = paisNacimientoAdministrador;
	}




	public Date getFechaNacimientoApoderado() {
		return fechaNacimientoApoderado;
	}



	public void setFechaNacimientoApoderado(Date fechaNacimientoApoderado) {
		this.fechaNacimientoApoderado = fechaNacimientoApoderado;
	}



	public String getFolioMercantil() {
		return folioMercantil;
	}



	public void setFolioMercantil(String folioMercantil) {
		this.folioMercantil = folioMercantil;
	}



	public String getRazonSocialCorta() {
		return razonSocialCorta;
	}



	public void setRazonSocialCorta(String razonSocialCorta) {
		this.razonSocialCorta = razonSocialCorta;
	}



	public String getUsoCfdi() {
		return usoCfdi;
	}



	public void setUsoCfdi(String usoCfdi) {
		this.usoCfdi = usoCfdi;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}





	@Override
	public String toString() {
		return "SqlComplementoMurguia ["
				+ (idProsOper != null ? "idProsOper=" + idProsOper + "	" : "")
				+ (tipoPersona != null ? "tipoPersona=" + tipoPersona + "	"
						: "")
				+ (fechaNacimiento != null ? "fechaNacimiento="
						+ fechaNacimiento + "	" : "")
				+ (curp != null ? "curp=" + curp + "	" : "")
				+ (nacionalidad != null ? "nacionalidad=" + nacionalidad + "	"
						: "")
				+ (paisNacimiento != null ? "paisNacimiento=" + paisNacimiento
						+ "	" : "")
				+ (profesionId != null ? "profesionId=" + profesionId + "	"
						: "")
				+ (giroId != null ? "giroId=" + giroId + "	" : "")
				+ (ocupacionId != null ? "ocupacionId=" + ocupacionId + "	"
						: "")
				+ (segundoeMail != null ? "segundoeMail=" + segundoeMail + "	"
						: "")
				+ (regimenFiscal != null ? "regimenFiscal=" + regimenFiscal
						+ "	" : "")
				+ (regimenCapital != null ? "regimenCapital=" + regimenCapital
						+ "	" : "")
				+ (tipoIdentificacionId != null ? "tipoIdentificacionId="
						+ tipoIdentificacionId + "	" : "")
				+ (numeroIdentificacion != null ? "numeroIdentificacion="
						+ numeroIdentificacion + "	" : "")
				+ (tipoDomicilioExtranjero != null ? "tipoDomicilioExtranjero="
						+ tipoDomicilioExtranjero + "	" : "")
				+ (domicilioExtranjero != null ? "domicilioExtranjero="
						+ domicilioExtranjero + "	" : "")
				+ (trabajoGobiernoAsegurado != null ? "trabajoGobiernoAsegurado="
						+ trabajoGobiernoAsegurado + "	"
						: "")
				+ (descripcionCargoGobiernoAsegurado != null ? "descripcionCargoGobiernoAsegurado="
						+ descripcionCargoGobiernoAsegurado + "	"
						: "")
				+ (actoObjetoSocial != null ? "actoObjetoSocial="
						+ actoObjetoSocial + "	" : "")
				+ (apoderadoLegal != null ? "apoderadoLegal=" + apoderadoLegal
						+ "	" : "")
				+ (apoderadoLegalRfc != null ? "apoderadoLegalRfc="
						+ apoderadoLegalRfc + "	" : "")
				+ (nacionalidadAdministrador != null ? "nacionalidadAdministrador="
						+ nacionalidadAdministrador + "	"
						: "")
				+ (paisNacimientoAdministrador != null ? "paisNacimientoAdministrador="
						+ paisNacimientoAdministrador + "	"
						: "")
				+ (fechaNacimientoApoderado != null ? "fechaNacimientoApoderado="
						+ fechaNacimientoApoderado + "	"
						: "")
				+ (folioMercantil != null ? "folioMercantil=" + folioMercantil
						+ "	" : "")
				+ (razonSocialCorta != null ? "razonSocialCorta="
						+ razonSocialCorta + "	" : "")
				+ (usoCfdi != null ? "usoCfdi=" + usoCfdi + "	" : "")
				+ (correo != null ? "correo=" + correo + "	" : "")
				+ (telefonoCelular != null ? "telefonoCelular="
						+ telefonoCelular : "") + "]";
	}
	
}
