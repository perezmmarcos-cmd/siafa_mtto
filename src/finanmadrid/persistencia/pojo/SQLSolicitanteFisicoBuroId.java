package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * 
 * @author mpm
 *
 */
public class SQLSolicitanteFisicoBuroId implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private CatRoles rol;
	private Fisicas fisica;
	private BurosAutenticados burosAutenticados;
	
	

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

	public BurosAutenticados getBurosAutenticados() {
		return burosAutenticados;
	}

	public void setBurosAutenticados(BurosAutenticados burosAutenticados) {
		this.burosAutenticados = burosAutenticados;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((burosAutenticados == null) ? 0 : burosAutenticados
						.hashCode());
		result = prime * result + ((fisica == null) ? 0 : fisica.hashCode());
		result = prime * result + ((rol == null) ? 0 : rol.hashCode());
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
		SQLSolicitanteFisicoBuroId other = (SQLSolicitanteFisicoBuroId) obj;
		if (burosAutenticados == null) {
			if (other.burosAutenticados != null)
				return false;
		} else if (!burosAutenticados.equals(other.burosAutenticados))
			return false;
		if (fisica == null) {
			if (other.fisica != null)
				return false;
		} else if (!fisica.equals(other.fisica))
			return false;
		if (rol == null) {
			if (other.rol != null)
				return false;
		} else if (!rol.equals(other.rol))
			return false;
		return true;
	}


}
