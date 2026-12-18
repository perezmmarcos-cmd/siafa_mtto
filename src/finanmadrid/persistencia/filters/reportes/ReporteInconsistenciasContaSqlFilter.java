package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteInconsistenciasConta;
/**
 * 
 * @author JEVEGA
 *
 */
public class ReporteInconsistenciasContaSqlFilter extends SqlFilter {
	private Long periodo;
	private Long[] propietario;
	private Long idOper;
	private Long numeroRecibo;
	
	
	public ReporteInconsistenciasContaSqlFilter(Long periodo, Long[] propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}

	public ReporteInconsistenciasContaSqlFilter( Long periodo, Long idOper, Long numeroRecibo) {
		super();
		this.periodo = periodo;
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.id_propietario, to_number(op.numero_contrato) contrato, op.id_oper, cso.descripcion estatus ");
		stringSqlQuery.append(" , a.numero_recibo, a.fecha_fin + 1 fecha_exigibilidad ");
		stringSqlQuery.append(" , a.interes ");
		stringSqlQuery.append(" , a.iva ");
		stringSqlQuery.append(" , nvl(con.prov_interes,0) prov_interes ");
		stringSqlQuery.append(" , nvl(con.prov_iva,0) prov_iva ");
		stringSqlQuery.append(" , nvl(con.cobro_interes,0) cobro_interes ");
		stringSqlQuery.append(" , nvl(con.cobro_IVA,0) cobro_IVA ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from amortizaciones a ");
		stringSqlQuery.append(" inner join operaciones op on a.id_oper = op.id_oper ");
		if (propietario != null){
			stringSqlQuery.append(" and op.id_propietario in (:propietario) ");
		}
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append(" left join ( ");
			stringSqlQuery.append(" select ac.id_oper, ac.numero_recibo ");
			stringSqlQuery.append(" , sum(case when ct.id_proceso = 6 and ac.id_cuenta in (13190800,13190500,13720100,13720200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) prov_interes ");
			stringSqlQuery.append(" , sum(case when ct.id_proceso = 6 and ac.id_cuenta in (14030002,14030100,14030200,14040200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) prov_iva ");
			if (periodo != null){
				stringSqlQuery.append(" , sum(case when ct.id_proceso = 6 and c.id_periodo = :periodo and ac.id_cuenta in (13190800,13190500,13720100,13720200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) prov_interes_mes ");
			} else {
				stringSqlQuery.append(" , 0 prov_interes_mes ");
			}
			stringSqlQuery.append(" , sum(case when ct.id_proceso = 2 and ac.id_cuenta in (13190800,13190500,13720100,13720200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) cobro_interes ");
			stringSqlQuery.append(" , sum(case when ct.id_proceso = 2 and ac.id_cuenta in (14030002,14030100,14030200,14040200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) cobro_IVA      ");
			stringSqlQuery.append(" from asientos_contables ac ");			
			stringSqlQuery.append(" inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad ");
			if (periodo != null){
				stringSqlQuery.append(" and c.id_periodo <= :periodo ");
			}
			stringSqlQuery.append(" inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
			stringSqlQuery.append(" inner join ( ");
				stringSqlQuery.append(" select ac.id_oper, ac.numero_recibo ");
				stringSqlQuery.append(" from asientos_contables ac ");
				stringSqlQuery.append(" inner join operaciones op on ac.id_oper = op.id_oper ");  
				stringSqlQuery.append(" inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad ");
				if (periodo != null){
					stringSqlQuery.append(" and c.id_periodo = :periodo ");
				}
				stringSqlQuery.append(" inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (2,6) ");  
				stringSqlQuery.append(" group by ac.id_oper, ac.numero_recibo ");
			stringSqlQuery.append(" ) cbr on ac.id_oper = cbr.id_oper and ac.numero_recibo = cbr.numero_recibo ");
			stringSqlQuery.append(" where ac.id_cuenta in (13190800,13190500,13720100,13720200,14030002,14030100,14030200,14040200) ");
			stringSqlQuery.append(" group by ac.id_oper, ac.numero_recibo ");            
		stringSqlQuery.append(" ) con on a.id_oper = con.id_oper and a.numero_recibo = con.numero_recibo ");
		 
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (idOper != null && numeroRecibo != null){
			stringSqlQuery.append(" where op.id_oper = :idOper ");
			
		}
		if (numeroRecibo != null) {
			stringSqlQuery.append(" and  a.numero_recibo = :numeroRecibo ");
		}
		
		stringSqlQuery.append(" order by op.id_propietario , op.numero_contrato ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (periodo != null){
			query.setParameter("periodo", periodo);
		}
		if (propietario != null){
			query.setParameterList("propietario", propietario);
		}
		if (idOper != null ){
			query.setParameter("idOper", idOper);
		}
		if (numeroRecibo != null){
			query.setParameter("numeroRecibo", numeroRecibo);
		}
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteInconsistenciasConta.class);
	}
}
