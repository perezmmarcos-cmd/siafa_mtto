package finanmadrid.persistencia.filters.reportes;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteSeguros;

public class ReporteSegurosSqlFilter extends SqlFilter {
	private String fechaInicial;
	private String fechaFinal;
	private Long   idOper;
	
	public ReporteSegurosSqlFilter(String fechaInicial, String fechaFinal) {
		super();
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}

	public ReporteSegurosSqlFilter(Long idOper) {
		this.idOper = idOper;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(idOper== null){
			stringSqlQuery.append(" select    ");
			stringSqlQuery.append("  op.id_oper   ");
			stringSqlQuery.append(" , op.numero_contrato contrato    ");
			stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.NOMBRE || ' ' || vcp.PATERNO || ' ' || vcp.MATERNO else vcp.NOMBRE END nombre_cliente    ");
			stringSqlQuery.append(" , paf.Seguro_Auto + paf.Otros_Gastos      monto_seguro_auto   ");
			stringSqlQuery.append(" , contado.Auto_c + contado.Otros_Gastos_c monto_seguro_contado ");
			stringSqlQuery.append(" , paf.Otros_Gastos                         monto_seguro_externo  ");
			stringSqlQuery.append(" , paf.Seguro_Vida monto_seguro_vida   ");
			stringSqlQuery.append(" , ca.descripcion  aseguradora    ");
			stringSqlQuery.append(" , CASE WHEN (op.fecha_vencimiento_poliza - op.fecha_activacion) < 375 THEN 'ANUAL' else 'MULTIANUAL' END tipo_poliza   ");
			stringSqlQuery.append(" , op.fecha_vencimiento_poliza fecha_vencimiento    ");
			stringSqlQuery.append(" , op.fecha_activacion          fecha_activacion   ");
			stringSqlQuery.append(" , nvl(vw_monto.monto,0) financiado   ");
			stringSqlQuery.append(" , m.plazo   ");
			stringSqlQuery.append(" , ESPECIAL.descripcion SEGURO_ESPECIAL   ");
			stringSqlQuery.append(" , op.poliza poliza_auto   ");
			stringSqlQuery.append(" , poliv.ref_poliza poliza_vida   ");
			stringSqlQuery.append(" , po.nombre_aseguradora   ");
			stringSqlQuery.append(" , po.nombre_paquete   ");
			stringSqlQuery.append(" , case when po.id_tipo_broker = 1 then 'MAPFRE' else 'LORANT' end tipo_broker               ");
			stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina  ");
			stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor  ");
			stringSqlQuery.append(" , ADD_MONTHS(amort.FECHA_FIN+1,m.plazo) fecha_final_contrato     ");
			stringSqlQuery.append(" , v.serie  ");
			stringSqlQuery.append(" , op.id_pros_oper solicitud  ");
			stringSqlQuery.append(" , po.seguro_gratis  ");
		}
		
		
		
		if(idOper!= null){
			
			stringSqlQuery.append(" select ");
			
			stringSqlQuery.append(" o.id_oper");
			stringSqlQuery.append(" ,dpn2.nombre nombre_cliente");
			stringSqlQuery.append(" ,dpn2.paterno asesor");
			stringSqlQuery.append(" ,dpn2.materno aseguradora");
			stringSqlQuery.append(" ,dpn2.id_datos_per_nivel solicitud");
			
			stringSqlQuery.append(" ,null contrato ");
			stringSqlQuery.append(" ,null monto_seguro_auto");
			stringSqlQuery.append(" ,null monto_seguro_contado");
			stringSqlQuery.append(" ,null monto_seguro_externo");
			stringSqlQuery.append(" ,null monto_seguro_vida");
			stringSqlQuery.append(" ,null tipo_poliza");
			stringSqlQuery.append(" ,null fecha_vencimiento");
			stringSqlQuery.append(" ,null fecha_activacion");
			stringSqlQuery.append(" ,null financiado");
			stringSqlQuery.append(" ,null plazo");
			stringSqlQuery.append(" ,null SEGURO_ESPECIAL");
			stringSqlQuery.append(" ,null poliza_auto");
			stringSqlQuery.append(" ,null poliza_vida");
			stringSqlQuery.append(" ,null nombre_aseguradora");
			stringSqlQuery.append(" ,null tipo_broker");
			stringSqlQuery.append(" ,null oficina");
			stringSqlQuery.append(" ,null fecha_final_contrato");
			stringSqlQuery.append(" ,null serie");
			stringSqlQuery.append(" ,null seguro_gratis");
			stringSqlQuery.append(" ,null nombre_paquete");
			
			stringSqlQuery.append(" from operaciones o");

			stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper    ");
			stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel    ");

			stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1    ");
			stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null    ");

			stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null    ");
			stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null    ");

			stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2    ");
			stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null    ");
			stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2    ");
			stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null    ");
			stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2    ");
			stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5    ");
			stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
			stringSqlQuery.append(" where cn_1.visible = 'S'     ");
			//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)   ");
			stringSqlQuery.append(" and o.id_oper = "+idOper+" ");
		
		
		
		}
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if(idOper== null){
			stringSqlQuery.append(" from operaciones op    ");
			stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,9,18,21,58)    ");
			stringSqlQuery.append(" and op.fecha_activacion is not null  ");
			stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER    ");
			stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vwco on op.id_pros_oper = vwco.id_pros_oper    ");
			stringSqlQuery.append(" inner join vehiculos v on vwco.id_vehiculo = v.id_vehiculo   ");
			stringSqlQuery.append(" left join FMATF_T_REF_POLIZAS poliv on vwco.id_cotizacion = poliv.id_cotizacion    ");
			stringSqlQuery.append(" left join vw_pros_accesorios_financiados paf on po.id_pros_oper = paf.id_pros_oper "
					 			+ " left join vw_monto_financiado vw_monto on po.id_pros_oper = vw_monto.id_pros_oper   ");
			stringSqlQuery.append(" left join ");
			stringSqlQuery.append(" ( ");
			stringSqlQuery.append(" select po.id_pros_oper, vc.id_cotizacion, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 1, rmc.monto, 0)) Auto_c, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 2, rmc.monto, 0)) Seguro_Vida_c, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0)) Seguro_Auto_c, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 4, rmc.monto, 0)) Comision_Apertura_c, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 5, rmc.monto, 0)) Localizador_c, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 6, rmc.monto, 0)) Garantia_Extendida_c, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 7, rmc.monto, 0)) Accesorios_c, ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0)) Otros_Gastos_c, ");
			stringSqlQuery.append(" iva.valor iva_c ");
			stringSqlQuery.append(" from prospecto_operaciones po ");
			stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper ");
			stringSqlQuery.append(" inner join cotizaciones cot on cot.id_cotizacion = vc.id_cotizacion ");
			stringSqlQuery.append(" inner join cat_iva iva on iva.cve_iva = cot.cve_iva ");
			stringSqlQuery.append(" inner join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion ");
			stringSqlQuery.append(" where id_forma_liquidacion = 2 ");
			stringSqlQuery.append(" group by po.id_pros_oper, vc.id_cotizacion,iva.valor ");
			stringSqlQuery.append(" order by po.id_pros_oper ");
			stringSqlQuery.append(" ) contado on po.id_pros_oper = contado.id_pros_oper  ");
			stringSqlQuery.append(" left join (    ");
			stringSqlQuery.append(" select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo,c.plazo,   ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto,    ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida,    ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto,    ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura,    ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador,    ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida,    ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios,    ");
			stringSqlQuery.append(" sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) seguro_especial    ");
			stringSqlQuery.append(" from prospecto_operaciones po    ");
			stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper    ");
			stringSqlQuery.append(" inner join cotizaciones c on vc.id_cotizacion = c.id_cotizacion    ");
			stringSqlQuery.append(" inner join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion    ");
			stringSqlQuery.append(" group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo,c.plazo   ");
			stringSqlQuery.append(" ) m on op.id_pros_oper = m.id_pros_oper    ");
			stringSqlQuery.append(" left join fmatf_t_cat_aseguradoras ca on op.id_aseguradora = ca.id_aseguradora    ");
			stringSqlQuery.append(" left join fmatf_t_cat_tipo_poliza ctp on po.id_tipo_poliza = ctp.id_tipo_poliza    ");
			stringSqlQuery.append(" left join(    ");
			stringSqlQuery.append(" select vw1.id_pros_oper, cat2.descripcion    ");
			stringSqlQuery.append(" from   vw_pros_vehiculo_cotizacion vw1   ");
			stringSqlQuery.append(" inner join residencia_movtos_cotizacion re on vw1.id_cotizacion = re.id_cotizacion    ");
			stringSqlQuery.append(" inner join    cat_opciones_accesorios cat on re.id_opcion_accesorio = cat.id_opcion_accesorio   ");
			stringSqlQuery.append(" inner join    cat_accesorios_financiados cat2 on cat.id_accesorio_financiado = cat2.id_accesorio_financiado   ");
			stringSqlQuery.append(" where         cat.id_accesorio_financiado = 8   ");
			stringSqlQuery.append(" )ESPECIAL on op.id_pros_oper = ESPECIAL.id_pros_oper   ");
			stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel   ");
			stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1   ");
			stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null   ");
			stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null   ");
			stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null   ");
			stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2   ");
			stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null   ");
			stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2   ");
			stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null   ");
			stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2   ");
			stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5   ");
			stringSqlQuery.append(" inner join amortizaciones amort on op.id_oper = amort.id_oper and amort.NUMERO_RECIBO = 1    ");
			stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
			stringSqlQuery.append(" where cn_1.visible = 'S'     ");
			//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)  ");
					
			
		
		}
		
		
		
		
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (StringUtils.isNotBlank(fechaInicial) && StringUtils.isNotBlank(fechaFinal)) {
			stringSqlQuery.append("	and trunc(op.fecha_activacion) between to_date(:fechaInicial,'dd/mm/rrrr') and to_date(:fechaFinal,'dd/mm/rrrr') ");	
		}
		
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
		if (StringUtils.isNotBlank(fechaInicial) && StringUtils.isNotBlank(fechaFinal)) {
			query.setParameter("fechaInicial", fechaInicial);
			query.setParameter("fechaFinal", fechaFinal);
		}
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteSeguros.class);
	}

}



