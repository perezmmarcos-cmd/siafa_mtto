package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.bo.VO.ValueObject;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlDomicilios implements ValueObject {
	private static final long serialVersionUID = 1L;
	
	private Long idDomicilio;
	
	private Long cveEstado;
	private Long cveTipoCalle;
	private Long cveCiudad;
	private Long aniosResidencia = 0L;
	private Long mesesResidencia = 0L;

	private Long cveColonia;
	
	private String calle;
	private String numeroExt;
	private String numeroInt;
	private String colonia;
	private String cp;
	private Long tipoDomicilio;
	private Long numerarDomicilioXomni;
	private Date ultimaModificacionDomicilio;

	public Date getUltimaModificacionDomicilio() {
		return ultimaModificacionDomicilio;
	}

	public void setUltimaModificacionDomicilio(Date ultimaModificacionDomicilio) {
		this.ultimaModificacionDomicilio = ultimaModificacionDomicilio;
	}

	public Long getNumerarDomicilioXomni() {
		return numerarDomicilioXomni;
	}

	public void setNumerarDomicilioXomni(Long numerarDomicilioXomni) {
		this.numerarDomicilioXomni = numerarDomicilioXomni;
	}
	public Long getTipoDomicilio() {
		return tipoDomicilio;
	}
	public void setTipoDomicilio(Long tipoDomicilio) {
		this.tipoDomicilio = tipoDomicilio;
	}
	public Long getIdDomicilio() {
		return idDomicilio;
	}
	public void setIdDomicilio(Long idDomicilio) {
		this.idDomicilio = idDomicilio;
	}
	public Long getCveEstado() {
		return cveEstado;
	}
	public void setCveEstado(Long cveEstado) {
		this.cveEstado = cveEstado;
	}
	public Long getCveTipoCalle() {
		return cveTipoCalle;
	}
	public void setCveTipoCalle(Long cveTipoCalle) {
		this.cveTipoCalle = cveTipoCalle;
	}
	public Long getCveCiudad() {
		return cveCiudad;
	}
	public void setCveCiudad(Long cveCiudad) {
		this.cveCiudad = cveCiudad;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getNumeroExt() {
		return numeroExt;
	}
	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}
	public String getNumeroInt() {
		return numeroInt;
	}
	public void setNumeroInt(String numeroInt) {
		this.numeroInt = numeroInt;
	}
	public Long getAniosResidencia() {
		return aniosResidencia;
	}
	public void setAniosResidencia(Long aniosResidencia) {
		this.aniosResidencia = aniosResidencia;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public Long getCveColonia() {
		return cveColonia;
	}
	public void setCveColonia(Long cveColonia) {
		this.cveColonia = cveColonia;
	}

	public Long getMesesResidencia() {
		return mesesResidencia;
	}

	public void setMesesResidencia(Long mesesResidencia) {
		this.mesesResidencia = mesesResidencia;
	}
	
}