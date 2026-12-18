package finanmadrid.beans.cobranza;

import java.util.HashMap;

public class ZonarBean 
{
	public static int ROOT = 3;
	public static int EMPRESA = 4;
	public static int CARTERA = 0;
	public static int ZONA = 1;
	public static int SUBZONA = 2;
	
	private Object cand; //solve emp mejor candidato
	private Long asigCand;
	private int level = 0; //0.root; 1.cartera; 2.empresa; 3.zona; 4.subzona;
	private Object vo;
	private Long asgPos; //!=null; no hoja
	private HashMap<Long, ZonarBean> vos;
	
	public ZonarBean getBranch(Long id)
	{
		if(id == null || vos == null)
			return null;
		return vos.get(id);
	}
	public Object getVo() {
		return vo;
	}
	public void setVo(Object vo) {
		this.vo = vo;
	}
	public Long getAsgPos() {
		return asgPos;
	}
	public void setAsgPos(Long asgPos) {
		this.asgPos = asgPos;
	}
	public HashMap<Long, ZonarBean> getVos() {
		return vos;
	}
	public void setVos(HashMap<Long, ZonarBean> vos) {
		this.vos = vos;
	}
	public Object getCand() {
		return cand;
	}
	public void setCand(Object cand) {
		this.cand = cand;
	}
	public Long getAsigCand() {
		return asigCand;
	}
	public void setAsigCand(Long asigCand) {
		this.asigCand = asigCand;
	}
	public int getLevel() {
		return level;
	}
	public void setLevel(int level) {
		this.level = level;
	}
}
