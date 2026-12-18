package finanmadrid.persistencia.pojo.reportes;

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
public class SqlConsultaCobranza implements Serializable {

	private static final long serialVersionUID = 2196886295707309235L;

	private SqlConsultaCobranzaId id;
	private Long numContratos;
	private Double capital;
	private Double interes;
	private Double cartera;
	
	public SqlConsultaCobranza() {
		super();
	}

	public SqlConsultaCobranza(SqlConsultaCobranzaId id) {
		super();
		this.id = id;
	}

	public SqlConsultaCobranza(SqlConsultaCobranzaId id, Long numContratos, Double capital, Double interes, Double cartera) {
		super();
		this.id = id;
		this.numContratos = numContratos;
		this.capital = capital;
		this.interes = interes;
		this.cartera = cartera;
	}

	
	@EmbeddedId
	public SqlConsultaCobranzaId getId() {
		return id;
	}

	public void setId(SqlConsultaCobranzaId id) {
		this.id = id;
	}

	@Column(name="num_contratos")
	public Long getNumContratos() {
		return numContratos;
	}

	public void setNumContratos(Long numContratos) {
		this.numContratos = numContratos;
	}

	@Column(name="capital")
	public Double getCapital() {
		return capital;
	}

	public void setCapital(Double capital) {
		this.capital = capital;
	}

	@Column(name="interes")
	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	@Column(name="cartera")
	public Double getCartera() {
		return cartera;
	}

	public void setCartera(Double cartera) {
		this.cartera = cartera;
	}

	
	
}
