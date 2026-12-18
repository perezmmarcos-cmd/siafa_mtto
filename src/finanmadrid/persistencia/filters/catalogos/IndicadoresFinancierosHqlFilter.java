package finanmadrid.persistencia.filters.catalogos;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class IndicadoresFinancierosHqlFilter extends HqlFilter {

	
	private Long idIndicador;
	private Date fechaCotizacion;
	
	
	public IndicadoresFinancierosHqlFilter(Long idIndicador) {
		super();
		this.idIndicador = idIndicador;
	}
	
	public IndicadoresFinancierosHqlFilter(Date fechaCotizacion) {
		super();
		this.fechaCotizacion = fechaCotizacion;
	}

	public IndicadoresFinancierosHqlFilter(Long idIndicador,Date fechaCotizacion) {
		super();
		this.idIndicador = idIndicador;
		this.fechaCotizacion = fechaCotizacion;
	}

	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.persistencia.pojo.SqlIndicadorFinancieroCotizacion( ");
		stringHqlQuery.append(" mvc.idMcv ");
		stringHqlQuery.append(", if.idIndicador ");
		stringHqlQuery.append(", if.nombre ");
		stringHqlQuery.append(", mvc.valor ");
		stringHqlQuery.append(", mvc.fechaCotizacion ");
		stringHqlQuery.append(", cu.usuario ");
		stringHqlQuery.append(" ) ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from FmatfTMercadoCambiVal mvc ");
		stringHqlQuery.append("inner join mvc.fmatfTIndicadoresFinanci if ");
		stringHqlQuery.append("inner join mvc.catUsuarios cu ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		String aux ="where ";
		if (fechaCotizacion != null) {
			stringHqlQuery.append(aux +"trunc(mvc.fechaCotizacion) = trunc(:fechaCotizacion) ");
			aux ="and ";
		}
		if (idIndicador != null) {
			stringHqlQuery.append(aux +"if.idIndicador = :idIndicador ");
			aux ="and ";
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (fechaCotizacion != null) {
			query.setParameter("fechaCotizacion", fechaCotizacion);
		}
		if (idIndicador != null) {
			query.setParameter("idIndicador", idIndicador);
		}
	}

}
