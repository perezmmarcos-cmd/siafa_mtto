package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSegurosDetalle;

/**
 * Regresa Monto de Seguros de vida y auto Financiados y No financiados
 * 
 * @author AMARROQUIN
 *
 */
public class ConsultaDetalleSegurosFilter extends SqlFilter{

	private Long idOper;
	
	public ConsultaDetalleSegurosFilter(Long idOper){
		super();
		this.idOper = idOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper id ");
		stringSqlQuery.append(", vmf.monto monto_financiado ");
		stringSqlQuery.append(", add_months(a.fecha_fin,-1) inicio_polizas ");
		stringSqlQuery.append(", po.id_tipo_poliza tipo_poliza_auto ");
		stringSqlQuery.append(", noF.forma_pago_auto ");
		stringSqlQuery.append(", noF.monto_auto ");
		stringSqlQuery.append(", 2 tipo_poliza_vida ");
		stringSqlQuery.append(", noF.forma_pago_vida ");
		stringSqlQuery.append(", noF.monto_vida ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("left join amortizaciones a on op.id_oper = a.id_oper and a.numero_recibo = 1 ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("      select vc.id_pros_oper ");
		stringSqlQuery.append("      , max(case when rmc.id_opcion_accesorio in (3,8) then rmc.id_forma_liquidacion else null end) forma_pago_auto ");
		stringSqlQuery.append("      , max(case when rmc.id_opcion_accesorio in (3,8) then rmc.monto else 0 end) monto_auto ");
		stringSqlQuery.append("      , max(case when rmc.id_opcion_accesorio = 2 then rmc.id_forma_liquidacion else null end) forma_pago_vida ");
		stringSqlQuery.append("      , max(case when rmc.id_opcion_accesorio = 2 then rmc.monto else 0 end) monto_vida ");
		stringSqlQuery.append("      from vw_pros_vehiculo_cotizacion vc ");
		stringSqlQuery.append("      inner join residencia_movtos_cotizacion rmc on vc.id_cotizacion = rmc.id_cotizacion ");
		stringSqlQuery.append("      where rmc.id_opcion_accesorio in (3,8,2) ");
		stringSqlQuery.append("      group by vc.id_pros_oper ");
		stringSqlQuery.append(") noF on op.id_pros_oper = noF.id_pros_oper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where op.id_oper = :idOper ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSegurosDetalle.class);
		
	}

}
