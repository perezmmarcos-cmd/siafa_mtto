package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_12_DatosPF;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_12_DatosPFSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private RptUniverso universo;
	
	public Bajaware_12_DatosPFSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("       select distinct ('FM' || trim (to_char (vcp.id_persona,'0000000')) || 'F') id_cli ");
		stringSqlQuery.append("       , case when instr(fi.nombre,' ')= 0 then fi.nombre else  substr(fi.nombre ,0,instr(fi.nombre,' ')-1) end primer_Nombre ");
		stringSqlQuery.append("       , case when instr(fi.nombre,' ')= 0 then null else  substr(fi.nombre ,instr(fi.nombre,' ')+1) end segundo_Nombre ");
		stringSqlQuery.append("       , fi.paterno paterno ");
		stringSqlQuery.append("       , fi.materno materno ");
		stringSqlQuery.append("       , case when length (trim (pr_fi.curp)) = 18 then trim (pr_fi.curp) else null end curp ");
		stringSqlQuery.append("       , case when pr_fi.sexo = 'M' then '1' ");
		stringSqlQuery.append("            when pr_fi.sexo = 'F' then '2' ");
		stringSqlQuery.append("            else '0' end Sexo ");
		stringSqlQuery.append("       ,case when pr_fi.cve_edo_civil in (2,3) then '1'  ");
		stringSqlQuery.append("            when pr_fi.cve_edo_civil in (1) then '2'  ");
		stringSqlQuery.append("            else '3' end edo_civ ");
		stringSqlQuery.append("       , to_char( case when nvl(in_fi.ingreso_bruto,0) > nvl(in_fi.ingreso_fijo,0) then nvl(in_fi.ingreso_bruto,0) else nvl(in_fi.ingreso_fijo,0) end  + nvl(in_fi.otro_ingreso,0) + nvl(in_fi.ingreso_bien_raiz,0),'999999999.99') ingr_pf ");
		stringSqlQuery.append("       , case when em.cve_contrato= 3 or em.cve_contrato = 4 then '1' else '2'end tc_ingr_pf ");
		stringSqlQuery.append("       , case when pr_fi.cve_profesion in (34,32,33,30,29,19,28,35) then '5'  ");
		stringSqlQuery.append("              when pr_fi.cve_profesion in (10) then '3'   ");
		stringSqlQuery.append("              else '4' end sect_lab ");
		stringSqlQuery.append("       , case when fi.actividad_empresarial= 1 then 'TRUE' else 'FALSE' end activ_emp ");
		stringSqlQuery.append("       , to_char(ba.fecha_autenticacion,'yyyy/mm/dd') buro_fch ");
		stringSqlQuery.append("       , ba.num_control_bc buro_folio ");
		stringSqlQuery.append("       , case when ba.id_estatus_autenticacion = 1 then 'TRUE' else 'FALSE' end buro_hit  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from vw_clientes_prospecto vcp  ");
		stringSqlQuery.append("inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = vcp.id_pros_oper and pr_op.cve_status in (:carteraViva)  ");
		stringSqlQuery.append("inner join operaciones oper on oper.id_pros_oper = vcp.ID_PROS_OPER and oper.id_propietario in (:propietario) ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on oper.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("left outer join fisicas fi on vcp.id_persona = fi.id_persona and vcp.tp = "+ TipoPersona.FISICA.getId());
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            , min(nvl(pr_fi.cve_profesion,0)) keep (dense_rank last order by pr_op.fecha_entrada) cve_profesion ");
		stringSqlQuery.append("            , min(nvl(pr_fi.cve_edo_civil,0)) keep (dense_rank last order by pr_op.fecha_entrada) cve_edo_civil ");
		stringSqlQuery.append("            , min(nvl(pr_fi.sexo,0)) keep (dense_rank last order by pr_op.fecha_entrada) sexo         ");
		stringSqlQuery.append("            , min(nvl(pr_fi.curp,0)) keep (dense_rank last order by pr_op.fecha_entrada) curp ");
		stringSqlQuery.append("     from prospectos_fisicos pr_fi  ");
		stringSqlQuery.append("     inner join prospecto p on pr_fi.id_pros_fisico = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 4    ");
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") pr_fi on vcp.rfc = pr_fi.rfc ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            , min(nvl(ief.ingreso_bruto,0)) keep (dense_rank last order by pr_op.fecha_entrada) ingreso_bruto ");
		stringSqlQuery.append("            , min(nvl(ief.ingreso_fijo,0)) keep (dense_rank last order by pr_op.fecha_entrada) ingreso_fijo ");
		stringSqlQuery.append("            , min(nvl(ief.otro_ingreso,0)) keep (dense_rank last order by pr_op.fecha_entrada) otro_ingreso ");
		stringSqlQuery.append("            , min(nvl(ief.ingreso_bien_raiz,0)) keep (dense_rank last order by pr_op.fecha_entrada) ingreso_bien_raiz         ");
		stringSqlQuery.append("     from inf_economica_fisica ief  ");
		stringSqlQuery.append("     inner join prospecto p on ief.id_ief = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 6    ");
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") in_fi on vcp.rfc = in_fi.rfc ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            , min(nvl(e.cve_contrato,0))  keep (dense_rank last order by pr_op.fecha_entrada)cve_contrato ");
		stringSqlQuery.append("     from empleos e ");
		stringSqlQuery.append("     inner join prospecto p on e.id_empleo = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 3   ");
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper       ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)      ");
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") em on vcp.rfc = em.rfc ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("           , min(ba.fecha_autenticacion) keep (dense_rank last order by ba.fecha_autenticacion) fecha_autenticacion ");
		stringSqlQuery.append("           , min(ba.id_estatus_autenticacion) keep (dense_rank last order by ba.fecha_autenticacion) id_estatus_autenticacion ");
		stringSqlQuery.append("           , min(ba.num_control_bc) keep (dense_rank last order by ba.fecha_autenticacion) num_control_bc ");
		stringSqlQuery.append("     from buros_autenticados ba ");
		stringSqlQuery.append("     inner join prospecto p on ba.id_autenticacion = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 11 and p.tipo_persona = "+ TipoPersona.FISICA.getId());
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on p.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append("      ");
		stringSqlQuery.append(") ba on vcp.rfc = ba.rfc ");
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where vcp.tp = "+ TipoPersona.FISICA.getId());
		
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario){
			case FINANMADRID:
				stringSqlQuery.append("and trunc(oper.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes			
				break;
			case CIBANCO:
			case MULTIVA:
				stringSqlQuery.append("and (trunc(cp.fecha_venta) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes
				stringSqlQuery.append("or trunc(oper.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin) ");//Altas del mes
				break;
		}		
		} 

	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			query.setParameter("periodo", periodo);
		}
		
		if (RptUniverso.CARTERA_VIVA.equals(universo)) {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		} else {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_COMPLETA_2);
		}
		
		if (propietario != null) {
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBajaware_12_DatosPF.class);
	}
}
