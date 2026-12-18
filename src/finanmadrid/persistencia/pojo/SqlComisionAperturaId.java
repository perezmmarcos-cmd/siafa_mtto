package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlComisionAperturaId implements Serializable {

	private static final long serialVersionUID = -3082604171136015875L;
	
	private Long idOper;
	private Long idPeriodo;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	
	public boolean equals(Object other) {
		if ((this == other)) {
			return true;
		}
		
		if ((other == null)) {
			return false;
		}
		
		if (!(other instanceof SqlComisionAperturaId)) {
			return false;
		}
		
		SqlComisionAperturaId castOther = (SqlComisionAperturaId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getIdPeriodo().equals(castOther.getIdPeriodo())))
				&& ((this.getIdPeriodo() == castOther.getIdPeriodo()) || (this.getIdPeriodo() != null && castOther.getIdPeriodo() != null && this.getIdPeriodo().equals(castOther.getIdPeriodo())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode());
		return result;
	}
}
