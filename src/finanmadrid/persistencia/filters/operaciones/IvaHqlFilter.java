package finanmadrid.persistencia.filters.operaciones;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author MCHAVEZ
 * 
 * @author amarroquin - Mantenimiento 20181219
 */

public class IvaHqlFilter extends HqlFilter{

	private Long cveIva;
	private Date fecha;
	private Long idTipoCartera;
	
	public IvaHqlFilter() {
		super();
	}
	
	public IvaHqlFilter(Date fecha) {
		super();
		this.fecha = fecha;
	}

	public IvaHqlFilter(Long cveIva, Date fecha) {
		super();
		this.cveIva = cveIva;
		this.fecha = fecha;
	}
	
	public IvaHqlFilter(Date fecha, Long idTipoCartera) {
		super();
		this.fecha = fecha;
		this.idTipoCartera = idTipoCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select distinct ci ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatIvaHistorico as cih ");
		stringHqlQuery.append("left join cih.catIva as ci ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		String sql = "where ";
		if (fecha != null) {
			stringHqlQuery.append(sql +" trunc(:fecha) between cih.fechaInicio and cih.fechaFin ");
			sql = "and ";
		}
		if (cveIva != null) {
			stringHqlQuery.append(sql +" ci.cveIva = :cveIva ");
			sql = "and ";
		}
		
		if (idTipoCartera != null) {
			stringHqlQuery.append(sql +" (cih.fmatfTCatTiposCartera.idTipoCartera = :idTipoCartera or cih.fmatfTCatTiposCartera.idTipoCartera is null)");
			sql = "and ";
		}
		
		
		
	}
	
	@Override	
	protected void addOptionalParameters(Query query) {
		if (fecha != null) {
			query.setParameter("fecha", fecha);
		}
		if (cveIva != null) {
			query.setParameter("cveIva", cveIva);
		}
		
		if (idTipoCartera != null) {
			query.setParameter("idTipoCartera", idTipoCartera);
		}
	}
}
