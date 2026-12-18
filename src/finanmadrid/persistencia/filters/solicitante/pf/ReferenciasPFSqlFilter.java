package finanmadrid.persistencia.filters.solicitante.pf;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRefPersonales;


public class ReferenciasPFSqlFilter extends SqlFilter {
	private Long idProsOper;
	
	public ReferenciasPFSqlFilter(Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cd.id_pros_oper as ID_PROS_OPER, ");
		stringSqlQuery.append("cd.id_persona as ID_PERSONA, ");
        stringSqlQuery.append("d.id_domicilio as ID_DOMICILIO, ");
        stringSqlQuery.append("t.id_telefono as ID_TELEFONO, ");
        stringSqlQuery.append("rp.id_ref_personales as ID_REF_PERSONALES, ");
        stringSqlQuery.append("xcp.id_cp as ID_CP ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from( ");
			stringSqlQuery.append("select p.id_pros_oper, p.id_persona, ");
			stringSqlQuery.append("max(decode(p.tipo_accesorio, 1, p.id_accesorio, null)) domicilio, ");
			stringSqlQuery.append("max(decode(p.tipo_accesorio, 2, p.id_accesorio, null)) telefono ");
			stringSqlQuery.append("from prospecto p ");
			stringSqlQuery.append("inner join ( ");
				stringSqlQuery.append("select p.id_accesorio ");
				stringSqlQuery.append("from prospecto p ");
				stringSqlQuery.append("where p.TIPO_ACCESORIO = :tipoAccesorio ");
				stringSqlQuery.append("and p.ID_ROL = :idRol ");
				stringSqlQuery.append("and status_activo = 'S' ");
				stringSqlQuery.append("and p.id_pros_oper = :prosOper ");
			stringSqlQuery.append(") c on c.id_accesorio = p.id_persona ");
			stringSqlQuery.append("where p.id_pros_oper = :prosOper ");
			stringSqlQuery.append("and p.tipo_accesorio in (1, 2) ");
			stringSqlQuery.append("group by p.id_pros_oper, p.id_persona ");
		stringSqlQuery.append(") cd ");
		stringSqlQuery.append("left join domicilios d on d.id_domicilio = cd.domicilio ");
		stringSqlQuery.append("left join telefonos t on t.id_telefono = cd.telefono ");
		stringSqlQuery.append("left join ref_personales rp on rp.id_ref_personales = cd.id_persona ");
		stringSqlQuery.append("left join cp xcp on xcp.cp = d.cp and xcp.id_cp = d.colonia ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idRol", Rol.TITULAR.getId());
		query.setParameter("tipoAccesorio", TipoAccesorio.REFERENCIA_PERSONAL.getIdLong());
		
		if (idProsOper != null) {
			query.setParameter("prosOper", idProsOper);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
			
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRefPersonales.class);
	}
	
}
