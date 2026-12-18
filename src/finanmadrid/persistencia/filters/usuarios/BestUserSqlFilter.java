package finanmadrid.persistencia.filters.usuarios;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class BestUserSqlFilter extends SqlFilter{

	public Long idProsOper;
	
	public BestUserSqlFilter(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where po.id_pros_oper =:idProsOper");
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cu.* ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ProspectoOperaciones as po ");
		stringSqlQuery.append("inner join RelUsuarioNivel as run on run.id_datos_per_nivel = po.id_datos_per_nivel ");
		stringSqlQuery.append("inner join CatUsuarios as cu ON run.id_usuario = cu.id_usuario ");
		
	}



}
