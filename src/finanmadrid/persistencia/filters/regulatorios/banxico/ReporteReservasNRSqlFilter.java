package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReservasBIBM;

/***
 * @author MCHAVEZ
 * @since 22/04/2024
 **/
public class ReporteReservasNRSqlFilter extends SqlFilter {
	
	private Long 	periodo;
	private int 	propietario;

	
	public ReporteReservasNRSqlFilter(Long periodo, int propietario){
		this.periodo = periodo;
		this.propietario = propietario;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select distinct(ope.numero_contrato) folio, ");
		stringSqlQuery.append(" 2 tipo_garantia, ");
		stringSqlQuery.append(" 0 tipo_garantia_real, ");
		//stringSqlQuery.append(" TO_CHAR(nvl(paf.Valor_Fact_Vehiculo, 0) + nvl(paf.Localizador, 0) + nvl(paf.Garantia_Extendida, 0) + nvl(paf.Accesorios, 0),'fm99999999990.00') importe_garantia, ");
		stringSqlQuery.append(" TO_CHAR(cot.Valor_Vehiculo,'fm99999999990.00') importe_garantia, ");
		stringSqlQuery.append(" TO_CHAR(ep.pi,'fm9999999990.00') pi_acreditado, ");
		stringSqlQuery.append(" 0 pi_garante, ");
		stringSqlQuery.append(" TO_CHAR(ep.sp_cubierto,'fm9999999990.0') sp_cubierto,  ");
		stringSqlQuery.append(" 0 sp_garante, ");
		stringSqlQuery.append(" 0 sp_ajustada, ");
		stringSqlQuery.append(" 0 factor_ajuste_gr, ");
		stringSqlQuery.append(" 0 factor_ajuste_md, ");
		stringSqlQuery.append(" 0 porcentaje_cobertura, ");
		stringSqlQuery.append(" ROUND(ep.ei_cubierto,2) ei, ");
		stringSqlQuery.append(" 0 ei_ajustada, ");
		stringSqlQuery.append(" CASE WHEN ep.etapa_actual = 2 THEN TO_CHAR(ep.monto_reserva - ep.monto_reserva_expuesta,'fm9999999990.0000') ELSE TO_CHAR(ep.monto_reserva_cubierta,'fm9999999990.0000')  END reservas_constituir, ");
		stringSqlQuery.append(" 0 reservas_totales_constituir, ");
		stringSqlQuery.append(" rug.id_garantia rugm, ");
		stringSqlQuery.append(" 0 clave_garante, ");
		stringSqlQuery.append(" 0 id_portafolio ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones ope ");
		stringSqlQuery.append(" inner join fmatf_t_eprc_consumo ep on ep.id_oper = ope.id_oper ");
		stringSqlQuery.append(" left join prospecto_operaciones po on ope.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on po.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join COTIZACIONES cot ON vpvc.id_cotizacion  = cot.ID_COTIZACION  ");
		stringSqlQuery.append(" LEFT JOIN fmatf_t_garantia_rugm rug on rug.id_oper = ope.id_oper ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" 			select op.id_oper  ");
		stringSqlQuery.append(" 			, nvl(m.valor_vehiculo,0) Valor_Fact_Vehiculo  ");
		stringSqlQuery.append("       , nvl(m.Seguro_Vida,0) Seguro_Vida ");
		stringSqlQuery.append("       , nvl(m.Seguro_Auto,0) Seguro_Auto ");
		stringSqlQuery.append("       , nvl(m.Comision_Apertura, 0) Comision_Apertura ");
		stringSqlQuery.append(" 			, nvl(m.Localizador,0) Localizador  ");
		stringSqlQuery.append(" 			, nvl(m.Garantia_Extendida,0) Garantia_Extendida  ");
		stringSqlQuery.append(" 			, nvl(m.Accesorios,0) Accesorios  ");
		stringSqlQuery.append(" 			, nvl(m.Otros_Gastos,0) Otros_Gastos  ");
		stringSqlQuery.append(" 			from operaciones op  ");
		stringSqlQuery.append(" 			inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 21, 23, 25, 58) 					 ");
		stringSqlQuery.append(" 			left join (  ");
		stringSqlQuery.append(" 			      select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) Otros_Gastos  ");
		stringSqlQuery.append(" 			      from prospecto_operaciones po  ");
		stringSqlQuery.append(" 			      inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper  ");
		stringSqlQuery.append(" 			      left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append(" 			      left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append(" 			      group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo  ");
		stringSqlQuery.append(" 			) m on op.id_pros_oper = m.id_pros_oper  ");
		stringSqlQuery.append(" 			where 1=1 and op.id_propietario in (1) and op.id_tipo_cartera  in (1)  ");
		stringSqlQuery.append(" 		) paf on ope.id_oper = paf.id_oper  ");
		stringSqlQuery.append("         where ep.id_periodo = :periodo and rug.id_garantia is not null ");

		stringSqlQuery.append(" UNION ALL ");

		stringSqlQuery.append(" select distinct(ope.numero_contrato) folio, ");
		stringSqlQuery.append(" 0 tipo_garantia, ");
		stringSqlQuery.append(" 0 tipo_garantia_real, ");
		stringSqlQuery.append(" '0.00' importe_garantia, ");
		stringSqlQuery.append(" TO_CHAR(ep.pi,'fm9999999990.00') pi_acreditado, ");
		stringSqlQuery.append(" 0 pi_garante, ");
		stringSqlQuery.append(" TO_CHAR(ep.sp_expuesto,'fm9999999990.0') sp_cubierto,  ");
		stringSqlQuery.append(" 0 sp_garante, ");
		stringSqlQuery.append(" 0 sp_ajustada, ");
		stringSqlQuery.append(" 0 factor_ajuste_gr, ");
		stringSqlQuery.append(" 0 factor_ajuste_md, ");
		stringSqlQuery.append(" 0 porcentaje_cobertura, ");
		stringSqlQuery.append(" ROUND(ep.ei_expuesto,2) ei, ");
		stringSqlQuery.append(" 0 ei_ajustada, ");
		stringSqlQuery.append(" TO_CHAR(ep.monto_reserva_expuesta,'fm9999999990.0000') reservas_constituir, ");
		stringSqlQuery.append(" 0 reservas_totales_constituir, ");
		stringSqlQuery.append(" 0 rugm, ");
		stringSqlQuery.append(" 0 clave_garante, ");
		stringSqlQuery.append(" 0 id_portafolio ");
		stringSqlQuery.append(" from operaciones ope ");
		stringSqlQuery.append(" inner join fmatf_t_eprc_consumo ep on ep.id_oper = ope.id_oper ");
		stringSqlQuery.append(" LEFT JOIN fmatf_t_garantia_rugm rug on rug.id_oper = ope.id_oper ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" 			select op.id_oper  ");
		stringSqlQuery.append(" 			, nvl(m.valor_vehiculo,0) Valor_Fact_Vehiculo  ");
		stringSqlQuery.append("       , nvl(m.Seguro_Vida,0) Seguro_Vida ");
		stringSqlQuery.append("       , nvl(m.Seguro_Auto,0) Seguro_Auto ");
		stringSqlQuery.append("       , nvl(m.Comision_Apertura, 0) Comision_Apertura ");
		stringSqlQuery.append(" 			, nvl(m.Localizador,0) Localizador  ");
		stringSqlQuery.append(" 			, nvl(m.Garantia_Extendida,0) Garantia_Extendida  ");
		stringSqlQuery.append(" 			, nvl(m.Accesorios,0) Accesorios  ");
		stringSqlQuery.append(" 			, nvl(m.Otros_Gastos,0) Otros_Gastos  ");
		stringSqlQuery.append(" 			from operaciones op  ");
		stringSqlQuery.append(" 			inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 21, 23, 25, 58) 					 ");
		stringSqlQuery.append(" 			left join (  ");
		stringSqlQuery.append(" 			      select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) Otros_Gastos  ");
		stringSqlQuery.append(" 			      from prospecto_operaciones po  ");
		stringSqlQuery.append(" 			      inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper  ");
		stringSqlQuery.append(" 			      left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append(" 			      left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append(" 			      group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo  ");
		stringSqlQuery.append(" 			) m on op.id_pros_oper = m.id_pros_oper  ");
		stringSqlQuery.append(" 			where 1=1 and op.id_propietario in (1) and op.id_tipo_cartera  in (1)  ");
		stringSqlQuery.append(" 		) paf on ope.id_oper = paf.id_oper    ");  
		stringSqlQuery.append("     where ep.id_periodo = :periodo and rug.id_garantia is not null  ");

		stringSqlQuery.append("     UNION ALL  ");

		stringSqlQuery.append(" select distinct(ope.numero_contrato) folio, ");
		stringSqlQuery.append(" 0 tipo_garantia, ");
		stringSqlQuery.append(" 0 tipo_garantia_real, ");
		stringSqlQuery.append(" '0.00' importe_garantia, ");
		stringSqlQuery.append(" TO_CHAR(ep.pi,'fm9999999990.00') pi_acreditado, ");
		stringSqlQuery.append(" 0 pi_garante, ");
		stringSqlQuery.append(" TO_CHAR(ep.sp_expuesto,'fm9999999990.0') sp_cubierto,  ");
		stringSqlQuery.append(" 0 sp_garante, ");
		stringSqlQuery.append(" 0 sp_ajustada, ");
		stringSqlQuery.append(" 0 factor_ajuste_gr, ");
		stringSqlQuery.append(" 0 factor_ajuste_md, ");
		stringSqlQuery.append(" 0 porcentaje_cobertura, ");
		stringSqlQuery.append(" ROUND(ep.ei_expuesto,2) ei, ");
		stringSqlQuery.append(" 0 ei_ajustada, ");
		stringSqlQuery.append(" TO_CHAR(ep.monto_reserva_expuesta, 'fm9999999990.0000') reservas_constituir, ");
		stringSqlQuery.append(" 0 reservas_totales_constituir, ");
		stringSqlQuery.append(" 0 rugm, ");
		stringSqlQuery.append(" 0 clave_garante, ");
		stringSqlQuery.append(" 0 id_portafolio ");
		stringSqlQuery.append(" from operaciones ope ");
		stringSqlQuery.append(" inner join fmatf_t_eprc_consumo ep on ep.id_oper = ope.id_oper ");
		stringSqlQuery.append(" LEFT JOIN fmatf_t_garantia_rugm rug on rug.id_oper = ope.id_oper ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" 			select op.id_oper  ");
		stringSqlQuery.append(" 			, nvl(m.valor_vehiculo,0) Valor_Fact_Vehiculo  ");
		stringSqlQuery.append("       , nvl(m.Seguro_Vida,0) Seguro_Vida ");
		stringSqlQuery.append("       , nvl(m.Seguro_Auto,0) Seguro_Auto ");
		stringSqlQuery.append("       , nvl(m.Comision_Apertura, 0) Comision_Apertura ");
		stringSqlQuery.append(" 			, nvl(m.Localizador,0) Localizador  ");
		stringSqlQuery.append(" 			, nvl(m.Garantia_Extendida,0) Garantia_Extendida  ");
		stringSqlQuery.append(" 			, nvl(m.Accesorios,0) Accesorios  ");
		stringSqlQuery.append(" 			, nvl(m.Otros_Gastos,0) Otros_Gastos  ");
		stringSqlQuery.append(" 			from operaciones op  ");
		stringSqlQuery.append(" 			inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 21, 23, 25, 58) 					 ");
		stringSqlQuery.append(" 			left join (  ");
		stringSqlQuery.append(" 			      select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios,  ");
		stringSqlQuery.append(" 			        sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) Otros_Gastos  ");
		stringSqlQuery.append(" 			      from prospecto_operaciones po  ");
		stringSqlQuery.append(" 			      inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper  ");
		stringSqlQuery.append(" 			      left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append(" 			      left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append(" 			      group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo  ");
		stringSqlQuery.append(" 			) m on op.id_pros_oper = m.id_pros_oper  ");
		stringSqlQuery.append(" 			where 1=1 and op.id_propietario in (1) and op.id_tipo_cartera  in (1)  ");
		stringSqlQuery.append(" 		) paf on ope.id_oper = paf.id_oper      ");
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("     where ep.id_periodo = :periodo and rug.id_garantia is null  ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		//query.setParameter("propietario", propietario);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		 
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReservasBIBM.class);
	}


	
}
