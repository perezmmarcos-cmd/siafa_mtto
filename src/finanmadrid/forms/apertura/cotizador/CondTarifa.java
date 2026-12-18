package finanmadrid.forms.apertura.cotizador;

import finanmadrid.bo.VO.ValueObject;

public class CondTarifa implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private Long idCond = null;
	private int plaIni = 0;
	private int plaFin = 0;
	private double eng = 0.0;
	
	public CondTarifa(Long idCond, int plaIni, int plaFin, double eng)
	{
		this.idCond = idCond;
		this.plaIni = plaIni;
		this.plaFin = plaFin;
		this.eng = eng; 
	}
	public double getEng() {
		return eng;
	}
	public void setEng(double eng) {
		this.eng = eng;
	}
	public int getPlaFin() {
		return plaFin;
	}
	public void setPlaFin(int plaFin) {
		this.plaFin = plaFin;
	}
	public int getPlaIni() {
		return plaIni;
	}
	public void setPlaIni(int plaIni) {
		this.plaIni = plaIni;
	}
	public Long getIdCond() {
		return idCond;
	}
	public void setIdCond(Long idCond) {
		this.idCond = idCond;
	}
}
