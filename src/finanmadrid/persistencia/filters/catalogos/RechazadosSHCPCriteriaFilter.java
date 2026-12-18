package finanmadrid.persistencia.filters.catalogos;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;

/**
 * 
 * 
 * @author amarroqu
 */
public final class RechazadosSHCPCriteriaFilter extends CriteriaFilter {
	
	private String rfc;
	private String nombre;
	
	
	public RechazadosSHCPCriteriaFilter(String rfc, String nombre) {
		super(RechazadosHacienda.class,"rh");
		this.rfc = rfc;
		this.nombre = nombre;
	}


	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("rh.catStatusUsuario", "csu");
		dc.add(Restrictions.eq("csu.cveStatusUsuario", 1L));
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (Str.tieneValor(rfc)){
			dc.add(Restrictions.ilike("rh.rfc", "%"+rfc+"%"));
		}
		if (Str.tieneValor(nombre)){
			dc.add(Restrictions.ilike("rh.nombre", "%"+nombre+"%"));
		}
	}
	
}
