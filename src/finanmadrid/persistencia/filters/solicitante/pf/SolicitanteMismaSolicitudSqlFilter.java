package finanmadrid.persistencia.filters.solicitante.pf;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Valida si la persona con RFC dado, ya fue registrada en la solicitud
 * 
 * @author AMARROQUIN
 *
 */
public class SolicitanteMismaSolicitudSqlFilter extends SqlFilter {
	
	private static Long[] ROLES = {Rol.TITULAR.getIdLong(),Rol.AVAL.getIdLong()};
	private static Long[] ACCESORIOS_PF = {TipoAccesorio.DOMICILIO.getIdLong(),TipoAccesorio.TELEFONO.getIdLong(),TipoAccesorio.PROSPECTO_FISICO.getIdLong()};
	private static Long[] ACCESORIOS_PM = {TipoAccesorio.DOMICILIO.getIdLong(),TipoAccesorio.TELEFONO.getIdLong(),TipoAccesorio.PROSPECTOS_MORALES.getIdLong(),TipoAccesorio.INFORMACION_JURIDICA_MORAL.getIdLong()};
	
	private Long idProsOper;
	private Long idPersona; 
	private Long tipoPersona;
	private String rfc;
	
	
	public SolicitanteMismaSolicitudSqlFilter(Long idProsOper, Long idPersona, Long tipoPersona, String rfc) {
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.rfc = rfc;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select distinct(per.id_persona) id_persona ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if (TipoPersona.MORAL.getId().equals(tipoPersona)){
			stringSqlQuery.append("from morales per ");
		}
		if (TipoPersona.FISICA.getId().equals(tipoPersona)){
			stringSqlQuery.append("from fisicas per ");
		}
		
		stringSqlQuery.append("inner join prospecto pros on pros.id_persona = per.id_persona ");
		if (TipoPersona.MORAL.getId().equals(tipoPersona)) {
			stringSqlQuery.append("and pros.tipo_accesorio in (:accesorioPm) ");
		} 
		if (TipoPersona.FISICA.getId().equals(tipoPersona)) {
			stringSqlQuery.append("and pros.tipo_accesorio in (:accesorioPf) ");
		}
		stringSqlQuery.append("and pros.id_rol in (:roles) ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where ");
		stringSqlQuery.append("pros.tipo_persona = :tipoPersona ");
		stringSqlQuery.append("and per.rfc = :rfc ");
		stringSqlQuery.append("and pros.id_pros_oper = :idProsOper ");
		if (idPersona != null && !idPersona.equals(0L)){
			stringSqlQuery.append("and per.id_persona <> :idPersona ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (TipoPersona.MORAL.getId().equals(tipoPersona)){
			query.setParameterList("accesorioPm", ACCESORIOS_PM);
		} else if (TipoPersona.FISICA.getId().equals(tipoPersona)) {
			query.setParameterList("accesorioPf", ACCESORIOS_PF);	
		}
		query.setParameterList("roles", ROLES);
		query.setParameter("tipoPersona", tipoPersona);
		query.setParameter("rfc", rfc);
		query.setParameter("idProsOper", idProsOper);
		if (idPersona != null && !idPersona.equals(0L)){
			query.setParameter("idPersona", idPersona);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
			
	}

	@Override
	protected void addEntidad(SQLQuery query) {
	}
	
}