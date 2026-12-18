package finanmadrid.persistencia.filters.solicitante.pf;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.RefPersonales;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ParentescoPFSqlFilter extends SqlFilter {
	
	public enum Proyeccion {
		PARENTESCO,REF_PERSONAL;
	}
	
	private Long idProsOper;
	private Rol rol;
	private Long idPersona;
	private Proyeccion proyeccion;
	
	
	public ParentescoPFSqlFilter(Long idProsOper, Rol rol, Long idPersona,Proyeccion proyeccion) {
		super();
		this.idProsOper = idProsOper;
		this.rol = rol;
		this.idPersona = idPersona;
		this.proyeccion = proyeccion;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		switch (proyeccion) {
			case PARENTESCO:
				stringSqlQuery.append("select rp.cve_parentesco ");
			break;
			case REF_PERSONAL:
				stringSqlQuery.append("select rp.* ");
			break;
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ref_personales rp ");
	    stringSqlQuery.append("inner join prospecto p on rp.id_ref_personales = p.id_accesorio and p.id_rol = :idRol and p.tipo_accesorio = :tipoAccesorio "); 
	    stringSqlQuery.append("where p.id_pros_oper = :idProsOper and p.id_persona = :idPersona ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("tipoAccesorio", TipoAccesorio.REFERENCIA_PERSONAL.getIdLong());
		query.setParameter("idProsOper", idProsOper);
		query.setParameter("idRol", rol.getIdLong());
		query.setParameter("idPersona", idPersona);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		if (Proyeccion.REF_PERSONAL.equals(proyeccion)) {
			query.addEntity(RefPersonales.class);			
		}
	}
	
}
