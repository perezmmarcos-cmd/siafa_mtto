package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SegurosXCotizacionSqlFilter extends SqlFilter {
	
	private Long idCotizacion;
	
	public SegurosXCotizacionSqlFilter(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		    stringSqlQuery.append("select rownum id ");
		    stringSqlQuery.append(", f.id_tipo_seguro ");
		    stringSqlQuery.append(", f.id_forma_liquidacion id_forma_pago ");
		    stringSqlQuery.append(", f.propietario id_propietario_seg");
		    stringSqlQuery.append(", f.id_tipo_financiamiento ");
		    stringSqlQuery.append(", f.fecha_inicio_vig ");
		    
		    stringSqlQuery.append(", case when  f.id_tipo_financiamiento in (1,3) then add_months(f.fecha_inicio_vig, 12) ");
		    stringSqlQuery.append("   when  f.id_tipo_financiamiento = 2 then add_months(f.fecha_inicio_vig, f.plazo) ");
		    stringSqlQuery.append("                                      else add_months(f.fecha_inicio_vig, f.plazo) end fecha_fin_vig ");
		    
//		    stringSqlQuery.append(", f.fecha_fin_vig ");
		    stringSqlQuery.append(", case when  f.id_tipo_financiamiento in (1,3) then f.monto_total ");
		    stringSqlQuery.append("       when  f.id_tipo_financiamiento = 2 then round(f.monto_total /(f.plazo/12),2) ");
		    stringSqlQuery.append("                                          else round(f.monto_total /(f.plazo/12),2) end monto_anual ");
		    stringSqlQuery.append(", f.monto_total ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("from ( ");
		    stringSqlQuery.append("      select rmc.id_cotizacion  ");
		    stringSqlQuery.append("      , case when rmc.id_opcion_accesorio in (3,8) then 1  "); //-- Auto 
		    stringSqlQuery.append("             when rmc.id_opcion_accesorio = 2      then 2  "); //-- Vida 
		    stringSqlQuery.append("                                                   else null end id_tipo_seguro ");
		    stringSqlQuery.append("      , rmc.id_forma_liquidacion id_forma_liquidacion  "); //-- financiado/contado
		    stringSqlQuery.append("      , case when rmc.id_opcion_accesorio in (3,8) then decode(rmc.id_opcion_accesorio,3,1,2) ");//-- interno/externo
		    stringSqlQuery.append("             when rmc.id_opcion_accesorio = 2      then 1  "); //-- Vida 
		    stringSqlQuery.append("                                                   else null end propietario ");
		    stringSqlQuery.append("      , case when rmc.id_opcion_accesorio in (3,8) then nvl(po.id_tipo_poliza,2)  ");
		    //stringSqlQuery.append("             when rmc.id_opcion_accesorio = 2      then nvl(po.id_tipo_financiamiento,2) ");
		    stringSqlQuery.append("             when rmc.id_opcion_accesorio = 2      then nvl(po.id_tipo_poliza,2) ");
		    stringSqlQuery.append("                                                   else null end id_tipo_financiamiento ");
		    stringSqlQuery.append("      , nvl(op.fecha_firma, po.fecha_entrada) fecha_inicio_vig ");
//		    stringSqlQuery.append("      , add_months(nvl(op.fecha_firma, po.fecha_entrada), c.plazo) fecha_fin_vig ");
		    stringSqlQuery.append("      , null monto_anual ");
		    stringSqlQuery.append("      , rmc.monto monto_total ");
		    stringSqlQuery.append("      , c.plazo ");
		    stringSqlQuery.append("      from residencia_movtos_cotizacion rmc ");
		    stringSqlQuery.append("      inner join vw_pros_vehiculo_cotizacion vc on rmc.id_cotizacion = vc.id_cotizacion ");
		    stringSqlQuery.append("      inner join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		    stringSqlQuery.append("      inner join prospecto_operaciones po on vc.id_pros_oper = po.id_pros_oper ");
		    stringSqlQuery.append("      left join operaciones op on po.id_pros_oper = op.id_pros_oper ");
		    stringSqlQuery.append("      left join ( ");
		    stringSqlQuery.append("          select r.id_cotizacion, count(*) num_seguros_auto ");
		    stringSqlQuery.append("          from residencia_movtos_cotizacion r ");
		    stringSqlQuery.append("          where r.id_opcion_accesorio in (3,8) ");
		    stringSqlQuery.append("          group by r.id_cotizacion ");
		    stringSqlQuery.append("      ) vl on vc.id_cotizacion = vl.id_cotizacion ");
		    stringSqlQuery.append("      where (rmc.id_opcion_accesorio in (3,2) or (rmc.id_opcion_accesorio = 8 and vl.num_seguros_auto = 1)) ");
		    stringSqlQuery.append("      and rmc.id_forma_liquidacion in (1,2) ");
		    stringSqlQuery.append("      and rmc.id_cotizacion = :idCotizacion ");
		    stringSqlQuery.append(") f  ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idCotizacion", idCotizacion);
	}



	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCotizacionSeguro.class);
		
	}
	
}
