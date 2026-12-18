package finanmadrid.persistencia.pojo.reportes.eprc;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;

import org.hibernate.annotations.Immutable;

/**
 * 
 * @author MCHAVEZ
 *
 */
@Entity
@Immutable
public class SqlInfoCarteraComercial implements Serializable {

	private static final long serialVersionUID = 3982930780229687177L;
	
	private SqlInfoCarteraComercialId id;
	private String tipo;
	private String cartera;
	private Long operaciones;
	
	public SqlInfoCarteraComercial() {
		super();
	}

	public SqlInfoCarteraComercial(SqlInfoCarteraComercialId id, String tipo, String cartera, Long operaciones) {
		super();
		this.id = id;
		this.tipo = tipo;
		this.cartera = cartera;
		this.operaciones = operaciones;
	}


	@EmbeddedId
	public SqlInfoCarteraComercialId getId() {
		return id;
	}

	public void setId(SqlInfoCarteraComercialId id) {
		this.id = id;
	}

	@Column(name="TIPO")
	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	@Column(name="CARTERA")
	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	@Column(name="OPERACIONES")
	public Long getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Long operaciones) {
		this.operaciones = operaciones;
	}

}
