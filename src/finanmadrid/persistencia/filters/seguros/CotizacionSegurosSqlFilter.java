package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CotizacionSegurosSqlFilter extends SqlFilter {
	
	private Long idProsOper;
	private Long idTipoSeguro;
	public CotizacionSegurosSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	public CotizacionSegurosSqlFilter(Long idProsOper, Long idTipoSeguro) {
		this.idProsOper = idProsOper;
		this.idTipoSeguro = idTipoSeguro;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select cs.* ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from PROSPECTO pro ");
		stringSqlQuery.append(" inner join  FMATF_T_COTIZACION_SEGURO cs ");
		stringSqlQuery.append(" on cs. id_cotizacion_seguro = pro.id_accesorio ");
		stringSqlQuery.append(" where pro.status_activo = 'S' ");
		stringSqlQuery.append(" and    pro.TIPO_ACCESORIO in(25,26) ");
		stringSqlQuery.append(" and pro.ID_PROS_OPER = :idProsOper ");
		 
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idTipoSeguro != null) {
			stringSqlQuery.append("and cs.id_tipo_seguro = :idTipoSeguro ");
		}		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		if(idTipoSeguro != null) {
			query.setParameter("idTipoSeguro", idTipoSeguro);
		}
	}



	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTCotizacionSeguro.class);
		
	}
	
}
