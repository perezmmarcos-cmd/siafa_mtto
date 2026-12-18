package finanmadrid.persistencia.filters;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;

import finanmadrid.comun.dominio.catalogos.StringUtils;

/**
 * Esquema para la construccion de Filtros de consulta. Utilizando DetachedCriteria 
 * 
 * @author amarroqu
 */
public abstract class CriteriaFilter extends Filter {

	private Class<?> clase;
	private String  aliasClase;
	
	public CriteriaFilter() {
		super();
	}
	
	public CriteriaFilter(Class<?> clase) {
		super();
		this.clase = clase;
	}

	public CriteriaFilter(Class<?> clase, String aliasClase) {
		super();
		this.clase = clase;
		this.aliasClase = aliasClase;
	}

	/**
	 * Metodo principal que construye el universo inicial de la consulta y su proyección. 
	 * 
	 * @return
	 */
	public DetachedCriteria construirCriteriaQuery() {
		DetachedCriteria dc = null;
		if (StringUtils.isNotEmpty(aliasClase)){
			dc = DetachedCriteria.forClass(clase,aliasClase);
		} else {
			dc = DetachedCriteria.forClass(clase);
		}
		addProjection(dc);
		addRequiredRestrictions(dc);
		addOptionalRestrictions(dc);
		addOrder(dc);
		return dc;
	}
	
	public DetachedCriteria construirUniqueResultCriteriaQuery() {
		DetachedCriteria dc = null;
		if (StringUtils.isNotEmpty(aliasClase)){
			dc = DetachedCriteria.forClass(clase,aliasClase);
		} else {
			dc = DetachedCriteria.forClass(clase);
		}
		addProjectionUniqueResult(dc);
		addRequiredRestrictions(dc);
		addOptionalRestrictions(dc);
		return dc;
	}
	
	protected void addProjectionUniqueResult(DetachedCriteria dc) {
		switch (getUniqueOperation().getOperacion()) {
		case SUM:
			dc.setProjection(Projections.sum(getUniqueOperation().getProperty()));
			break;
		case COUNT:
			if (!StringUtils.isEmpty(getUniqueOperation().getProperty())){
				dc.setProjection(Projections.count(getUniqueOperation().getProperty()));
			}else{
				dc.setProjection(Projections.rowCount());
			}
			break;	
		case AVERAGE:
			dc.setProjection(Projections.avg(getUniqueOperation().getProperty()));
			break;	
		case SINGLE_PROJECTION:
		case SINGLE:
			addProjection(dc);
			break;	
		case MIN:
			dc.setProjection(Projections.min(getUniqueOperation().getProperty()));
			break;
		case MAX:
			dc.setProjection(Projections.max(getUniqueOperation().getProperty()));
			break;
		}
	}
	
	/**
	 * Proyección del criteria, define el tipo de lista que va a regresar el CriteriaFilter.
	 * 
	 * @param dc
	 */
	protected abstract void addProjection(DetachedCriteria dc);
	
	/**
	 * Restriccion(es) requerida(s) de la consulta. Una ves fijada la(s) restriccion(es) no podrá cambiar.
	 * 
	 * @param dc
	 */
	protected abstract void addRequiredRestrictions(DetachedCriteria dc);

	/**
	 * Restricion(es) opcionales de la consulta. Utilizada para filtrar en tiempo de ejecucion el resultado.
	 * @param dc
	 */
	protected abstract void addOptionalRestrictions(DetachedCriteria dc);
	
	/**
	 * 
	 * @param dc
	 */
	public final void addOrder(DetachedCriteria dc){
		if (getSortField() != null && getSortDirection() != null){
			if (SortDirection.ASCENDENTE.equals(getSortDirection())){
				dc.addOrder(Order.asc(getSortField()));	
			}else if (SortDirection.DESCENDENTE.equals(getSortDirection())){
				dc.addOrder(Order.desc(getSortField()));
			}
			
		}
	}

	
	
	protected Class<?> getClase() {
		return clase;
	}

	/**
	 * Indisplensable asignar valor a este atributo en el constructor del CriteriaFilter 
	 * 
	 * @param clase
	 */
	protected void setClase(Class<?> clase) {
		this.clase = clase;
	}

	/**
	 * Indisplensable asignar valor a este atributo en el constructor del CriteriaFilter 
	 * 
	 * @param clase
	 */
	protected void setClase(Class<?> clase, String  aliasClase) {
		this.clase = clase;
		this.aliasClase = aliasClase;
	}
}
