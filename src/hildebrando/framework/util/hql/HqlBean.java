package hildebrando.framework.util.hql;

import hildebrando.framework.util.hql.HqlFactory.Conds;

public class HqlBean 
{
	/*
	public static int EQ = 1;
	public static int LIKE = 2;
	public static int GE = 3;
	public static int LE = 4;
	public static int IN = 5;
	public static int NE = 6;
	public static int GEQ = 7;
	public static int LEQ = 8;
	*/
	private Object vo;
	private String name;
	private String path;
	private Conds cond;
	
	public Object getVo() {
		return vo;
	}
	public void setVo(Object vo) {
		this.vo = vo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public Conds getCond() {
		return cond;
	}
	public void setCond(Conds cond) {
		this.cond = cond;
	}
}
