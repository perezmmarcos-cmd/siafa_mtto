package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlMensualidadAntesDespuesAplicacion;
import finanmadrid.persistencia.pojo.SqlMensualidadAntesDespuesAplicacionPlazo;

public class MensualidadAntesDespuesAplicacionSqlFilter extends SqlFilter {
	public enum ModeProcessMensualidad{RECIBOS_RESTANTES, PLAZO_ACTUAL};
	private ModeProcessMensualidad process;
	
	private Long   idOper;
	private String fechaAplicacion;
	
	public MensualidadAntesDespuesAplicacionSqlFilter(Long idOper,
			String fechaAplicacion) {
		super();
		this.idOper = idOper;
		this.fechaAplicacion = fechaAplicacion;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		switch(process)
		{
		case RECIBOS_RESTANTES:
			query.addEntity(SqlMensualidadAntesDespuesAplicacion.class);
		break;
		case PLAZO_ACTUAL:
			query.addEntity(SqlMensualidadAntesDespuesAplicacionPlazo.class);
		break;	
		}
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
		switch(process)
		{
		case RECIBOS_RESTANTES:
//			stringSqlQuery.append(" select  ");
//			stringSqlQuery.append("  null recibo ");
//			stringSqlQuery.append(" ,null mensualidad ");
//			stringSqlQuery.append(" ,am.id_oper  ");
//			stringSqlQuery.append(" ,count(am.numero_recibo) as mensualidades_remanente ");
//			stringSqlQuery.append(" ,null plazo_actual ");
//			
//			stringSqlQuery.append(" from amortizaciones am ");
//			stringSqlQuery.append(" where am.id_oper = "+getIdOper()+" and am.fecha_fin+1 > to_date('"+getFechaAplicacion()+"','dd/mm/yyyy')  ");
//			stringSqlQuery.append(" and am.interes <> 0.0 and am.iva <> 0.0 and to_date(am.fecha_inicio,'dd/mm/yyyy') <> to_date(am.fecha_fin,'dd/mm/yyyy') ");
//			stringSqlQuery.append(" group by am.id_oper  ");
			 
			 stringSqlQuery.append(" select  ");
			 stringSqlQuery.append(" a.id_oper   ");
			 stringSqlQuery.append(" , count(a.numero_recibo) recibo   ");
			 
			 stringSqlQuery.append(" , null mensualidad   ");
			 stringSqlQuery.append(" , null mensualidades_remanente   ");
			 stringSqlQuery.append(" , null plazo_actual   ");
			 
			 
			 stringSqlQuery.append(" from amortizaciones a    ");
			 stringSqlQuery.append(" inner join operaciones o on a.id_oper = o.id_oper    ");
			 stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper     ");
			 stringSqlQuery.append(" left join    ");
			 stringSqlQuery.append(" (    ");
			 stringSqlQuery.append(" select    ");
			 stringSqlQuery.append(" ca.id_oper   ");
			 stringSqlQuery.append(" , ca.numero_recibo   ");
			 stringSqlQuery.append(" , sum(ca.amortizacion) cobro_amortizacion   ");
			 stringSqlQuery.append(" , sum(ca.interes) cobro_interes   ");
			 stringSqlQuery.append(" , sum(ca.iva) cobro_iva    ");
			 stringSqlQuery.append(" from cobros_amortizacion ca    ");
			 stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo    ");
			 stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro    ");
			 stringSqlQuery.append(" in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)    ");
			 stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo    ");
			 stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo    ");
			 stringSqlQuery.append(" left join penalizaciones p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo    ");
			 stringSqlQuery.append(" left join    ");
			 stringSqlQuery.append(" (    ");
			 stringSqlQuery.append(" select    ");
			 stringSqlQuery.append(" p.id_oper   ");
			 stringSqlQuery.append(" , max(p.id_penalizacion) id_penalizacion   ");
			 stringSqlQuery.append(" , aux_1 numero_recibo   ");
			 stringSqlQuery.append(" , sum(cp.importe) cobro_pena   ");
			 stringSqlQuery.append(" , sum(cp.iva) cobro_iva_pena    ");
			 stringSqlQuery.append(" from penalizaciones p    ");
			 stringSqlQuery.append(" left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion    ");
			 stringSqlQuery.append(" inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)    ");
			 stringSqlQuery.append(" group by p.id_oper, aux_1    ");
			 stringSqlQuery.append(" )ccp on ccp.id_penalizacion = p.id_penalizacion    ");
			 stringSqlQuery.append(" where a.id_oper = "+getIdOper()+" ");
			 stringSqlQuery.append(" and (a.amortizacion + a.extra + a.interes + a.iva > nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0))    ");
			 stringSqlQuery.append(" and fecha_fin + 1 > sysdate    ");
			 stringSqlQuery.append(" group by a.id_oper ");
			
			
			
			break;
			
		case PLAZO_ACTUAL:
			stringSqlQuery.append(" select  ");
			stringSqlQuery.append(" null recibo  ");
			stringSqlQuery.append(" , null mensualidad ");
			stringSqlQuery.append(" , ope.id_oper ");
			stringSqlQuery.append(" , null mensualidades_remanente ");
			stringSqlQuery.append(" , ceil(months_between(am.ultimo_exigible, add_months(am.primer_exigible,-1))) plazo_actual ");

			stringSqlQuery.append(" from operaciones ope  ");
			stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper ");
			stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
			stringSqlQuery.append(" left outer join (           ");
			stringSqlQuery.append(" SELECT a.id_oper ");
			stringSqlQuery.append(" , max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio ");
			stringSqlQuery.append(" , max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible          ");
			stringSqlQuery.append(" , max( a.FECHA_FIN + 1) ultimo_exigible ");
			stringSqlQuery.append(" FROM amortizaciones a  ");
			stringSqlQuery.append(" group by a.id_oper           ");
			stringSqlQuery.append(" ) am on ope.id_oper = am.id_oper ");
			stringSqlQuery.append(" where ope.id_oper = "+getIdOper()+" ");
		break;	
			
		}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(String fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public ModeProcessMensualidad getProcess() {
		return process;
	}

	public void setProcess(ModeProcessMensualidad process) {
		this.process = process;
	}


	
}
