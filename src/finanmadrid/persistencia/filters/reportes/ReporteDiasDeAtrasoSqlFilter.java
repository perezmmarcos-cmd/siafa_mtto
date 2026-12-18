package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteDiasDeAtraso;

public class ReporteDiasDeAtrasoSqlFilter extends SqlFilter{

	private String fechaFin = null;
	private Long tipoCartera = null;
	
	public ReporteDiasDeAtrasoSqlFilter(){
		super();
	}
	
	public ReporteDiasDeAtrasoSqlFilter(String fechaFin, Long tipoCartera){
		super();
		this.fechaFin = fechaFin;
		this.tipoCartera = tipoCartera;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteDiasDeAtraso.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("SELECT opers.numero_contrato ");
		stringSqlQuery.append(", ria.fecha_vencimiento_pago");
		stringSqlQuery.append(", ria.meses_atraso");
		stringSqlQuery.append(", CASE WHEN ria.meses_atraso = 0 THEN 0 ELSE to_date(:fechaFin,'dd/MM/yyyy') - ria.fecha_vencimiento_pago + 1 END dias_atraso");
		stringSqlQuery.append(", tc.descripcion tipo_cartera ");
 	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones opers  ");
		stringSqlQuery.append("inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append("inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera ");
		stringSqlQuery.append("left outer join (SELECT a.id_oper ");
		stringSqlQuery.append("                 ,max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("                 ,min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(TO_DATE(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                 then a.fecha_fin else add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),-1) end)+1 fecha_vencimiento_pago  ");
		stringSqlQuery.append("                 ,max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                 then MONTHS_BETWEEN(trunc(to_date(:fechaFin,'dd/MM/yyyy')),a.fecha_fin) else 0 end) meses_atraso  ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio   ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible  ");
		stringSqlQuery.append("                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial  ");
		stringSqlQuery.append("                 ,sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
		stringSqlQuery.append("                 FROM amortizaciones a  ");
		stringSqlQuery.append("                 LEFT OUTER JOIN (SELECT ca.id_oper  ");
		stringSqlQuery.append("                                  ,ca.numero_recibo  ");
		stringSqlQuery.append("                                  ,max(c.fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.interes,0)) cobro_amort_interes  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.iva,0)) cobro_amort_iva  ");
		stringSqlQuery.append("                                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("                                  FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("                                  inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("                                  inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= TO_DATE(:fechaFin,'dd/MM/yyyy')  ");
		stringSqlQuery.append("                                  GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("                 ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo   ");
		stringSqlQuery.append("                 group by a.id_oper ");
		stringSqlQuery.append("                 ) ria  ");
		stringSqlQuery.append("on opers.id_oper = ria.id_oper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(fechaFin != null && tipoCartera != null){
			stringSqlQuery.append("where opers.id_propietario = 1 and opers.id_tipo_cartera = :tipoCartera and po.CVE_STATUS IN (7, 8, 19, 20, 23, 25) ");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(fechaFin != null){
			query.setParameter("fechaFin", fechaFin);
		}
		if(tipoCartera != null){
			query.setParameter("tipoCartera", tipoCartera);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
