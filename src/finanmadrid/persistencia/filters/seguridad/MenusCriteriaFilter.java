package finanmadrid.persistencia.filters.seguridad;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.CatObjetos;

/**
 * 
 * 
 * @author amarroqu
 */
public final class MenusCriteriaFilter extends CriteriaFilter {

	private Long idUsuario;
	private Long idPantalla;
	
	

	public MenusCriteriaFilter(Long idUsuario, Long idPantalla) {
		super(CatObjetos.class,"co");
		this.idPantalla = idPantalla;
		this.idUsuario = idUsuario;
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("relPerfilObjetoses", "rpo");
		dc.createAlias("rpo.id.catPerfiles", "cp");
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addProjectionUniqueResult(DetachedCriteria dc) {}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if(idUsuario != null && idPantalla != null) {
			dc.add(Restrictions.eq("co.catPantallas", idPantalla));
		}
	}


}
