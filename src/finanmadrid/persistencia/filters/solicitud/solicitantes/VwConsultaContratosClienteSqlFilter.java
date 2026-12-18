             package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwConsultaContratos;

public class VwConsultaContratosClienteSqlFilter extends SqlFilter {
	private Long persona;
	
	
	public VwConsultaContratosClienteSqlFilter(Long persona){
		super();
		this.persona = persona;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.id_oper, op.numero_contrato numero_contrato, ");
		stringSqlQuery.append(" pr.id_persona id_persona, cso.descripcion, cso.cve_status ");		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op  ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper and po.cve_status in (7,8,9)  ");
		stringSqlQuery.append(" inner join prospecto pr on op.id_pros_oper = pr.id_pros_oper  ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on cso.cve_status = po.cve_status ");

		stringSqlQuery.append(" where pr.tipo_accesorio in (4,9) and pr.id_rol = 1 and pr.status_activo = 'S' ");
		stringSqlQuery.append(" and pr.id_persona = "+persona+" ");

//		stringSqlQuery.append(" UNION ");
//		stringSqlQuery.append(" select op.id_oper, op.numero_contrato numero_contrato, ");
//		stringSqlQuery.append(" pr.id_persona id_persona, cso.descripcion, cso.cve_status ");
//		stringSqlQuery.append(" from operaciones op  ");
//		stringSqlQuery.append(" inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper ");
//		stringSqlQuery.append(" inner join prospecto pr on op.id_pros_oper = pr.id_pros_oper  ");
//		stringSqlQuery.append(" inner join cat_status_operacion cso on cso.cve_status = po.cve_status ");
//		stringSqlQuery.append(" left join ( ");
//		stringSqlQuery.append("   select o.id_oper, ");
//		stringSqlQuery.append("   dc.fecha_aplicacion fecha_liquidacion ");
//		stringSqlQuery.append("   from operaciones o ");
//		stringSqlQuery.append("   inner join (select a.id_oper, ");
//		stringSqlQuery.append("                       a.amortizacion + a.extra - ca.cobro_amortizacion saldo_amortizacion, ");
//		stringSqlQuery.append("                       ca.id_det_cobro ");
//		stringSqlQuery.append("               from amortizaciones a ");
//		stringSqlQuery.append("               inner join (select id_oper, max(numero_Recibo) numero_Recibo ");
//		stringSqlQuery.append("                           from amortizaciones a ");
//		stringSqlQuery.append("                           group by id_oper) la on la.id_oper = a.id_oper and la.numero_recibo = a.numero_recibo ");
//		stringSqlQuery.append("               left join (select id_oper, ");
//		stringSqlQuery.append("                                 numero_recibo, ");
//		stringSqlQuery.append("                                 sum(amortizacion) cobro_amortizacion, ");
//		stringSqlQuery.append("                                 max(id_det_cobro) id_det_cobro ");
//		stringSqlQuery.append("                           from cobros_amortizacion ca ");
//		stringSqlQuery.append("                           group by id_oper, numero_recibo) ca on a.id_oper = ca.id_oper and a.numero_recibo = ca.numero_recibo) al on al.id_oper = o.id_oper ");
//		stringSqlQuery.append("   left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
//		stringSqlQuery.append("   left join cat_status_operacion so on po.cve_Status = so.cve_Status ");
//		stringSqlQuery.append("   left join det_cobros dc on al.id_det_cobro = dc.id_det_cobro ");
//		stringSqlQuery.append("   where po.cve_Status IN (9) and al.saldo_amortizacion <= 0.01  ");
//		stringSqlQuery.append("   and dc.fecha_aplicacion between ADD_MONTHS(SYSDATE,-6) and SYSDATE ");
//		stringSqlQuery.append(" ) liq on liq.id_oper = op.id_oper ");
//		stringSqlQuery.append(" where pr.tipo_accesorio in (4,9) and pr.id_rol = 1 and pr.status_activo = 'S' ");
//		stringSqlQuery.append(" and liq.fecha_liquidacion is not null ");
//		stringSqlQuery.append(" and pr.id_persona = "+persona+" ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwConsultaContratos.class);
	}
	
}
