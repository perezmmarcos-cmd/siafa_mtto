package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
//import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;

/**
 * 
 * @author AMARROQUIN
 * @author MCHAVEZ
 *
 */
public class BaseEPRCIpanCiComercialSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long idOper;
	private String fechaFin;


	public BaseEPRCIpanCiComercialSqlFilter(Long idPeriodo, String fechaFin) {
		super();
		this.idPeriodo = idPeriodo;
		this.fechaFin = fechaFin;
	}
	
	public BaseEPRCIpanCiComercialSqlFilter(Long idPeriodo, Long idOper) {
		super();
		this.idPeriodo = idPeriodo;
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.id_oper  ");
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
		//stringSqlQuery.append(" , max(nvl(bc.BK12_MAX_CREDIT_AMT,0))/udi.valor BK12_MAX_CREDIT_AMT ");
		stringSqlQuery.append(" , max(case when bc.BK12_MAX_CREDIT_AMT = null then bc.BK12_MAX_CREDIT_AMT else bc.BK12_MAX_CREDIT_AMT/udi.valor end) BK12_MAX_CREDIT_AMT ");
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
		stringSqlQuery.append(" , max(edf.VENTAS_ANUALES) VENTAS_ANUALES ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTILIDAD_OPERATIVA end) UTILIDAD_OPERATIVA ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.GASTOS_FINANCIEROS end) GASTOS_FINANCIEROS ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTIILIDAD_NETA end) UTILIDAD_NETA ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.ACTIVO_TOTAL end) ACTIVO_TOTAL ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.ACTIVO_CIRCULANTE end) ACTIVO_CIRCULANTE ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PASIVO_TOTAL end) PASIVO_TOTAL ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PASIVO_CIRCULANTE end) PASIVO_CIRCULANTE ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.CAPITAL_CONTABLE end) CAPITAL_CONTABLE ");
		
		stringSqlQuery.append(" , max(edf.SCIAN) SCIAN  ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.CTAS_Y_DOCS_POR_COBRAR end) CTAS_Y_DOCS_POR_COBRAR "); 
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.EFECTIVO end) EFECTIVO  ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.GASTOS_POR_INTERESES end) GASTOS_POR_INTERESES  ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.INVERSIONES_A_CORTO end) INVERSIONES_A_CORTO  ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PROPIEDAD_PLANTA_EQUIPO end) PROPIEDAD_PLANTA_EQUIPO "); 
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PROVEEDORES end) PROVEEDORES  ");
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.PRESTAMOS_A_CORTO end) PRESTAMOS_A_CORTO "); 
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.COSTO_DE_VENTAS end) COSTO_DE_VENTAS ");          
		stringSqlQuery.append(" , max(case when trunc(edf.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18) then edf.UTILIDAD_BRUTA end) UTILIDAD_BRUTA ");		
		
		stringSqlQuery.append(" , max(inc.AGENCIAS_CALIF) AGENCIAS_CALIF ");
		stringSqlQuery.append(" , max(inc.ESTAB_ECONOMICA) ESTAB_ECONOMICA ");
		stringSqlQuery.append(" , max(inc.CARACT_COMPETEN) CARACT_COMPETEN ");
		stringSqlQuery.append(" , max(inc.CONCENTR_CLIENTES) CONCENTR_CLIENTES ");
		stringSqlQuery.append(" , max(inc.CONCENTR_PROVEEDOR) CONCENTR_PROVEEDOR ");
		stringSqlQuery.append(" , max(inc.INDEPEND_CONSEJO_ADMN) INDEPEND_CONSEJO_ADMN ");
		stringSqlQuery.append(" , max(inc.ESTRUCTURA_ORGA) ESTRUCTURA_ORGA ");
		stringSqlQuery.append(" , max(inc.COMP_ACCIONARIA) COMP_ACCIONARIA ");
		
		stringSqlQuery.append(" , max(inc.FINANCIEROS_AUDITADOS) FINANCIEROS_AUDITADOS ");
		
		stringSqlQuery.append(" , max(udi.valor) udi ");
		
		stringSqlQuery.append(", nvl(ria.recibos_impagados,0) recibos_impagados ");
		
		stringSqlQuery.append(", CASE WHEN nvl(ria.recibos_impagados, 0) between 0 and 1 THEN  1 ELSE ");
		stringSqlQuery.append("  CASE WHEN nvl(ria.recibos_impagados, 0) between 2 and 3 THEN 2 ELSE 3 END END etapa ");
		stringSqlQuery.append(", ct.tasa_base tasa_interes ");
		stringSqlQuery.append(", amrt.fecha_fin fecha_fin ");
		
		stringSqlQuery.append(", rias.fecha_vto_pago ria ");
		stringSqlQuery.append(", rias.dias_atraso ");
		stringSqlQuery.append(", amrtf.fecha_fin_actual ");			
			
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join vw_pros_accesorios_financiados vpaf on po.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on po.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		
		stringSqlQuery.append("inner join condiciones_tarifa ct on c.id_condicion = ct.id_condicion ");
		
		stringSqlQuery.append(" left join fisicas f on vcp.id_persona = f.id_persona and vcp.tp = "+ TipoPersona.FISICA.getId());
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		
		stringSqlQuery.append("left join (select max(a.fecha_fin) fecha_fin, a.id_oper ");
		stringSqlQuery.append("		from amortizaciones a ");
		stringSqlQuery.append("     group by a.id_oper ");
		stringSqlQuery.append(") amrt on amrt.id_oper = op.id_oper ");
		
		//FECHA ACTUAL VENCIMIENTO
		stringSqlQuery.append("left join (select max(a.fecha_fin) + 1 fecha_fin_actual, a.id_oper "); 
		stringSqlQuery.append("		from amortizaciones a "); 
		stringSqlQuery.append("		group by a.id_oper ");
		stringSqlQuery.append(") amrtf on amrtf.id_oper = op.id_oper ");
		
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select ac.id_oper ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,13720600,13720500) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision                                ");
				stringSqlQuery.append(" from contabilidad co ");
				stringSqlQuery.append(" inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad           ");
				stringSqlQuery.append(" where ac.id_cuenta in (14080200,14080201,14010309,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,13720600,13720500)  ");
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
		stringSqlQuery.append("      , min(ef.auditados) keep (dense_rank last order by ef.id_periodo) AUDITADOS ");
		stringSqlQuery.append("      , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");
		stringSqlQuery.append("      , min(ef.UTILIDAD_OPERATIVA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_OPERATIVA ");
		stringSqlQuery.append("      , min(ef.GASTOS_FINANCIEROS) keep (dense_rank last order by ef.id_periodo) GASTOS_FINANCIEROS ");
		stringSqlQuery.append("      , min(ef.UTIILIDAD_NETA) keep (dense_rank last order by ef.id_periodo) UTIILIDAD_NETA ");
		stringSqlQuery.append("      , min(ef.ACTIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) ACTIVO_TOTAL ");
		stringSqlQuery.append("      , min(ef.ACTIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) ACTIVO_CIRCULANTE ");
		stringSqlQuery.append("      , min(ef.PASIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) PASIVO_TOTAL ");
		stringSqlQuery.append("      , min(ef.PASIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) PASIVO_CIRCULANTE ");
		stringSqlQuery.append("      , min(ef.CAPITAL_CONTABLE) keep (dense_rank last order by ef.id_periodo) CAPITAL_CONTABLE ");
		
		stringSqlQuery.append("      , min(ef.SCIAN) keep (dense_rank last order by ef.id_periodo) SCIAN  ");
		stringSqlQuery.append("      , min(ef.Ctas_y_Docs_Por_Cobrar) keep (dense_rank last order by ef.id_periodo) Ctas_y_Docs_Por_Cobrar  ");
		stringSqlQuery.append("      , min(ef.EFECTIVO) keep (dense_rank last order by ef.id_periodo) EFECTIVO  ");
		stringSqlQuery.append("      , min(ef.GASTOS_POR_INTERESES) keep (dense_rank last order by ef.id_periodo) GASTOS_POR_INTERESES  ");
		stringSqlQuery.append("      , min(ef.INVERSIONES_A_CORTO) keep (dense_rank last order by ef.id_periodo) INVERSIONES_A_CORTO  ");
		stringSqlQuery.append("      , min(ef.PROPIEDAD_PLANTA_EQUIPO) keep (dense_rank last order by ef.id_periodo) PROPIEDAD_PLANTA_EQUIPO  ");
		stringSqlQuery.append("      , min(ef.PROVEEDORES) keep (dense_rank last order by ef.id_periodo) PROVEEDORES  ");
		stringSqlQuery.append("      , min(ef.PRESTAMOS_A_CORTO) keep (dense_rank last order by ef.id_periodo) PRESTAMOS_A_CORTO  ");
		stringSqlQuery.append("      , min(ef.COSTO_DE_VENTAS) keep (dense_rank last order by ef.id_periodo) COSTO_DE_VENTAS  ");
		stringSqlQuery.append("      , min(ef.UTILIDAD_BRUTA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_BRUTA 		 ");
		
		stringSqlQuery.append("     from fmatf_t_edos_financieros ef  ");
