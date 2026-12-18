package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class UltimoCobroAplicadoHqlFilter extends HqlFilter {
	
	
	public UltimoCobroAplicadoHqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select max(dc.fechaAplicacion) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from Cobros c ");
		stringSqlQuery.append("inner join c.detCobroses dc  ");	
		stringSqlQuery.append("inner join dc.catTipoAplicacionCobro cta  ");		
		stringSqlQuery.append("where cta.idTipoAplicacionCobro in (1,2,3,4,5,6,11,12) ");
		stringSqlQuery.append("and dc.fechaAplicacion is not null ");
		stringSqlQuery.append("and ( ");
			stringSqlQuery.append("   dc.idDetCobro in (select ca.id.detCobros.idDetCobro from CobrosAmortizacion ca) ");
			stringSqlQuery.append("or dc.idDetCobro in (select cp.id.detCobros.idDetCobro from CobrosPenalizacion cp) ");
		stringSqlQuery.append(") ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
	}
	

}
