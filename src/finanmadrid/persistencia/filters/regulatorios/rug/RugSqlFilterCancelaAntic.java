package finanmadrid.persistencia.filters.regulatorios.rug;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosCancelaAnticipada;

/**
 * Regresa los contratos activados y designados a cancelar
 * 
 * 
 * @author mpm 
 * @version 1.0 12/02/2014
 * 
 * 
 */
public class RugSqlFilterCancelaAntic extends SqlFilter {

	private boolean isAnulado;
	private String fechaInicio, fechaFin;
	private int propietario;
	
	public RugSqlFilterCancelaAntic() {

	}

	public RugSqlFilterCancelaAntic(boolean anulado,String fechaInicio, String fechaFin, int propietario ) {
		this.isAnulado = anulado;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.propietario = propietario;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		   stringSqlQuery.append("	select /*am.id_oper ,*/	 ");
		   stringSqlQuery.append("	 fgr.id_garantia, 	 ");
		   stringSqlQuery.append("	 fgr.clave_rastreo,	 ");
		   stringSqlQuery.append("	 /*cso.descripcion ESTATUS,*/	 ");
		   stringSqlQuery.append("	 poo.cve_status,	 ");
		   stringSqlQuery.append("	 /*am.primer_exigible,*/	 ");
		   stringSqlQuery.append("	 c.plazo plazo_originacion,	 ");
		   stringSqlQuery.append("	 ceil(months_between(am.ultimo_exigible, add_months(am.primer_exigible,-1))) plazo_actual,	 ");
		   stringSqlQuery.append("	 add_months(am.fecha_inicio,c.plazo) vencimiento_originacion,	 ");
		   stringSqlQuery.append("	 am.ultimo_exigible vencimiento_actual,	 ");
		   stringSqlQuery.append("	 /*am.insoluto_inicial, am.insoluto,*/	 ");
		   stringSqlQuery.append("	 am.fecha_aplicacion	 ");


		System.out.println(stringSqlQuery.toString());
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosCancelaAnticipada.class);
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		   stringSqlQuery.append("	from FMATF_T_GARANTIA_RUGM fgr	 ");
		   stringSqlQuery.append("	inner join operaciones ope	 ");
		   stringSqlQuery.append("	      on fgr.clave_rastreo  = ope.numero_contrato	 ");
		   //stringSqlQuery.append("	      and fgr.status_garantia =1	 ");
				   if(this.propietario != 0)
					   	stringSqlQuery.append( "		  and ope.id_propietario = " + this.propietario +" ");
		   stringSqlQuery.append("	INNER JOIN prospecto_operaciones poo	 ");
		   stringSqlQuery.append("	      ON ope.id_pros_oper = poo.id_pros_oper	 ");
		   if(!isAnulado){//considera solo los liquidados
			   stringSqlQuery.append("	      and poo.cve_status  IN (9,18,21)	 ");
		   }else{//considera los anulados
			   stringSqlQuery.append("	      and poo.cve_status =24 	 ");
		   }		   
		   stringSqlQuery.append("	inner join cat_status_operacion cso	 ");
		   stringSqlQuery.append("	      on pOo.cve_status = cso.cve_status	 ");
		   stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper	 ");
		   stringSqlQuery.append("	inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion	 ");
		   stringSqlQuery.append("	left outer join (	 ");
		   stringSqlQuery.append("	    SELECT a.id_oper,	 ");
		   stringSqlQuery.append("	           max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio,	 ");
		   stringSqlQuery.append("	           max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible,	 ");
		   stringSqlQuery.append("	           max( a.FECHA_FIN + 1) ultimo_exigible,	 ");
		   stringSqlQuery.append("	           max(CASE WHEN a.NUMERO_RECIBO = 1 THEN  a.INSOLUTO END) insoluto_inicial,	 ");
		   stringSqlQuery.append("	           sum(case when trunc(last_day(sysdate)) <= a.fecha_fin then 	 ");
		   stringSqlQuery.append("	                    NVL(a.amortizacion, 0) + NVL(a.extra, 0) - NVL(cobros_a.capital, 0) else	 ");
		   stringSqlQuery.append("	                    0 end) insoluto,	 ");
		   stringSqlQuery.append("	           sum(case when trunc(last_day(sysdate)) > a.fecha_fin then	 ");
		   stringSqlQuery.append("	                    NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) +NVL(a.extra, 0) - NVL(cobros_a.importe, 0) else	 ");
		   stringSqlQuery.append("	                    0 end) saldo_impagado,	 ");
		   stringSqlQuery.append("	           max(cobros_a.fec_app) fecha_aplicacion	 ");
		   stringSqlQuery.append("	    FROM amortizaciones a 	 ");
		   stringSqlQuery.append("	    LEFT OUTER JOIN (SELECT ca.id_oper,	 ");
		   stringSqlQuery.append("	                            ca.numero_recibo,	 ");
		   stringSqlQuery.append("	                            SUM(NVL(ca.amortizacion, 0)) capital,	 ");
		   stringSqlQuery.append("	                            SUM(NVL(ca.amortizacion, 0) + NVL(ca.interes, 0) + NVL(ca.iva, 0)) importe,	 ");
		   stringSqlQuery.append("	                            max(dc.fecha_aplicacion) fec_app	 ");
		   stringSqlQuery.append("	                     FROM cobros_amortizacion ca	 ");
		   stringSqlQuery.append("	                     inner join det_cobros dc	 ");
		   stringSqlQuery.append("	                     on ca.id_det_cobro = dc.id_det_cobro	 ");
		   stringSqlQuery.append("	                     inner join cobros c	 ");
		   stringSqlQuery.append("	                     on dc.id_cobro = c.id_cobro	 ");
		   stringSqlQuery.append("	                     GROUP BY ca.id_oper,ca.numero_recibo	 ");
		   stringSqlQuery.append("	                     ) cobros_a	 ");
		   stringSqlQuery.append("	    ON a.id_oper = cobros_a.id_oper	 ");
		   stringSqlQuery.append("	    AND a.numero_recibo = cobros_a.numero_recibo	 ");
		   stringSqlQuery.append("	    group by a.id_oper	 ");
		   stringSqlQuery.append("	) am on ope.id_oper = am.id_oper	 ");
		   //--------------------------------------------------------------------------------------
		   stringSqlQuery.append("                     left join (select oo.id_oper,   ");
		   stringSqlQuery.append("                                        sum(nvl(aa.comision,0)) -sum(nvl(RIO.comision, 0)) saldo_comision,   ");
		   stringSqlQuery.append("                                        sum(nvl(aa.iva_comision,0)) - sum(nvl(RIO.iva_comision, 0)) saldo_iva_comision    ");
		   stringSqlQuery.append("                                     from operaciones oo    ");
		   stringSqlQuery.append("                                     inner join fmatf_t_bit_comision_interes aa on oo.id_oper =aa.id_oper     ");
		   stringSqlQuery.append("                                     left join (select bb.id_pros_oper,    ");
		   stringSqlQuery.append("                                                      bb.recibo,    ");
		   stringSqlQuery.append("                                                      bb.id_oper,    ");
		   stringSqlQuery.append("                                                      nvl(sum(bb.comision), 0) comision,    ");
		   stringSqlQuery.append("                                                      nvl(sum(bb.iva_comision), 0) iva_comision    ");
		   stringSqlQuery.append("                                                 from fmatf_t_saldo_comision_interes bb    ");
		   stringSqlQuery.append("                                                group by bb.id_pros_oper,    ");
		   stringSqlQuery.append("                                                         bb.recibo,    ");
		   stringSqlQuery.append("                                                         bb.id_oper    ");
		   stringSqlQuery.append("                                                         ) RIO on aa.id_pros_oper = RIO.id_pros_oper    ");
		   stringSqlQuery.append("                                                                              and aa.recibo = RIO.recibo    ");
		   stringSqlQuery.append("                                     group by oo.id_oper   ");
		   stringSqlQuery.append("                                     order by oo.id_oper   ");
		   stringSqlQuery.append("                                   ) COMI on ope.id_oper = COMI.id_oper   ");
		   stringSqlQuery.append("                 left join (select ac.id_oper, max(trunc(co.fecha_contable)) fecha_aplicacion   ");
		   stringSqlQuery.append("                                  , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 2   ");
		   stringSqlQuery.append("                                                 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) capital     ");
		   stringSqlQuery.append("                            from asientos_contables ac   ");
		   stringSqlQuery.append("                                         inner join operaciones op on ac.id_oper = op.id_oper    ");
		   stringSqlQuery.append("                                         inner join contabilidad co on ac.id_contabilidad = co.id_contabilidad    ");
		   stringSqlQuery.append("                                         inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso =2   ");
		   stringSqlQuery.append("                                         group by ac.id_oper   ");
		   stringSqlQuery.append("                           ) conta on ope.id_oper =conta.id_oper   ");
		   //--------------------------------------------------------------------------------------
		   if(!isAnulado){//considera solo los liquidados
			   stringSqlQuery.append("	where am.saldo_impagado <=1 /*para liquidados anticipados*/	");
			 //--------------------------------------------------------------------------------------
			   stringSqlQuery.append("  and nvl(COMI.saldo_comision,0) <= 1 ");
			   stringSqlQuery.append("	and add_months(am.fecha_inicio,c.plazo) >  sysdate /*vencimiento_originacion, solo los que originalmente no ha terminado el plazo*/	 ");
			   stringSqlQuery.append("	/*que hayan sido liquidados despues de la fecha indicada*/	 ");
//			   stringSqlQuery.append("	AND to_date(to_char(am.fecha_aplicacion , 'dd/mm/yyyy'), 'dd/mm/yyyy') between	 ");
			 //--------------------------------------------------------------------------------------
			   stringSqlQuery.append("	and conta.fecha_aplicacion between	 ");
			   stringSqlQuery.append("	       to_date('"+this.fechaInicio+"', 'dd/mm/yyyy') and        "
			   		+ "to_date('"+this.fechaFin+"', 'dd/mm/yyyy')	 ");
			   
		   }
		   //SECCION PARA EVITAR TRAER REGISTROS QUE YA HAYAN SIDO CANCELADOS
		   stringSqlQuery.append("	group by fgr.id_garantia,	");
		   stringSqlQuery.append("	 fgr.clave_rastreo,	");
		   stringSqlQuery.append("	 poo.cve_status,	");
		   stringSqlQuery.append("	 c.plazo,	");
		   stringSqlQuery.append("	 ceil(months_between(am.ultimo_exigible, add_months(am.primer_exigible, -1))),	");
		   stringSqlQuery.append("	 add_months(am.fecha_inicio, c.plazo),	");
		   stringSqlQuery.append("	 am.ultimo_exigible ,	");
		   stringSqlQuery.append("	  am.fecha_aplicacion	");
		   stringSqlQuery.append("	    having  count(fgr.id_garantia)  =1	");		   
		   
		   stringSqlQuery.append("	order by  8 asc	 ");			
		   			
		System.out.println(stringSqlQuery.toString());
	}

}