//		stringSqlQuery.append("     left join EEFF_Auditados ea on ef.auditados = ea.clave ");
		//stringSqlQuery.append(" 	left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("     where ef.id_periodo <= :periodo ");
//		stringSqlQuery.append("     and trunc(ef.FECHA_EDO_FINAN) > add_months(vfpc.fecha_fin,-18)  ");
		stringSqlQuery.append("     group by  ef.id_persona, ef.tipo_persona ");
		stringSqlQuery.append(") edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("     select ic.id_persona, ic.tipo_persona ");
		stringSqlQuery.append("      , min(ic.AGENCIAS_CALIF) keep (dense_rank last order by ic.id_periodo) AGENCIAS_CALIF ");
		stringSqlQuery.append("      , min(ic.ESTAB_ECONOMICA) keep (dense_rank last order by ic.id_periodo) ESTAB_ECONOMICA ");
		stringSqlQuery.append("      , min(ic.CARACT_COMPETEN) keep (dense_rank last order by ic.id_periodo) CARACT_COMPETEN ");
		stringSqlQuery.append("      , min(ic.CONCENTR_CLIENTES) keep (dense_rank last order by ic.id_periodo) CONCENTR_CLIENTES ");
		stringSqlQuery.append("      , min(ic.CONCENTR_PROVEEDOR) keep (dense_rank last order by ic.id_periodo) CONCENTR_PROVEEDOR ");
		stringSqlQuery.append("      , min(ic.INDEPEND_CONSEJO_ADMN) keep (dense_rank last order by ic.id_periodo) INDEPEND_CONSEJO_ADMN ");
		stringSqlQuery.append("      , min(ic.ESTRUCTURA_ORGA) keep (dense_rank last order by ic.id_periodo) ESTRUCTURA_ORGA ");
		stringSqlQuery.append("      , min(ic.COMP_ACCIONARIA) keep (dense_rank last order by ic.id_periodo) COMP_ACCIONARIA ");
		
		stringSqlQuery.append("      , min(ic.financieros_auditados) keep (dense_rank last order by ic.id_periodo) FINANCIEROS_AUDITADOS ");
		
		stringSqlQuery.append("     from fmatf_t_inf_cualitativa ic ");
		//stringSqlQuery.append("     left join FMATF_T_CAT_Agencias_calific cac on ic.agencias_calif = cac.clave  ");
		//stringSqlQuery.append("     left join FMATF_T_CAT_Caract_Competencia ccc on ic.caract_competen = ccc.clave  ");
		//stringSqlQuery.append("     left join FMATF_T_CAT_Concentr_Clientes ccli on ic.concentr_clientes = ccli.clave  ");
		//stringSqlQuery.append("     left join FMATF_T_CAT_Concentr_Proveedor cprv on ic.concentr_proveedor = cprv.clave  ");
		//stringSqlQuery.append("     left join FMATF_T_CAT_Indep_Consejo_Admn cica on ic.independ_consejo_admn = cica.clave  ");
		//stringSqlQuery.append("     left join FMATF_T_CAT_Estruc_Org ceo on ic.estructura_orga = ceo.clave  ");
		//stringSqlQuery.append("     left join FMATF_T_CAT_Comp_Accionaria cca on ic.comp_accionaria = cca.clave       ");
		stringSqlQuery.append("     where ic.id_periodo <= :periodo ");
		stringSqlQuery.append("     group by  ic.id_persona, ic.tipo_persona  ");
		stringSqlQuery.append(") inc on vcp.id_persona = inc.id_persona and vcp.tp = inc.tipo_persona ");
		stringSqlQuery.append(" left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo  ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select last_day(mcv.fecha_cotizacion) fecha_ult_cot ");
		stringSqlQuery.append("    , max(mcv.valor) keep (dense_rank last order by mcv.fecha_cotizacion) valor  ");
		stringSqlQuery.append("    from fmatf_t_mercado_cambi_val mcv  ");
		stringSqlQuery.append("    where mcv.id_indicador = 3  ");
		stringSqlQuery.append("    group by last_day(mcv.fecha_cotizacion) ");
		stringSqlQuery.append(") udi on cpc.fecha_fin = udi.fecha_ult_cot ");
		
		
		//DIAS DE ATRASO Y RIA
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("			    SELECT opers.id_oper "); 
		stringSqlQuery.append("			    , riac.fecha_vencimiento_pago fecha_vto_pago ");
		stringSqlQuery.append("	    		, riac.meses_atraso ");
		stringSqlQuery.append("			    , CASE WHEN riac.meses_atraso = 0 THEN 0 ELSE to_date(:fechaFin,'dd/MM/yyyy') - riac.fecha_vencimiento_pago + 1 END dias_atraso ");
		stringSqlQuery.append("			    , tc.descripcion tipo_cartera ");
		stringSqlQuery.append("			    from operaciones opers ");
		stringSqlQuery.append("			    inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper "); 
		stringSqlQuery.append("			    inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera "); 
		stringSqlQuery.append("			    left outer join (SELECT a.id_oper ");
		stringSqlQuery.append("			                     ,max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("			                     ,min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(TO_DATE(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("			                     then a.fecha_fin else add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),-1) end)+1 fecha_vencimiento_pago  ");
		stringSqlQuery.append("			                     ,max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("			                     then MONTHS_BETWEEN(trunc(to_date(:fechaFin,'dd/MM/yyyy')),a.fecha_fin) else 0 end) meses_atraso   ");
		stringSqlQuery.append("			                     ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio  ");
		stringSqlQuery.append("			                     ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible  ");
		stringSqlQuery.append("			                     ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial ");
		stringSqlQuery.append("			                     ,sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
		stringSqlQuery.append("			                     FROM amortizaciones a ");
		stringSqlQuery.append("			                     LEFT OUTER JOIN (SELECT ca.id_oper ");  
		stringSqlQuery.append("			                                      ,ca.numero_recibo ");
		stringSqlQuery.append("			                                      ,max(c.fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");  
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.interes,0)) cobro_amort_interes ");
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.iva,0)) cobro_amort_iva ");
		stringSqlQuery.append("			                                      ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");   
		stringSqlQuery.append("			                                      FROM cobros_amortizacion ca ");
		stringSqlQuery.append("			                                      inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");  
		stringSqlQuery.append("			                                      inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= TO_DATE(:fechaFin,'dd/MM/yyyy') ");  
		stringSqlQuery.append("			                                      GROUP BY ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("			                     ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");   
		stringSqlQuery.append("			                     group by a.id_oper ");
		stringSqlQuery.append("		) riac on opers.id_oper = riac.id_oper ");
		stringSqlQuery.append(") rias on op.id_oper = rias.id_oper ");		
		
		
		stringSqlQuery.append("left outer join (  ");
		stringSqlQuery.append("      SELECT a.id_oper ");
		stringSqlQuery.append("      , max(MONTHS_BETWEEN(cpc.fecha_fin,a.fecha_fin)) meses_atraso            ");
		stringSqlQuery.append("      , count(*) recibos_impagados ");
		stringSqlQuery.append("      FROM amortizaciones a ");
		stringSqlQuery.append("      left join operaciones op on a.id_oper = op.id_oper ");
		stringSqlQuery.append("      left join (  ");
		stringSqlQuery.append("            SELECT ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("            ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("            FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("            left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("            left join cobros c on dc.id_cobro = c.id_cobro  ");
		stringSqlQuery.append("            left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo ");
		stringSqlQuery.append("            where trunc(c.fecha_cobro) <= cpc.fecha_fin ");
		stringSqlQuery.append("            GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("      ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo   ");
		stringSqlQuery.append("      left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo ");
		stringSqlQuery.append("      where ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
		stringSqlQuery.append("      and a.fecha_fin <= add_months(cpc.fecha_fin,-1)   ");
		//stringSqlQuery.append("      and op.id_tipo_cartera = :tipoCartera and op.id_propietario in (2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34)  ");
		stringSqlQuery.append("      and op.id_tipo_cartera = :tipoCartera and op.id_propietario = 44 ");
		stringSqlQuery.append("      group by a.id_oper ");
		stringSqlQuery.append(") ria on op.id_oper = ria.id_oper ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where op.id_tipo_cartera = :tipoCartera ");
		//stringSqlQuery.append(" and op.id_propietario in (2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24,25,26,27,28,29,30,31,32,33,34,35,36,37,38) ");
		stringSqlQuery.append(" and op.id_propietario = 44 ");		
		stringSqlQuery.append(" and trunc(op.fecha_activacion) <= cpc.fecha_fin "); 
		//stringSqlQuery.append(" and op.id_oper = 40647 ");
		if (idOper != null) {
			stringSqlQuery.append(" and op.id_oper = :idOper ");
		}
		
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", idPeriodo);
		//query.setParameter("propietario", Propietario.CIBANCO.getId());
		query.setParameter("tipoCartera", TipoCartera.COMERCIAL.getId());
		query.setParameterList("estatusCartera", ConstantesContable.CARTERA_VIVA);
		query.setParameter("fechaFin", fechaFin);
		if (idOper != null) {
			query.setParameter("idOper", idOper);	
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by op.id_oper, vcp.ID_PERSONA, vcp.tp, ");
		stringSqlQuery.append(" CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END  ");
		stringSqlQuery.append(" , vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end), udi.valor, edf.FECHA_EDO_FINAN, ria.recibos_impagados ");

		stringSqlQuery.append(", CASE WHEN nvl(ria.recibos_impagados, 0) = 0 THEN  1 ELSE ");
		stringSqlQuery.append("  CASE WHEN nvl(ria.recibos_impagados, 0) between 1 and 3 THEN 2 ELSE 3 END END ");
		stringSqlQuery.append(", ct.tasa_base ");
		stringSqlQuery.append(", amrt.fecha_fin ");	
		stringSqlQuery.append(", rias.fecha_vto_pago ");
		stringSqlQuery.append(", rias.dias_atraso ");
		stringSqlQuery.append(", amrtf.fecha_fin_actual ");
		
		stringSqlQuery.append(" order by  vcp.ID_PERSONA, vcp.tp  ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
 		query.addEntity(SqlEPRCBaseComercial.class);
	}


	



}
