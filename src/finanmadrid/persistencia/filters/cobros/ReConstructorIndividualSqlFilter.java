package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosComi;

public class ReConstructorIndividualSqlFilter extends SqlFilter {
	
	private String contratos;
	private String fecha;
	

	public ReConstructorIndividualSqlFilter(String contratos, String fecha) {
		super();
		this.contratos = contratos;
		this.fecha = fecha;
	}

	public ReConstructorIndividualSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" con.id_oper ");
		stringSqlQuery.append(" ,o.id_pros_oper ");
		stringSqlQuery.append(" ,RECIBO.numero_recibo recibo ");
		stringSqlQuery.append(" ,nvl(co.original_comision_interes,0) - nvl(RIVER.comision,0)  comision ");
		stringSqlQuery.append(" ,nvl(co.original_comision_iva ,0) - nvl(RIVER.iva_comision,0) iva ");

		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from FMATF_T_CONTINGENCIA_DETALLE con ");
		stringSqlQuery.append(" inner join OPERACIONES o on con.id_oper = o.ID_OPER ");
		stringSqlQuery.append(" inner join PROSPECTO_OPERACIONES pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on pro.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion  ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select sum(bit.comision)comision, sum(bit.iva_comision)iva_comision, bit.id_oper ");
		stringSqlQuery.append(" from fmatf_t_bit_comision_interes bit ");
		stringSqlQuery.append(" inner join amortizaciones am on bit.id_oper = am.ID_OPER and bit.recibo < am.numero_recibo ");
		stringSqlQuery.append(" where am.fecha_inicio = to_date('"+fecha+"','dd/mm/yyyy') and am.interes > 0  ");
		stringSqlQuery.append(" group by bit.id_oper ");
		stringSqlQuery.append(" )RIVER on o.id_oper = RIVER.id_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select am.id_oper, am.numero_recibo   ");
		stringSqlQuery.append(" from amortizaciones am ");
		stringSqlQuery.append(" where   am.fecha_inicio = to_date('"+fecha+"','dd/mm/yyyy') and am.interes > 0  ");
		stringSqlQuery.append(" )RECIBO on o.id_oper = RECIBO.id_oper ");
		
//		stringSqlQuery.append(" inner join(  ");
//		stringSqlQuery.append(" select sum(bit.comision)comision_base, sum(bit.iva_comision)iva_comision_base, bit.id_oper  ");
//		stringSqlQuery.append(" from fmatf_t_bit_comision_interes bit  ");
//		stringSqlQuery.append(" group by bit.id_oper  ");
//		stringSqlQuery.append(" )BASE on o.id_oper = BASE.id_oper  ");
		
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" 	     select max(con.id_contingencia) id_contingencia ,con.id_oper ");
		stringSqlQuery.append(" 	     from FMATF_T_CONTINGENCIA_DETALLE con group by con.id_oper  ");
		stringSqlQuery.append(" )continge on con.id_contingencia = continge.id_contingencia and con.id_oper = continge.id_oper ");
		
		stringSqlQuery.append(" where co.original_comision_interes > 0 and con.id_oper in("+contratos+") ");
		
		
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
		query.addEntity(SqlDatosComi.class);		
	}

}
