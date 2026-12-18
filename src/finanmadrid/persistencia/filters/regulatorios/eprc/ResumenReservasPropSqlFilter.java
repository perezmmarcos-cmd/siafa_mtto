/**
 * 
 */
package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCResumen;

/**
 * @author AMARROQUIN
 *
 */
public class ResumenReservasPropSqlFilter extends SqlFilter {

	
	private Long tipoCartera;
	private Long idPeriodo;
	private Long idPropietario;
	
	public ResumenReservasPropSqlFilter() {
		super();
	}

	public ResumenReservasPropSqlFilter(Long tipoCartera, Long idPeriodo, Long idPropietario) {
		super();
		this.tipoCartera = tipoCartera;
		this.idPeriodo = idPeriodo;
		this.idPropietario = idPropietario;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select r.id_periodo, ctc.descripcion tipo_cartera ");
		stringSqlQuery.append(", r.num_contratos ");
		stringSqlQuery.append(", r.cartera ");
		stringSqlQuery.append(", r.reserva ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from ( ");
			stringSqlQuery.append("select eprc.id_periodo, 1 id_tipo_cartera ");
			stringSqlQuery.append(", count(*) num_contratos ");
			stringSqlQuery.append(", sum (nvl(eprc.CARTERA_TOTAL,0)) cartera ");
			stringSqlQuery.append(", sum (nvl(eprc.monto_reserva,0)) reserva ");
			stringSqlQuery.append("from fmatf_t_est_reserv_prev eprc ");
			stringSqlQuery.append("where eprc.Id_Periodo <= 107 ");
			stringSqlQuery.append("group by eprc.id_periodo ");
			stringSqlQuery.append("union all  ");
			stringSqlQuery.append("select ec.id_periodo, 1 id_tipo_cartera  ");
			stringSqlQuery.append(", count(*) num_contratos  ");
			stringSqlQuery.append(", sum (nvl(ec.CARTERA_TOTAL,0)) cartera  ");
			stringSqlQuery.append(", sum (nvl(ec.monto_reserva,0)) reserva  ");
			stringSqlQuery.append("from fmatf_t_eprc_consumo ec ");
			stringSqlQuery.append("where ec.Id_Periodo > 107 ");
			stringSqlQuery.append("group by ec.id_periodo ");			
			stringSqlQuery.append("union all ");
			stringSqlQuery.append("select ec.id_periodo, 2 id_tipo_cartera ");
			stringSqlQuery.append(", count(*) num_contratos_eprc ");
			stringSqlQuery.append(", sum (nvl(ec.saldo_cartera,0)) cartera ");
			stringSqlQuery.append(", sum (nvl(ec.monto_reserva,0)) reserva ");
			stringSqlQuery.append("from FMATF_T_EPRC_COMERCIAL ec ");
			stringSqlQuery.append("group by ec.id_periodo ");
		stringSqlQuery.append(" ) r");
		stringSqlQuery.append(" left join fmatf_t_cat_tipos_cartera ctc on r.id_tipo_cartera = ctc.id_tipo_cartera ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where";
		
		if (idPeriodo != null){
			stringSqlQuery.append(aux + " r.id_periodo = :idPeriodo ");
			aux = "and ";
		}
		
		if (tipoCartera != null){
			stringSqlQuery.append(aux + " r.id_tipo_cartera = :tipoCartera ");
			aux = "and ";
		}
		
		if (idPropietario != null) {
			stringSqlQuery.append(aux + " r.id_propietario = :idPropietario ");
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
		stringSqlQuery.append(" order by r.id_periodo desc, ctc.descripcion ");
	}

	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCResumen.class);

	}
	
}
