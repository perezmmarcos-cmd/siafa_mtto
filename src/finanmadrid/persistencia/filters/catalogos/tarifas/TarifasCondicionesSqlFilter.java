/**
 * 
 */
package finanmadrid.persistencia.filters.catalogos.tarifas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.tarifas.SqlCondicionesTarifa;

/**
 * @author AMARROQUIN
 * @Since 20170926
 *
 */
public class TarifasCondicionesSqlFilter extends SqlFilter {

	
	private Long cveTarifa;
	private Long plazoInicial;
	private Long plazoFinal;
	private Long plazo;
	
	
	public TarifasCondicionesSqlFilter(Long cveTarifa) {
		super();
		this.cveTarifa = cveTarifa;
	}
	
	public TarifasCondicionesSqlFilter(Long cveTarifa, Long plazoInicial, Long plazoFinal) {
		super();
		this.cveTarifa = cveTarifa;
		this.plazoInicial = plazoInicial;
		this.plazoFinal = plazoFinal;
	}

	public TarifasCondicionesSqlFilter(Long cveTarifa, Long plazo) {
		super();
		this.cveTarifa = cveTarifa;
		this.plazo = plazo;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select ct.PLAZO_INICIAL, ct.CVE_TASA, ct.PLAZO_FINAL, ct.COMISION_PRESCRIPTOR, ct.COMISION_APERTURA, ct.COMISION_UDI, ct.SOBRE_TASA, ct.TASA_BASE, ct.ENGANCHE, ct.CVE_TARIFA, ct.ID_CONDICION ");
		

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from condiciones_tarifa ct ");
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("where ct.cve_tarifa = :cveTarifa ");
		
		if (plazoInicial != null && plazoFinal  != null ) {
			stringSqlQuery.append("and (ct.plazo_inicial = :plazoInicial and ct.plazo_final = :plazoFinal)");
		}
		
		if (plazo != null) {
			stringSqlQuery.append("and (ct.plazo_inicial <= :plazo and ct.plazo_final >= :plazo)");
		}

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("cveTarifa", cveTarifa);
		
		if (plazoInicial != null && plazoFinal  != null ) {
			query.setParameter("plazoInicial", plazoInicial);
			query.setParameter("plazoFinal", plazoFinal);
		}
		
		if (plazo != null) {
			query.setParameter("plazo", plazo);
		}


	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCondicionesTarifa.class);

	}

}
