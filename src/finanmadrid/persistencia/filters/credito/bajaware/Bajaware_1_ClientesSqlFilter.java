package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_1_Clientes;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_1_ClientesSqlFilter extends SqlFilter {
	
	private Long periodo;
	private RptUniverso universo;
	private Propietario propietario;
	
	
	public Bajaware_1_ClientesSqlFilter(Long periodo, Propietario propietario) {
		super();
		
		this.periodo = periodo;
		this.propietario = propietario;
		
	}

	public Bajaware_1_ClientesSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("       select distinct('FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,1,'F','M')) IdCli ");
		stringSqlQuery.append("       , trim(vcp.nombre) || decode(vcp.tp,1,' ' ||trim(vcp.paterno) || ' ' || trim (vcp.materno),'') NombreCompleto  ");
		stringSqlQuery.append("       , LPAD(trim (vcp.rfc), 13, '_') RFC ");
		stringSqlQuery.append("       , decode(vcp.tp,2,'2',case when nac.cve_nacionalidad = 1 or nac.cve_nacionalidad is null then '1' else '5' end) PersJur ");
		stringSqlQuery.append("       , trim (dom.calle) || ' ' || trim (dom.numero_ext) || ' ' || trim(dom.numero_int) Domicilio ");
		stringSqlQuery.append("       , case when length (trim (dom.CP)) = 5 then trim (dom.cp) else null end CP ");
		stringSqlQuery.append("       , dom.localidad_cnbv IdCol ");
		stringSqlQuery.append("       , tel.Telefono ");
		stringSqlQuery.append("       , lower(trim (cor.correo)) Correo ");
		stringSqlQuery.append("       , decode(vcp.tp,2,'10',case when nac.cve_nacionalidad = 1 or nac.cve_nacionalidad is null then '11' else '13' end) SectorEcon ");
		stringSqlQuery.append("       , case when (actF.clave_banxico is null and actM.clave_banxico is null) or decode(vcp.tp,1,actF.clave_banxico,actM.clave_banxico) = 0 then '437016' ");
		stringSqlQuery.append("              when decode(vcp.tp,1,actF.clave_banxico,actM.clave_banxico) > 0  ");
		stringSqlQuery.append("                   and decode(vcp.tp,1,actF.clave_act_cnbv,actM.clave_act_cnbv) is not null   ");
		stringSqlQuery.append("              then decode(vcp.tp,1,actF.clave_act_cnbv,actM.clave_act_cnbv)                                                         ");
		stringSqlQuery.append("              else decode(vcp.tp,1,actF.clave_banxico,actM.clave_banxico) ");
		stringSqlQuery.append("              end Actividad ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("    select v.id_persona, v.tp, v.nombre, v.paterno, v.materno, v.rfc ");
		stringSqlQuery.append("    , max(v.ID_PROS_OPER) keep (dense_rank last order by op.fecha_activacion) ID_PROS_OPER ");
		stringSqlQuery.append("    from vw_clientes_prospecto v ");
		stringSqlQuery.append("    inner join prospecto_operaciones po on v.ID_PROS_OPER = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("    inner join operaciones op on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("    inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		
		
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}		
		stringSqlQuery.append("    where op.id_propietario in (:propietario) ");

		
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario){
				case FINANMADRID:
					stringSqlQuery.append("and trunc(op.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes			
					break;
				case CIBANCO:
				case MULTIVA:
					stringSqlQuery.append("and (trunc(cp.fecha_venta) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes
					stringSqlQuery.append("or trunc(op.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin) ");//Altas del mes
					break;
			}
		} 

		stringSqlQuery.append("    group by v.id_persona, v.tp, v.nombre, v.paterno, v.materno, v.rfc, v.tp ");

		
		stringSqlQuery.append(") vcp ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            , min(pf.cve_nacionalidad) keep (dense_rank last order by pr_op.fecha_entrada) cve_nacionalidad ");
		stringSqlQuery.append("     from prospectos_fisicos pf      ");
		stringSqlQuery.append("     inner join prospecto p on pf.id_pros_fisico = p.id_accesorio and  p.id_rol = :rol and p.status_activo = :status and p.tipo_accesorio = " + TipoAccesorio.PROSPECTO_FISICO.getIdLong());
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("     where pf.cve_nacionalidad is not null ");
		stringSqlQuery.append("     group by pr_op.rfc      ");
		stringSqlQuery.append(") nac ON vcp.rfc = nac.rfc AND vcp.tp = 1 ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            , min(decode( p.tipo_persona,1,pf.correo,pm.correo)) keep (dense_rank last order by pr_op.fecha_entrada) correo ");
		stringSqlQuery.append("     from prospecto p ");
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("     left join prospectos_fisicos pf on p.id_accesorio = pf.id_pros_fisico and p.tipo_accesorio = " + TipoAccesorio.PROSPECTO_FISICO.getIdLong());
		stringSqlQuery.append("     left join prospectos_morales pm on p.id_accesorio = pm.id_pros_moral and p.tipo_accesorio = " + TipoAccesorio.PROSPECTOS_MORALES.getIdLong());
		stringSqlQuery.append("     where p.id_rol = :rol and p.status_activo = :status and p.tipo_accesorio in (4,9) ");
		stringSqlQuery.append("     and (pf.correo is not null or pm.correo is not null) ");
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") cor ON vcp.rfc = cor.rfc AND vcp.tp = 1 ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            , min(d.calle) keep (dense_rank last order by pr_op.fecha_entrada) calle ");
		stringSqlQuery.append("            , min(d.numero_ext) keep (dense_rank last order by pr_op.fecha_entrada) numero_ext ");
		stringSqlQuery.append("            , min(d.numero_int) keep (dense_rank last order by pr_op.fecha_entrada) numero_int ");
		stringSqlQuery.append("            , min(d.CP) keep (dense_rank last order by pr_op.fecha_entrada) CP ");
		stringSqlQuery.append("            , min(ct_cd.localidad_cnbv) keep (dense_rank last order by pr_op.fecha_entrada) localidad_cnbv ");
		stringSqlQuery.append("     from domicilios d      ");
		stringSqlQuery.append("     inner join prospecto p on d.id_domicilio = p.id_accesorio and  p.id_rol = :rol and p.status_activo = :status and p.tipo_accesorio = " + TipoAccesorio.DOMICILIO.getIdLong());
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("     left outer join cat_ciudades ct_cd on d.cve_ciudad = ct_cd.cve_ciudad ");
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") dom on vcp.rfc = dom.rfc ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            ,   max(case when length (REGEXP_REPLACE (trim (t.lada)||trim (t.telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10 ");
		stringSqlQuery.append("                     then (REGEXP_REPLACE (trim (t.lada)||trim (t.telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("                     else substr (REGEXP_REPLACE (trim (t.lada)||trim (t.telefono),'([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("                          length (REGEXP_REPLACE (trim (t.lada)||trim (t.telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9) ");
		stringSqlQuery.append("                     end) keep (dense_rank last order by pr_op.fecha_entrada, t.cve_tipo_telefono desc, t.id_telefono desc) telefono ");
		stringSqlQuery.append("     from telefonos t ");
		stringSqlQuery.append("     inner join prospecto p on t.id_telefono = p.id_accesorio and  p.id_rol = :rol and p.status_activo = :status and p.tipo_accesorio = " + TipoAccesorio.TELEFONO.getIdLong());
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") tel on vcp.rfc = tel.rfc ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("          , min(ccb.clave_banxico) keep (dense_rank last order by pr_op.fecha_entrada) clave_banxico ");
		stringSqlQuery.append("          , min(cca.clave_act_cnbv) keep (dense_rank last order by pr_op.fecha_entrada) clave_act_cnbv ");
		stringSqlQuery.append("     from inf_economica_moral iem ");
		stringSqlQuery.append("     inner join prospecto p on iem.id_iem = p.id_accesorio and  p.id_rol = :rol and p.status_activo = :status and p.tipo_accesorio = "+TipoAccesorio.INFORMACION_ECONOMICA_MORAL.getIdLong()+"  and p.tipo_persona = " + TipoPersona.MORAL.getId());
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva) ");
		stringSqlQuery.append("     left outer join cat_claves_banxico ccb on iem.cve_clave_banxico = ccb.cve_clave_banxico ");
		stringSqlQuery.append("     left outer join cat_tipos_banxico ctb on ccb.cve_tipo_banxico = ctb.cve_tipo_banxico ");
		stringSqlQuery.append("     left outer join FMATF_T_CAT_CNBV_ACTIVIDAD cca on ccb.clave_banxico = cca.clave_banxico ");		
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") actM on vcp.rfc = actM.rfc  ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("      select f.id_persona, ccb.clave_banxico, min(cca.clave_act_cnbv) clave_act_cnbv ");
		stringSqlQuery.append("      from fisicas f ");
		stringSqlQuery.append("      left outer join cat_claves_banxico ccb on f.cve_clave_banxico = ccb.cve_clave_banxico ");
		stringSqlQuery.append("      left outer join FMATF_T_CAT_CNBV_ACTIVIDAD cca on ccb.clave_banxico = cca.clave_banxico ");
		stringSqlQuery.append("      group by f.id_persona, ccb.clave_banxico ");
		stringSqlQuery.append(") actF on vcp.id_persona = actF.id_persona  ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by  IdCli ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("rol", Rol.TITULAR.getIdLong());
		query.setParameter("status", SiafaConstantes.ACTIVO);
		query.setParameterList("propietario", propietario.getClavesCatalogo());
		
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			query.setParameter("periodo", periodo);
		}
		
		if (RptUniverso.CARTERA_VIVA.equals(universo)) {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		} else {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_COMPLETA_2);
		}
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBajaware_1_Clientes.class);
	}
}
