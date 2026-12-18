package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class CatMinimoMapeoIdHqlFilter extends HqlFilter {

	private Long idCuenta;
	private Long idTipoCartera;
	private Long idEstatusCartera;
	

	public CatMinimoMapeoIdHqlFilter(Long idCuenta) {
		super();
		this.idCuenta = idCuenta;
	}

	public CatMinimoMapeoIdHqlFilter(Long idCuenta, Long idTipoCartera, Long idEstatusCartera) {
		super();
		this.idCuenta = idCuenta;
		this.idTipoCartera = idTipoCartera;
		this.idEstatusCartera = idEstatusCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
			stringHqlQuery.append("select cm.idMinimo ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from MapeoCuentasSci as m ");
		stringHqlQuery.append("inner join m.catMinimo as cm ");
		stringHqlQuery.append("inner join m.catCuentasContables as ccc ");
		stringHqlQuery.append("left join m.fmatfTCatTiposCartera as ctc ");
		stringHqlQuery.append("left join m.fmatfTCatEstatusCartera as cec ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where ccc.idCuenta = :idCuenta ");
		 
		if (idTipoCartera != null) {
			stringHqlQuery.append("and (ctc.idTipoCartera = :idTipoCartera or ctc.idTipoCartera is null)");
		}
		
		if (idEstatusCartera != null) {
			stringHqlQuery.append("and (cec.idEstatusCartera = :idEstatusCartera or cec.idEstatusCartera is null)");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idCuenta",idCuenta);
		 
		if (idTipoCartera != null) {
			 query.setParameter("idTipoCartera",idTipoCartera);
		}
		
		if (idEstatusCartera != null) {
			 query.setParameter("idEstatusCartera",idEstatusCartera);
		}
	}

}
