package finanmadrid.persistencia.filters.contabilidad;

import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;

public class InsolvenciasFilter extends SqlFilterProperties  
{
	public InsolvenciasFilter(Class<?> entity) 
	{
		super(entity, SourceSqlParameters.insolvenciasRDAO, "");
	}
	private ModeInsolvencia mode;
	
	public enum ModeInsolvencia{/*COUNT,*/CONTA,INSERT,SELECT, DELETE}
	
	private String mkInsolvencia(String message)
	{
		setMessage(message);
		return getSqlProperty().getMessage(getMessage());
	}
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) 
	{
		switch(mode)
		{
			case DELETE:
				stringSqlQuery.append(mkInsolvencia("deleteInsolvencia"));
				break;
			/*case COUNT:
				stringSqlQuery.append(mkInsolvencia("countInsolvencia"));
				break;*/
			case CONTA:
				stringSqlQuery.append(mkInsolvencia("contaInsolvencia"));
				break;
			case INSERT:
				stringSqlQuery.append(SourceSqlParameters.insolvenciasRDAO.getMessage("mapInsolvencia") + " " + mkInsolvencia("insolvencias"));
				break;
			case SELECT:
				stringSqlQuery.append(mkInsolvencia("insolvencias"));
				break;
		}
	}
	public ModeInsolvencia getMode() {
		return mode;
	}
	public void setMode(ModeInsolvencia mode) {
		this.mode = mode;
	}
	//public List operInsol(){return getSession().createQuery("select idOper, count(idOper) from VwInsolvencias").list();}	
	//public List<VwInsolvencias> insolable(){return getSession().createQuery("from VwInsolvencias where abs(nvl(porcentaje*insoluto,0) - nvl(saldoInsolvencia,0)) > .01").list();}
	//public void spInsola()
	/*{
		Session sx = getSession();
		Transaction tx = sx.beginTransaction();
		try{
			SQLQuery sql = sx.createSQLQuery(" delete from  vw_insolvencias ");
			Logger.log(Logger.INFO, InsolvenciasFilter.class.getName() + " delete: " + sql.executeUpdate());
			
			sql = sx.createSQLQuery(
				SourceSqlParameters.insolvenciasRDAO.getMessage("mapInsolvencia") + " " + SourceSqlParameters.insolvenciasRDAO.getMessage("insolvencias"));
			Logger.log(Logger.INFO, InsolvenciasFilter.class.getName() + " insert: " + sql.executeUpdate());
			tx.commit();
		}catch(Exception e){
			tx.rollback();
			Logger.log(Logger.ERROR, InsolvenciasFilter.class.getName() + " error: " + e.getMessage());
		}
	}
	*/
}
