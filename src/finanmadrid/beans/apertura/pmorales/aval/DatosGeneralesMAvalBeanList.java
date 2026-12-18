package finanmadrid.beans.apertura.pmorales.aval;

import finanmadrid.bo.VO.ValueObject;

public class DatosGeneralesMAvalBeanList implements ValueObject {
	
	private static final long serialVersionUID = 1L;
	private String ids = null;
	private String rfc_cli = null;
	private String razon_social = null;	
	
	
	public DatosGeneralesMAvalBeanList() {
	}
	
	public DatosGeneralesMAvalBeanList(String ids, String rfc_cli, String razon_social) {
		this.ids = ids;
		this.rfc_cli = rfc_cli;
		this.razon_social = razon_social;
	}
	
	/**
	 * @return the ids
	 */
	public String getIds() {
		return ids;
	}
	
	/**
	 * @param ids the ids to set
	 */
	public void setIds(String ids) {
		this.ids = ids;
	}
	
	/**
	 * @return the razon_social
	 */
	public String getRazon_social() {
		return razon_social;
	}
	
	/**
	 * @param razon_social the razon_social to set
	 */
	public void setRazon_social(String razon_social) {
		this.razon_social = razon_social;
	}
	
	/**
	 * @return the rfc_cli
	 */
	public String getRfc_cli() {
		return rfc_cli;
	}
	
	/**
	 * @param rfc_cli the rfc_cli to set
	 */
	public void setRfc_cli(String rfc_cli) {
		this.rfc_cli = rfc_cli;
	}	


}
