package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;

/**
 * @author AMARROQUIN
 *
 */
public class ResumenCobranzaSqlFilter extends SqlFilter {

	private Long idPeriodo;
	private Long idPropietario;
	private Long tipoCartera;
	
	
	public ResumenCobranzaSqlFilter() {
		super();
	}

	public ResumenCobranzaSqlFilter(Long idPeriodo, Long idPropietario) {
		super();
		this.idPeriodo = idPeriodo;
		this.idPropietario = idPropietario;
	}
	
	public ResumenCobranzaSqlFilter(Long idPeriodo, Long idPropietario, Long tipoCartera) {
		super();
		this.idPeriodo = idPeriodo;
		this.idPropietario = idPropietario;
		this.tipoCartera = tipoCartera;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cpc.periodo ");
		stringSqlQuery.append(", cp.descripcion propietario  ");
		stringSqlQuery.append(", ctc.descripcion tipo_cartera  ");
		stringSqlQuery.append(", count (rc.id_oper) num_contratos ");
		stringSqlQuery.append(", sum(rc.sdo_principal_cierre) capital ");
		stringSqlQuery.append(", sum(rc.sdo_interes_cierre) interes ");
		stringSqlQuery.append(", sum(rc.sdo_cartera_tot_cierre) cartera ");
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_rpt_cobranza rc ");
		stringSqlQuery.append("inner join operaciones op on rc.id_oper = op.id_oper  ");
		stringSqlQuery.append("left join cat_periodos_contables cpc on rc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("left join fmatf_t_cat_tipos_cartera ctc on op.id_tipo_cartera = ctc.id_tipo_cartera ");
		stringSqlQuery.append("left join fmatf_t_cat_propietario cp on decode(rc.id_propietario,1,1,2) = cp.id_propietario ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where";
		
		if (idPeriodo != null) {
			stringSqlQuery.append(aux + " r.id_periodo = :idPeriodo ");
			aux = "and ";
		}
		
		if (idPropietario != null) {
			stringSqlQuery.append(aux + " decode(rc.id_propietario,1,1,2) = :idPropietario ");
		}
		
		if (tipoCartera != null) {
			stringSqlQuery.append(aux + " r.id_tipo_cartera = :tipoCartera ");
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
		
		if (idPropietario != null){
			query.setParameter("idPropietario", idPropietario);
		}
		
		if (tipoCartera != null) {
			query.setParameter("tipoCartera", tipoCartera);
		}
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by cpc.periodo,cp.descripcion, ctc.descripcion ");
		stringSqlQuery.append("order by cpc.periodo desc, cp.descripcion desc, ctc.descripcion desc ");

	}

	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaCobranza.class);

	}
	
}
