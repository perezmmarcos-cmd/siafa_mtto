package finanmadrid.persistencia.filters.reportes;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAvales;

public class ReporteAvalesSqlFilter extends SqlFilter{

	private List<Long> solicitudes = null;
	private Long idPropietario = null;
	
	public ReporteAvalesSqlFilter(){
		super();
	}
	
	public ReporteAvalesSqlFilter(Long idPropietario, List<Long> solicitudes){
		super();
		this.solicitudes = solicitudes;
		this.idPropietario = idPropietario;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteAvales.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" SELECT o.id_pros_oper , o.numero_contrato, ");
		stringSqlQuery.append(" cso.descripcion estatus, ");
		stringSqlQuery.append(" AVALES.nombre nombre_aval, AVALES.paterno paterno_aval, AVALES.materno materno_aval,  ");
		stringSqlQuery.append(" AVALES.fecha_nacimiento, AVALES.rfc, ");
		stringSqlQuery.append(" AVALES.nacionalidad, ");
		stringSqlQuery.append(" AVALES.estado_civil, ");
		stringSqlQuery.append(" AVALES.sexo, ");
		stringSqlQuery.append(" AVALES.direccion, AVALES.colonia, AVALES.ciudad municipio, AVALES.estado, AVALES.cp, ");
		stringSqlQuery.append(" prop.descripcion propietario, ");
		stringSqlQuery.append(" CASE WHEN pro.tipo_accesorio = 4 THEN fi.nombre ||' ' || fi.paterno ||' ' || fi.materno else mo.razon_social end titular ");
		
 	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" inner join prospecto pro on pro.id_pros_oper = po.id_pros_oper and pro.tipo_accesorio in (4,9) and pro.id_rol = 1 and pro.status_activo = 'S'   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario prop on prop.id_propietario = o.id_propietario ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on cso.cve_status = po.cve_status ");
		stringSqlQuery.append(" left join PROSPECTOS_FISICOS prof  on pro.id_accesorio = prof.id_pros_fisico ");
		stringSqlQuery.append(" left join fisicas fi on pro.id_persona = fi.id_persona  ");
		stringSqlQuery.append(" left join PROSPECTOS_MORALES prom on pro.id_accesorio = prom.id_pros_moral ");
		stringSqlQuery.append(" left join morales mo on pro.id_persona = mo.id_persona ");
		stringSqlQuery.append(" inner join ( ");
		stringSqlQuery.append("       SELECT o.id_pros_oper, ");
		stringSqlQuery.append("       fi.nombre, fi.paterno, fi.materno, ");
		stringSqlQuery.append("       fi.fecha_nacimiento, ");
		stringSqlQuery.append("       fi.rfc,  ");
		stringSqlQuery.append("       ca.descripcion nacionalidad, ");
		stringSqlQuery.append("       ec.descripcion estado_civil, ");
		stringSqlQuery.append("       case when prof.sexo = 'M' Then 'Masculino' else 'Femenino' end sexo,  ");
		stringSqlQuery.append("       DOMICILIOS.CALLE ||' '|| DOMICILIOS.num_int ||' '|| DOMICILIOS.num_ext direccion, ");
		stringSqlQuery.append("       DOMICILIOS.COLONIA, DOMICILIOS.ciudad, DOMICILIOS.estado, DOMICILIOS.codi_p cp ");
		stringSqlQuery.append("       from operaciones o ");
		stringSqlQuery.append("       inner join prospecto_operaciones po on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append("       inner join prospecto pro on pro.id_pros_oper = po.id_pros_oper and pro.tipo_accesorio in (4,9) and pro.id_rol = 2 and pro.status_activo = 'S'   ");
		stringSqlQuery.append("       left join PROSPECTOS_FISICOS prof  on pro.id_accesorio = prof.id_pros_fisico ");
		stringSqlQuery.append("       left join fisicas fi on pro.id_persona = fi.id_persona  ");
		stringSqlQuery.append("       left join PROSPECTOS_MORALES prom on pro.id_accesorio = prom.id_pros_moral ");
		stringSqlQuery.append("       left join morales mo on pro.id_persona = mo.id_persona ");
		stringSqlQuery.append("       inner join cat_nacionalidades ca on ca.cve_nacionalidad = prof.cve_nacionalidad ");
		stringSqlQuery.append("       inner join cat_estados_civil ec on ec.cve_edo_civil = prof.cve_edo_civil ");
		stringSqlQuery.append("       inner join ( ");
		stringSqlQuery.append("       select  ");
		stringSqlQuery.append("             DO.ID_DOMICILIO,  ");
		stringSqlQuery.append("             pro.id_persona,   ");
		stringSqlQuery.append("             pro.id_pros_oper,   ");
		stringSqlQuery.append("             do.calle         calle,  ");
		stringSqlQuery.append("             do.numero_int    num_int,  ");
		stringSqlQuery.append("             do.numero_ext    num_ext,  ");
		stringSqlQuery.append("             CASE WHEN cp.asenta IS NOT NULL   ");
		stringSqlQuery.append("             THEN cp.asenta  ");
		stringSqlQuery.append("             ELSE dom.colonia  ");
		stringSqlQuery.append("             END colonia,  ");
		stringSqlQuery.append("             do.cp            codi_P,  ");
		stringSqlQuery.append("             ciu.descripcion ciudad,  ");
		stringSqlQuery.append("             ces.descripcion estado ");
		stringSqlQuery.append("             from prospecto pro      ");
		stringSqlQuery.append("             inner join( ");
		stringSqlQuery.append("                   select f.id_persona, P.ID_PROS_OPER, f.nombre,f.paterno,f.materno,f.rfc, 1 tp ");
		stringSqlQuery.append("                   from prospecto p ");
		stringSqlQuery.append("                   inner join FISICAS F on p.id_persona = F.id_persona ");
		stringSqlQuery.append("                   where p.tipo_accesorio = 4 and id_rol = 2 and status_activo = 'S' ");
		stringSqlQuery.append("                   union ");
		stringSqlQuery.append("                   select m.id_persona, P.ID_PROS_OPER, m.razon_social,'','',m.rfc, 2 tp ");
		stringSqlQuery.append("                   from prospecto p ");
		stringSqlQuery.append("                   inner join MORALES M on p.id_persona = m.id_persona ");
		stringSqlQuery.append("                   where p.tipo_accesorio = 9 and id_rol = 2 and status_activo = 'S' ");
		stringSqlQuery.append("             )rio on rio.ID_PROS_OPER = pro.id_pros_oper and rio.id_persona = pro.id_persona and pro.id_rol = 2 and pro.status_activo = 'S' and pro.tipo_accesorio = 1  ");
		stringSqlQuery.append("             inner join domicilios do on pro.id_accesorio = do.id_domicilio   ");
		stringSqlQuery.append("             LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio    ");
		stringSqlQuery.append("             LEFT JOIN cat_estados                 ces  ON   dom.cve_estado    =  ces.cve_estado    ");
		stringSqlQuery.append("             LEFT JOIN cat_ciudades                ciu  ON   dom.cve_ciudad    =  ciu.cve_ciudad AND   dom.cve_estado    =  ciu.cve_estado    ");
		stringSqlQuery.append("             LEFT JOIN cp                           cp  ON    cp.id_cp         =  fmatf_f_es_numerico(dom.colonia)   ");
		stringSqlQuery.append("       ) DOMICILIOS on pro.id_pros_oper = DOMICILIOS.id_pros_oper and fi.id_persona =  DOMICILIOS.id_persona       ");
		//stringSqlQuery.append("       where po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append(" ) AVALES on pro.id_pros_oper = AVALES.id_pros_oper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idPropietario != null){
			if(idPropietario.equals(0L)){
				stringSqlQuery.append(" where po.cve_status in (7,8,19,20,23,25) ");
			}else if(idPropietario.equals(1L)){
				stringSqlQuery.append(" where (po.cve_status in (7,8,19,20,23,25) and o.id_propietario in (1))");
			}else if(idPropietario.equals(2L)){
				stringSqlQuery.append(" where (po.cve_status in (7,8,19,20,23,25) and o.id_propietario between 2 and 79) ");
			}else if(idPropietario.equals(80L)){
				stringSqlQuery.append(" where (po.cve_status in (7,8,19,20,23,25) and o.id_propietario in (80)) ");
			}else{
				stringSqlQuery.append(" where po.cve_status in (7,8,19,20,23,25) ");
			}
		}
		
		if(solicitudes != null && !solicitudes.isEmpty()){
			stringSqlQuery.append(" or o.id_pros_oper in (:solicitudes) ");
		}
		
		stringSqlQuery.append(" ORDER BY pro.id_pros_oper ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(solicitudes != null && !solicitudes.isEmpty()){
			query.setParameterList("solicitudes", solicitudes);
		}
		//if(idPropietario != null){
		//	query.setParameter("idPropietario", idPropietario);
		//}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
