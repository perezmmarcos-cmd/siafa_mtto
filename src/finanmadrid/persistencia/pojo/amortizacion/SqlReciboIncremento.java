package finanmadrid.persistencia.pojo.amortizacion;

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
public class SqlReciboIncremento implements Serializable {

	private static final long serialVersionUID = -888877397438265908L;
	
	private SqlIncrementoId id;
	private Double montoAuto;
	private Double montoVida;
	
	public SqlReciboIncremento() {
		super();
	}

	public SqlReciboIncremento(SqlIncrementoId id, Double montoAuto, Double montoVida) {
		super();
		this.id = id;
		this.montoAuto = montoAuto;
		this.montoVida = montoVida;
	}

	@EmbeddedId	
	public SqlIncrementoId getId() {
		return id;
	}

	public void setId(SqlIncrementoId id) {
		this.id = id;
	}

	@Column(name="monto_auto")
	public Double getMontoAuto() {
		return montoAuto;
	}

	public void setMontoAuto(Double montoAuto) {
		this.montoAuto = montoAuto;
	}

	@Column(name="monto_vida")
	public Double getMontoVida() {
		return montoVida;
	}

	public void setMontoVida(Double montoVida) {
		this.montoVida = montoVida;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
