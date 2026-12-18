package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValor;

public class ConsultaEfraRepetitivoSqlFilter extends SqlFilter {
	
	private String estatus;

	public ConsultaEfraRepetitivoSqlFilter(String estatus) {
		super();
		this.estatus = estatus;
	}

	public ConsultaEfraRepetitivoSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 

//		stringSqlQuery.append(" select  ");
//		stringSqlQuery.append(" to_char(DATOS.pagos) mop_actual ");
//		stringSqlQuery.append(" ,DATOS.id_pros_oper ");
//		stringSqlQuery.append(" ,to_char(DATOS.id_persona) otorgante ");
//		stringSqlQuery.append(" ,rownum identificador ");
//
//		stringSqlQuery.append(" ,null tipo_credito   ");
//		stringSqlQuery.append(" ,null udi   ");
//		
//		stringSqlQuery.append(" from operaciones o ");
//		stringSqlQuery.append(" inner join( ");
//		stringSqlQuery.append(" select  ");
//		stringSqlQuery.append(" count (gg.id_oper) pagos ");
//		stringSqlQuery.append(" ,o.id_pros_oper ");
//		stringSqlQuery.append(" ,vw.id_persona ");
//		stringSqlQuery.append(" from prospecto_operaciones pro ");
//		stringSqlQuery.append(" inner join operaciones o on pro.id_pros_oper = o.id_pros_oper ");
//		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper ");
//		stringSqlQuery.append(" inner join VW_TABLA_AMORTIZA gg on o.id_oper = gg.id_oper ");
//		stringSqlQuery.append(" where o.fecha_activacion >= to_date ('01/01/2019','dd/mm/yyyy')  ");
//		stringSqlQuery.append(" and o.fecha_activacion <  to_date ('01/10/2021','dd/mm/yyyy') ");
//		stringSqlQuery.append(" and substr (o.numero_contrato,0,3) <> '004' ");
//		stringSqlQuery.append(" and pro.cve_status not in (16,24) ");
//		stringSqlQuery.append(" and vw.tp = 1 ");
//		stringSqlQuery.append(" and gg.desc_status_recibo = 'Pagado'  ");
//		//stringSqlQuery.append(" and gg.id_oper =  37581 ");
//		stringSqlQuery.append(" group by o.id_pros_oper,vw.id_persona ");
//		stringSqlQuery.append(" )DATOS on o.id_pros_oper = DATOS.id_pros_oper ");
		
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	o.id_pros_oper ");
		stringSqlQuery.append("	,null mop_actual ");
		stringSqlQuery.append("	,rownum identificador  ");
		stringSqlQuery.append("	,null TIPO_CREDITO ");
		stringSqlQuery.append("	,null UDI ");
		
		stringSqlQuery.append("	,null otorgante ");
		stringSqlQuery.append("	,null id_persona ");
		
		
		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append("	where o.fecha_activacion >= to_date ('01/01/2018','dd/mm/yyyy')    ");
		stringSqlQuery.append("	and o.fecha_activacion <  to_date ('31/12/2022','dd/mm/yyyy')   ");
		stringSqlQuery.append("	and substr (o.numero_contrato,0,3) <> '004'     ");
		stringSqlQuery.append("	and vw.tp = 1    ");
		stringSqlQuery.append("	and pro.cve_status not in(24,16) ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaValor.class);		
	}

}
