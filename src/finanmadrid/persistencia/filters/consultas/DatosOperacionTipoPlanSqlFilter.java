package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.Campana;

public class DatosOperacionTipoPlanSqlFilter extends SqlFilter {
	private Long idProsOper;
	
	public DatosOperacionTipoPlanSqlFilter(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}

	public DatosOperacionTipoPlanSqlFilter() {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(Campana.class);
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
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pvc.id_pros_oper ");
		stringSqlQuery.append(" , pvc.id_cotizacion,    ");
		stringSqlQuery.append(" case when extras is null and vc.id_cotizacion is null then 1 else null end ordinario,  ");
		stringSqlQuery.append(" case when vc.id_cotizacion is not null then 1 else null end confianza,       ");
		stringSqlQuery.append(" case when extras > 0 then 1 else null end extraordinario      ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from VW_pros_vehiculo_cotizacion pvc      ");
		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" (      ");
		stringSqlQuery.append(" select count(numero_pago) extras, id_cotizacion     ");
		stringSqlQuery.append(" from VARIANTES_EXTRA       ");
		stringSqlQuery.append(" group by id_cotizacion    ");
		stringSqlQuery.append(" )ve on pvc.id_cotizacion = ve.id_cotizacion      ");
		stringSqlQuery.append(" left join VARIANTES_CONFIANZA vc on pvc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append(" where pvc.id_pros_oper = "+getIdProsOper()+"  ");

	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

}
