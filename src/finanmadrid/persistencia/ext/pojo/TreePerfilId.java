package finanmadrid.persistencia.ext.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class TreePerfilId  implements Serializable{
	private Long idModulo;
	private Long idPantalla;
	private Long idObjeto;
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((idModulo == null) ? 0 : idModulo.hashCode());
		result = prime * result + ((idObjeto == null) ? 0 : idObjeto.hashCode());
		result = prime * result + ((idPantalla == null) ? 0 : idPantalla.hashCode());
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
		TreePerfilId other = (TreePerfilId) obj;
		if (idModulo == null) {
			if (other.idModulo != null)
				return false;
		} else if (!idModulo.equals(other.idModulo))
			return false;
		if (idObjeto == null) {
			if (other.idObjeto != null)
				return false;
		} else if (!idObjeto.equals(other.idObjeto))
			return false;
		if (idPantalla == null) {
			if (other.idPantalla != null)
				return false;
		} else if (!idPantalla.equals(other.idPantalla))
			return false;
		return true;
	}
	public Long getIdObjeto() {
		return idObjeto;
	}
	public void setIdObjeto(Long idObjeto) {
		this.idObjeto = idObjeto;
	}
	public Long getIdModulo() {
		return idModulo;
	}
	public void setIdModulo(Long idModulo) {
		this.idModulo = idModulo;
	}
	public Long getIdPantalla() {
		return idPantalla;
	}
	public void setIdPantalla(Long idPantalla) {
		this.idPantalla = idPantalla;
	}

	
}
