package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;

public class DatosProspectoDomicilioSqlFilter  extends SqlFilter{
	private Long idProsOper; 
	
	public DatosProspectoDomicilioSqlFilter(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}

	public DatosProspectoDomicilioSqlFilter() {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosOperacionDomicilio.class);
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
		stringSqlQuery.append(" pro.id_pros_oper ");
		stringSqlQuery.append(" ,null id_oper ");
		stringSqlQuery.append(" ,pro.rfc ");
		stringSqlQuery.append(" ,cas.descripcion as estatus_operacion ");
		stringSqlQuery.append(" ,do.calle ");
		stringSqlQuery.append(" ,do.numero_ext ");
		stringSqlQuery.append(" ,do.numero_int ");
		stringSqlQuery.append(" ,CASE WHEN c.asenta IS NOT NULL  ");
		stringSqlQuery.append(" THEN c.asenta ");
		stringSqlQuery.append(" ELSE do.colonia ");
		stringSqlQuery.append(" END colonia ");
		stringSqlQuery.append(" ,cae.descripcion as estado ");
		stringSqlQuery.append(" ,cac.descripcion as ciudad ");
		stringSqlQuery.append(" ,do.cp ");
		stringSqlQuery.append(" ,do.id_tipos_domicilios ");
		stringSqlQuery.append(" ,c.id_asenta_cpcons ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from  prospecto_operaciones pro  ");
		stringSqlQuery.append(" inner join cat_status_operacion cas on pro.cve_status = cas.cve_status ");
		stringSqlQuery.append(" inner join prospecto p on pro.id_pros_oper = p.id_pros_oper and p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 1 ");
		stringSqlQuery.append(" inner join domicilios do on p.id_accesorio = do.id_domicilio ");
		stringSqlQuery.append(" inner join cat_estados  cae on do.cve_estado = cae.cve_estado ");
		stringSqlQuery.append(" inner join cat_ciudades cac on do.cve_ciudad = cac.cve_ciudad ");
		stringSqlQuery.append(" left join cp c on c.id_cp = fmatf_f_es_numerico(do.colonia) ");
		stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+" ");
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	
}
