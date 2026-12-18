package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

import org.hibernate.annotations.Immutable;



/**
 * 
 * @author AMARROQUIN
 *
 */
@Entity
@Immutable
public class SqlEPRCResumen implements Serializable {

	private static final long serialVersionUID = 3305312833033184821L;
	
	private SqlConsultaReservasId id;
	private Long numContratos;
	private Double cartera;
	private Double reservas;
	
	public SqlEPRCResumen() {
		super();
	}

	public SqlEPRCResumen(SqlConsultaReservasId id) {
		super();
		this.id = id;
	}

	public SqlEPRCResumen(SqlConsultaReservasId id, Long numContratos, Double cartera, Double reservas) {
		super();
		this.id = id;
		this.numContratos = numContratos;
		this.cartera = cartera;
		this.reservas = reservas;
	}

	@EmbeddedId	
	public SqlConsultaReservasId getId() {
		return id;
	}

	public void setId(SqlConsultaReservasId id) {
		this.id = id;
	}

	@Column(name="num_contratos")
	public Long getNumContratos() {
		return numContratos;
	}

	public void setNumContratos(Long numContratos) {
		this.numContratos = numContratos;
	}

	@Column(name="cartera")
	public Double getCartera() {
		return cartera;
	}

	public void setCartera(Double cartera) {
		this.cartera = cartera;
	}

	@Column(name="reserva")
	public Double getReservas() {
		return reservas;
	}

	public void setReservas(Double reservas) {
		this.reservas = reservas;
	}
	
	
}
