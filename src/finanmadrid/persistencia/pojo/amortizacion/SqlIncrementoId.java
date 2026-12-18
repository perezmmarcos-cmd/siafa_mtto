package finanmadrid.persistencia.pojo.amortizacion;

import java.io.Serializable;

import javax.persistence.Column;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlIncrementoId implements Serializable {

	private static final long serialVersionUID = 3231667427152438835L;
	
	private Long idOper;
	private Long numeroRecibo;
	
	public SqlIncrementoId() {
		super();
	}

	public SqlIncrementoId(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}
	
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}
	
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	@Column(name="numero_recibo")
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public boolean equals(Object other) {
		if ((this == other)) {
			return true;
		}
		
		if ((other == null)) {
			return false;
		}
		
		if (!(other instanceof SqlIncrementoId)) {
			return false;
		}
		
		SqlIncrementoId castOther = (SqlIncrementoId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getNumeroRecibo().equals(castOther.getNumeroRecibo())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this.getNumeroRecibo() != null && castOther.getNumeroRecibo() != null && this.getNumeroRecibo().equals(castOther.getNumeroRecibo())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo().hashCode());
		return result;
	}
	
}
