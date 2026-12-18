package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;

/***
 * @author MCHAVEZ
 * @since 22/07/2024
 **/
public class ReporteBajasVentaCarteraNRSqlFilter extends SqlFilter {
	
	private String 	idPeriodo;
	
	/*public ReporteBajasVentaCarteraNRSqlFilter(String idPeriodo, int propietario){
		this.idPeriodo = idPeriodo;
		this.propietario = propietario;

	}*/
	
	public ReporteBajasVentaCarteraNRSqlFilter(String idPeriodo){
		this.idPeriodo = idPeriodo;
	}	
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select o.numero_contrato folio_contrato, ");
				stringSqlQuery.append("       '20' tipo_credito, ");
				stringSqlQuery.append("       TO_CHAR(p.fecha_venta,'yyyy/mm/dd') fecha_baja, ");
				stringSqlQuery.append("       '50' tipo_baja_credito, ");
				stringSqlQuery.append("       '0.0' monto_cqc, ");
				stringSqlQuery.append("       '0.0' monto_bd ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario p on p.id_propietario = o.id_propietario ");
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where p.fecha_venta between(select vf.fecha_inicio from vw_fecha_periodo_conta vf where vf.ID_PERIODO = :idPeriodo ) ");
		stringSqlQuery.append(" and (select vp.Fecha_fin from vw_fecha_periodo_conta vp where vp.ID_PERIODO = :idPeriodo) ");
		stringSqlQuery.append(" and o.id_tipo_cartera = 1 ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idPeriodo", idPeriodo);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		 
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(BajasBIBM.class);
	}


	
}
