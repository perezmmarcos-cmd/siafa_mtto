package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class DatosOperacionIncidenciasSqlFilter  extends SqlFilter{
	private Long idOper;
	
	public DatosOperacionIncidenciasSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  ");
		stringSqlQuery.append(" as incidencias    ");
		stringSqlQuery.append(" from  ");
		stringSqlQuery.append(" (          ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" a.id_oper         ");
		stringSqlQuery.append(" , a.numero_recibo         ");
		stringSqlQuery.append(" , a.fecha_fin + 1 fecha_vencimiento         ");
		stringSqlQuery.append(" , ccb.fecha_liquidacion         ");
		stringSqlQuery.append(" , nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) dias        ");
		stringSqlQuery.append(" , case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 then 1 else 0 end Se_pago_desp_gracia         ");
		stringSqlQuery.append(" , case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6 then 1 else 0 end Debe_menos_100_mas_30dias        ");
		stringSqlQuery.append(" , case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5 then 1 else 0 end Debe_mas_100_mas_5dias          ");
		stringSqlQuery.append(" from amortizaciones a          ");
		stringSqlQuery.append(" left outer join  ");
		stringSqlQuery.append(" (          ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" cb.id_oper          ");
		stringSqlQuery.append(" , cb.numero_recibo           ");
		stringSqlQuery.append(" , sum(cb.amortizacion) cobro_amortizacion ");
		stringSqlQuery.append(" , sum(cb.interes) c_interes          ");
		stringSqlQuery.append(" , sum(cb.iva) c_Iva ");
		stringSqlQuery.append(" , max(cb.fecha_cobro) fecha_liquidacion            ");
		stringSqlQuery.append(" from vw_cobros_aplicados cb          ");
		stringSqlQuery.append(" group by cb.id_oper, cb.numero_recibo         ");
		stringSqlQuery.append(" ) ccb on a.id_oper = ccb.id_oper and a.numero_recibo = ccb.numero_recibo         ");
		stringSqlQuery.append(" where a.fecha_fin <= sysdate and ccb.fecha_liquidacion is not NULL  and a.id_oper = "+getIdOper()+" and  ");
		stringSqlQuery.append(" (          ");
		stringSqlQuery.append(" (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 )   or   ");
		stringSqlQuery.append(" (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5)         or   ");
		stringSqlQuery.append(" (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6)        ");
		stringSqlQuery.append(" )     ");
		stringSqlQuery.append(" ) inc   ");		
	}


	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

}
