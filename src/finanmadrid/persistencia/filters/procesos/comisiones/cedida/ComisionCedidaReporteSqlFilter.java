package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionCedidaReporte;

/**
 * 
 * @author amarroqu
 *
 */
public class ComisionCedidaReporteSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;

	public ComisionCedidaReporteSqlFilter(){
	}
	
	public ComisionCedidaReporteSqlFilter(final long periodo) {
		super();
		this.periodo = periodo;
	}

	public ComisionCedidaReporteSqlFilter(final long periodo, final Long[] idPropietario, final Long[] carterasCIBanco) {
		super();
		this.periodo = periodo;
		this.idPropietariosArray = idPropietario;
		this.carterasCIBanco = carterasCIBanco;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.numero_contrato "); 
		stringSqlQuery.append(", op.fecha_activacion "); 
		stringSqlQuery.append(", cso.descripcion estatus "); 
		stringSqlQuery.append(", nvl(vmf.monto,0) financiado ");		
		stringSqlQuery.append(", case when nvl(imp.cedida,0) > 0 then imp.cedida else nvl(op.comision_cedida,0) end comision_cedida ");
		stringSqlQuery.append(", nvl(imp.acumulado,0) acumulado ");
		stringSqlQuery.append(", nvl(imp.pendiente,0) pendiente ");
		stringSqlQuery.append(", nvl(imp.comision_pagada,0) comision_pagada ");
		stringSqlQuery.append(", nvl(imp.provision_periodo,0) provision_periodo ");
		stringSqlQuery.append(", cpr.descripcion cartera ");
		stringSqlQuery.append(",DATO.comision_cedida_ini ");
		stringSqlQuery.append(",DATO.comisiones_pagadas_comi ");
		stringSqlQuery.append(",DATO.comision_pagada comision_pagada_dos ");
		stringSqlQuery.append(",DATO.base_comisionamiento ");
		stringSqlQuery.append(",DATO.base_comisionamiento_ant ");
		stringSqlQuery.append(",DATO.tasa_comisionamiento ");
		stringSqlQuery.append(",DATO.COMISION_PRESCRIPTOR puntos ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("left join( ");
		stringSqlQuery.append("		select opera.id_oper ");
		stringSqlQuery.append("		, opera.comision_cedida comision_cedida_ini ");
		stringSqlQuery.append("		, vwp.importe_pagado comisiones_pagadas_comi ");
		stringSqlQuery.append("		, RIO.importe_pago comision_pagada ");
		stringSqlQuery.append("		, FINAN.base_comisionamiento ");
		stringSqlQuery.append("		, FINAN.base_comisionamiento_ant ");
		stringSqlQuery.append("		, con.tasa_base tasa_comisionamiento ");
		stringSqlQuery.append("		, con.COMISION_PRESCRIPTOR ");
		stringSqlQuery.append("		from operaciones opera ");
		stringSqlQuery.append("		inner join vw_pros_vehiculo_cotizacion vw on opera.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append("		inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append("		inner join condiciones_tarifa con on co.id_condicion = con.id_condicion ");
		stringSqlQuery.append("		inner join vw_comision_pagado vwp on opera.id_oper = vwp.id_oper  ");
		stringSqlQuery.append("		inner join( ");
		stringSqlQuery.append("			select  ");
		stringSqlQuery.append("			opera.id_oper ");
		stringSqlQuery.append("			, sum(vww.Auto+vww.Localizador+vww.Garantia_Extendida+vww.Accesorios) base_comisionamiento_ant ");
		stringSqlQuery.append("			, sum(vww.Auto+vww.Accesorios) base_comisionamiento ");
		stringSqlQuery.append("			from operaciones opera ");
		stringSqlQuery.append("			inner join vw_pros_accesorios_financiados vww on opera.id_pros_oper = vww.id_pros_oper ");
		stringSqlQuery.append("			group by opera.id_oper           ");
		stringSqlQuery.append("		) FINAN on opera.id_oper = FINAN.id_oper ");
		stringSqlQuery.append("		left join ( ");
		stringSqlQuery.append("			select opera.id_oper ");
		stringSqlQuery.append("			, sum(pago.importe_pago) importe_pago ");
		stringSqlQuery.append("			from operaciones opera ");
		stringSqlQuery.append("			inner join rel_comisionista_operaciones rco on opera.id_oper = rco.id_oper  ");
		stringSqlQuery.append("			inner join cat_comisionistas cc on rco.id_comisionista = cc.id_comisionista  ");
		stringSqlQuery.append("			inner join pago_comisiones pago on cc.id_comisionista = pago.id_comisionista and opera.id_oper = pago.id_oper  ");
		stringSqlQuery.append("			and pago.aux = 1 and pago.id_forma_pago = 1 and cc.id_tipo_comisionista in(1,3,4,5,6,9,10) ");
		stringSqlQuery.append("			group by opera.id_oper ");
		stringSqlQuery.append("		) RIO on opera.id_oper = RIO.id_oper ");
		stringSqlQuery.append(") DATO on op.id_oper = DATO.id_oper ");
		stringSqlQuery.append("left outer join fmatf_t_cat_propietario cpr on op.id_propietario = cpr.id_propietario ");		
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("select iniac.id_oper ");
			stringSqlQuery.append(", sum(iniac.cedida) cedida ");
	        stringSqlQuery.append(", sum(iniac.acumulado) acumulado ");
	        stringSqlQuery.append(", sum(iniac.pendiente) pendiente ");
	        stringSqlQuery.append(", case when sum(iniac.pagada_siafa) <> 0 then  sum(iniac.pagada_siafa) else sum(iniac.pagada_abona) end comision_pagada ");
	        stringSqlQuery.append(", sum(iniac.provision_periodo) provision_periodo ");
		    stringSqlQuery.append("from ( ");
		    	stringSqlQuery.append("select ac.id_oper ");
		        stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020500 and ac.id_transaccion in (122,422) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  cedida ");
                stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 63014000 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  acumulado ");   
                stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020500 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente ");
                stringSqlQuery.append(", 0 pagada_abona ");
                stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 24020300 and ac.id_transaccion in (500) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0) pagada_siafa ");
                if (periodo != null){
                	stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 63014000 and ac.id_transaccion in (115,215) and co.id_periodo = :periodo then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  provision_periodo ");
                } else {
                	stringSqlQuery.append(", nvl(sum(case when ac.id_cuenta = 63014000 and ac.id_transaccion in (115,215) and cpc.abierto = 'S' then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  provision_periodo ");
                }
	            stringSqlQuery.append("from asientos_contables ac ");
	            stringSqlQuery.append("left outer join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");
	            stringSqlQuery.append("left outer join cat_periodos_contables cpc on co.id_periodo = cpc.id_periodo ");
	            stringSqlQuery.append("where ac.id_cuenta in (24020500,63014000,24020500,24020300) ");
	            if (periodo != null){
	            	stringSqlQuery.append("and co.id_periodo <= :periodo ");
	            }
	            stringSqlQuery.append("group by ac.id_oper ");
	            stringSqlQuery.append("union all ");
	            stringSqlQuery.append("select sid.id_oper ");
                stringSqlQuery.append(", 0 cedida ");
                stringSqlQuery.append(", nvl(sid.c_63014000,0) acumulado ");
                stringSqlQuery.append(", nvl(sid.c_24020500,0) pendiente ");
                stringSqlQuery.append(", nvl(sid.c_24020300_500,0) pagada_abona ");
                stringSqlQuery.append(", 0 pagada_siafa ");
                stringSqlQuery.append(", 0 provision_periodo ");
                stringSqlQuery.append("from saldos_iniciales_diciembre sid ");
		     stringSqlQuery.append(") iniac ");
		     stringSqlQuery.append("group by iniac.id_oper ");
		stringSqlQuery.append(") imp on op.id_oper = imp.id_oper ");
		stringSqlQuery.append("left outer join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left outer join vw_monto_financiado vmf on po.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("left outer join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("left outer join cat_periodos_contables cpc on cpc.id_periodo = :periodo ");
		stringSqlQuery.append("where  (op.fecha_activacion < trunc(ADD_MONTHS(TO_DATE(cpc.periodo,'YYYYMM'),1),'MM') ");
		stringSqlQuery.append("or (op.fecha_activacion is null and (imp.acumulado <> 0 or imp.pendiente <> 0 or imp.provision_periodo <> 0))) ");
		stringSqlQuery.append("and po.cve_status not in (4,5,17,16,28,11,27,30,26,10) ");
		stringSqlQuery.append("and not (po.cve_status not in (7,8) and round(imp.acumulado,2) = 0 and round(imp.pendiente,2) = 0) ");
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (idPropietariosArray != null && idPropietariosArray.length > 0){
			stringSqlQuery.append("and op.id_propietario in (:idPropietario) ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (periodo != null){
			query.setParameter("periodo", periodo);
		}
		
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			
			Long[] propietarios = new Long[0];	
			for (Long id: idPropietariosArray) {
				if(Propietario.CIBANCO.getId().equals(id)) {
					if (carterasCIBanco != null && carterasCIBanco.length > 0){
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, carterasCIBanco);
					} else {
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.CIBANCO.getClavesCatalogo());
					}
				} else {
					propietarios = (Long[]) ArrayUtils.add(propietarios,id);
				}
			}
			query.setParameterList("idPropietario", propietarios);
		}
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComisionCedidaReporte.class);
	}


}
