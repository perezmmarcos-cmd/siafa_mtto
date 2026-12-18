package finanmadrid.persistencia.pojo.pucBuc;

import java.io.Serializable;

public class Inversion implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5060217794269333905L;

	Integer plazoInversion;
	Integer abonoMensual;
	Integer retiroMensual;

	public Integer getPlazoInversion() {
		return plazoInversion;
	}
	public void setPlazoInversion(Integer plazoInversion) {
		this.plazoInversion = plazoInversion;
	}
	public Integer getAbonoMensual() {
		return abonoMensual;
	}
	public void setAbonoMensual(Integer abonoMensual) {
		this.abonoMensual = abonoMensual;
	}
	public Integer getRetiroMensual() {
		return retiroMensual;
	}
	public void setRetiroMensual(Integer retiroMensual) {
		this.retiroMensual = retiroMensual;
	}
	
	
}
