package finanmadrid.persistencia.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * @author MCHAVEZ
 * @since 13/02/2024
 */
@Entity
@Immutable
public class SqlRequiereFactura implements java.io.Serializable {


	private static final long serialVersionUID = -2887452513636677647L;
	
	private Long idOper;
	private Long idAccesorio;
	private Long idFactura;
	private Long idDetalleFact;
	
	@Id
	@Column(name="id_detalle_fact")
	public Long getIdDetalleFact() {
		return idDetalleFact;
	}

	public void setIdDetalleFact(Long idDetalleFact) {
		this.idDetalleFact = idDetalleFact;
	}

	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}	

	@Column(name="id_accesorio")
	public Long getIdAccesorio() {
		return idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}

	@Column(name="id_factura")
	public Long getIdFactura() {
		return idFactura;
	}

	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}


}