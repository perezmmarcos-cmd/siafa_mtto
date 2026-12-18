package finanmadrid.persistencia.pojo.pucBuc;

public class EmpleoPUC implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8792252815667581471L;
	/**
	 * 
	 */

	Integer	idSector;
	Integer	idIndustria;
	public Integer getIdSector() {
		return idSector;
	}
	public void setIdSector(Integer idSector) {
		this.idSector = idSector;
	}
	public Integer getIdIndustria() {
		return idIndustria;
	}
	public void setIdIndustria(Integer idIndustria) {
		this.idIndustria = idIndustria;
	}
	@Override
	public String toString() {
		return "EmpleoPUC ["
				+ (idSector != null ? "idSector=" + idSector + ", " : "")
				+ (idIndustria != null ? "idIndustria=" + idIndustria : "")
				+ "]";
	}
	
	

	
}