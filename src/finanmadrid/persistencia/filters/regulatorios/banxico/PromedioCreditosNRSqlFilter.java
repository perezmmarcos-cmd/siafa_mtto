package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.PromedioBIBM;

public class PromedioCreditosNRSqlFilter extends SqlFilter {
	
	public PromedioCreditosNRSqlFilter(){
	
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(PromedioBIBM.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select ops.id_oper, ops.numero_contrato, se.serie, pr.id_persona, pr.tipo_persona ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones ops ");
		stringSqlQuery.append(" inner join prospecto pr on pr.id_pros_oper = ops.id_pros_oper ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select opr.id_oper, opr.numero_contrato, vh.serie, pr.id_persona ");
		stringSqlQuery.append(" from operaciones opr ");
		stringSqlQuery.append(" inner join prospecto pr on pr.id_pros_oper = opr.id_pros_oper ");
		stringSqlQuery.append(" inner join vehiculos vh on  vh.id_vehiculo = pr.id_accesorio  ");
		stringSqlQuery.append(" inner join prospecto_operaciones po  on po.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" count(vhs.serie) total,  ");
		stringSqlQuery.append(" vhs.serie  ");
		stringSqlQuery.append(" from prospecto prp ");
		stringSqlQuery.append(" inner join operaciones op on op.id_pros_oper = prp.id_pros_oper ");
		stringSqlQuery.append(" inner join vehiculos vhs on vhs.id_vehiculo = prp.id_accesorio  ");
		stringSqlQuery.append(" inner join prospecto_operaciones po  on po.id_pros_oper = prp.id_pros_oper ");
		stringSqlQuery.append(" where  prp.tipo_accesorio = 14 ");
		stringSqlQuery.append(" and prp.status_activo ='S' ");
		stringSqlQuery.append(" and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58) ");
		stringSqlQuery.append(" and vhs.serie is not null ");
		stringSqlQuery.append(" and vhs.serie not like '%null%'  ");  
		stringSqlQuery.append(" group by vhs.serie  ");
		stringSqlQuery.append(" order by total desc  ");
		stringSqlQuery.append(" ) series on series.serie = vh.serie and series.total > 1 ");
		stringSqlQuery.append(" where pr.tipo_accesorio = 14 ");
		stringSqlQuery.append(" and pr.status_activo ='S' ");
		stringSqlQuery.append(" and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58) ");
		stringSqlQuery.append(" and vh.serie is not null ");
		stringSqlQuery.append(" and vh.serie not like '%null%'  ");
		stringSqlQuery.append(" order by vh.serie ");
		stringSqlQuery.append(" ) se on se.id_oper = ops.id_oper and se.id_persona = pr.id_persona ");
		stringSqlQuery.append(" where pr.tipo_accesorio  in (4, 9) ");
		 
	}

}
