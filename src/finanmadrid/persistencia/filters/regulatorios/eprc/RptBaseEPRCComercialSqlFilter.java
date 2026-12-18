package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercialRpt;

/**
 * 
 * @author AMARROQUIN
 * @author dehernandez
 *
 */
public class RptBaseEPRCComercialSqlFilter extends SqlFilter {
	
	private Long idPeriodo;


	public RptBaseEPRCComercialSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select to_number(op.numero_contrato) contrato  ");
		stringSqlQuery.append(" , vcp.ID_PERSONA, vcp.tp  ");
		stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente  ");
		stringSqlQuery.append(" , vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end) numero_cliente   ");
		
		stringSqlQuery.append(" , count(*) NUM_CREDITOS ");		
		stringSqlQuery.append(" , sum(c.valor_vehiculo + vpaf.Localizador  + vpaf.Garantia_Extendida  + vpaf.Accesorios) valor_bien ");
		stringSqlQuery.append(" , avg(c.plazo) plazo ");
		stringSqlQuery.append(" , sum(nvl(sdo.capital,0) + nvl(sdo.comision,0)) capital ");
		stringSqlQuery.append(" , sum(nvl(sdo.interes,0)) interes ");
		stringSqlQuery.append(" , sum(nvl(sdo.capital,0) + nvl(sdo.interes,0)) cartera_Total ");
		stringSqlQuery.append(" , max(bc.BK12_CLEAN) BK12_CLEAN ");
		stringSqlQuery.append(" , max(bc.BK12_NUM_CRED) BK12_NUM_CRED ");
		stringSqlQuery.append(" , max(bc.BK12_NUM_TC_ACT) BK12_NUM_TC_ACT ");
		stringSqlQuery.append(" , max(bc.NBK12_NUM_CRED) NBK12_NUM_CRED ");
		stringSqlQuery.append(" , max(bc.BK12_NUM_EXP_PAIDONTIME) BK12_NUM_EXP_PAIDONTIME ");
		stringSqlQuery.append(" , max(bc.BK12_PCT_PROMT) BK12_PCT_PROMT ");
		stringSqlQuery.append(" , max(bc.NBK12_PCT_PROMT) NBK12_PCT_PROMT ");
		stringSqlQuery.append(" , max(bc.BK12_PCT_SAT) BK12_PCT_SAT ");
		stringSqlQuery.append(" , max(bc.NBK12_PCT_SAT) NBK12_PCT_SAT ");
		stringSqlQuery.append(" , max(bc.BK24_PCT_60PLUS) BK24_PCT_60PLUS ");
		stringSqlQuery.append(" , max(bc.NBK24_PCT_60PLUS) NBK24_PCT_60PLUS ");
		stringSqlQuery.append(" , max(bc.NBK12_COMM_PCT_PLUS) NBK12_COMM_PCT_PLUS ");
		stringSqlQuery.append(" , max(bc.BK12_PCT_90PLUS) BK12_PCT_90PLUS ");
		stringSqlQuery.append(" , max(bc.BK12_DPD_PROM) BK12_DPD_PROM ");
		stringSqlQuery.append(" , max(bc.BK12_IND_QCRA) BK12_IND_QCRA ");
		stringSqlQuery.append(" , max(nvl(bc.BK12_MAX_CREDIT_AMT,0))/udi.valor BK12_MAX_CREDIT_AMT ");
		stringSqlQuery.append(" , max(bc.MONTHS_ON_FILE_BANKING) MONTHS_ON_FILE_BANKING ");
		stringSqlQuery.append(" , max(bc.MONTHS_SINCE_LAST_OPEN_BANKING) MONTHS_SINCE_LAST_OPEN_BANKING ");
		stringSqlQuery.append(" , max(bc.BK_IND_PMOR) BK_IND_PMOR ");
		stringSqlQuery.append(" , max(bc.BK24_IND_EXP) BK24_IND_EXP ");
		stringSqlQuery.append(" , max(bc.BK_12_INST) BK_12_INST ");
		stringSqlQuery.append(" , max(bc.BK_DEUDA_TOT) BK_DEUDA_TOT ");
		stringSqlQuery.append(" , max(bc.BK_DEUDA_CP) BK_DEUDA_CP ");
		stringSqlQuery.append(" , max(bc.NBK_DEUDA_TOT) NBK_DEUDA_TOT ");
		stringSqlQuery.append(" , max(bc.NBK_DEUDA_CP) NBK_DEUDA_CP ");
		stringSqlQuery.append(" , max(bc.DEUDA_TOT) DEUDA_TOT ");
		stringSqlQuery.append(" , max(bc.DEUDA_TOT_CP) DEUDA_TOT_CP  ");
		stringSqlQuery.append(" , edf.FECHA_EDO_FINAN FECHA_EDO_FINAN ");
		stringSqlQuery.append(" , max(edf.AUDITADOS) AUDITADOS ");
		stringSqlQuery.append(" , max(edf.VENTAS_ANUALES) VENTAS_ANUALES");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTILIDAD_OPERATIVA end) UTILIDAD_OPERATIVA ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.GASTOS_FINANCIEROS end) GASTOS_FINANCIEROS ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTIILIDAD_NETA end) UTILIDAD_NETA ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.ACTIVO_TOTAL end) ACTIVO_TOTAL ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.ACTIVO_CIRCULANTE end) ACTIVO_CIRCULANTE ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PASIVO_TOTAL end) PASIVO_TOTAL ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PASIVO_CIRCULANTE end) PASIVO_CIRCULANTE ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.CAPITAL_CONTABLE end) CAPITAL_CONTABLE ");
		stringSqlQuery.append(" , max(inc.AGENCIAS_CALIF) AGENCIAS_CALIF ");
		stringSqlQuery.append(" , max(inc.ESTAB_ECONOMICA) ESTAB_ECONOMICA ");
		stringSqlQuery.append(" , max(inc.CARACT_COMPETEN) CARACT_COMPETEN ");
		stringSqlQuery.append(" , max(inc.CONCENTR_CLIENTES) CONCENTR_CLIENTES ");
		stringSqlQuery.append(" , max(inc.CONCENTR_PROVEEDOR) CONCENTR_PROVEEDOR ");
		stringSqlQuery.append(" , max(inc.INDEPEND_CONSEJO_ADMN) INDEPEND_CONSEJO_ADMN ");
		stringSqlQuery.append(" , max(inc.ESTRUCTURA_ORGA) ESTRUCTURA_ORGA ");
		stringSqlQuery.append(" , max(inc.COMP_ACCIONARIA) COMP_ACCIONARIA ");
			
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join vw_pros_accesorios_financiados vpaf on po.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on po.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" left join fisicas f on vcp.id_persona = f.id_persona and vcp.tp = "+ TipoPersona.FISICA.getId());
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select ac.id_oper ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision                                ");
				stringSqlQuery.append(" from contabilidad co ");
				stringSqlQuery.append(" inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad           ");
				stringSqlQuery.append(" where ac.id_cuenta in (14080200,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100)  ");
				stringSqlQuery.append(" and co.id_periodo <= :periodo ");
				stringSqlQuery.append(" group by ac.id_oper       ");
		stringSqlQuery.append(" ) sdo on op.id_oper = sdo.id_oper ");
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select buro.id_persona, buro.tipo_persona ");
				stringSqlQuery.append(" , min(buro.BK12_CLEAN) keep (dense_rank last order by buro.id_periodo) BK12_CLEAN ");
				stringSqlQuery.append(" , min(buro.BK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) BK12_NUM_CRED ");
				stringSqlQuery.append(" , min(buro.BK12_NUM_TC_ACT) keep (dense_rank last order by buro.id_periodo) BK12_NUM_TC_ACT ");
				stringSqlQuery.append(" , min(buro.NBK12_NUM_CRED) keep (dense_rank last order by buro.id_periodo) NBK12_NUM_CRED ");
				stringSqlQuery.append(" , min(buro.BK12_NUM_EXP_PAIDONTIME) keep (dense_rank last order by buro.id_periodo) BK12_NUM_EXP_PAIDONTIME ");
				stringSqlQuery.append(" , min(buro.BK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_PROMT ");
				stringSqlQuery.append(" , min(buro.NBK12_PCT_PROMT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_PROMT ");
				stringSqlQuery.append(" , min(buro.BK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) BK12_PCT_SAT ");
				stringSqlQuery.append(" , min(buro.NBK12_PCT_SAT) keep (dense_rank last order by buro.id_periodo) NBK12_PCT_SAT ");
				stringSqlQuery.append(" , min(buro.BK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) BK24_PCT_60PLUS ");
				stringSqlQuery.append(" , min(buro.NBK24_PCT_60PLUS) keep (dense_rank last order by buro.id_periodo) NBK24_PCT_60PLUS ");
				stringSqlQuery.append(" , min(buro.NBK12_COMM_PCT_PLUS) keep (dense_rank last order by buro.id_periodo) NBK12_COMM_PCT_PLUS ");
				stringSqlQuery.append(" , min(buro.BK12_PCT_90PLUS) keep (dense_rank last order by buro.id_periodo) BK12_PCT_90PLUS ");
				stringSqlQuery.append(" , min(buro.BK12_DPD_PROM) keep (dense_rank last order by buro.id_periodo) BK12_DPD_PROM ");
				stringSqlQuery.append(" , min(buro.BK12_IND_QCRA) keep (dense_rank last order by buro.id_periodo) BK12_IND_QCRA ");
				stringSqlQuery.append(" , min(buro.BK12_MAX_CREDIT_AMT) keep (dense_rank last order by buro.id_periodo) BK12_MAX_CREDIT_AMT ");
				stringSqlQuery.append(" , min(buro.MONTHS_ON_FILE_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_ON_FILE_BANKING ");
				stringSqlQuery.append(" , min(buro.MONTHS_SINCE_LAST_OPEN_BANKING) keep (dense_rank last order by buro.id_periodo) MONTHS_SINCE_LAST_OPEN_BANKING ");
				stringSqlQuery.append(" , min(buro.BK_IND_PMOR) keep (dense_rank last order by buro.id_periodo) BK_IND_PMOR ");
				stringSqlQuery.append(" , min(buro.BK24_IND_EXP) keep (dense_rank last order by buro.id_periodo) BK24_IND_EXP ");
				stringSqlQuery.append(" , min(buro.BK_12_INST) keep (dense_rank last order by buro.id_periodo) BK_12_INST ");
				stringSqlQuery.append(" , min(buro.BK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_TOT ");
				stringSqlQuery.append(" , min(buro.BK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) BK_DEUDA_CP ");
				stringSqlQuery.append(" , min(buro.NBK_DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_TOT ");
				stringSqlQuery.append(" , min(buro.NBK_DEUDA_CP) keep (dense_rank last order by buro.id_periodo) NBK_DEUDA_CP ");
				stringSqlQuery.append(" , min(buro.DEUDA_TOT) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT ");
				stringSqlQuery.append(" , min(buro.DEUDA_TOT_CP) keep (dense_rank last order by buro.id_periodo) DEUDA_TOT_CP ");
				stringSqlQuery.append(" from fmatf_t_califica_buro buro  ");
				stringSqlQuery.append(" where buro.id_periodo <= :periodo ");				
				stringSqlQuery.append(" group by  buro.id_persona, buro.tipo_persona ");
		stringSqlQuery.append(" ) bc on vcp.id_persona = bc.id_persona and vcp.tp = bc.tipo_persona ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("     select ef.id_persona, ef.tipo_persona ");
		stringSqlQuery.append("      , min(ef.FECHA_EDO_FINAN) keep (dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN ");
		stringSqlQuery.append("      , min(ea.valor) keep (dense_rank last order by ef.id_periodo) AUDITADOS ");
		stringSqlQuery.append("      , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");
		stringSqlQuery.append("      , min(ef.UTILIDAD_OPERATIVA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_OPERATIVA ");
		stringSqlQuery.append("      , min(ef.GASTOS_FINANCIEROS) keep (dense_rank last order by ef.id_periodo) GASTOS_FINANCIEROS ");
		stringSqlQuery.append("      , min(ef.UTIILIDAD_NETA) keep (dense_rank last order by ef.id_periodo) UTIILIDAD_NETA ");
		stringSqlQuery.append("      , min(ef.ACTIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) ACTIVO_TOTAL ");
		stringSqlQuery.append("      , min(ef.ACTIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) ACTIVO_CIRCULANTE ");
		stringSqlQuery.append("      , min(ef.PASIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) PASIVO_TOTAL ");
		stringSqlQuery.append("      , min(ef.PASIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) PASIVO_CIRCULANTE ");
		stringSqlQuery.append("      , min(ef.CAPITAL_CONTABLE) keep (dense_rank last order by ef.id_periodo) CAPITAL_CONTABLE ");
		stringSqlQuery.append("     from fmatf_t_edos_financieros ef  ");
		stringSqlQuery.append("     left join EEFF_Auditados ea on ef.auditados = ea.clave ");
		stringSqlQuery.append("     where ef.id_periodo <= :periodo ");
		stringSqlQuery.append("     group by  ef.id_persona, ef.tipo_persona ");
		stringSqlQuery.append(") edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("     select ic.id_persona, ic.tipo_persona ");
		stringSqlQuery.append("      , min(cac.valor) keep (dense_rank last order by ic.id_periodo) AGENCIAS_CALIF ");
		stringSqlQuery.append("      , min(ic.ESTAB_ECONOMICA) keep (dense_rank last order by ic.id_periodo) ESTAB_ECONOMICA ");
		stringSqlQuery.append("      , min(ccc.valor) keep (dense_rank last order by ic.id_periodo) CARACT_COMPETEN ");
		stringSqlQuery.append("      , min(ccli.valor) keep (dense_rank last order by ic.id_periodo) CONCENTR_CLIENTES ");
		stringSqlQuery.append("      , min(cprv.valor) keep (dense_rank last order by ic.id_periodo) CONCENTR_PROVEEDOR ");
		stringSqlQuery.append("      , min(cica.valor) keep (dense_rank last order by ic.id_periodo) INDEPEND_CONSEJO_ADMN ");
		stringSqlQuery.append("      , min(ceo.valor) keep (dense_rank last order by ic.id_periodo) ESTRUCTURA_ORGA ");
		stringSqlQuery.append("      , min(cca.valor) keep (dense_rank last order by ic.id_periodo) COMP_ACCIONARIA ");
		stringSqlQuery.append("     from fmatf_t_inf_cualitativa ic ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Agencias_calific cac on ic.agencias_calif = cac.clave  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Caract_Competencia ccc on ic.caract_competen = ccc.clave  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Concentr_Clientes ccli on ic.concentr_clientes = ccli.clave  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Concentr_Proveedor cprv on ic.concentr_proveedor = cprv.clave  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Indep_Consejo_Admn cica on ic.independ_consejo_admn = cica.clave  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Estruc_Org ceo on ic.estructura_orga = ceo.clave  ");
		stringSqlQuery.append("     left join FMATF_T_CAT_Comp_Accionaria cca on ic.comp_accionaria = cca.clave ");
		stringSqlQuery.append("     where ic.id_periodo <= :periodo ");
		stringSqlQuery.append("     group by  ic.id_persona, ic.tipo_persona ");
		stringSqlQuery.append(") inc on vcp.id_persona = inc.id_persona and vcp.tp = inc.tipo_persona ");
		stringSqlQuery.append(" left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select last_day(mcv.fecha_cotizacion) fecha_ult_cot ");
		stringSqlQuery.append("    , max(mcv.valor) keep (dense_rank last order by mcv.fecha_cotizacion) valor  ");
		stringSqlQuery.append("    from fmatf_t_mercado_cambi_val mcv  ");
		stringSqlQuery.append("    left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo  ");
		stringSqlQuery.append("    where mcv.id_indicador = 3  and trunc(mcv.fecha_cotizacion) <= trunc(cpc.fecha_fin) ");
		stringSqlQuery.append("    group by last_day(mcv.fecha_cotizacion) ");
		stringSqlQuery.append(") udi on cpc.fecha_fin = udi.fecha_ult_cot ");		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where op.id_tipo_cartera = :tipoCartera ");
		stringSqlQuery.append(" and op.id_propietario = :propietario ");
		stringSqlQuery.append(" and trunc(op.fecha_activacion) <= cpc.fecha_fin ");
		stringSqlQuery.append(" group by to_number(op.numero_contrato), vcp.ID_PERSONA, vcp.tp, ");
		stringSqlQuery.append(" CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END  ");
		stringSqlQuery.append(" , vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end), udi.valor, edf.FECHA_EDO_FINAN ");
		stringSqlQuery.append(" order by  vcp.ID_PERSONA,vcp.tp  ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", idPeriodo);
		query.setParameter("propietario", Propietario.FINANMADRID.getId());
		query.setParameter("tipoCartera", TipoCartera.COMERCIAL.getId());
		query.setParameterList("estatusCartera", ConstantesContable.CARTERA_VIVA);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
 		query.addEntity(SqlEPRCBaseComercialRpt.class);
	}


	



}
