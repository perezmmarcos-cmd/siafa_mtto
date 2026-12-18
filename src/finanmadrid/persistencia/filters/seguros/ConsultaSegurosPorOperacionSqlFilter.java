package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSeguros;

/**
 * Regresa Monto de Seguros de vida y auto Financiados y No financiados
 * 
 * @author AMARROQUIN
 *
 */
public class ConsultaSegurosPorOperacionSqlFilter extends SqlFilter{

	private Long idOper;
	private Long[] idOperArray;
	
	public ConsultaSegurosPorOperacionSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public ConsultaSegurosPorOperacionSqlFilter(Long[] idOperArray) {
		super();
		this.idOperArray = idOperArray;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper id ");
		stringSqlQuery.append(", vmf.monto monto_financiado ");
		stringSqlQuery.append(", po.id_tipo_poliza ");
		stringSqlQuery.append(", noF.Seguro_Auto_Financiado ");
		stringSqlQuery.append(", noF.Seguro_Auto_no_financiado ");
		stringSqlQuery.append(", noF.Seguro_Vida_Financiado ");
		stringSqlQuery.append(", noF.Seguro_Vida_no_financiado ");
		stringSqlQuery.append(", me.mensualidades ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper ");		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("     select vc.id_pros_oper ");
		stringSqlQuery.append("      , sum(decode(rmc.id_forma_liquidacion, 2,decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0),0))  ");
		stringSqlQuery.append("      + sum(decode(rmc.id_forma_liquidacion, 2,decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0),0)) Seguro_Auto_no_financiado ");
		stringSqlQuery.append("      , sum(decode(rmc.id_forma_liquidacion, 1,decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0),0))  ");
		stringSqlQuery.append("      + sum(decode(rmc.id_forma_liquidacion, 1,decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0),0)) Seguro_Auto_Financiado ");
		stringSqlQuery.append("      , sum(decode(rmc.id_forma_liquidacion, 2,decode(rmc.id_opcion_accesorio, 2, rmc.monto, 0),0)) Seguro_Vida_no_financiado ");
		stringSqlQuery.append("      , sum(decode(rmc.id_forma_liquidacion, 1,decode(rmc.id_opcion_accesorio, 2, rmc.monto, 0),0)) Seguro_Vida_Financiado ");
		stringSqlQuery.append("      from vw_pros_vehiculo_cotizacion vc  ");
		stringSqlQuery.append("      inner join residencia_movtos_cotizacion rmc on vc.id_cotizacion = rmc.id_cotizacion ");
		stringSqlQuery.append("      group by vc.id_pros_oper ");
		stringSqlQuery.append(") noF on op.id_pros_oper = noF.id_pros_oper ");
		
		stringSqlQuery.append("left join ( ");			     
		stringSqlQuery.append("		select am.id_oper ");
		stringSqlQuery.append("		, LISTAGG(am.mensualidad, '|') WITHIN GROUP (ORDER BY am.fecha_fin)  mensualidades "); 
		stringSqlQuery.append("		from ( ");
		stringSqlQuery.append("			select a.id_oper,last_day(a.fecha_fin) fecha_fin ");
		stringSqlQuery.append("			, sum(a.amortizacion + a.extra + a.interes + nvl(m.penalizacion,0)) mensualidad "); 
		stringSqlQuery.append("			from amortizaciones a ");
		stringSqlQuery.append("			left join ( ");
		stringSqlQuery.append("				select p.id_oper, p.aux_1 recibo, sum(cp.importe) penalizacion "); 
		stringSqlQuery.append("				from penalizaciones p ");
		stringSqlQuery.append("				inner join cobros_penalizacion cp on p.id_penalizacion = cp.id_penalizacion ");   
		stringSqlQuery.append("				group by p.id_oper, p.aux_1 ");
		stringSqlQuery.append("			) m on a.id_oper = m.id_oper and a.numero_recibo = m.recibo ");     
		stringSqlQuery.append("			group by a.id_oper,last_day(a.fecha_fin) ");
		stringSqlQuery.append("			order by a.id_oper,last_day(a.fecha_fin) ");
		stringSqlQuery.append("		) am ");
		stringSqlQuery.append("		group by am.id_oper ");            
		stringSqlQuery.append(") me on op.id_oper = me.id_oper "); 		
			
		if (idOper != null){
			stringSqlQuery.append("where op.id_oper = :idOper ");
		}
		if (idOperArray != null && idOperArray.length > 0) {
			stringSqlQuery.append("where op.id_oper in (:idOperArray) ");
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper != null) {
			query.setParameter("idOper", idOper);	
		}
		if (idOperArray != null && idOperArray.length > 0) {
			query.setParameterList("idOperArray", idOperArray);
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSeguros.class);
		
	}

}
