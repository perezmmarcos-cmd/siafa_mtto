package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * Objeto utilizado para la identificacion del tipo de financiamiento, plazo y
 * monto
 * 
 * @author AMARROQUIN
 * 
 */
@Entity
@Immutable
public class SqlPolizaSeguro implements Serializable {

	private static final long serialVersionUID = -4129435262965943887L;

	private Long idOper;
	private String poliza;
	private String tipoSeguro;
	private String estatus;

	private Date fechaInicioVigencia;
	private Date fechaFinVigencia;

	private String origen;
	private String broker;
	private String aseguradora;

	private String tipoFinanciamiento;
	private String formaLiquidacion;
	
	private Double importe;

	public SqlPolizaSeguro() {
		super();
	}

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="poliza")
	public String getPoliza() {
		return poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	@Column(name="tipo_seguro")
	public String getTipoSeguro() {
		return tipoSeguro;
	}

	public void setTipoSeguro(String tipoSeguro) {
		this.tipoSeguro = tipoSeguro;
	}

	@Column(name="estatus")
	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	@Column(name="fecha_inicio_vigencia")
	public Date getFechaInicioVigencia() {
		return fechaInicioVigencia;
	}

	public void setFechaInicioVigencia(Date fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}

	@Column(name="fecha_fin_vigencia")
	public Date getFechaFinVigencia() {
		return fechaFinVigencia;
	}

	public void setFechaFinVigencia(Date fechaFinVigencia) {
		this.fechaFinVigencia = fechaFinVigencia;
	}

	@Column(name="origen")
	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	@Column(name="broker")
	public String getBroker() {
		return broker;
	}

	public void setBroker(String broker) {
		this.broker = broker;
	}

	@Column(name="aseguradora")
	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	@Column(name="tipo_financiamiento")
	public String getTipoFinanciamiento() {
		return tipoFinanciamiento;
	}

	public void setTipoFinanciamiento(String tipoFinanciamiento) {
		this.tipoFinanciamiento = tipoFinanciamiento;
	}

	@Column(name="forma_liquidacion")
	public String getFormaLiquidacion() {
		return formaLiquidacion;
	}

	public void setFormaLiquidacion(String formaLiquidacion) {
		this.formaLiquidacion = formaLiquidacion;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Column(name="importe")
	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	
}