package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DatosOperacionCobroHqlFilter extends HqlFilter {

	private Long idOper;
	
	public DatosOperacionCobroHqlFilter(Long idOper){
		super();
		this.idOper = idOper;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.persistencia.pojo.cobros.SqlDatosOperacionCobro( ");
		stringHqlQuery.append("   op.idOper");
		stringHqlQuery.append(" , po.idProsOper");
		stringHqlQuery.append(" , cec.idEstatusCartera");
		stringHqlQuery.append(" , cso.cveStatus ");
		stringHqlQuery.append(" , op.fechaFirma");
		stringHqlQuery.append(" )");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Operaciones as op ");
		stringHqlQuery.append("left join op.fmatfTCatEstatusCartera cec ");
		stringHqlQuery.append("left join op.prospectoOperaciones as po ");
		stringHqlQuery.append("left join po.catStatusOperacion cso ");
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		String clausula = "where ";
		
		if (idOper != null ) {
			stringHqlQuery.append(clausula+" op.idOper = :idOper ");
		}
		
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idOper != null ) {
			query.setParameter("idOper", idOper);	
		}
		
	}
}
