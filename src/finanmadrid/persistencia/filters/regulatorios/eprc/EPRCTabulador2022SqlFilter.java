package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * 
 * @author MCHAVEZ
 * @since 22/01/2022
 *
 */
public class EPRCTabulador2022SqlFilter extends SqlFilter {
	
	
	private Long cveSector;
	private Long cveIndicador;
	private Long cveTab;
	

	public EPRCTabulador2022SqlFilter(Long cveSector, Long cveIndicador, Long cveTab) {
		super();
		this.cveSector = cveSector;
		this.cveIndicador = cveIndicador;
		this.cveTab = cveTab;

	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select et.valor   ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from FMATF_T_EPRC_COM_TABULADOR_2022 et  ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" where cve_sector = :cveSector ");
		stringSqlQuery.append(" and cve_indicador = :cveIndicador ");
		stringSqlQuery.append(" and et.cve_tab = :cveTab ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("cveSector", cveSector);
		query.setParameter("cveIndicador", cveIndicador);
		query.setParameter("cveTab", cveTab);

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
	}

}

