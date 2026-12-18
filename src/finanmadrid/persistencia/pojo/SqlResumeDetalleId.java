package finanmadrid.persistencia.pojo;

import java.io.Serializable;
/**
 * OBJETO con el id del detalle de pago por recibo
 * @author jbaldera
 */
public class SqlResumeDetalleId implements Serializable 
{
	private static final long serialVersionUID = 1L;
	/* VwEdoCuentaId
	private Operaciones operaciones;
	private Contabilidad contabilidad;
	private CatProcesos catProcesos;
	private Long sequence;
	private Long kid;
	*/
	private Long idDetCobro;
	private Long idOper;
	private Long numeroRecibo;
	
	public SqlResumeDetalleId(Long idDetCobro, Long idOper, Long numeroRecibo) {
		super();
		this.idDetCobro = idDetCobro;
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}
	public SqlResumeDetalleId() {
		super();
	}
	public Long getIdDetCobro() {
		return idDetCobro;
	}
	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((idDetCobro == null) ? 0 : idDetCobro.hashCode());
		result = prime * result + ((idOper == null) ? 0 : idOper.hashCode());
		result = prime * result
				+ ((numeroRecibo == null) ? 0 : numeroRecibo.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SqlResumeDetalleId other = (SqlResumeDetalleId) obj;
		if (idDetCobro == null) {
			if (other.idDetCobro != null)
				return false;
		} else if (!idDetCobro.equals(other.idDetCobro))
			return false;
		if (idOper == null) {
			if (other.idOper != null)
				return false;
		} else if (!idOper.equals(other.idOper))
			return false;
		if (numeroRecibo == null) {
			if (other.numeroRecibo != null)
				return false;
		} else if (!numeroRecibo.equals(other.numeroRecibo))
			return false;
		return true;
	}
	
}
