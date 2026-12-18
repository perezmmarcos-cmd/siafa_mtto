package finanmadrid.persistencia.filters.seguridad;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class SubMenuHqlFilter extends HqlFilter {

	private Long idUsuario;
	private Long idPantalla;
	
	

	public SubMenuHqlFilter(Long idUsuario, Long idPantalla) {
		this.idPantalla = idPantalla;
		this.idUsuario = idUsuario;
	}


	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.beans.menu.OpcionesMenuBean(cod.idDash,cod.link,cod.descripcion)");
//		stringHqlQuery.append("select co ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		
		
		
		
		
//		stringHqlQuery.append("from CatOpcionesDash as cod ");
//		stringHqlQuery.append("where cod.idDash in ( ");
			stringHqlQuery.append("select co.id.cveObjeto ");
			stringHqlQuery.append("from CatObjetos as co ");
			stringHqlQuery.append("inner join co.id.catPantallas as ptl ");
			stringHqlQuery.append("inner join co.relPerfilObjetoses as rpo ");
			stringHqlQuery.append("inner join rpo.id.catPerfiles as cp ");
			stringHqlQuery.append("inner join cp.relUsuarioPerfileses as rup ");
			stringHqlQuery.append("inner join rup.id.catUsuarios as cu ");
			stringHqlQuery.append("left join ( ");
				stringHqlQuery.append(" select cp.id.cvePantalla ");
				stringHqlQuery.append(" from CatPantallas as cp ");
				stringHqlQuery.append(" where cp.cvePantallaAnt = :idPantalla ");
			stringHqlQuery.append(") on  ");
			stringHqlQuery.append("where ptl.id.cvePantalla = :idPantalla and cu.idUsuario = :idUsuario ");
			stringHqlQuery.append("group by cu.idUsuario, ptl.id.cvePantalla, co.id.cveObjeto ");
//		stringHqlQuery.append(") ");

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idPantalla", idPantalla);
		query.setParameter("idUsuario", idUsuario);
	}
}
