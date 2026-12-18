package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DatosCotizacionSqlFilter  extends SqlFilter{
	
	private Long idProsOper;
		
	public DatosCotizacionSqlFilter(Long idProsOper) {
			super();
			this.idProsOper = idProsOper;
		}



	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select pro.id_pros_oper ");
		stringSqlQuery.append(" , co.plazo plazo_inicial ");
		stringSqlQuery.append(" , co.valor_vehiculo ");
		stringSqlQuery.append(" , co.enganche ");
		stringSqlQuery.append(" , co.mensualidad mensualidad_inicial ");
		stringSqlQuery.append(" , vmf.monto importe_financiado ");
		stringSqlQuery.append(" , co.num_cuenta ");
		stringSqlQuery.append(" , catb.descripcion banco ");
		stringSqlQuery.append(" , cati.valor iva ");
		stringSqlQuery.append(" , co.cve_tipo_cuenta ");
		stringSqlQuery.append(" , co.id_cotizacion ");
		stringSqlQuery.append(" , ta.tasa_base tasa ");
		stringSqlQuery.append(" , cata.nombre nombre_tarifa ");
		stringSqlQuery.append(" , co.num_cuenta cuenta ");
		stringSqlQuery.append(" , co.domiciliado ");
		stringSqlQuery.append(" , co.cat ");
		stringSqlQuery.append(" , nvl(co.plazo_carencia,0) plazo_carencia "); 
		
		stringSqlQuery.append(" , vpaf.comision_Apertura / ( 1 + cati.valor) comision_apertura ");
		stringSqlQuery.append(" , (vpaf.comision_Apertura / ( 1 + cati.valor)) * cati.valor iva_comision_apertura ");
		
		stringSqlQuery.append(", case when nvl(imp.comision_pagada,0) > nvl(imp.cedida,0) then nvl(imp.comision_pagada,0)  ");
		stringSqlQuery.append(" 	  when nvl(imp.cedida,0) > 0 then nvl(imp.cedida,0)  ");
//		stringSqlQuery.append(" 	  else nvl(op.comision_cedida,0) end comision_cedida ");
//		stringSqlQuery.append("       else (vpaf.auto + vpaf.localizador + vpaf.accesorios + vpaf.garantia_Extendida) * (ta.comision_prescriptor /100) end comision_cedida ");
		stringSqlQuery.append("       else (vpaf.auto + vpaf.accesorios ) * (ta.comision_prescriptor /100) end comision_cedida ");
		
		stringSqlQuery.append(" , CASE ");
		stringSqlQuery.append("        WHEN vc.id_cotizacion is not null then 'Confianza'  ");
		stringSqlQuery.append("        WHEN nvl(ve.extras,0) >= 1 then 'Extraordinario' ");
		stringSqlQuery.append("        WHEN nvl(comi.comision,0) >= 1 then 'Carencia' ");
		stringSqlQuery.append("        ELSE 'Ordinario' END plan ");
		
		
		stringSqlQuery.append(" , vpaf.auto ");
		stringSqlQuery.append(" , vpaf.seguro_Vida ");
		stringSqlQuery.append(" , vpaf.seguro_Auto ");
		stringSqlQuery.append(" , vpaf.comision_Apertura comision_Apertura_con_iva "); 
		stringSqlQuery.append(" , vpaf.localizador "); 
		stringSqlQuery.append(" , vpaf.garantia_Extendida "); 
		stringSqlQuery.append(" , vpaf.accesorios "); 
		stringSqlQuery.append(" , vpaf.otros_Gastos seguro_especial "); 
		stringSqlQuery.append(" , vpaf.asistencia_Integral "); 
		stringSqlQuery.append(" , vpaf.garantia_Estetica "); 
		stringSqlQuery.append(" , vpaf.plus_key ");
		stringSqlQuery.append(" , vpaf.cero_deducible "); 
		stringSqlQuery.append(" , vpaf.llanta_rin "); 
		stringSqlQuery.append(" , vpaf.asistencia_funeraria ");
		stringSqlQuery.append(" , vpaf.car_cover ");
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from prospecto_operaciones pro ");	
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on pro.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on pro.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" left join vw_monto_financiado vmf on pro.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");		
		stringSqlQuery.append(" left join cat_iva cati on co.cve_iva = cati.cve_iva ");		
		stringSqlQuery.append(" left join condiciones_tarifa ta on co.id_condicion = ta.id_condicion ");
		stringSqlQuery.append(" left join cat_tarifas cata on ta.cve_tarifa = cata.cve_tarifa ");
		stringSqlQuery.append(" left join cat_bancos catb on co.id_banco = catb.id_banco ");
		stringSqlQuery.append(" left join cat_tipos_cuenta catc  on co.cve_tipo_cuenta = catc.cve_tipo_cuenta ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" 	select count(id_pros_oper) comision ,uu.ID_PROS_OPER ");
		stringSqlQuery.append(" 	 from fmatf_t_bit_comision_interes uu ");
		stringSqlQuery.append(" 	group by uu.id_pros_oper ");
		stringSqlQuery.append("  ) comi on vw.id_pros_oper = comi.id_pros_oper  ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" 	select id_cotizacion, count(numero_pago) extras");
		stringSqlQuery.append(" 	from VARIANTES_EXTRA ");
		stringSqlQuery.append(" 	group by id_cotizacion ");
		stringSqlQuery.append(" ) ve on vw.id_cotizacion = ve.id_cotizacion ");
		stringSqlQuery.append(" left join VARIANTES_CONFIANZA vc on vw.id_cotizacion = vc.id_cotizacion ");
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("select op.id_pros_oper ");
			stringSqlQuery.append(", sum(iniac.cedida) cedida ");
	        stringSqlQuery.append(", case when sum(iniac.pagada_siafa) <> 0 then  sum(iniac.pagada_siafa) else sum(iniac.pagada_abona) end comision_pagada ");	        
		    stringSqlQuery.append("from operaciones op ");
		    stringSqlQuery.append("left join ( ");
		    	stringSqlQuery.append("select ac.id_oper ");
		        stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020500 and ac.id_transaccion in (122,422) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  cedida ");
	            stringSqlQuery.append(", 0 pagada_abona ");
	            stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020300 and ac.id_transaccion in (500) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0) pagada_siafa ");	           
	            stringSqlQuery.append("from asientos_contables ac ");
	            stringSqlQuery.append("left outer join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");
	            stringSqlQuery.append("left outer join cat_periodos_contables cpc on co.id_periodo = cpc.id_periodo ");
	            stringSqlQuery.append("where ac.id_cuenta in (24020500,24020300) ");
	            stringSqlQuery.append("group by ac.id_oper ");
	            stringSqlQuery.append("union all ");
	            stringSqlQuery.append("select sid.id_oper ");
	            stringSqlQuery.append(", 0 cedida ");
	            stringSqlQuery.append(", nvl(sid.c_24020300_500,0) pagada_abona ");
	            stringSqlQuery.append(", 0 pagada_siafa ");	            
	            stringSqlQuery.append("from saldos_iniciales_diciembre sid ");
		     stringSqlQuery.append(") iniac on op.id_oper = iniac.id_oper ");
		     stringSqlQuery.append("group by op.id_pros_oper ");
		stringSqlQuery.append(") imp on pro.id_pros_oper = imp.id_pros_oper ");
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where pro.id_pros_oper = :idProsOper ");
	}	

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosCotizacion.class);
	}

}

