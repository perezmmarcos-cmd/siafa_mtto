package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author amarroqu
 *
 */
public class VwSolicitanteFisicoId implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private CatRoles rol;
	private Fisicas fisica;
	

	public CatRoles getRol() {
		return rol;
	}

	public void setRol(CatRoles rol) {
		this.rol = rol;
	}

	public Fisicas getFisica() {
		return fisica;
	}

	public void setFisica(Fisicas fisica) {
		this.fisica = fisica;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwSolicitanteFisicoId))
			return false;
		VwSolicitanteFisicoId castOther = (VwSolicitanteFisicoId) other;

		return ((this.getRol().getIdRol() == castOther.getRol().getIdRol()) || (this
				.getRol().getIdRol() != null
				&& castOther.getRol().getIdRol() != null && this
				.getRol().getIdRol().equals(castOther.getRol().getIdRol())))
				&& ((this.getFisica().getIdPersona() == castOther.getFisica().getIdPersona()) || (this
						.getFisica().getIdPersona() != null
						&& castOther.getFisica().getIdPersona() != null && this
						.getFisica().getIdPersona().equals(castOther.getFisica().getIdPersona())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getRol().getIdRol() == null ? 0 : this.getRol().getIdRol()
						.hashCode());
		result = 37
				* result
				+ (getFisica().getIdPersona() == null ? 0 : this.getFisica().getIdPersona()
						.hashCode());
		return result;
	}
}
