package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlCriteriosConsultaId implements Serializable
{
	private Operaciones operaciones;
	private Long fidPersona;
	private Long midPersona;
	
	public SqlCriteriosConsultaId() {
		super();
	}
	public SqlCriteriosConsultaId(Operaciones operaciones, Long fidPersona,
			Long midPersona) {
		super();
		this.operaciones = operaciones;
		this.fidPersona = fidPersona;
		this.midPersona = midPersona;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public Long getFidPersona() {
		return fidPersona;
	}
	public void setFidPersona(Long fidPersona) {
		this.fidPersona = fidPersona;
	}
	public Long getMidPersona() {
		return midPersona;
	}
	public void setMidPersona(Long midPersona) {
		this.midPersona = midPersona;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((fidPersona == null) ? 0 : fidPersona.hashCode());
		result = prime * result
				+ ((midPersona == null) ? 0 : midPersona.hashCode());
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
		SqlCriteriosConsultaId other = (SqlCriteriosConsultaId) obj;
		if (fidPersona == null) {
			if (other.fidPersona != null)
				return false;
		} else if (!fidPersona.equals(other.fidPersona))
			return false;
		if (midPersona == null) {
			if (other.midPersona != null)
				return false;
		} else if (!midPersona.equals(other.midPersona))
			return false;
		if (operaciones == null) {
			if (other.operaciones != null)
				return false;
		} else if (!operaciones.equals(other.operaciones))
			return false;
		return true;
	}
}
