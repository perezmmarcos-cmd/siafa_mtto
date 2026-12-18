package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlPendientesId implements Serializable{
	private static final long serialVersionUID = 1L;
	private Amortizaciones amortizacion;
	private Operaciones operaciones;
	
	public Amortizaciones getAmortizacion() {
		return amortizacion;
	}
	public void setAmortizacion(Amortizaciones amortizacion) {
		this.amortizacion = amortizacion;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public SqlPendientesId(Amortizaciones amortizacion, Operaciones operaciones) {
		super();
		this.amortizacion = amortizacion;
		this.operaciones = operaciones;
	}
	public SqlPendientesId() {
		super();
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((amortizacion == null) ? 0 : amortizacion.hashCode());
		result = prime * result
				+ ((operaciones == null) ? 0 : operaciones.hashCode());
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
		SqlPendientesId other = (SqlPendientesId) obj;
		if (amortizacion == null) {
			if (other.amortizacion != null)
				return false;
		} else if (!amortizacion.equals(other.amortizacion))
			return false;
		if (operaciones == null) {
			if (other.operaciones != null)
				return false;
		} else if (!operaciones.equals(other.operaciones))
			return false;
		return true;
	}

}
