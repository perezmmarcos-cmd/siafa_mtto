package finanmadrid.beans.solicitud;

import finanmadrid.persistencia.pojo.Prospecto;

public class AccesorioInfoBean 
{
	private Object vo;
	private Prospecto map;
	private boolean persiste;
	
	public boolean isPersiste() {
		return persiste;
	}
	public void setPersiste(boolean persiste) {
		this.persiste = persiste;
	}
	public Object getVo() {
		return vo;
	}
	public void setVo(Object vo) {
		this.vo = vo;
	}
	public Prospecto getMap() {
		return map;
	}
	public void setMap(Prospecto map) {
		this.map = map;
	}
}
