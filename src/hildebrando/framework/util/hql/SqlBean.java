package hildebrando.framework.util.hql;


public class SqlBean 
{
	public static enum SqlConds 
	{
		EQ("="),
		LIKE(" like "),
		GE(">"),
		LE("<"),
		IN(" in "),
		NE("!="),
		GEQ(">="),
		LEQ("<="),
		IS(" is "),
		IS_NOT(" is not "),
		UNDEFINED("");
		
		private String op;
		
		private SqlConds(String op)
		{
			this.op = op;
		}
		
		public String getOp()
		{
			return op;
		}
		
		public String getOpVo(String vo)
		{
			return op.replace("vo", vo);
		}
	}

	private Object vo;
	//private String cond;
	private SqlConds cond;
	private String name;
	
	public Object getVo() {
		return vo;
	}
	public void setVo(Object vo) {
		this.vo = vo;
	}
	public SqlConds getCond() {
		return cond;
	}/*
	public void setCond(String cond) {
		this.cond = cond;
	}*/
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setCond(SqlConds cond) {
		this.cond = cond;
	}
}
