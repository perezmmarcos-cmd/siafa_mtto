package finanmadrid.persistencia.filters.usuarios;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

/**
 * Regresa un objecto DatosPerNivel correspondiente al catalogo ingresado el en contrusctor del filtro.
 * 
 * @author amarroqu
 */
public final class UsuarioNivelCriteriaFilter extends CriteriaFilter {

	private Long idUsuario;
	
	public UsuarioNivelCriteriaFilter(Long idUsuario) {
		super(DatosPerNiveles.class,"dpn");
		this.idUsuario = idUsuario;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addProjectionUniqueResult(DetachedCriteria dc) {
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("dpn.relUsuarioNivels", "run");
		dc.createAlias("run.catUsuarios","cu");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (idUsuario != null) {
			dc.add(Restrictions.eq("cu.idUsuario", idUsuario));
		}
	}
	

}
