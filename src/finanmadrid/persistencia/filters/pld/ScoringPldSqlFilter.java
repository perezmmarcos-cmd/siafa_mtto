package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlScoringPld;

public class ScoringPldSqlFilter extends SqlFilter {
	public enum TipoProceso{FISICO,MORAL};
	private TipoProceso process;
	private Long 		idProsOper;

	public ScoringPldSqlFilter(Long idProsOper){
		this.idProsOper =idProsOper;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlScoringPld.class);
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
		switch(process)
		{
		case FISICO:
			stringSqlQuery.append(" select  ");
			stringSqlQuery.append(" pro.id_pros_oper ");
			stringSqlQuery.append(" ,(case    ");
			stringSqlQuery.append(" when  (TRUNC(  ((SYSDATE - to_date(fi.fecha_nacimiento,'DD/MM/RRRR')) / 365.25)) between 0 and 20) then  10      ");
			stringSqlQuery.append(" when  (TRUNC(  ((SYSDATE - to_date(fi.fecha_nacimiento,'DD/MM/RRRR')) / 365.25)) between 21 and 30)then 5 ");
			stringSqlQuery.append(" when  (TRUNC(  ((SYSDATE - to_date(fi.fecha_nacimiento,'DD/MM/RRRR')) / 365.25)) >= 31) then 1  ");
			stringSqlQuery.append(" else 1 ");
			stringSqlQuery.append(" end   )*(0.1)                					peso_Edad ");
			stringSqlQuery.append(" ,(pld.peso_scoring_pld_localidad)*(0.15)     as peso_Localidad ");
			stringSqlQuery.append(" ,(catp.peso_scoring_pld_profesiones)*(0.15)  as peso_Ocupacion ");
			stringSqlQuery.append(" ,(catn.peso_scoring_pld_nacionalidad)*(0.05) as peso_Nacionalidad ");
			stringSqlQuery.append(" ,(pld.peso_scoring_pld_actividad)*(0.30)     as peso_Actividad ");
			stringSqlQuery.append(" ,(case    ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 1 and 100000.00 then  1      ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 100000.01 and 150000.00then 3 ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 150000.01 and 250000.00 then 5      ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 250000.01 and 450000.00then 8 ");
			stringSqlQuery.append(" when  co.valor_vehiculo > 450000.01 then 10  ");
			stringSqlQuery.append(" else 100 ");
			stringSqlQuery.append(" end    )*(0.25)                       peso_Vehiculo  ");
		break;
		case MORAL:
			stringSqlQuery.append(" select ");
			stringSqlQuery.append(" pro.id_pros_oper ");
			stringSqlQuery.append(" ,null 										peso_Ocupacion  ");
			stringSqlQuery.append(" ,(case    ");
			stringSqlQuery.append(" when  (TRUNC(  ((SYSDATE - to_date(ESCR.fecha_escritura_publica,'DD/MM/RRRR')) / 365.25)) between 0 and 5) then  10      ");
			stringSqlQuery.append(" when  (TRUNC(  ((SYSDATE - to_date(ESCR.fecha_escritura_publica,'DD/MM/RRRR')) / 365.25)) between 6 and 15)then 5 ");
			stringSqlQuery.append(" when  (TRUNC(  ((SYSDATE - to_date(ESCR.fecha_escritura_publica,'DD/MM/RRRR')) / 365.25)) >= 16) then 1  ");
			stringSqlQuery.append(" else 1 ");
			stringSqlQuery.append(" end )*(0.05) 								 peso_Edad   ");
			stringSqlQuery.append(" ,(pld.peso_scoring_pld_localidad)*(0.20)  as peso_Localidad ");
			stringSqlQuery.append(" ,(1)*(0.05)                                  peso_Nacionalidad ");
			stringSqlQuery.append(" ,(pld.peso_scoring_pld_actividad)*(0.60)  as peso_Actividad ");
			stringSqlQuery.append(" ,(case    ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 1 and 100000.00 then  1      ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 100000.01 and 150000.00then 3 ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 150000.01 and 250000.00 then 5      ");
			stringSqlQuery.append(" when  co.valor_vehiculo between 250000.01 and 450000.00 then 8 ");
			stringSqlQuery.append(" when  co.valor_vehiculo > 450000.01 then 10  ");
			stringSqlQuery.append(" else 100 ");
			stringSqlQuery.append(" end )*(0.10)                     		 as	peso_Vehiculo  ");
		break;
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		switch(process)
		{
		case FISICO:
			stringSqlQuery.append(" from prospecto pro ");
			stringSqlQuery.append(" inner join prospectos_fisicos prof on pro.id_accesorio = prof.id_pros_fisico and pro.id_rol = 1 and pro.status_activo = 'S' and pro.tipo_accesorio = 4 ");
			stringSqlQuery.append(" inner join cat_profesiones catp on prof.cve_profesion = catp.cve_profesion ");
			stringSqlQuery.append(" inner join cat_nacionalidades catn on prof.cve_nacionalidad = catn.cve_nacionalidad ");
			stringSqlQuery.append(" inner join fisicas fi on pro.id_persona = fi.id_persona  ");
			stringSqlQuery.append(" inner join fmatf_t_pld pld on pro.id_pros_oper = pld.id_pros_oper ");
			stringSqlQuery.append(" inner join fmatf_t_cat_actividad_eco_cnbv cata on pld.clave_actividad = cata.clave_actividad ");
			stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on pro.id_pros_oper = vw.id_pros_oper ");
			stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
			stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+" ");
			break;
		case MORAL:
			stringSqlQuery.append(" from prospecto pro ");
			stringSqlQuery.append(" inner join prospectos_morales prom on pro.id_accesorio = prom.id_pros_moral and pro.id_rol = 1 and pro.status_activo = 'S' and pro.tipo_accesorio = 9 ");
			stringSqlQuery.append(" inner join morales mo on pro.id_persona = mo.id_persona  ");
			stringSqlQuery.append(" inner join fmatf_t_pld pld on pro.id_pros_oper = pld.id_pros_oper ");
			stringSqlQuery.append(" inner join fmatf_t_cat_actividad_eco_cnbv cata on pld.clave_actividad = cata.clave_actividad ");
			stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on pro.id_pros_oper = vw.id_pros_oper ");
			stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
			stringSqlQuery.append(" inner join ");
			stringSqlQuery.append(" ( ");
			stringSqlQuery.append(" select  ");
			stringSqlQuery.append(" pro.id_pros_oper ");
			stringSqlQuery.append(" ,to_date(inf.fecha_escritura_publica,'DD/MM/RRRR') as fecha_escritura_publica ");
			stringSqlQuery.append(" from prospecto pro ");
			stringSqlQuery.append(" inner join inf_juridica inf on pro.id_accesorio = inf.id_inf_juridica and pro.id_rol = 1 and pro.status_activo = 'S' and pro.tipo_accesorio = 12 ");
			stringSqlQuery.append(" )ESCR on pro.id_pros_oper = ESCR.id_pros_oper ");
			stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+" ");
			break;
		}
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public TipoProceso getProcess() {
		return process;
	}

	public void setProcess(TipoProceso process) {
		this.process = process;
	}

	
	
}
