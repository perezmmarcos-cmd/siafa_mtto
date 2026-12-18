package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro2;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SegurosXSolicitudSqlFilter extends SqlFilter {
	
	private Long idProsOper;
	private Long idTipoSeguro;
	
	public SegurosXSolicitudSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	public SegurosXSolicitudSqlFilter(Long idProsOper, Long idTipoSeguro) {
		this.idProsOper = idProsOper;
		this.idTipoSeguro = idTipoSeguro;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("           select rownum id ");
		stringSqlQuery.append("              , f.id_pros_oper ");
		
		stringSqlQuery.append("           	 , f.id_cotizacion ");
		stringSqlQuery.append("              , case when f.id_tipo_broker = 2 then f.id_cotizacion else null end id_cotizacion_broker ");
		
		stringSqlQuery.append("              , f.id_tipo_seguro ");
		stringSqlQuery.append("              , f.id_forma_liquidacion ");
		stringSqlQuery.append("              , f.origen id_origen_seguro ");
		stringSqlQuery.append("              , CASE WHEN f.id_forma_liquidacion = 1 then f.id_tipo_financiamiento else null end id_tipo_financiamiento ");
		stringSqlQuery.append("              , case when f.origen = 1 then f.id_tipo_broker else 3 end id_tipo_broker ");		
		stringSqlQuery.append("              , f.nombre_aseguradora aseguradora ");
		stringSqlQuery.append("              , case when f.id_tipo_seguro = 1 and f.origen = 1 and f.id_tipo_broker = 2 then f.nombre_paquete else null end paquete ");
		
		stringSqlQuery.append("              , f.fecha_inicio_vig ");
		stringSqlQuery.append("              , case when  f.id_tipo_financiamiento in (1,3) then add_months(f.fecha_inicio_vig, 12) ");
		stringSqlQuery.append("                 when  f.id_tipo_financiamiento = 2 then add_months(f.fecha_inicio_vig, f.plazo) ");
		stringSqlQuery.append("                                                    else add_months(f.fecha_inicio_vig, f.plazo) end fecha_fin_vig ");
		
		stringSqlQuery.append("              , case when  f.id_tipo_financiamiento in (1,3) then f.monto_total ");
		stringSqlQuery.append("                     when  f.id_tipo_financiamiento = 2 then round(f.monto_total /(f.plazo/12),2) ");
		stringSqlQuery.append("                                                        else round(f.monto_total /(f.plazo/12),2) end monto_anual ");
		stringSqlQuery.append("              , f.monto_total ");
		
		stringSqlQuery.append("              , f.fecha_firma fecha_aplicacion ");
		stringSqlQuery.append("              , case when f.id_tipo_seguro = 1 then f.poliza_auto else f.poliza_vida end poliza ");
		stringSqlQuery.append("              , case when f.id_tipo_seguro = 1 then f.folio_cancelacion_poliza else null end folio_cancelacion_poliza ");
		stringSqlQuery.append("              , case when f.id_tipo_seguro = 1 then f.url_emision_poliza_auto else f.url_emision_poliza_vida end url_emision ");
		
		stringSqlQuery.append("              , case when f.id_tipo_seguro = 1 and f.origen = 1 then f.derecho_poliza else 0.0 end derecho_poliza ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("           from ( ");
		stringSqlQuery.append("                    select rmc.id_cotizacion ");
		stringSqlQuery.append("                    , po.id_tipo_broker ");
		stringSqlQuery.append("                    , case when rmc.id_opcion_accesorio = 3 then decode(po.id_tipo_broker,1,'MAPFRE',po.nombre_aseguradora) ");
		stringSqlQuery.append("                    		  when rmc.id_opcion_accesorio = 8 then ca.descripcion ");
		stringSqlQuery.append("                    		  when rmc.id_opcion_accesorio = 2 then decode(nvl(po.id_tipo_financiamiento,2),2,'MAPFRE','ACE') end nombre_aseguradora ");
		stringSqlQuery.append("                    , po.nombre_paquete ");
		stringSqlQuery.append("                    , case when rmc.id_opcion_accesorio in (3,8) then 1 "); // -- Auto
		stringSqlQuery.append("                           when rmc.id_opcion_accesorio = 2      then 2 "); //  -- Vida 
		stringSqlQuery.append("                                                                 else null end id_tipo_seguro ");
		
		stringSqlQuery.append("                    , case when po.seguro_gratis is null then rmc.id_forma_liquidacion else 3 end id_forma_liquidacion "); //  -- financiado/contado 
		
		stringSqlQuery.append("                    , case when rmc.id_opcion_accesorio in (3,8) then decode(rmc.id_opcion_accesorio,3,1,2) "); //-- interno/externo 
		stringSqlQuery.append("                           when rmc.id_opcion_accesorio = 2      then 1 "); //  -- Vida 
		stringSqlQuery.append("                                                                 else null end origen ");
		stringSqlQuery.append("                    , case when rmc.id_opcion_accesorio in (3,8) then nvl(po.id_tipo_poliza,2) ");
		stringSqlQuery.append("                           when rmc.id_opcion_accesorio = 2      then nvl(po.id_tipo_financiamiento,2) ");
		stringSqlQuery.append("                                                                 else null end id_tipo_financiamiento ");
		stringSqlQuery.append("                    , nvl(op.fecha_firma, po.fecha_entrada) fecha_inicio_vig ");
		stringSqlQuery.append("                    , null monto_anual ");
		stringSqlQuery.append("                    , rmc.monto monto_total ");
		stringSqlQuery.append("                    , c.plazo ");
		stringSqlQuery.append("                    , op.poliza poliza_auto ");
		stringSqlQuery.append("                    , rp.ref_poliza poliza_vida ");
		stringSqlQuery.append("                    , po.id_pros_oper ");
		stringSqlQuery.append("                    , op.fecha_firma ");
		stringSqlQuery.append("                    , op.folio_cancelacion_poliza ");
		stringSqlQuery.append("                    , po.url_emision_poliza_auto ");
		stringSqlQuery.append("                    , po.url_emision_poliza_vida ");
		stringSqlQuery.append("                    , po.derecho_poliza ");
		
		stringSqlQuery.append("                    from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                    inner join vw_pros_vehiculo_cotizacion vc on rmc.id_cotizacion = vc.id_cotizacion ");
		stringSqlQuery.append("                    inner join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("                    inner join prospecto_operaciones po on vc.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                    left join operaciones op on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("                    left join fmatf_T_cat_aseguradoras ca on op.id_aseguradora = ca.id_aseguradora ");
		stringSqlQuery.append("                    left join ( ");
		stringSqlQuery.append("                        select r.id_cotizacion, count(*) num_seguros_auto ");
		stringSqlQuery.append("                        from residencia_movtos_cotizacion r ");
		stringSqlQuery.append("                        where r.id_opcion_accesorio in (3,8) ");
		stringSqlQuery.append("                        group by r.id_cotizacion ");
		stringSqlQuery.append("                    ) vl on vc.id_cotizacion = vl.id_cotizacion ");
		stringSqlQuery.append("                    left join FMATF_T_REF_POLIZAS rp on vc.id_cotizacion = rp.id_cotizacion and rp.id_accesorio_financiado = 2 ");
		stringSqlQuery.append("                    where (rmc.id_opcion_accesorio in (3,2) or (rmc.id_opcion_accesorio = 8 and vl.num_seguros_auto = 1)) ");
		stringSqlQuery.append("                    and rmc.id_forma_liquidacion in (1,2) ");
		stringSqlQuery.append("                    and po.id_pros_oper = :idProsOper ");	
		stringSqlQuery.append("            ) f ");
		
		if(idTipoSeguro != null) {
			stringSqlQuery.append("            where  f.id_tipo_seguro = :idTipoSeguro");
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		if(idTipoSeguro != null) {
			query.setParameter("idTipoSeguro", idTipoSeguro);
		}
	}



	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCotizacionSeguro2.class);
		
	}
	
}
