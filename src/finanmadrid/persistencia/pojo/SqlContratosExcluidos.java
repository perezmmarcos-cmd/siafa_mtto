package finanmadrid.persistencia.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * @author MCHAVEZ
 * @since 29/04/2020
 */
@Entity
@Immutable
public class SqlContratosExcluidos implements java.io.Serializable {

	private static final long serialVersionUID = 7504661382581790068L;

	private Long idFactura;
	private Long idPeriodo;
	private Long idOper;
	
	@Id
	@Column(name="id_factura")
	public Long getIdFactura() {
		return idFactura;
	}
	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}
	
	@Column(name="id_periodo")
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
}