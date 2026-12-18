package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwConsultaEstadoCuenta;
import finanmadrid.persistencia.pojo.VwEstadoCuenta;
import finanmadrid.persistencia.pojo.VwSolicitanteSimple;

public class VwConsultaEstadoCuentaSqlFilter extends SqlFilter {

	private String rfc;

	
	
	public VwConsultaEstadoCuentaSqlFilter(String rfc){
		super();
		this.rfc = rfc;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
//		stringSqlQuery.append(" select op.id_oper, op.numero_contrato contrato,  ");
//		stringSqlQuery.append(" CASE WHEN datos.rfc is not null then datos.rfc ELSE 'S/N' END rfc, ");
//		stringSqlQuery.append(" CASE WHEN datos.nombre is not null then datos.nombre ELSE 'SIN INFORMACION' END nombre, ");		
//		stringSqlQuery.append(" v.serie serie_vehiculo, ");		
//		stringSqlQuery.append(" pr.id_persona id_persona, ");
//		stringSqlQuery.append(" tel.telefono_celular telefono, "); 
//		stringSqlQuery.append(" CASE WHEN datos.correo is not null then datos.correo ELSE 'S/N' END correo ");
		
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" o.id_oper  ");
		stringSqlQuery.append(" ,o.numero_contrato contrato  ");
		stringSqlQuery.append(" ,vw.rfc  ");
		stringSqlQuery.append(" ,nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre  ");
		stringSqlQuery.append(" ,ve.serie serie_vehiculo  ");
		stringSqlQuery.append(" ,vw.id_persona  ");
		stringSqlQuery.append(" ,case when telef_fisico.telefono is null then '' else telef_fisico.telefono end telefono  ");
		stringSqlQuery.append(" ,case when correo_fisico.correo is null then correo_moral.correo else correo_fisico.correo end correo  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append(" from operaciones o  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw2 on o.id_pros_oper = vw2.id_pros_oper  ");
		stringSqlQuery.append(" inner join vehiculos ve on vw2.id_vehiculo = ve.id_vehiculo  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,pf.correo  ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join prospectos_fisicos pf on pp.id_accesorio = pf.id_pros_fisico  ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio = 4  ");
		stringSqlQuery.append(" )correo_fisico on o.id_pros_oper = correo_fisico.id_pros_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pp.id_pros_oper  ");
		stringSqlQuery.append(" ,pm.correo  ");
		stringSqlQuery.append(" from prospecto pp  ");
		stringSqlQuery.append(" inner join prospectos_morales pm on pp.id_accesorio = pm.id_pros_moral  ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio = 9  ");
		stringSqlQuery.append(" )correo_moral on o.id_pros_oper = correo_moral.id_pros_oper  ");
		stringSqlQuery.append(" left join (    ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" pro.id_pros_oper    ");
		stringSqlQuery.append(" ,MAX(NVL(tele.lada, '') || ' ' || tele.telefono || ' ' || NVL(tele.extension, '')) AS telefono    ");
		stringSqlQuery.append(" from prospecto_operaciones pro    ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO clie on pro.id_pros_oper = clie.id_pros_oper    ");
		stringSqlQuery.append(" inner join VW_PROSPECTOS_TELEFONO tel on pro.id_pros_oper = tel.id_pros_oper    ");
		stringSqlQuery.append(" inner join telefonos tele on tel.id_telefono = tele.id_telefono      ");
		stringSqlQuery.append(" where cve_tipo_telefono = 3 and clie.tp = 1    ");
		stringSqlQuery.append(" GROUP BY pro.id_pros_oper  ");
		stringSqlQuery.append(" )telef_fisico on o.id_pros_oper = telef_fisico.id_pros_oper   ");
		stringSqlQuery.append(" left join (    ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" pro.id_pros_oper,  ");
		stringSqlQuery.append(" MAX(NVL(tele.lada, '') || ' ' || tele.telefono || ' ' || NVL(tele.extension, '')) AS telefono  ");
		stringSqlQuery.append(" FROM prospecto_operaciones pro  ");
		stringSqlQuery.append(" INNER JOIN VW_CLIENTES_PROSPECTO clie ON pro.id_pros_oper = clie.id_pros_oper  ");
		stringSqlQuery.append(" INNER JOIN VW_PROSPECTOS_TELEFONO tel ON pro.id_pros_oper = tel.id_pros_oper  ");
		stringSqlQuery.append(" INNER JOIN telefonos tele ON tel.id_telefono = tele.id_telefono  ");
		stringSqlQuery.append(" WHERE cve_tipo_telefono = 2 AND clie.tp = 2  ");
		stringSqlQuery.append(" GROUP BY pro.id_pros_oper  ");
		stringSqlQuery.append(" )telef_moral on o.id_pros_oper = telef_moral.id_pros_oper   ");
		stringSqlQuery.append(" where vw.rfc = '"+rfc+"' and pro.cve_status != 11 and pro.cve_status in (7,8,18,21,9) ");
		
		
//		stringSqlQuery.append(" from operaciones op  ");
//		stringSqlQuery.append(" inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper and po.cve_status in (7,8,9)  ");
//		stringSqlQuery.append(" inner join prospecto pr on op.id_pros_oper = pr.id_pros_oper  ");
//		stringSqlQuery.append(" left join( ");
//		stringSqlQuery.append("      select oop.id_oper, ");
//		stringSqlQuery.append("       CASE WHEN prr.tipo_persona = 1 THEN f.rfc ELSE ");
//		stringSqlQuery.append("       CASE WHEN prr.tipo_persona = 2 THEN m.rfc ELSE 'S/N' END END rfc, ");
//		stringSqlQuery.append("       CASE WHEN prr.tipo_persona = 1 THEN f.paterno || ' ' || f.materno || ' ' || f.nombre ELSE ");
//		stringSqlQuery.append("       CASE WHEN prr.tipo_persona = 2 THEN m.razon_social ELSE 'SIN INFORMACION' END END nombre, ");
//		stringSqlQuery.append("       CASE WHEN prr.tipo_persona = 1 THEN pfi.correo ELSE ");
//		stringSqlQuery.append("       CASE WHEN prr.tipo_persona = 2 THEN pmo.correo ELSE 'S/N' END END correo ");
//		stringSqlQuery.append("       from operaciones oop ");
//		stringSqlQuery.append("       inner join prospecto_operaciones poo on poo.id_pros_oper = oop.id_pros_oper ");
//		stringSqlQuery.append("       inner join prospecto prr on oop.id_pros_oper = prr.id_pros_oper        ");
//		stringSqlQuery.append("       left join fisicas f on f.id_persona = prr.id_persona ");
//		stringSqlQuery.append("       left join prospectos_fisicos pfi on pfi.id_pros_fisico = prr.id_accesorio ");
//		stringSqlQuery.append("       left join morales m on m.id_persona = prr.id_persona ");
//		stringSqlQuery.append("       left join prospectos_morales pmo on pmo.id_pros_moral = prr.id_accesorio  ");
//		stringSqlQuery.append("       where prr.tipo_accesorio in (4, 9) and prr.id_rol = 1 and prr.status_activo = 'S'  ");
//		stringSqlQuery.append(" ) datos on datos.id_oper = op.id_oper ");		
//		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on vpvc.id_pros_oper = pr.id_pros_oper   ");
//		stringSqlQuery.append(" left join vehiculos v on v.id_vehiculo = vpvc.id_vehiculo  ");
//		stringSqlQuery.append(" left join( ");
//		stringSqlQuery.append(" 		select pp.id_pros_oper ");
//		stringSqlQuery.append(" 		,trim(trim(nvl(tel.lada,'')) ||trim(nvl(tel.telefono,'')) || trim(nvl(tel.extension,''))) telefono_celular ");
//		stringSqlQuery.append(" 		from prospecto pp ");
//		stringSqlQuery.append(" 		INNER JOIN telefonos tel ON pp.id_accesorio = tel.id_telefono ");
//		stringSqlQuery.append(" 		where pp.id_rol =  1 and pp.status_activo = 'S' and pp.tipo_accesorio = 2 and tel.CVE_TIPO_TELEFONO = 3 ");
//		stringSqlQuery.append(" 		) tel on tel.id_pros_oper = pr.id_pros_oper ");
//		stringSqlQuery.append(" where pr.tipo_accesorio in (4,9) and pr.id_rol = 1 and pr.status_activo = 'S'  ");
		
//		if(rfc != null){
//			stringSqlQuery.append(" and op.numero_Contrato like '%"+contrato+"%' and datos.rfc = '"+rfc+"' and v.serie = '"+vehiculo+"' ");
//		}else{
//			stringSqlQuery.append(" and op.numero_Contrato like '%"+contrato+"%' and v.serie = '"+vehiculo+"' ");
//		}
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwConsultaEstadoCuenta.class);
	}
	
}
