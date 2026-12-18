package finanmadrid.persistencia.pojo.pucBuc;

import java.io.Serializable;

public class Captacion implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7931265700004067674L;

	
	Integer	idproducto;
	Integer moneda;
	public Integer getIdproducto() {
		return idproducto;
	}
	public void setIdproducto(Integer idproducto) {
		this.idproducto = idproducto;
	}
	public Integer getMoneda() {
		return moneda;
	}
	public void setMoneda(Integer moneda) {
		this.moneda = moneda;
	}
	
	
}
