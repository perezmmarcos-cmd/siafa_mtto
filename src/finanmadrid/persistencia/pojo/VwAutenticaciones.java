package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwAutenticaciones entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwAutenticaciones implements java.io.Serializable {

	// Fields

	private Long idProsOper;
	private Long persona;
	private Long numeroSolicitud;
	private String fecha;
	private String hora;
	private String nombre;
	private String paterno;
	private String materno;
	private String rfc;
	private String calle;
	private String colonia;
	private String ciudad;
	private String estado;
	private String tarjeta;
	private String digitos;
	private String hipotecario;
	private String automotriz;
	private String autoriza;
	private String autentica;
	private Date fechaAutentica;
	private String numControlBc;
	private String nombrePres;
	private String paternoPres;
	private String maternoPres;
	
	/** default constructor */
	public VwAutenticaciones() {
	}

	/** minimal constructor */
	public VwAutenticaciones(Long idProsOper, Long persona,
			Long numeroSolicitud, String rfc, String ciudad, Date fechaAutentica) {
		this.idProsOper = idProsOper;
		this.persona = persona;
		this.numeroSolicitud = numeroSolicitud;
		this.rfc = rfc;
		this.ciudad = ciudad;
		this.fechaAutentica = fechaAutentica;
	}

	/** full constructor */
	public VwAutenticaciones(Long idProsOper, Long persona,
			Long numeroSolicitud, String fecha, String hora, String nombre,
			String paterno, String materno, String rfc, String calle,
			String colonia, String ciudad, String estado, String tarjeta,
			String digitos, String hipotecario, String automotriz,
			String autoriza, String autentica, Date fechaAutentica,
			String numControlBc, String nombrePres, String paternoPres,
			String maternoPres) {
		this.idProsOper = idProsOper;
		this.persona = persona;
		this.numeroSolicitud = numeroSolicitud;
		this.fecha = fecha;
		this.hora = hora;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.rfc = rfc;
		this.calle = calle;
		this.colonia = colonia;
		this.ciudad = ciudad;
		this.estado = estado;
		this.tarjeta = tarjeta;
		this.digitos = digitos;
		this.hipotecario = hipotecario;
		this.automotriz = automotriz;
		this.autoriza = autoriza;
		this.autentica = autentica;
		this.fechaAutentica = fechaAutentica;
		this.numControlBc = numControlBc;
		this.nombrePres = nombrePres;
		this.paternoPres = paternoPres;
		this.maternoPres = maternoPres;
	}

	// Property accessors

	public Long getIdProsOper() {
		return this.idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getPersona() {
		return this.persona;
	}

	public void setPersona(Long persona) {
		this.persona = persona;
	}

	public Long getNumeroSolicitud() {
		return this.numeroSolicitud;
	}

	public void setNumeroSolicitud(Long numeroSolicitud) {
		this.numeroSolicitud = numeroSolicitud;
	}

	public String getFecha() {
		return this.fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getHora() {
		return this.hora;
	}

	public void setHora(String hora) {
		this.hora = hora;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return this.paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return this.materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getRfc() {
		return this.rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getCalle() {
		return this.calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getColonia() {
		return this.colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCiudad() {
		return this.ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getEstado() {
		return this.estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getTarjeta() {
		return this.tarjeta;
	}

	public void setTarjeta(String tarjeta) {
		this.tarjeta = tarjeta;
	}

	public String getDigitos() {
		return this.digitos;
	}

	public void setDigitos(String digitos) {
		this.digitos = digitos;
	}

	public String getHipotecario() {
		return this.hipotecario;
	}

	public void setHipotecario(String hipotecario) {
		this.hipotecario = hipotecario;
	}

	public String getAutomotriz() {
		return this.automotriz;
	}

	public void setAutomotriz(String automotriz) {
		this.automotriz = automotriz;
	}

	public String getAutoriza() {
		return this.autoriza;
	}

	public void setAutoriza(String autoriza) {
		this.autoriza = autoriza;
	}

	public String getAutentica() {
		return this.autentica;
	}

	public void setAutentica(String autentica) {
		this.autentica = autentica;
	}

	public Date getFechaAutentica() {
		return this.fechaAutentica;
	}

	public void setFechaAutentica(Date fechaAutentica) {
		this.fechaAutentica = fechaAutentica;
	}

	public String getNumControlBc() {
		return this.numControlBc;
	}

	public void setNumControlBc(String numControlBc) {
		this.numControlBc = numControlBc;
	}

	public String getNombrePres() {
		return this.nombrePres;
	}

	public void setNombrePres(String nombrePres) {
		this.nombrePres = nombrePres;
	}

	public String getPaternoPres() {
		return this.paternoPres;
	}

	public void setPaternoPres(String paternoPres) {
		this.paternoPres = paternoPres;
	}

	public String getMaternoPres() {
		return this.maternoPres;
	}

	public void setMaternoPres(String maternoPres) {
		this.maternoPres = maternoPres;
	}
	

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getIdProsOper() == null ? 0 : this.getIdProsOper()
						.hashCode());
		result = 37 * result
				+ (getPersona() == null ? 0 : this.getPersona().hashCode());
		result = 37
				* result
				+ (getNumeroSolicitud() == null ? 0 : this.getNumeroSolicitud()
						.hashCode());
		result = 37 * result
				+ (getFecha() == null ? 0 : this.getFecha().hashCode());
		result = 37 * result
				+ (getHora() == null ? 0 : this.getHora().hashCode());
		result = 37 * result
				+ (getNombre() == null ? 0 : this.getNombre().hashCode());
		result = 37 * result
				+ (getPaterno() == null ? 0 : this.getPaterno().hashCode());
		result = 37 * result
				+ (getMaterno() == null ? 0 : this.getMaterno().hashCode());
		result = 37 * result
				+ (getRfc() == null ? 0 : this.getRfc().hashCode());
		result = 37 * result
				+ (getCalle() == null ? 0 : this.getCalle().hashCode());
		result = 37 * result
				+ (getColonia() == null ? 0 : this.getColonia().hashCode());
		result = 37 * result
				+ (getCiudad() == null ? 0 : this.getCiudad().hashCode());
		result = 37 * result
				+ (getEstado() == null ? 0 : this.getEstado().hashCode());
		result = 37 * result
				+ (getTarjeta() == null ? 0 : this.getTarjeta().hashCode());
		result = 37 * result
				+ (getDigitos() == null ? 0 : this.getDigitos().hashCode());
		result = 37
				* result
				+ (getHipotecario() == null ? 0 : this.getHipotecario()
						.hashCode());
		result = 37
				* result
				+ (getAutomotriz() == null ? 0 : this.getAutomotriz()
						.hashCode());
		result = 37 * result
				+ (getAutoriza() == null ? 0 : this.getAutoriza().hashCode());
		result = 37 * result
				+ (getAutentica() == null ? 0 : this.getAutentica().hashCode());
		result = 37
				* result
				+ (getFechaAutentica() == null ? 0 : this.getFechaAutentica()
						.hashCode());
		result = 37
				* result
				+ (getNumControlBc() == null ? 0 : this.getNumControlBc()
						.hashCode());
		result = 37
				* result
				+ (getNombrePres() == null ? 0 : this.getNombrePres()
						.hashCode());
		result = 37
				* result
				+ (getPaternoPres() == null ? 0 : this.getPaternoPres()
						.hashCode());
		result = 37
				* result
				+ (getMaternoPres() == null ? 0 : this.getMaternoPres()
						.hashCode());
		return result;
	}

}