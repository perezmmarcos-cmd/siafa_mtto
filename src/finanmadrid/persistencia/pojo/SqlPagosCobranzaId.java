package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlPagosCobranzaId implements Serializable 
{
	private Operaciones operacion;
	private DetCobros detalleCobro;
	
	public Operaciones getOperacion() {
		return operacion;
	}
	public void setOperacion(Operaciones operacion) {
		this.operacion = operacion;
	}
	public DetCobros getDetalleCobro() {
		return detalleCobro;
	}
	public void setDetalleCobro(DetCobros detalleCobro) {
		this.detalleCobro = detalleCobro;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((detalleCobro == null) ? 0 : detalleCobro.hashCode());
		result = prime * result
				+ ((operacion == null) ? 0 : operacion.hashCode());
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
		SqlPagosCobranzaId other = (SqlPagosCobranzaId) obj;
		if (detalleCobro == null) {
			if (other.detalleCobro != null)
				return false;
		} else if (!detalleCobro.equals(other.detalleCobro))
			return false;
		if (operacion == null) {
			if (other.operacion != null)
				return false;
		} else if (!operacion.equals(other.operacion))
			return false;
		return true;
	}
	public SqlPagosCobranzaId(Operaciones operacion, DetCobros detalleCobro) {
		super();
		this.operacion = operacion;
		this.detalleCobro = detalleCobro;
	}
	public SqlPagosCobranzaId() {
		super();
	}
}
