package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlSolicitantesId implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String rfc;
	private String tipoSolicitante;
	
	
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getTipoSolicitante() {
		return tipoSolicitante;
	}
	public void setTipoSolicitante(String tipoSolicitante) {
		this.tipoSolicitante = tipoSolicitante;
	}
	
	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof SqlSolicitantesId))
			return false;
		SqlSolicitantesId castOther = (SqlSolicitantesId) other;

		return ((this.getRfc() == castOther.getRfc()) || (this
				.getRfc() != null
				&& castOther.getRfc() != null && this
				.getRfc().equals(castOther.getRfc())))
				&& ((this.getTipoSolicitante() == castOther.getTipoSolicitante()) || (this
						.getTipoSolicitante() != null
						&& castOther.getTipoSolicitante() != null && this
						.getTipoSolicitante().equals(castOther.getTipoSolicitante())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getRfc() == null ? 0 : this.getRfc()
						.hashCode());
		result = 37
				* result
				+ (getTipoSolicitante() == null ? 0 : this.getTipoSolicitante()
						.hashCode());
		return result;
	}
}
