package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReferenciasPersonalesDato;

public class ReferenciasPersonalesSqlFilter extends SqlFilter {
	private Long   idProsOper;
	private String tipoReferencia;
	
	public ReferenciasPersonalesSqlFilter() {
		
	}
	
	public ReferenciasPersonalesSqlFilter(Long idProsOper, String tipoReferencia) {
		super();
		this.idProsOper = idProsOper;
		this.tipoReferencia = tipoReferencia;
	}

	public ReferenciasPersonalesSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" rownum identificador ");
		stringSqlQuery.append(" ,o.id_pros_oper ");
		stringSqlQuery.append(" ,o.numero_contrato ");
		stringSqlQuery.append(" ,REFE.nommbre_completo ");
		stringSqlQuery.append(" ,TELE.telefono ");
		stringSqlQuery.append(" ,DOMI.domicilio||''||DOMI.colonia domicilio ");
		stringSqlQuery.append(" ,REFE.id_accesorio ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vww on o.id_pros_oper = vww.id_pros_oper ");
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_persona ");
		stringSqlQuery.append(" ,pp.id_pros_oper ");
		stringSqlQuery.append(" ,refe.nombre||' '||nvl(refe.paterno,'')||' '||nvl(refe.materno,'') nommbre_completo  ");
		stringSqlQuery.append(" ,pp.id_accesorio ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join REF_PERSONALES refe on pp.ID_ACCESORIO = refe.ID_REF_PERSONALES ");
		if("COBRANZA".equals(tipoReferencia)){
			stringSqlQuery.append(" where pp.TIPO_ACCESORIO = 22 and pp.id_rol = 1 and pp.STATUS_ACTIVO = 'S' and pp.id_pros_oper = "+idProsOper+" ");
		}else if("PERSONALES".equals(tipoReferencia)){
			stringSqlQuery.append(" where pp.TIPO_ACCESORIO = 17 and pp.id_rol = 1 and pp.STATUS_ACTIVO = 'S' and pp.id_pros_oper = "+idProsOper+" ");
		}
		
		stringSqlQuery.append(" )REFE on o.id_pros_oper = REFE.id_pros_oper ");
		
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,nvl(tele.lada,'')||' '||tele.telefono||' '||nvl(tele.extension,'') telefono ");
		stringSqlQuery.append(" ,pp.id_persona ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join telefonos tele on pp.ID_ACCESORIO = tele.id_telefono ");
		
		
		if("COBRANZA".equals(tipoReferencia)){
			stringSqlQuery.append(" where pp.TIPO_ACCESORIO = 2 and pp.id_rol = 10 and pp.STATUS_ACTIVO = 'S' and pp.id_pros_oper = "+idProsOper+" ");
		}else if("PERSONALES".equals(tipoReferencia)){
			stringSqlQuery.append(" where pp.TIPO_ACCESORIO = 2 and pp.id_rol = 9 and pp.STATUS_ACTIVO = 'S' and pp.id_pros_oper = "+idProsOper+" ");
		}
		
		stringSqlQuery.append(" )TELE on o.id_pros_oper = REFE.id_pros_oper and REFE.id_accesorio = TELE.id_persona ");
		
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pp.id_pros_oper ");
		stringSqlQuery.append(" ,pp.id_persona ");
		stringSqlQuery.append(" ,domi.calle||' '||domi.numero_ext||' '||domi.numero_int||' '||ciu.descripcion||' '||esta.descripcion domicilio ");
		stringSqlQuery.append(" ,CASE WHEN cp.asenta IS NOT NULL THEN cp.asenta ELSE domi.colonia END colonia ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join domicilios domi on pp.ID_ACCESORIO = domi.id_domicilio ");
		stringSqlQuery.append(" left join fmatf_t_cat_Tipos_Domicilios catdo on  domi.id_tipos_domicilios = catdo.id_tipos_domicilios ");
		stringSqlQuery.append(" inner join cat_tipos_calle calle on domi.cve_tipo_calle = calle.cve_tipo_calle ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on domi.cve_ciudad = ciu.cve_ciudad  ");
		stringSqlQuery.append(" inner join cat_estados esta  on domi.cve_estado = esta.cve_estado ");
		stringSqlQuery.append(" LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(domi.colonia) ");
		
		if("COBRANZA".equals(tipoReferencia)){
			stringSqlQuery.append(" where pp.TIPO_ACCESORIO = 1 and pp.id_rol = 10 and pp.STATUS_ACTIVO = 'S' and pp.id_pros_oper = "+idProsOper+" ");
		}else if("PERSONALES".equals(tipoReferencia)){
			stringSqlQuery.append(" where pp.TIPO_ACCESORIO = 1 and pp.id_rol = 9 and pp.STATUS_ACTIVO = 'S' and pp.id_pros_oper = "+idProsOper+" ");
		}
		
		
		stringSqlQuery.append(" )DOMI on o.id_pros_oper = REFE.id_pros_oper and REFE.id_accesorio = DOMI.id_persona ");
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReferenciasPersonalesDato.class);
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	


}



