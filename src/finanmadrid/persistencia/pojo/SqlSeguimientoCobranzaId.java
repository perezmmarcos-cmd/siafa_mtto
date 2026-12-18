package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import javax.persistence.Column;

public class SqlSeguimientoCobranzaId implements Serializable{

	private static final long serialVersionUID = 7684210983933927687L;
	
	private Long idOper;
	private Long idCobranza;

	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="id_cobranza")
	public Long getIdCobranza() {
		return idCobranza;
	}

	public void setIdCobranza(Long idCobranza) {
		this.idCobranza = idCobranza;
	}
	
	public boolean equals(Object other) {
		if ((this == other)) {
			return true;
		}
		
		if ((other == null)) {
			return false;
		}
		
		if (!(other instanceof SqlSeguimientoCobranzaId)) {
			return false;
		}
		
		SqlSeguimientoCobranzaId castOther = (SqlSeguimientoCobranzaId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getIdCobranza().equals(castOther.getIdCobranza())))
				&& ((this.getIdCobranza() == castOther.getIdCobranza()) || (this.getIdCobranza() != null && castOther.getIdCobranza() != null && this.getIdCobranza().equals(castOther.getIdCobranza())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getIdCobranza() == null ? 0 : this.getIdCobranza().hashCode());
		return result;
	}
}
