package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class DomicilioPUC implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -5404425784809486407L;
	/**
	 * 
	 */
	
	
	Integer	numDireccion	;
	Integer	idDom	;
	
	
	public Integer getNumDireccion() {
		return numDireccion;
	}
	public void setNumDireccion(Integer numDireccion) {
		this.numDireccion = numDireccion;
	}
	public Integer getIdDom() {
		return idDom;
	}
	public void setIdDom(Integer idDom) {
		this.idDom = idDom;
	}
	@Override
	public String toString() {
		return "DomicilioPUC ["
				+ (numDireccion != null ? "numDireccion=" + numDireccion + ", "
						: "") + (idDom != null ? "idDom=" + idDom : "") + "]";
	}
	
	
}