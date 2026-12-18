package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwCriteriosConsultaId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwCriteriosConsultaId implements java.io.Serializable {

	// Fields

	private String numeroContrato;
	private Date fechaCierre;
	private Date fechaActivacion;
	private Long idProsOper;
	private String nombreCliente;
	private String paternoCliente;
	private String maternoCliente;
	private String rfcCliente;
	private Long montoFinanciado;
	private String calle;
	private String numeroExt;
	private String numeroInt;
	private String cp;
	private String ciudad;
	private String nombrePres;
	private String paternoPres;
	private String maternoPres;
	private String rfcPres;
	private String nombreProv;
	private String status;
	private String tipoPlan;

	// Constructors

	/** default constructor */
	public VwCriteriosConsultaId() {
	}

	/** minimal constructor */
	public VwCriteriosConsultaId(String numeroContrato, Long idProsOper) {
		this.numeroContrato = numeroContrato;
		this.idProsOper = idProsOper;
	}

	/** full constructor */
	public VwCriteriosConsultaId(String numeroContrato, Date fechaCierre,
			Date fechaActivacion, Long idProsOper, String nombreCliente,
			String paternoCliente, String maternoCliente, String rfcCliente,
			Long montoFinanciado, String calle, String numeroExt,
			String numeroInt, String cp, String ciudad, String nombrePres,
			String paternoPres, String maternoPres, String rfcPres,
			String nombreProv, String rfcProv, String status, String tipoPlan) {
		this.numeroContrato = numeroContrato;
		this.fechaCierre = fechaCierre;
		this.fechaActivacion = fechaActivacion;
		this.idProsOper = idProsOper;
		this.nombreCliente = nombreCliente;
		this.paternoCliente = paternoCliente;
		this.maternoCliente = maternoCliente;
		this.rfcCliente = rfcCliente;
		this.montoFinanciado = montoFinanciado;
		this.calle = calle;
		this.numeroExt = numeroExt;
		this.numeroInt = numeroInt;
		this.cp = cp;
		this.ciudad = ciudad;
		this.nombrePres = nombrePres;
		this.paternoPres = paternoPres;
		this.maternoPres = maternoPres;
		this.rfcPres = rfcPres;
		this.nombreProv = nombreProv;
		this.status = status;
		this.tipoPlan = tipoPlan;
	}

	// Property accessors

	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Date getFechaCierre() {
		return this.fechaCierre;
	}

	public void setFechaCierre(Date fechaCierre) {
		this.fechaCierre = fechaCierre;
	}

	public Date getFechaActivacion() {
		return this.fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public Long getIdProsOper() {
		return this.idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNombreCliente() {
		return this.nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getPaternoCliente() {
		return this.paternoCliente;
	}

	public void setPaternoCliente(String paternoCliente) {
		this.paternoCliente = paternoCliente;
	}

	public String getMaternoCliente() {
		return this.maternoCliente;
	}

	public void setMaternoCliente(String maternoCliente) {
		this.maternoCliente = maternoCliente;
	}

	public String getRfcCliente() {
		return this.rfcCliente;
	}

	public void setRfcCliente(String rfcCliente) {
		this.rfcCliente = rfcCliente;
	}

	public Long getMontoFinanciado() {
		return this.montoFinanciado;
	}

	public void setMontoFinanciado(Long montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}

	public String getCalle() {
		return this.calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getNumeroExt() {
		return this.numeroExt;
	}

	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}

	public String getNumeroInt() {
		return this.numeroInt;
	}

	public void setNumeroInt(String numeroInt) {
		this.numeroInt = numeroInt;
	}

	public String getCp() {
		return this.cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getCiudad() {
		return this.ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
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

	public String getRfcPres() {
		return this.rfcPres;
	}

	public void setRfcPres(String rfcPres) {
		this.rfcPres = rfcPres;
	}

	public String getNombreProv() {
		return this.nombreProv;
	}

	public void setNombreProv(String nombreProv) {
		this.nombreProv = nombreProv;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getTipoPlan() {
		return this.tipoPlan;
	}

	public void setTipoPlan(String tipoPlan) {
		this.tipoPlan = tipoPlan;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwCriteriosConsultaId))
			return false;
		VwCriteriosConsultaId castOther = (VwCriteriosConsultaId) other;

		return ((this.getNumeroContrato() == castOther.getNumeroContrato()) || (this
				.getNumeroContrato() != null
				&& castOther.getNumeroContrato() != null && this
				.getNumeroContrato().equals(castOther.getNumeroContrato())))
				&& ((this.getFechaCierre() == castOther.getFechaCierre()) || (this
						.getFechaCierre() != null
						&& castOther.getFechaCierre() != null && this
						.getFechaCierre().equals(castOther.getFechaCierre())))
				&& ((this.getFechaActivacion() == castOther
						.getFechaActivacion()) || (this.getFechaActivacion() != null
						&& castOther.getFechaActivacion() != null && this
						.getFechaActivacion().equals(
								castOther.getFechaActivacion())))
				&& ((this.getIdProsOper() == castOther.getIdProsOper()) || (this
						.getIdProsOper() != null
						&& castOther.getIdProsOper() != null && this
						.getIdProsOper().equals(castOther.getIdProsOper())))
				&& ((this.getNombreCliente() == castOther.getNombreCliente()) || (this
						.getNombreCliente() != null
						&& castOther.getNombreCliente() != null && this
						.getNombreCliente()
						.equals(castOther.getNombreCliente())))
				&& ((this.getPaternoCliente() == castOther.getPaternoCliente()) || (this
						.getPaternoCliente() != null
						&& castOther.getPaternoCliente() != null && this
						.getPaternoCliente().equals(
								castOther.getPaternoCliente())))
				&& ((this.getMaternoCliente() == castOther.getMaternoCliente()) || (this
						.getMaternoCliente() != null
						&& castOther.getMaternoCliente() != null && this
						.getMaternoCliente().equals(
								castOther.getMaternoCliente())))
				&& ((this.getRfcCliente() == castOther.getRfcCliente()) || (this
						.getRfcCliente() != null
						&& castOther.getRfcCliente() != null && this
						.getRfcCliente().equals(castOther.getRfcCliente())))
				&& ((this.getMontoFinanciado() == castOther
						.getMontoFinanciado()) || (this.getMontoFinanciado() != null
						&& castOther.getMontoFinanciado() != null && this
						.getMontoFinanciado().equals(
								castOther.getMontoFinanciado())))
				&& ((this.getCalle() == castOther.getCalle()) || (this
						.getCalle() != null
						&& castOther.getCalle() != null && this.getCalle()
						.equals(castOther.getCalle())))
				&& ((this.getNumeroExt() == castOther.getNumeroExt()) || (this
						.getNumeroExt() != null
						&& castOther.getNumeroExt() != null && this
						.getNumeroExt().equals(castOther.getNumeroExt())))
				&& ((this.getNumeroInt() == castOther.getNumeroInt()) || (this
						.getNumeroInt() != null
						&& castOther.getNumeroInt() != null && this
						.getNumeroInt().equals(castOther.getNumeroInt())))
				&& ((this.getCp() == castOther.getCp()) || (this.getCp() != null
						&& castOther.getCp() != null && this.getCp().equals(
						castOther.getCp())))
				&& ((this.getCiudad() == castOther.getCiudad()) || (this
						.getCiudad() != null
						&& castOther.getCiudad() != null && this.getCiudad()
						.equals(castOther.getCiudad())))
				&& ((this.getNombrePres() == castOther.getNombrePres()) || (this
						.getNombrePres() != null
						&& castOther.getNombrePres() != null && this
						.getNombrePres().equals(castOther.getNombrePres())))
				&& ((this.getPaternoPres() == castOther.getPaternoPres()) || (this
						.getPaternoPres() != null
						&& castOther.getPaternoPres() != null && this
						.getPaternoPres().equals(castOther.getPaternoPres())))
				&& ((this.getMaternoPres() == castOther.getMaternoPres()) || (this
						.getMaternoPres() != null
						&& castOther.getMaternoPres() != null && this
						.getMaternoPres().equals(castOther.getMaternoPres())))
				&& ((this.getRfcPres() == castOther.getRfcPres()) || (this
						.getRfcPres() != null
						&& castOther.getRfcPres() != null && this.getRfcPres()
						.equals(castOther.getRfcPres())))
				&& ((this.getNombreProv() == castOther.getNombreProv()) || (this
						.getNombreProv() != null
						&& castOther.getNombreProv() != null && this
						.getNombreProv().equals(castOther.getNombreProv())))
				&& ((this.getStatus() == castOther.getStatus()) || (this
						.getStatus() != null
						&& castOther.getStatus() != null && this.getStatus()
						.equals(castOther.getStatus())))
				&& ((this.getTipoPlan() == castOther.getTipoPlan()) || (this
						.getTipoPlan() != null
						&& castOther.getTipoPlan() != null && this
						.getTipoPlan().equals(castOther.getTipoPlan())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getNumeroContrato() == null ? 0 : this.getNumeroContrato()
						.hashCode());
		result = 37
				* result
				+ (getFechaCierre() == null ? 0 : this.getFechaCierre()
						.hashCode());
		result = 37
				* result
				+ (getFechaActivacion() == null ? 0 : this.getFechaActivacion()
						.hashCode());
		result = 37
				* result
				+ (getIdProsOper() == null ? 0 : this.getIdProsOper()
						.hashCode());
		result = 37
				* result
				+ (getNombreCliente() == null ? 0 : this.getNombreCliente()
						.hashCode());
		result = 37
				* result
				+ (getPaternoCliente() == null ? 0 : this.getPaternoCliente()
						.hashCode());
		result = 37
				* result
				+ (getMaternoCliente() == null ? 0 : this.getMaternoCliente()
						.hashCode());
		result = 37
				* result
				+ (getRfcCliente() == null ? 0 : this.getRfcCliente()
						.hashCode());
		result = 37
				* result
				+ (getMontoFinanciado() == null ? 0 : this.getMontoFinanciado()
						.hashCode());
		result = 37 * result
				+ (getCalle() == null ? 0 : this.getCalle().hashCode());
		result = 37 * result
				+ (getNumeroExt() == null ? 0 : this.getNumeroExt().hashCode());
		result = 37 * result
				+ (getNumeroInt() == null ? 0 : this.getNumeroInt().hashCode());
		result = 37 * result + (getCp() == null ? 0 : this.getCp().hashCode());
		result = 37 * result
				+ (getCiudad() == null ? 0 : this.getCiudad().hashCode());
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
		result = 37 * result
				+ (getRfcPres() == null ? 0 : this.getRfcPres().hashCode());
		result = 37
				* result
				+ (getNombreProv() == null ? 0 : this.getNombreProv()
						.hashCode());
		result = 37 * result
				+ (getStatus() == null ? 0 : this.getStatus().hashCode());
		result = 37 * result
				+ (getTipoPlan() == null ? 0 : this.getTipoPlan().hashCode());
		return result;
	}

}