package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwAperturaConsultaMoralR2Id entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwAperturaConsultaMoralR2Id implements java.io.Serializable {

	// Fields

	private Long numSolicitud;
	private Date fechaSolicitud;
	private String fechaEntrada;
	private String nombreCliente;
	private Long cveStatus;
	private String rfcCliente;
	private String nombrePresc;
	private String paternoPresc;
	private String maternoPresc;
	private String rfcPresc;
	private Long idDatosPerNivel;
	private String estatus;
	private Long idPersona;
	private Long tipoPersona;
	private String importe;
	private String observaciones;
	private String pendientes;

	// Constructors

	/** default constructor */
	public VwAperturaConsultaMoralR2Id() {
	}

	/** minimal constructor */
	public VwAperturaConsultaMoralR2Id(Long numSolicitud, Date fechaSolicitud,
			String nombreCliente, String rfcCliente, Long idDatosPerNivel,
			String estatus, Long idPersona) {
		this.numSolicitud = numSolicitud;
		this.fechaSolicitud = fechaSolicitud;
		this.nombreCliente = nombreCliente;
		this.rfcCliente = rfcCliente;
		this.idDatosPerNivel = idDatosPerNivel;
		this.estatus = estatus;
		this.idPersona = idPersona;
	}

	/** full constructor */
	public VwAperturaConsultaMoralR2Id(Long numSolicitud, Date fechaSolicitud,
			String fechaEntrada, String nombreCliente, Long cveStatus,
			String rfcCliente, String nombrePresc, String paternoPresc,
			String maternoPresc, String rfcPresc, Long idDatosPerNivel,
			String estatus, Long idPersona, Long tipoPersona, String importe,
			String observaciones, String pendientes) {
		this.numSolicitud = numSolicitud;
		this.fechaSolicitud = fechaSolicitud;
		this.fechaEntrada = fechaEntrada;
		this.nombreCliente = nombreCliente;
		this.cveStatus = cveStatus;
		this.rfcCliente = rfcCliente;
		this.nombrePresc = nombrePresc;
		this.paternoPresc = paternoPresc;
		this.maternoPresc = maternoPresc;
		this.rfcPresc = rfcPresc;
		this.idDatosPerNivel = idDatosPerNivel;
		this.estatus = estatus;
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.importe = importe;
		this.observaciones = observaciones;
		this.pendientes = pendientes;
	}

	// Property accessors

	public Long getNumSolicitud() {
		return this.numSolicitud;
	}

	public void setNumSolicitud(Long numSolicitud) {
		this.numSolicitud = numSolicitud;
	}

	public Date getFechaSolicitud() {
		return this.fechaSolicitud;
	}

	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}

	public String getFechaEntrada() {
		return this.fechaEntrada;
	}

	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public String getNombreCliente() {
		return this.nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public Long getCveStatus() {
		return this.cveStatus;
	}

	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}

	public String getRfcCliente() {
		return this.rfcCliente;
	}

	public void setRfcCliente(String rfcCliente) {
		this.rfcCliente = rfcCliente;
	}

	public String getNombrePresc() {
		return this.nombrePresc;
	}

	public void setNombrePresc(String nombrePresc) {
		this.nombrePresc = nombrePresc;
	}

	public String getPaternoPresc() {
		return this.paternoPresc;
	}

	public void setPaternoPresc(String paternoPresc) {
		this.paternoPresc = paternoPresc;
	}

	public String getMaternoPresc() {
		return this.maternoPresc;
	}

	public void setMaternoPresc(String maternoPresc) {
		this.maternoPresc = maternoPresc;
	}

	public String getRfcPresc() {
		return this.rfcPresc;
	}

	public void setRfcPresc(String rfcPresc) {
		this.rfcPresc = rfcPresc;
	}

	public Long getIdDatosPerNivel() {
		return this.idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public String getEstatus() {
		return this.estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Long getIdPersona() {
		return this.idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getTipoPersona() {
		return this.tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public String getImporte() {
		return this.importe;
	}

	public void setImporte(String importe) {
		this.importe = importe;
	}

	public String getObservaciones() {
		return this.observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String getPendientes() {
		return this.pendientes;
	}

	public void setPendientes(String pendientes) {
		this.pendientes = pendientes;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwAperturaConsultaMoralR2Id))
			return false;
		VwAperturaConsultaMoralR2Id castOther = (VwAperturaConsultaMoralR2Id) other;

		return ((this.getNumSolicitud() == castOther.getNumSolicitud()) || (this
				.getNumSolicitud() != null
				&& castOther.getNumSolicitud() != null && this
				.getNumSolicitud().equals(castOther.getNumSolicitud())))
				&& ((this.getFechaSolicitud() == castOther.getFechaSolicitud()) || (this
						.getFechaSolicitud() != null
						&& castOther.getFechaSolicitud() != null && this
						.getFechaSolicitud().equals(
								castOther.getFechaSolicitud())))
				&& ((this.getFechaEntrada() == castOther.getFechaEntrada()) || (this
						.getFechaEntrada() != null
						&& castOther.getFechaEntrada() != null && this
						.getFechaEntrada().equals(castOther.getFechaEntrada())))
				&& ((this.getNombreCliente() == castOther.getNombreCliente()) || (this
						.getNombreCliente() != null
						&& castOther.getNombreCliente() != null && this
						.getNombreCliente()
						.equals(castOther.getNombreCliente())))
				&& ((this.getCveStatus() == castOther.getCveStatus()) || (this
						.getCveStatus() != null
						&& castOther.getCveStatus() != null && this
						.getCveStatus().equals(castOther.getCveStatus())))
				&& ((this.getRfcCliente() == castOther.getRfcCliente()) || (this
						.getRfcCliente() != null
						&& castOther.getRfcCliente() != null && this
						.getRfcCliente().equals(castOther.getRfcCliente())))
				&& ((this.getNombrePresc() == castOther.getNombrePresc()) || (this
						.getNombrePresc() != null
						&& castOther.getNombrePresc() != null && this
						.getNombrePresc().equals(castOther.getNombrePresc())))
				&& ((this.getPaternoPresc() == castOther.getPaternoPresc()) || (this
						.getPaternoPresc() != null
						&& castOther.getPaternoPresc() != null && this
						.getPaternoPresc().equals(castOther.getPaternoPresc())))
				&& ((this.getMaternoPresc() == castOther.getMaternoPresc()) || (this
						.getMaternoPresc() != null
						&& castOther.getMaternoPresc() != null && this
						.getMaternoPresc().equals(castOther.getMaternoPresc())))
				&& ((this.getRfcPresc() == castOther.getRfcPresc()) || (this
						.getRfcPresc() != null
						&& castOther.getRfcPresc() != null && this
						.getRfcPresc().equals(castOther.getRfcPresc())))
				&& ((this.getIdDatosPerNivel() == castOther
						.getIdDatosPerNivel()) || (this.getIdDatosPerNivel() != null
						&& castOther.getIdDatosPerNivel() != null && this
						.getIdDatosPerNivel().equals(
								castOther.getIdDatosPerNivel())))
				&& ((this.getEstatus() == castOther.getEstatus()) || (this
						.getEstatus() != null
						&& castOther.getEstatus() != null && this.getEstatus()
						.equals(castOther.getEstatus())))
				&& ((this.getIdPersona() == castOther.getIdPersona()) || (this
						.getIdPersona() != null
						&& castOther.getIdPersona() != null && this
						.getIdPersona().equals(castOther.getIdPersona())))
				&& ((this.getTipoPersona() == castOther.getTipoPersona()) || (this
						.getTipoPersona() != null
						&& castOther.getTipoPersona() != null && this
						.getTipoPersona().equals(castOther.getTipoPersona())))
				&& ((this.getImporte() == castOther.getImporte()) || (this
						.getImporte() != null
						&& castOther.getImporte() != null && this.getImporte()
						.equals(castOther.getImporte())))
				&& ((this.getObservaciones() == castOther.getObservaciones()) || (this
						.getObservaciones() != null
						&& castOther.getObservaciones() != null && this
						.getObservaciones()
						.equals(castOther.getObservaciones())))
				&& ((this.getPendientes() == castOther.getPendientes()) || (this
						.getPendientes() != null
						&& castOther.getPendientes() != null && this
						.getPendientes().equals(castOther.getPendientes())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getNumSolicitud() == null ? 0 : this.getNumSolicitud()
						.hashCode());
		result = 37
				* result
				+ (getFechaSolicitud() == null ? 0 : this.getFechaSolicitud()
						.hashCode());
		result = 37
				* result
				+ (getFechaEntrada() == null ? 0 : this.getFechaEntrada()
						.hashCode());
		result = 37
				* result
				+ (getNombreCliente() == null ? 0 : this.getNombreCliente()
						.hashCode());
		result = 37 * result
				+ (getCveStatus() == null ? 0 : this.getCveStatus().hashCode());
		result = 37
				* result
				+ (getRfcCliente() == null ? 0 : this.getRfcCliente()
						.hashCode());
		result = 37
				* result
				+ (getNombrePresc() == null ? 0 : this.getNombrePresc()
						.hashCode());
		result = 37
				* result
				+ (getPaternoPresc() == null ? 0 : this.getPaternoPresc()
						.hashCode());
		result = 37
				* result
				+ (getMaternoPresc() == null ? 0 : this.getMaternoPresc()
						.hashCode());
		result = 37 * result
				+ (getRfcPresc() == null ? 0 : this.getRfcPresc().hashCode());
		result = 37
				* result
				+ (getIdDatosPerNivel() == null ? 0 : this.getIdDatosPerNivel()
						.hashCode());
		result = 37 * result
				+ (getEstatus() == null ? 0 : this.getEstatus().hashCode());
		result = 37 * result
				+ (getIdPersona() == null ? 0 : this.getIdPersona().hashCode());
		result = 37
				* result
				+ (getTipoPersona() == null ? 0 : this.getTipoPersona()
						.hashCode());
		result = 37 * result
				+ (getImporte() == null ? 0 : this.getImporte().hashCode());
		result = 37
				* result
				+ (getObservaciones() == null ? 0 : this.getObservaciones()
						.hashCode());
		result = 37
				* result
				+ (getPendientes() == null ? 0 : this.getPendientes()
						.hashCode());
		return result;
	}

}