package finanmadrid.persistencia.pojo.cobros;

import java.io.Serializable;

import javax.persistence.Column;

import finanmadrid.persistencia.pojo.AmortizacionesId;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlCobroAplicadoId implements Serializable {

	private static final long serialVersionUID = -8171707382161721606L;
	
	private Long idDetCobro;
	private Long numeroRecibo;
	
	public SqlCobroAplicadoId() {
		super();
	}

	public SqlCobroAplicadoId(Long idDetCobro, Long numeroRecibo) {
		super();
		this.idDetCobro = idDetCobro;
		this.numeroRecibo = numeroRecibo;
	}
	
	@Column(name="id_det_cobro")
	public Long getIdDetCobro() {
		return idDetCobro;
	}
	
	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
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
		
		if (!(other instanceof AmortizacionesId)) {
			return false;
		}
		
		SqlCobroAplicadoId castOther = (SqlCobroAplicadoId) other;

		return ((this.getIdDetCobro() == castOther.getIdDetCobro()) || (this.getIdDetCobro() != null && castOther.getIdDetCobro() != null && this.getNumeroRecibo().equals(castOther.getNumeroRecibo())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this.getNumeroRecibo() != null && castOther.getNumeroRecibo() != null && this.getNumeroRecibo().equals(castOther.getNumeroRecibo())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdDetCobro() == null ? 0 : this.getIdDetCobro().hashCode());
		result = 37 * result + (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo().hashCode());
		return result;
	}
	
}
