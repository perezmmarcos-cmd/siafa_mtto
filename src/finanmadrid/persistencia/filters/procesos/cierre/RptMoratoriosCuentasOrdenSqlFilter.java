package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCuentasVencidoImpagado;
import finanmadrid.persistencia.pojo.reportes.SqlRptMoratoriosCtasOrden;

public class RptMoratoriosCuentasOrdenSqlFilter extends SqlFilter {
	private Long idPeriodo;
	private Long[] idPropietarios;
	
	public RptMoratoriosCuentasOrdenSqlFilter() {
	}
	
	public RptMoratoriosCuentasOrdenSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}
	
	public RptMoratoriosCuentasOrdenSqlFilter(Long idPeriodo, Long... idPropietarios) {
		super();
		this.idPeriodo = idPeriodo;
		this.idPropietarios = idPropietarios;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	    stringSqlQuery.append(" 	select to_char(per.Fecha_fin,'MM-YYYY') AS PERIODO_EXTRACCION, 	 ");
	    stringSqlQuery.append(" 	       op.id_oper AS id_OPER,        	 ");
	    stringSqlQuery.append(" 	       MoraCalculadoNvo.Numero_Recibo AS NUMERO_RECIBO,	 ");
	    stringSqlQuery.append(" 	       MoraCalculadoNvo.importe + MoraCalculadoNvo.iva AS moratorio_total,	 ");
	    stringSqlQuery.append(" 	       MoraCalculadoNvo.importe AS moratorio_asignado,	 ");
	    stringSqlQuery.append(" 	       MoraCalculadoNvo.iva AS iva_asignado, 	 ");
	    stringSqlQuery.append(" 	       catpro.descripcion  AS propietario, 	 ");
	    stringSqlQuery.append(" 	       nvl(pena_pagadas.moratorio_cobrado,0) as moratorio_cobrado, 	 ");
	    stringSqlQuery.append(" 	       nvl(pena_pagadas.iva_cobrado,0) as iva_cobrado,  	 ");
	    stringSqlQuery.append(" 	       catestop.descripcion AS estatus_contrato, 	 ");
	    stringSqlQuery.append(" 	       nvl(cobr_conta.interes,0) AS moratorio_contabilizado, 	 ");
	    stringSqlQuery.append(" 	       nvl(cobr_conta.iva,0) AS iva_contabilizado, 	 ");
	    stringSqlQuery.append(" 	       nvl(cobr_conta_per.interes,0) AS MORATORIO_COB_PERIODO, 	 ");
	    stringSqlQuery.append(" 	       nvl(cobr_conta_per.iva,0) AS iva_cob_periodo, 	 ");
	    stringSqlQuery.append(" 	       catest.descripcion AS estatus_cartera, 	 ");
	    stringSqlQuery.append(" 	       sdo_conta.interes AS moratorio_cta_orden, 	 ");
	    stringSqlQuery.append(" 	       sdo_conta.iva AS iva_cta_orden, 	 ");
	    stringSqlQuery.append(" 	       to_char(op.numero_contrato) AS contrato , 	 ");
	    stringSqlQuery.append(" 	       to_char(trunc(am.fecha_fin +1),'DD/MM/RRRR') AS fecha_vencimiento, 	 ");
	    stringSqlQuery.append(" 	      to_char(trunc(ccb.fecha_aplicacion),'DD/MM/RRRR') AS fecha_aplicacion 	 ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

	    stringSqlQuery.append(" 	    from operaciones op   	 ");
	    stringSqlQuery.append(" 	    inner join amortizaciones am on op.id_oper =am.id_oper 	 ");
	    stringSqlQuery.append(" 	    left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  	 ");
	    stringSqlQuery.append(" 	     inner join (	 ");
	    stringSqlQuery.append(" 	       select Id_Oper, Numero_Recibo, sum(importe) AS importe, sum(iva) AS iva	 ");
	    stringSqlQuery.append(" 	       from Fmatf_t_Impago_Mora_Calculado MoraCalculado group by Id_Oper, Numero_Recibo	 ");
	    stringSqlQuery.append(" 	 )MoraCalculadoNvo on op.id_oper = MoraCalculadoNvo.Id_Oper  and am.numero_recibo = MoraCalculadoNvo.Numero_Recibo	 ");
	    stringSqlQuery.append(" 	 left join (select id_oper,numero_recibo, sum(moratorios) as moratorio_cobrado, sum(iva_moratorios) as iva_cobrado    	 ");
	    stringSqlQuery.append(" 	           from vw_penalizaciones  group by id_oper,numero_recibo) pena_pagadas  on MoraCalculadoNvo.Id_Oper = pena_pagadas.id_oper "
	    		+ " and am.numero_recibo = pena_pagadas.numero_recibo ");
	    stringSqlQuery.append(" 	    inner join fmatf_t_cat_propietario catpro on op.id_propietario = catpro.id_propietario 	 ");
	    stringSqlQuery.append(" 	    inner join fmatf_t_cat_estatus_cartera catest  on op.id_estatus_cartera = catest.id_estatus_cartera 	 ");
	    stringSqlQuery.append(" 	    inner join cat_status_operacion catestop  on po.cve_status = catestop.cve_status 	 ");
	    stringSqlQuery.append(" 	left join (  	 ");
	    stringSqlQuery.append(" 	        select ac.id_oper,ac.numero_recibo  	 ");
	    stringSqlQuery.append(" 	        , sum(nvl(case when ac.id_cuenta in (51420000) then case ac.naturaleza when 'D' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes   	 ");
	    stringSqlQuery.append(" 	        , sum(nvl(case when ac.id_cuenta in (24030806) then case when ac.naturaleza = 'C' then ac.importe else -1 * ac.importe end else 0 end,0))  IVA    	 ");
	    stringSqlQuery.append(" 	        from contabilidad co  	 ");
	    stringSqlQuery.append(" 	        left join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad  	 ");
	    stringSqlQuery.append(" 	        where ac.id_cuenta in (51420000,24030806)  and ac.id_transaccion= 211 	 ");
	    stringSqlQuery.append(" 	        group by ac.id_oper,ac.numero_recibo    	 ");
	    stringSqlQuery.append(" 	    ) cobr_conta on op.id_oper = cobr_conta.id_oper and am.Numero_Recibo=cobr_conta.numero_recibo 	 ");
	    stringSqlQuery.append(" 	 left join (  	 ");
	    stringSqlQuery.append(" 	        select ac.id_oper,vfpc.ID_PERIODO 	 ");
	    stringSqlQuery.append(" 	        ,ac.numero_recibo 	 ");
	    stringSqlQuery.append(" 	        , sum(nvl(case when ac.id_cuenta in (51420000) and co.id_periodo = vfpc.ID_PERIODO then case ac.naturaleza when 'D' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes   	 ");
	    stringSqlQuery.append(" 	        , sum(nvl(case when ac.id_cuenta in (24030806) and co.id_periodo = vfpc.ID_PERIODO then case when ac.naturaleza = 'C' then ac.importe else -1 * ac.importe end else 0 end,0))  IVA    	 ");
	    stringSqlQuery.append(" 	        from asientos_contables ac 	 ");
	    stringSqlQuery.append(" 	        left join contabilidad co on ac.id_contabilidad =co.id_contabilidad                      	 ");
	    stringSqlQuery.append(" 	        inner join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = "+idPeriodo +" and co.id_periodo= vfpc.ID_PERIODO ");
	    stringSqlQuery.append(" 	        where ac.id_cuenta in (51420000,24030806) and ac.id_transaccion= 211  	 ");
	    stringSqlQuery.append(" 	        group by ac.id_oper,vfpc.ID_PERIODO 	 ");
	    stringSqlQuery.append(" 	        ,ac.numero_recibo 	 ");
	    stringSqlQuery.append(" 	    ) cobr_conta_per on op.id_oper = cobr_conta_per.id_oper and am.Numero_Recibo=cobr_conta_per.numero_recibo    	 ");
	    stringSqlQuery.append(" 	left join (  	 ");
	    stringSqlQuery.append(" 	        select ac.id_oper,ac.numero_recibo 	 ");
	    stringSqlQuery.append(" 	        , sum(nvl(case when ac.id_cuenta in (77101100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes   	 ");
	    stringSqlQuery.append(" 	        , sum(nvl(case when ac.id_cuenta in (77101101) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  IVA    	 ");
	    stringSqlQuery.append(" 	        from asientos_contables ac 	 ");
	    stringSqlQuery.append(" 	        left join  contabilidad co  on ac.id_contabilidad = co.id_contabilidad 	 ");
	    stringSqlQuery.append(" 	        inner join vw_fecha_periodo_conta vfpc on vfpc.id_periodo <= "+idPeriodo +"	 and co.id_periodo= vfpc.ID_PERIODO ");
	    stringSqlQuery.append(" 	        where  ac.id_cuenta in (77101100,77101101)  and  ac.id_transaccion= 980 	 ");
	    stringSqlQuery.append(" 	        group by ac.id_oper     ,ac.numero_recibo	 ");
	    stringSqlQuery.append(" 	    ) sdo_conta on op.id_oper = sdo_conta.id_oper and am.numero_recibo=sdo_conta.numero_recibo  	 ");
	    stringSqlQuery.append(" 	inner join vw_fecha_periodo_conta per on per.ID_PERIODO = "+idPeriodo +" ");
	    stringSqlQuery.append(" 	    left outer join (   	 ");
	    stringSqlQuery.append(" 	      select max(dc.fecha_aplicacion) fecha_aplicacion,pena.Id_Oper,pena.aux_1 numero_recibo    	 ");
	    stringSqlQuery.append(" 	       from penalizaciones pena 	 ");
	    stringSqlQuery.append(" 	       left join cobros_penalizacion cobp on pena.id_penalizacion = cobp.id_penalizacion 	 ");
	    stringSqlQuery.append(" 	       left join det_cobros dc on cobp.id_det_cobro= dc.id_det_cobro	 ");
	    stringSqlQuery.append(" 	       GROUP BY pena.Id_Oper,pena.aux_1    	 ");
	    stringSqlQuery.append(" 	      ) ccb on am.id_oper = ccb.id_oper and am.numero_recibo = ccb.numero_recibo   	 ");
		
		
	    if(idPropietarios != null){
	    stringSqlQuery.append(" 	where   ");
		  
		
			stringSqlQuery.append("   op.id_propietario in(:idPropietarios)  ");
		}
		  stringSqlQuery.append(" order  by op.id_oper     ,am.numero_recibo  ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idPropietarios != null){
			query.setParameterList("idPropietarios", idPropietarios);
		}
		
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptMoratoriosCtasOrden.class);
	}

}
