package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_112_BuroComer;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_112_BuroComerSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private RptUniverso universo;
	
	public Bajaware_112_BuroComerSqlFilter(Long periodo, Propietario propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}

	public Bajaware_112_BuroComerSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("       select ('FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,2,'M','F')) IdCli ");
		stringSqlQuery.append("       , ba.fecha_autenticacion BuroFch ");
		stringSqlQuery.append("       , ba.num_control_bc Consulta ");
		stringSqlQuery.append("       , case when ba.id_estatus_autenticacion = 1 then 'TRUE' else 'FALSE' end hit ");
		stringSqlQuery.append("       , ca_bu.BK12_CLEAN ");
		stringSqlQuery.append("       , ca_bu.BK12_NUM_CRED ");
		stringSqlQuery.append("       , ca_bu.BK12_NUM_TC_ACT ");
		stringSqlQuery.append("       , ca_bu.NBK12_NUM_CRED ");
		stringSqlQuery.append("       , ca_bu.BK12_NUM_EXP_PAIDONTIME ");
		stringSqlQuery.append("       , ca_bu.BK12_PCT_PROMT ");
		stringSqlQuery.append("       , ca_bu.NBK12_PCT_PROMT ");
		stringSqlQuery.append("       , ca_bu.BK12_PCT_SAT ");
		stringSqlQuery.append("       , ca_bu.NBK12_PCT_SAT ");
		stringSqlQuery.append("       , ca_bu.BK24_PCT_60PLUS ");
		stringSqlQuery.append("       , ca_bu.NBK24_PCT_60PLUS ");
		stringSqlQuery.append("       , ca_bu.NBK12_COMM_PCT_PLUS ");
		stringSqlQuery.append("       , ca_bu.BK12_PCT_90PLUS ");
		stringSqlQuery.append("       , ca_bu.BK12_DPD_PROM ");
		stringSqlQuery.append("       , ca_bu.BK12_IND_QCRA ");
		stringSqlQuery.append("       , ca_bu.BK12_MAX_CREDIT_AMT ");
		stringSqlQuery.append("       , ca_bu.MONTHS_ON_FILE_BANKING ");
		stringSqlQuery.append("       , ca_bu.MONTHS_SINCE_LAST_OPEN_BANKING ");
		stringSqlQuery.append("       , ca_bu.BK_IND_PMOR ");
		stringSqlQuery.append("       , ca_bu.BK24_IND_EXP ");
		stringSqlQuery.append("       , ca_bu.BK_12_INST BK12_INST ");
		stringSqlQuery.append("       , ca_bu.BK_DEUDA_TOT ");
		stringSqlQuery.append("       , ca_bu.BK_DEUDA_CP ");
		stringSqlQuery.append("       , ca_bu.NBK_DEUDA_TOT ");
		stringSqlQuery.append("       , ca_bu.NBK_DEUDA_CP ");
		stringSqlQuery.append("       , ca_bu.DEUDA_TOT ");
		stringSqlQuery.append("       , ca_bu.DEUDA_TOT_CP  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("      select distinct v.id_persona, v.rfc, v.tp ");
		stringSqlQuery.append("      from vw_clientes_prospecto v  ");
		stringSqlQuery.append("      inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = v.id_pros_oper and pr_op.cve_status in (:carteraViva)  ");
		stringSqlQuery.append("      inner join operaciones oper on oper.id_pros_oper = v.ID_PROS_OPER and oper.id_tipo_cartera = 2 and oper.id_propietario in (:propietario) ");
		stringSqlQuery.append("    	 inner join fmatf_t_cat_propietario cp on oper.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("      left join fisicas f on v.id_persona = f.id_persona and v.tp = 1 ");
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}
		stringSqlQuery.append("      where (v.tp = 2 or (v.tp = 1 and f.actividad_empresarial = 1)) ");
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario)	{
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
		
		stringSqlQuery.append(") vcp  ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("           , min(ba.fecha_autenticacion) keep (dense_rank last order by ba.fecha_autenticacion) fecha_autenticacion ");
		stringSqlQuery.append("           , min(ba.id_estatus_autenticacion) keep (dense_rank last order by ba.fecha_autenticacion) id_estatus_autenticacion ");
		stringSqlQuery.append("           , min(ba.num_control_bc) keep (dense_rank last order by ba.fecha_autenticacion) num_control_bc               ");
		stringSqlQuery.append("     from buros_autenticados ba ");
		stringSqlQuery.append("     inner join prospecto p on ba.id_autenticacion = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 11 ");
		stringSqlQuery.append("     inner join operaciones op on p.id_pros_oper = op.id_pros_oper and op.id_propietario in (:propietario) ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = op.id_pros_oper and pr_op.cve_status in (:carteraViva)  ");
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append(" left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
			stringSqlQuery.append(" where trunc(pr_op.fecha_entrada) <= vfpc.fecha_fin ");
		}
		
		stringSqlQuery.append("     group by pr_op.rfc ");
		stringSqlQuery.append(") ba on vcp.rfc = ba.rfc ");
		stringSqlQuery.append("left outer join (  ");
		stringSqlQuery.append("     select buro.id_persona, buro.tipo_persona, max(buro.id_periodo) id_periodo ");
		stringSqlQuery.append("     , min(buro.BK12_CLEAN) keep (dense_rank last order by buro.id_periodo) BK12_CLEAN  ");
		stringSqlQuery.append("     , min(buro.BK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) BK12_NUM_CRED  ");
		stringSqlQuery.append("     , min(buro.BK12_NUM_TC_ACT) keep (dense_rank last order by buro.id_periodo) BK12_NUM_TC_ACT  ");
		stringSqlQuery.append("     , min(buro.NBK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) NBK12_NUM_CRED  ");
		stringSqlQuery.append("     , min(buro.BK12_NUM_EXP_PAIDONTIME) keep (dense_rank last order by buro.id_periodo) BK12_NUM_EXP_PAIDONTIME  ");
		stringSqlQuery.append("     , min(buro.BK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_PROMT  ");
		stringSqlQuery.append("     , min(buro.NBK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_PROMT  ");
		stringSqlQuery.append("     , min(buro.BK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_SAT  ");
		stringSqlQuery.append("     , min(buro.NBK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_SAT  ");
		stringSqlQuery.append("     , min(buro.BK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) BK24_PCT_60PLUS  ");
		stringSqlQuery.append("     , min(buro.NBK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) NBK24_PCT_60PLUS  ");
		stringSqlQuery.append("     , min(buro.NBK12_COMM_PCT_PLUS) keep (dense_rank last order by buro.id_periodo) NBK12_COMM_PCT_PLUS  ");
		stringSqlQuery.append("     , min(buro.BK12_PCT_90PLUS) keep (dense_rank last order by buro.id_periodo) BK12_PCT_90PLUS  ");
		stringSqlQuery.append("     , min(buro.BK12_DPD_PROM) keep (dense_rank last order by buro.id_periodo) BK12_DPD_PROM  ");
		stringSqlQuery.append("     , min(buro.BK12_IND_QCRA) keep (dense_rank last order by buro.id_periodo) BK12_IND_QCRA  ");
		stringSqlQuery.append("     , min(buro.BK12_MAX_CREDIT_AMT) keep (dense_rank last order by buro.id_periodo) BK12_MAX_CREDIT_AMT  ");
		stringSqlQuery.append("     , min(buro.MONTHS_ON_FILE_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_ON_FILE_BANKING  ");
		stringSqlQuery.append("     , min(buro.MONTHS_SINCE_LAST_OPEN_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_SINCE_LAST_OPEN_BANKING  ");
		stringSqlQuery.append("     , min(buro.BK_IND_PMOR) keep (dense_rank last order by buro.id_periodo) BK_IND_PMOR  ");
		stringSqlQuery.append("     , min(buro.BK24_IND_EXP) keep (dense_rank last order by buro.id_periodo) BK24_IND_EXP  ");
		stringSqlQuery.append("     , min(buro.BK_12_INST) keep (dense_rank last order by buro.id_periodo) BK_12_INST  ");
		stringSqlQuery.append("     , min(buro.BK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_TOT  ");
		stringSqlQuery.append("     , min(buro.BK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_CP  ");
		stringSqlQuery.append("     , min(buro.NBK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_TOT  ");
		stringSqlQuery.append("     , min(buro.NBK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_CP  ");
		stringSqlQuery.append("     , min(buro.DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT  ");
		stringSqlQuery.append("     , min(buro.DEUDA_TOT_CP) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT_CP  ");
		stringSqlQuery.append("     from fmatf_t_califica_buro buro   ");
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("     where   buro.id_periodo <= :periodo ");
		}
		stringSqlQuery.append("     group by  buro.id_persona,buro.tipo_persona ");
		stringSqlQuery.append(") ca_bu on vcp.id_persona = ca_bu.id_persona and vcp.tp = ca_bu.tipo_persona ");
		
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("order by  IdCli ");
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
		
		if (propietario != null){
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBajaware_112_BuroComer.class);
	}
}
