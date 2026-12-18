package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteSerieVehiculoCredito;

public class ReporteSerieVehiculoCarteraVivaSqlFilter extends SqlFilter {

	private String fechaInicio;
	private String fechaFin;
	
	
	public ReporteSerieVehiculoCarteraVivaSqlFilter() {
		super();
	}

	public ReporteSerieVehiculoCarteraVivaSqlFilter(String fechaInicio,String fechaFin) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.id_pros_oper ");
		stringSqlQuery.append(" ,o.numero_contrato ");
		stringSqlQuery.append(" ,ve.serie ");
		stringSqlQuery.append(" ,to_char(o.fecha_firma,'yyyy-mm-dd') fecha_inicio_contrato ");
		stringSqlQuery.append(" ,to_char(FECHA.fecha_inicio,'yyyy-mm-dd') fecha_fin_contrato ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper =pro.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on o.id_pros_oper =vw.id_pros_oper ");
		stringSqlQuery.append(" inner join vehiculos ve on vw.id_vehiculo = ve.id_vehiculo ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" am.id_oper ");
		stringSqlQuery.append(" ,am.fecha_inicio ");
		stringSqlQuery.append(" from amortizaciones am ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" max(am.numero_recibo) numero_recibo ");
		stringSqlQuery.append(" ,am.id_oper ");
		stringSqlQuery.append(" from amortizaciones am ");
		stringSqlQuery.append(" group by am.id_oper ");
		stringSqlQuery.append(" )CRUZA on am.id_oper = CRUZA.id_oper and am.numero_recibo = CRUZA.numero_recibo ");
		stringSqlQuery.append(" )FECHA on o.id_oper = FECHA.id_oper ");
		stringSqlQuery.append(" where pro.cve_status in(7,8,8,25,19,20,23)  ");
		stringSqlQuery.append(" and o.fecha_firma between to_date(:fechaInicio,'dd/mm/yyyy') and to_date(:fechaFin,'dd/mm/yyyy')  ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
			query.setParameter("fechaInicio", fechaInicio);
			query.setParameter("fechaFin", fechaFin);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteSerieVehiculoCredito.class);

	}
	
}
