package finanmadrid.persistencia.pojo.pucBuc;

public class PaginaWeb implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8746809236133052618L;
	Integer	numcontacto;
	String	paginaweb;
	public Integer getNumcontacto() {
		return numcontacto;
	}
	public void setNumcontacto(Integer numcontacto) {
		this.numcontacto = numcontacto;
	}
	public String getPaginaweb() {
		return paginaweb;
	}
	public void setPaginaweb(String paginaweb) {
		this.paginaweb = paginaweb;
	}
	@Override
	public String toString() {
		return "PaginaWeb ["
				+ (numcontacto != null ? "numcontacto=" + numcontacto + ", "
						: "")
				+ (paginaweb != null ? "paginaweb=" + paginaweb : "") + "]";
	}

	

	
}