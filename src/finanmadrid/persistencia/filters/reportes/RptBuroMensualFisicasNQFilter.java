package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.NQFilter;

/**
 * 
 * @author RDIAZ
 *
 */
public class RptBuroMensualFisicasNQFilter extends NQFilter {
	
	private Date fecha_fin;
	//private String id_propietario;
	private String tipo_reporte;
	
	public RptBuroMensualFisicasNQFilter(final String namedQuery, final Date fecha, final String idProp, final String tipoReporte) {
		super(namedQuery);
		this.fecha_fin = fecha;
		//this.id_propietario = idProp;
		this.tipo_reporte = tipoReporte;
	}

	@Override
	protected void addParameters(Query query) {
		query.setParameter("p_fecha_reporte", fecha_fin);
		//query.setParameter("", id_propietario);
		query.setParameter("p_tipo_reporte", tipo_reporte);
		
	}
	
	
	
}
