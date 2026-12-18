package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_11_DatosPM;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_11_DatosPMSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private RptUniverso universo;
	
	public Bajaware_11_DatosPMSqlFilter(Long periodo, Propietario propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}
	
	public Bajaware_11_DatosPMSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("           select distinct('FM' || trim (to_char (vcp.id_persona,'0000000')) || 'M') IdCli  ");
		stringSqlQuery.append("           , case when in_ec_mo.clave_banxico is not null then 'TRUE' else 'FALSE' end SubsBnk  ");
		stringSqlQuery.append("           , in_ec_mo.num_empleados EmplAct  ");
		stringSqlQuery.append("           , in_ec_mo.num_empleados EmplAnt  ");
		stringSqlQuery.append("           , inc.ESTAB_ECONOMICA EsEcon  ");
		stringSqlQuery.append("           , inc.CARACT_COMPETEN IyCCom  ");
		stringSqlQuery.append("           , inc.CONCENTR_PROVEEDOR ConcntPrv  ");
		stringSqlQuery.append("           , inc.CONCENTR_CLIENTES ConcntCli  ");
		stringSqlQuery.append("           , edf.AUDITADOS EEFFAud  ");
		stringSqlQuery.append("           , inc.AGENCIAS_CALIF NumAg  ");
		stringSqlQuery.append("           , '0' NumConsInd  ");
		stringSqlQuery.append("           , '0' NumConsTot  ");
		stringSqlQuery.append("           , inc.ESTRUCTURA_ORGA EstOrg  ");
		stringSqlQuery.append("           , inc.COMP_ACCIONARIA ComAcc  ");
		stringSqlQuery.append("           , '55' TitulosDeud  ");
		stringSqlQuery.append("           , '1' LinesNeg  ");
		stringSqlQuery.append("           , '40' FtesFinan  ");
		stringSqlQuery.append("           , '61' ConcentrActiv  ");
		stringSqlQuery.append("           , '44' CalGobCor  ");
		stringSqlQuery.append("           , '48' XpFunAd  ");
		stringSqlQuery.append("           , '52' PolitProc  ");
		stringSqlQuery.append("           , inc.AGENCIAS_CALIF CalifAgCal  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append("    from  vw_clientes_prospecto vcp   ");
		stringSqlQuery.append("    inner join prospecto_operaciones pr_op on vcp.id_pros_oper = pr_op.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("    inner join operaciones op on vcp.id_pros_oper = op.id_pros_oper and  op.id_propietario in (:propietario)  ");
		stringSqlQuery.append("    inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario  ");
		stringSqlQuery.append("    left outer join morales mo on vcp.id_persona = mo.id_persona and vcp.tp = 2 ");
		stringSqlQuery.append("    left outer join (  ");
		stringSqlQuery.append("         select pr_op.rfc  ");
		stringSqlQuery.append("                , min(ccb.clave_banxico) keep (dense_rank last order by  pr_op.fecha_entrada) clave_banxico  ");
		stringSqlQuery.append("                , min(iem.num_empleados)  keep (dense_rank last order by  pr_op.fecha_entrada) num_empleados  ");
		stringSqlQuery.append("         from inf_economica_moral iem  ");
		stringSqlQuery.append("         inner join prospecto p on iem.id_iem = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 15     ");
		stringSqlQuery.append("         inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = p.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("         left join cat_claves_banxico ccb on iem.cve_clave_banxico = ccb.cve_clave_banxico and ccb.CVE_TIPO_BANXICO = 7 and ccb.nombre_banxico like '%FINAN%'  ");
		stringSqlQuery.append("         group by pr_op.rfc  ");
		stringSqlQuery.append("    ) in_ec_mo on vcp.rfc = in_ec_mo.rfc  ");
		stringSqlQuery.append("    left join (  ");
		stringSqlQuery.append("		     select ic.id_persona, ic.tipo_persona  ");
		stringSqlQuery.append("		      , min(cac.clave_bajaware) keep (dense_rank last order by ic.id_periodo) AGENCIAS_CALIF  ");
		stringSqlQuery.append("		      , min(ic.ESTAB_ECONOMICA) keep (dense_rank last order by ic.id_periodo) ESTAB_ECONOMICA  ");
		stringSqlQuery.append("		      , min(ccc.clave_bajaware) keep (dense_rank last order by ic.id_periodo) CARACT_COMPETEN  ");
		stringSqlQuery.append("		      , min(ccli.clave_bajaware) keep (dense_rank last order by ic.id_periodo) CONCENTR_CLIENTES  ");
		stringSqlQuery.append("		      , min(cprv.clave_bajaware) keep (dense_rank last order by ic.id_periodo) CONCENTR_PROVEEDOR  ");
		stringSqlQuery.append("		      , min(cica.clave_bajaware) keep (dense_rank last order by ic.id_periodo) INDEPEND_CONSEJO_ADMN  ");
		stringSqlQuery.append("		      , min(ceo.clave_bajaware) keep (dense_rank last order by ic.id_periodo) ESTRUCTURA_ORGA  ");
		stringSqlQuery.append("		      , min(cca.clave_bajaware) keep (dense_rank last order by ic.id_periodo) COMP_ACCIONARIA  ");
		stringSqlQuery.append("		     from fmatf_t_inf_cualitativa ic  ");
		stringSqlQuery.append("		     left join FMATF_T_CAT_Agencias_calific cac on ic.agencias_calif = cac.clave   ");
		stringSqlQuery.append("		     left join FMATF_T_CAT_Caract_Competencia ccc on ic.caract_competen = ccc.clave   ");
		stringSqlQuery.append("		     left join FMATF_T_CAT_Concentr_Clientes ccli on ic.concentr_clientes = ccli.clave   ");
		stringSqlQuery.append("		     left join FMATF_T_CAT_Concentr_Proveedor cprv on ic.concentr_proveedor = cprv.clave   ");
		stringSqlQuery.append("		     left join FMATF_T_CAT_Indep_Consejo_Admn cica on ic.independ_consejo_admn = cica.clave   ");
		stringSqlQuery.append("		     left join FMATF_T_CAT_Estruc_Org ceo on ic.estructura_orga = ceo.clave   ");
		stringSqlQuery.append("		     left join FMATF_T_CAT_Comp_Accionaria cca on ic.comp_accionaria = cca.clave        ");
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			stringSqlQuery.append("		     where ic.id_periodo <= :periodo ");
		}
		stringSqlQuery.append("		     group by  ic.id_persona, ic.tipo_persona   ");
		stringSqlQuery.append("		) inc on vcp.id_persona = inc.id_persona and vcp.tp = inc.tipo_persona  ");
		stringSqlQuery.append("    left join (  ");
		stringSqlQuery.append("		     select ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append("		      , min(ea.clave_bajaware) keep (dense_rank last order by ef.id_periodo) AUDITADOS  ");
		stringSqlQuery.append("		     from fmatf_t_edos_financieros ef   ");
		stringSqlQuery.append("		     left join EEFF_Auditados ea on ef.auditados = ea.clave  ");
		
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			stringSqlQuery.append("		     where ef.id_periodo <= :periodo ");
		}
		
		stringSqlQuery.append("		     group by  ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append("		) edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona  ");
		
		
		
		
//		stringSqlQuery.append("from  vw_clientes_prospecto vcp  ");
//		stringSqlQuery.append("inner join prospecto_operaciones pr_op on vcp.id_pros_oper = pr_op.id_pros_oper and pr_op.cve_status in (:carteraViva)  ");
//		stringSqlQuery.append("inner join operaciones op on vcp.id_pros_oper = op.id_pros_oper and  op.id_propietario in (:propietario) ");
//		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
//		stringSqlQuery.append("left outer join morales mo on vcp.id_persona = mo.id_persona and vcp.tp = "+ TipoPersona.MORAL.getId());
//		stringSqlQuery.append("left outer join ( ");
//
//		stringSqlQuery.append("     select pr_op.rfc ");
//		stringSqlQuery.append("            , min(ccb.clave_banxico) keep (dense_rank last order by  pr_op.fecha_entrada) clave_banxico ");
//		stringSqlQuery.append("            , min(iem.num_empleados)  keep (dense_rank last order by  pr_op.fecha_entrada) num_empleados ");
//		stringSqlQuery.append("     from inf_economica_moral iem ");
//		stringSqlQuery.append("     inner join prospecto p on iem.id_iem = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 15    ");
//		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = p.id_pros_oper and pr_op.cve_status in (:carteraViva)  ");
//		stringSqlQuery.append("     left join cat_claves_banxico ccb on iem.cve_clave_banxico = ccb.cve_clave_banxico and ccb.CVE_TIPO_BANXICO = 7 and ccb.nombre_banxico like '%FINAN%' ");
//		stringSqlQuery.append("     group by pr_op.rfc ");
//
//		stringSqlQuery.append(") in_ec_mo on vcp.rfc = in_ec_mo.rfc ");
		
		
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where vcp.tp = "+ TipoPersona.MORAL.getId());
		
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario){
			case FINANMADRID:
				stringSqlQuery.append("and trunc(op.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes			
				break;
			case CIBANCO:
			case MULTIVA:
				stringSqlQuery.append("and (trunc(op.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes
				stringSqlQuery.append("or trunc(cp.fecha_venta) between vfpc.Fecha_inicio and vfpc.Fecha_fin) ");//Altas del mes
//				break;
			}
		} 
		
		stringSqlQuery.append(" order by IdCli");
	}

	@Override
	protected void addOptionalParameters(Query query) {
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
		query.addEntity(SqlBajaware_11_DatosPM.class);
	}
}
