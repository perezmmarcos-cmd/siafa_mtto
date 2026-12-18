package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAvalFisicoMoralDatos;

public class AvalFisicoMoralDatosSqlFilter extends SqlFilter{
	private Long idProsOper;
	private Long tipoAccesorio;  
	private boolean existeAval;
	
	public AvalFisicoMoralDatosSqlFilter(Long idProsOper, Long tipoAccesorio,boolean existeAval) {
		this.idProsOper = idProsOper;
		this.tipoAccesorio = tipoAccesorio;
		this.existeAval = existeAval;
	}
	
	public AvalFisicoMoralDatosSqlFilter(Long idProsOper, boolean existeAval) {
		this.idProsOper = idProsOper;
		this.existeAval = existeAval;
	}
	

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAvalFisicoMoralDatos.class);
		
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
		
		if(isExisteAval()){
			stringSqlQuery.append("  select ");
			stringSqlQuery.append("  prot.id_pros_oper ");
			stringSqlQuery.append("  ,null nombre ");
			stringSqlQuery.append("  ,null rfc ");
			stringSqlQuery.append("  ,null calle ");
			stringSqlQuery.append("  ,null num_int ");
			stringSqlQuery.append("  ,null num_ext ");
			stringSqlQuery.append("  ,null colonia ");
			stringSqlQuery.append("  ,null codi_P ");
			stringSqlQuery.append("  ,null ciudad ");
			stringSqlQuery.append("  ,null estado ");
			stringSqlQuery.append("  ,null telefono ");
			stringSqlQuery.append("  ,min(prot.tipo_accesorio)  tipo_accesorio ");
			stringSqlQuery.append("  from prospecto prot ");
			stringSqlQuery.append("  where prot.id_pros_oper = "+getIdProsOper()+" and prot.id_rol = 2 and prot.tipo_accesorio in (4,9) and prot.status_activo = 'S' ");
			stringSqlQuery.append("  group by prot.id_pros_oper ");
		
		}
		else{
		
				if(getTipoAccesorio().equals(4L)){
					stringSqlQuery.append(" select pro.id_pros_oper,  ");
					stringSqlQuery.append(" fi.nombre || ' ' || fi.paterno || ' ' || fi.materno nombre,  ");
					stringSqlQuery.append(" fi.rfc,  ");
					stringSqlQuery.append(" DOMICLIOS.calle,  ");
					stringSqlQuery.append(" DOMICLIOS.num_int,  ");
					stringSqlQuery.append(" DOMICLIOS.num_ext,  ");
					stringSqlQuery.append(" DOMICLIOS.colonia,  ");
					stringSqlQuery.append(" DOMICLIOS.codi_P,  ");
					stringSqlQuery.append(" DOMICLIOS.ciudad,  ");
					stringSqlQuery.append(" DOMICLIOS.estado,  ");
					stringSqlQuery.append(" TELEFONOS.telefono,  ");
					stringSqlQuery.append(" pro.tipo_accesorio  ");

					stringSqlQuery.append(" from prospecto pro  ");
					stringSqlQuery.append(" inner join PROSPECTOS_FISICOS prof  on pro.id_accesorio = prof.id_pros_fisico   ");
					stringSqlQuery.append(" and pro.tipo_accesorio = 4   ");
					stringSqlQuery.append(" and pro.id_rol = 2   ");
					stringSqlQuery.append(" and pro.status_activo = 'S'  ");
					stringSqlQuery.append(" inner join fisicas fi on pro.id_persona = fi.id_persona   ");
					stringSqlQuery.append(" inner join ( ");
					stringSqlQuery.append(" select  ");
					stringSqlQuery.append(" DO.ID_DOMICILIO,  ");
					stringSqlQuery.append(" pro.id_persona,   ");
					stringSqlQuery.append(" pro.id_pros_oper,   ");
					stringSqlQuery.append(" do.calle         calle,  ");
					stringSqlQuery.append(" do.numero_int    num_int,  ");
					stringSqlQuery.append(" do.numero_ext    num_ext,  ");
					stringSqlQuery.append(" CASE WHEN cp.asenta IS NOT NULL   ");
					stringSqlQuery.append(" THEN cp.asenta  ");
					stringSqlQuery.append(" ELSE dom.colonia  ");
					stringSqlQuery.append(" END colonia,  ");
					stringSqlQuery.append(" do.cp            codi_P,  ");
					stringSqlQuery.append(" ciu.descripcion ciudad,  ");
					stringSqlQuery.append(" ces.descripcion estado ");

					stringSqlQuery.append(" from prospecto pro      ");
					stringSqlQuery.append(" inner join( ");
					stringSqlQuery.append(" select f.id_persona, P.ID_PROS_OPER, f.nombre,f.paterno,f.materno,f.rfc, 1 tp ");
					stringSqlQuery.append(" from prospecto p ");
					stringSqlQuery.append(" inner join FISICAS F on p.id_persona = F.id_persona ");
					stringSqlQuery.append(" where p.tipo_accesorio = 4 and id_rol = 2 and status_activo = 'S' ");
					stringSqlQuery.append(" union ");
					stringSqlQuery.append(" select m.id_persona, P.ID_PROS_OPER, m.razon_social,'','',m.rfc, 2 tp ");
					stringSqlQuery.append(" from prospecto p ");
					stringSqlQuery.append(" inner join MORALES M on p.id_persona = m.id_persona ");
					stringSqlQuery.append(" where p.tipo_accesorio = 9 and id_rol = 2 and status_activo = 'S' ");
					stringSqlQuery.append(" )rio on rio.ID_PROS_OPER = pro.id_pros_oper and rio.id_persona = pro.id_persona and pro.id_rol = 2 and pro.status_activo = 'S' and pro.tipo_accesorio = 1  ");
					stringSqlQuery.append(" inner join domicilios do on pro.id_accesorio = do.id_domicilio   ");
					stringSqlQuery.append(" LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio    ");
					stringSqlQuery.append(" LEFT JOIN cat_estados                 ces  ON   dom.cve_estado    =  ces.cve_estado    ");
					stringSqlQuery.append(" LEFT JOIN cat_ciudades                ciu  ON   dom.cve_ciudad    =  ciu.cve_ciudad AND   dom.cve_estado    =  ciu.cve_estado    ");
					stringSqlQuery.append(" LEFT JOIN cp                           cp  ON    cp.id_cp         =  fmatf_f_es_numerico(dom.colonia)   ");
					stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+"  ");
					stringSqlQuery.append(" ) DOMICLIOS on pro.id_pros_oper = DOMICLIOS.id_pros_oper and fi.id_persona =  DOMICLIOS.id_persona ");
					stringSqlQuery.append(" inner join (    ");
					stringSqlQuery.append(" select     ");
					stringSqlQuery.append(" pro.id_pros_oper    ");
					stringSqlQuery.append(" ,tel.lada||' '||tel.telefono TELEFONO    ");
					stringSqlQuery.append(" ,pro.id_persona  ,tel.cve_tipo_telefono   ");
					stringSqlQuery.append(" from prospecto pro    ");
					stringSqlQuery.append(" inner join prospecto_operaciones po on pro.id_pros_oper = po.id_pros_oper    ");
					stringSqlQuery.append(" inner join telefonos tel on pro.id_accesorio = tel.id_telefono    ");
					stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+" and pro.id_rol = 2 and pro.status_activo = 'S' and pro.tipo_accesorio = 2   ");
					stringSqlQuery.append(" order by tel.cve_tipo_telefono asc   ");
					stringSqlQuery.append(" ) TELEFONOS  ");
					stringSqlQuery.append(" on pro.id_pros_oper = TELEFONOS.id_pros_oper and pro.id_persona = TELEFONOS.id_persona  ");
					stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+" ");
					
				}
				else// moral 9
				{
					stringSqlQuery.append(" select pro.id_pros_oper,  ");
					stringSqlQuery.append(" mo.razon_social nombre,  ");
					stringSqlQuery.append(" mo.rfc,  ");
					stringSqlQuery.append(" DOMICLIOS.calle,  ");
					stringSqlQuery.append(" DOMICLIOS.num_int,  ");
					stringSqlQuery.append(" DOMICLIOS.num_ext,  ");
					stringSqlQuery.append(" DOMICLIOS.colonia,  ");
					stringSqlQuery.append(" DOMICLIOS.codi_P,  ");
					stringSqlQuery.append(" DOMICLIOS.ciudad,  ");
					stringSqlQuery.append(" DOMICLIOS.estado,  ");
					stringSqlQuery.append(" TELEFONOS.telefono,  ");
					stringSqlQuery.append(" pro.tipo_accesorio  ");

					stringSqlQuery.append(" from prospecto pro  ");
					stringSqlQuery.append(" inner join PROSPECTOS_MORALES prom  on pro.id_accesorio = prom.id_pros_moral   ");
					stringSqlQuery.append(" and pro.tipo_accesorio = 9   ");
					stringSqlQuery.append(" and pro.id_rol = 2   ");
					stringSqlQuery.append(" and pro.status_activo = 'S'  ");
					stringSqlQuery.append(" inner join morales mo on pro.id_persona = mo.id_persona   ");
					stringSqlQuery.append(" inner join ( ");
					stringSqlQuery.append(" select  ");
					stringSqlQuery.append(" DO.ID_DOMICILIO,  ");
					stringSqlQuery.append(" pro.id_persona,   ");
					stringSqlQuery.append(" pro.id_pros_oper,   ");
					stringSqlQuery.append(" do.calle         calle,  ");
					stringSqlQuery.append(" do.numero_int    num_int,  ");
					stringSqlQuery.append(" do.numero_ext    num_ext,  ");
					stringSqlQuery.append(" CASE WHEN cp.asenta IS NOT NULL   ");
					stringSqlQuery.append(" THEN cp.asenta  ");
					stringSqlQuery.append(" ELSE dom.colonia  ");
					stringSqlQuery.append(" END colonia,  ");
					stringSqlQuery.append(" do.cp            codi_P,  ");
					stringSqlQuery.append(" ciu.descripcion ciudad,  ");
					stringSqlQuery.append(" ces.descripcion estado ");

					stringSqlQuery.append(" from prospecto pro  ");
					stringSqlQuery.append(" inner join( ");
					stringSqlQuery.append(" select f.id_persona, P.ID_PROS_OPER, f.nombre,f.paterno,f.materno,f.rfc, 1 tp ");
					stringSqlQuery.append(" from prospecto p ");
					stringSqlQuery.append(" inner join FISICAS F on p.id_persona = F.id_persona ");
					stringSqlQuery.append(" where p.tipo_accesorio = 4 and id_rol = 2 and status_activo = 'S' ");
					stringSqlQuery.append(" union ");
					stringSqlQuery.append(" select m.id_persona, P.ID_PROS_OPER, m.razon_social,'','',m.rfc, 2 tp ");
					stringSqlQuery.append(" from prospecto p ");
					stringSqlQuery.append(" inner join MORALES M on p.id_persona = m.id_persona ");
					stringSqlQuery.append(" where p.tipo_accesorio = 9 and id_rol = 2 and status_activo = 'S' ");
					stringSqlQuery.append(" )rio on rio.ID_PROS_OPER = pro.id_pros_oper and rio.id_persona = pro.id_persona and pro.id_rol = 2 and pro.status_activo = 'S' and pro.tipo_accesorio = 1  ");
					stringSqlQuery.append(" inner join domicilios do on pro.id_accesorio = do.id_domicilio   ");
					stringSqlQuery.append(" LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio    ");
					stringSqlQuery.append(" LEFT JOIN cat_estados                 ces  ON   dom.cve_estado    =  ces.cve_estado    ");
					stringSqlQuery.append(" LEFT JOIN cat_ciudades                ciu  ON   dom.cve_ciudad    =  ciu.cve_ciudad AND   dom.cve_estado    =  ciu.cve_estado    ");
					stringSqlQuery.append(" LEFT JOIN cp                           cp  ON    cp.id_cp         =  fmatf_f_es_numerico(dom.colonia)   ");
					stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+"  ");
					stringSqlQuery.append(" ) DOMICLIOS on pro.id_pros_oper = DOMICLIOS.id_pros_oper and mo.id_persona =  DOMICLIOS.id_persona ");
					stringSqlQuery.append(" inner join (    ");
					stringSqlQuery.append(" select     ");
					stringSqlQuery.append(" pro.id_pros_oper    ");
					stringSqlQuery.append(" ,tel.lada||' '||tel.telefono TELEFONO    ");
					stringSqlQuery.append(" ,pro.id_persona  ,tel.cve_tipo_telefono   ");
					stringSqlQuery.append(" from prospecto pro    ");
					stringSqlQuery.append(" inner join prospecto_operaciones po on pro.id_pros_oper = po.id_pros_oper    ");
					stringSqlQuery.append(" inner join telefonos tel on pro.id_accesorio = tel.id_telefono    ");
					stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+" and pro.id_rol = 2 and pro.status_activo = 'S' and pro.tipo_accesorio = 2   ");
					stringSqlQuery.append(" order by tel.cve_tipo_telefono asc   ");
					stringSqlQuery.append(" ) TELEFONOS  ");
					stringSqlQuery.append(" on pro.id_pros_oper = TELEFONOS.id_pros_oper and pro.id_persona = TELEFONOS.id_persona  ");
					stringSqlQuery.append(" where pro.id_pros_oper = "+getIdProsOper()+" ");  
				}
	}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public boolean isExisteAval() {
		return existeAval;
	}

	public void setExisteAval(boolean existeAval) {
		this.existeAval = existeAval;
	}

	public Long getTipoAccesorio() {
		return tipoAccesorio;
	}

	public void setTipoAccesorio(Long tipoAccesorio) {
		this.tipoAccesorio = tipoAccesorio;
	}

}
