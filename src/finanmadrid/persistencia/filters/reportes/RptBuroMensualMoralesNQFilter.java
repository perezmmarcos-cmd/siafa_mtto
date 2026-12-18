package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.NQFilter;

public class RptBuroMensualMoralesNQFilter extends NQFilter {

	private Date fecha_fin;
		
	public RptBuroMensualMoralesNQFilter(final String namedQuery, Date fecha){
		super(namedQuery);
		this.fecha_fin = fecha;
				
	}
		
	@Override
	protected void addParameters(Query query) {

		query.setParameter("v_fec_fin_periodo", fecha_fin);		
		
	}

}



