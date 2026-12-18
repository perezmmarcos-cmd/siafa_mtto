package finanmadrid.persistencia.filters.autorizaciones.domicilios;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;


/**
 * 
 * @author flagunas
 *
 */
public class ConsultaDomiciliosSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long idRol;
	private String tipoDomicilio;
	private Long idPersona;
	private Long tipoPersona;

	public ConsultaDomiciliosSqlFilter(Long idProsOper, Long idRol, final Long idPersona, Long tipoPersona){
		super();
		this.idProsOper = idProsOper;
		this.idRol = idRol;
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
	}
	
	public ConsultaDomiciliosSqlFilter(Long idProsOper, Long idRol, String tipoDomicilio, final Long idPersona, Long tipoPersona){
		super();
		this.idProsOper = idProsOper;
		this.idRol = idRol;
		this.tipoDomicilio = tipoDomicilio;
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
	}

	
	protected void addCountProjection(StringBuilder stringSqlQuery) {}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select xy.id_pros_oper as ID_PROS_OPER, ");
		stringSqlQuery.append(" xy.id_accesorio as ID_DOMICILIO, ");
		stringSqlQuery.append(" xy.id_accesorio as ID_DOMICILIO_OBJ, ");
		stringSqlQuery.append(" c.id_cp as ID_CP, ");
		stringSqlQuery.append(" xy.status_activo as TIPO_DOMICILIO ");	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from domicilios d ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select * from prospecto p ");
		stringSqlQuery.append(" where tipo_Accesorio = 1 ");
		if(this.tipoDomicilio != null){
			stringSqlQuery.append(" and status_activo = :tipoDomicilio ");
		}
		stringSqlQuery.append(" and tipo_persona = :tipoPersona ");
		stringSqlQuery.append(" and id_persona = :idPersona ");
		stringSqlQuery.append(" and id_pros_oper = :idProsOper ");
		stringSqlQuery.append(" and id_rol = :idRol ");
		stringSqlQuery.append(" )xy on d.id_domicilio = xy.id_accesorio ");
		stringSqlQuery.append(" left join cp c on c.cp = d.cp and c.id_cp = FMATF_F_ES_NUMERICO(d.colonia) ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		query.setParameter("tipoPersona", tipoPersona);
		query.setParameter("idPersona", idPersona);
		query.setParameter("idRol", idRol);
		if(this.tipoDomicilio != null){
			query.setParameter("tipoDomicilio", tipoDomicilio);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaDomicilios.class);		
	}

}
