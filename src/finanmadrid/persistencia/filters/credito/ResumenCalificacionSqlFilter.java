package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;

/**
 * @author AMARROQUIN
 *
 */
public class ResumenCalificacionSqlFilter extends SqlFilter {

	private Long idPeriodo;
	private Long tipoCartera;
	private Long idPropietario;
	
	
	public ResumenCalificacionSqlFilter() {
		super();
	}
	
	public ResumenCalificacionSqlFilter(Long idPeriodo, Long tipoCartera, Long idPropietario) {
		super();
		this.idPeriodo = idPeriodo;
		this.tipoCartera = tipoCartera;
		this.idPropietario = idPropietario;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cpc.periodo ");
		stringSqlQuery.append(", pro.descripcion propietario ");
		stringSqlQuery.append(", ctc.descripcion tipo_cartera ");
		stringSqlQuery.append(", count (rc.id_oper) num_contratos ");
		stringSqlQuery.append(", sum(rc.capital_valor) capital ");
		stringSqlQuery.append(", sum(rc.intereses_devengados) interes ");
		stringSqlQuery.append(", sum(rc.importe_reserva) cartera ");
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from FMATF_T_CALIFICACION_CARTERA rc ");
		stringSqlQuery.append("inner join operaciones op on rc.id_oper = op.id_oper  ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario pro on pro.id_propietario = op.id_propietario  ");
		stringSqlQuery.append("left join cat_periodos_contables cpc on rc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("left join fmatf_t_cat_tipos_cartera ctc on op.id_tipo_cartera = ctc.id_tipo_cartera ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where";
		
		if (idPropietario != null) {
			stringSqlQuery.append(aux + " op.id_propietario = :idPropietario ");
			aux = "and ";
		}
		
		if (idPeriodo != null) {
			stringSqlQuery.append(aux + " rc.id_periodo = :idPeriodo ");
			aux = "and ";
		}
		
		if (tipoCartera != null) {
			stringSqlQuery.append(aux + " op.id_tipo_cartera = :tipoCartera ");
			//aux = "and ";
		}
		
	
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idPeriodo != null) {
			query.setParameter("idPeriodo", idPeriodo);
		}
		
		if (tipoCartera != null) {
			query.setParameter("tipoCartera", tipoCartera);
		}
		
		if (idPropietario != null) {
			query.setParameter("idPropietario", idPropietario);
		}
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by cpc.periodo, ctc.descripcion, pro.descripcion ");
		stringSqlQuery.append("order by cpc.periodo desc, ctc.descripcion desc ");

	}

	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaCobranza.class);

	}
	
}
