package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AutorizacionesConstantes.TipoCadenasRegimenMoral;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAccionistasPld;

public class ConsultaAccionistasPldSqlFilter  extends SqlFilter{

	private Long idProsOper;
	private String cadenaTiposRegimen;
	
	public ConsultaAccionistasPldSqlFilter() {

	}

	public ConsultaAccionistasPldSqlFilter(Long idProsOper,
			String cadenaTiposRegimen) {
		super();
		this.idProsOper = idProsOper;
		this.cadenaTiposRegimen = cadenaTiposRegimen;
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAccionistasPld.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" f.id_persona  ");
		stringSqlQuery.append(" ,'Nombre: ('||f.nombre||' '||nvl(f.paterno,'')||' '||nvl(f.materno,'')||') RFC: ('||f.rfc||') PORCENTAJE:  ('||nvl(pa.participacion_porcentaje,'')||')'||' TIPO PROPIETARIO: ('||nvl(paaa.descripcion,'')||')' DATOS_ACCIONISTAS ");
		stringSqlQuery.append(" ,paaa.descripcion tipo_propietario_real ");
		stringSqlQuery.append(" ,pa.participacion_porcentaje ");
		stringSqlQuery.append(" from prospecto p  ");
		stringSqlQuery.append(" inner join fmatf_t_prospectos_accionistas pa on p.id_accesorio = pa.id_pros_accionista  ");
		stringSqlQuery.append(" left join fmatf_t_regimen_accionista paaa on paaa.id_regimen_accionista = pa.id_regimen_accionista ");
		stringSqlQuery.append(" inner join fisicas f on p.id_persona = f.id_persona ");
		stringSqlQuery.append(" where p.id_pros_oper = "+idProsOper+" ");
		stringSqlQuery.append(" and p.tipo_accesorio = 23 ");
		stringSqlQuery.append(" and p.id_rol = 11 ");
		if(!TipoCadenasRegimenMoral.FULL_LOTE.getDescripcion().equals(cadenaTiposRegimen)){
			stringSqlQuery.append(" and pa.id_regimen_accionista in ( "+cadenaTiposRegimen+" ) ");
		}
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}

}
