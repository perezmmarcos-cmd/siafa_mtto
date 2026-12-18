package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlPersonaId implements Serializable 
{
	private CatUsuarios catUsuarios;
	private DatosPerNiveles datosPerNiveles;
	private CatPerfiles catPerfiles;
	//private FmatfTBitacoraLogeo fmatfTBitacoraLogeo;
	
	public SqlPersonaId()
	{
		super();
	}
	
	public SqlPersonaId(CatUsuarios catUsuarios,
			DatosPerNiveles datosPerNiveles, CatPerfiles catPerfiles) {
		super();
		this.catUsuarios = catUsuarios;
		this.datosPerNiveles = datosPerNiveles;
		this.catPerfiles = catPerfiles;
		//this.fmatfTBitacoraLogeo = fmatfTBitacoraLogeo;
	}
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	public DatosPerNiveles getDatosPerNiveles() {
		return datosPerNiveles;
	}
	public void setDatosPerNiveles(DatosPerNiveles datosPerNiveles) {
		this.datosPerNiveles = datosPerNiveles;
	}
	public CatPerfiles getCatPerfiles() {
		return catPerfiles;
	}
	public void setCatPerfiles(CatPerfiles catPerfiles) {
		this.catPerfiles = catPerfiles;
	}
	/*public FmatfTBitacoraLogeo getFmatfTBitacoraLogeo() {
		return fmatfTBitacoraLogeo;
	}
	public void setFmatfTBitacoraLogeo(FmatfTBitacoraLogeo fmatfTBitacoraLogeo) {
		this.fmatfTBitacoraLogeo = fmatfTBitacoraLogeo;
	}*/

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((catPerfiles == null) ? 0 : catPerfiles.hashCode());
		result = prime * result
				+ ((catUsuarios == null) ? 0 : catUsuarios.hashCode());
		result = prime * result
				+ ((datosPerNiveles == null) ? 0 : datosPerNiveles.hashCode());
		/*result = prime * result
				+ ((fmatfTBitacoraLogeo == null) ? 0 : fmatfTBitacoraLogeo.hashCode());*/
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
		SqlPersonaId other = (SqlPersonaId) obj;
		if (catPerfiles == null) {
			if (other.catPerfiles != null)
				return false;
		} else if (!catPerfiles.equals(other.catPerfiles))
			return false;
		if (catUsuarios == null) {
			if (other.catUsuarios != null)
				return false;
		} else if (!catUsuarios.equals(other.catUsuarios))
			return false;
		if (datosPerNiveles == null) {
			if (other.datosPerNiveles != null)
				return false;
		} else if (!datosPerNiveles.equals(other.datosPerNiveles))
			return false;
		/*if (fmatfTBitacoraLogeo == null) {
			if (other.fmatfTBitacoraLogeo != null)
				return false;
		} else if (!fmatfTBitacoraLogeo.equals(other.fmatfTBitacoraLogeo))
			return false;*/
		return true;
	}
}
