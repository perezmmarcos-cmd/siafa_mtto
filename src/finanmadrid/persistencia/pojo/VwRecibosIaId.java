package finanmadrid.persistencia.pojo;

/**
 * VwRecibosIaId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwRecibosIaId implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Long numeroRecibo;
	private Long saldoIva;
	private Long saldoInteres;
	private Long saldoAmortiza;
	private Long moratorios;
	private Long ivaMoratorios;
	private Long idStatusRecibo;
	private Long mensualidad;

	// Constructors

	/** default constructor */
	public VwRecibosIaId() {
	}

	/** minimal constructor */
	public VwRecibosIaId(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	/** full constructor */
	public VwRecibosIaId(Long idOper, Long numeroRecibo, Long saldoIva,
			Long saldoInteres, Long saldoAmortiza, Long moratorios,
			Long ivaMoratorios, Long idStatusRecibo, Long mensualidad) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.saldoIva = saldoIva;
		this.saldoInteres = saldoInteres;
		this.saldoAmortiza = saldoAmortiza;
		this.moratorios = moratorios;
		this.ivaMoratorios = ivaMoratorios;
		this.idStatusRecibo = idStatusRecibo;
		this.mensualidad = mensualidad;
	}

	// Property accessors

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getSaldoIva() {
		return this.saldoIva;
	}

	public void setSaldoIva(Long saldoIva) {
		this.saldoIva = saldoIva;
	}

	public Long getSaldoInteres() {
		return this.saldoInteres;
	}

	public void setSaldoInteres(Long saldoInteres) {
		this.saldoInteres = saldoInteres;
	}

	public Long getSaldoAmortiza() {
		return this.saldoAmortiza;
	}

	public void setSaldoAmortiza(Long saldoAmortiza) {
		this.saldoAmortiza = saldoAmortiza;
	}

	public Long getMoratorios() {
		return this.moratorios;
	}

	public void setMoratorios(Long moratorios) {
		this.moratorios = moratorios;
	}

	public Long getIvaMoratorios() {
		return this.ivaMoratorios;
	}

	public void setIvaMoratorios(Long ivaMoratorios) {
		this.ivaMoratorios = ivaMoratorios;
	}

	public Long getIdStatusRecibo() {
		return this.idStatusRecibo;
	}

	public void setIdStatusRecibo(Long idStatusRecibo) {
		this.idStatusRecibo = idStatusRecibo;
	}

	public Long getMensualidad() {
		return this.mensualidad;
	}

	public void setMensualidad(Long mensualidad) {
		this.mensualidad = mensualidad;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwRecibosIaId))
			return false;
		VwRecibosIaId castOther = (VwRecibosIaId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this
				.getIdOper() != null
				&& castOther.getIdOper() != null && this.getIdOper().equals(
				castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this
						.getNumeroRecibo() != null
						&& castOther.getNumeroRecibo() != null && this
						.getNumeroRecibo().equals(castOther.getNumeroRecibo())))
				&& ((this.getSaldoIva() == castOther.getSaldoIva()) || (this
						.getSaldoIva() != null
						&& castOther.getSaldoIva() != null && this
						.getSaldoIva().equals(castOther.getSaldoIva())))
				&& ((this.getSaldoInteres() == castOther.getSaldoInteres()) || (this
						.getSaldoInteres() != null
						&& castOther.getSaldoInteres() != null && this
						.getSaldoInteres().equals(castOther.getSaldoInteres())))
				&& ((this.getSaldoAmortiza() == castOther.getSaldoAmortiza()) || (this
						.getSaldoAmortiza() != null
						&& castOther.getSaldoAmortiza() != null && this
						.getSaldoAmortiza()
						.equals(castOther.getSaldoAmortiza())))
				&& ((this.getMoratorios() == castOther.getMoratorios()) || (this
						.getMoratorios() != null
						&& castOther.getMoratorios() != null && this
						.getMoratorios().equals(castOther.getMoratorios())))
				&& ((this.getIvaMoratorios() == castOther.getIvaMoratorios()) || (this
						.getIvaMoratorios() != null
						&& castOther.getIvaMoratorios() != null && this
						.getIvaMoratorios()
						.equals(castOther.getIvaMoratorios())))
				&& ((this.getIdStatusRecibo() == castOther.getIdStatusRecibo()) || (this
						.getIdStatusRecibo() != null
						&& castOther.getIdStatusRecibo() != null && this
						.getIdStatusRecibo().equals(
								castOther.getIdStatusRecibo())))
				&& ((this.getMensualidad() == castOther.getMensualidad()) || (this
						.getMensualidad() != null
						&& castOther.getMensualidad() != null && this
						.getMensualidad().equals(castOther.getMensualidad())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37
				* result
				+ (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo()
						.hashCode());
		result = 37 * result
				+ (getSaldoIva() == null ? 0 : this.getSaldoIva().hashCode());
		result = 37
				* result
				+ (getSaldoInteres() == null ? 0 : this.getSaldoInteres()
						.hashCode());
		result = 37
				* result
				+ (getSaldoAmortiza() == null ? 0 : this.getSaldoAmortiza()
						.hashCode());
		result = 37
				* result
				+ (getMoratorios() == null ? 0 : this.getMoratorios()
						.hashCode());
		result = 37
				* result
				+ (getIvaMoratorios() == null ? 0 : this.getIvaMoratorios()
						.hashCode());
		result = 37
				* result
				+ (getIdStatusRecibo() == null ? 0 : this.getIdStatusRecibo()
						.hashCode());
		result = 37
				* result
				+ (getMensualidad() == null ? 0 : this.getMensualidad()
						.hashCode());
		return result;
	}

}