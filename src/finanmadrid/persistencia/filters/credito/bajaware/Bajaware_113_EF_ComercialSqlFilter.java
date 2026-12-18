package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_113_EFComercial;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_113_EF_ComercialSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private RptUniverso universo;
	
	public Bajaware_113_EF_ComercialSqlFilter(Long periodo, Propietario propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}

	public Bajaware_113_EF_ComercialSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("       select ('FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,2,'M','F')) IdCli ");
		stringSqlQuery.append("       , to_char(nvl(edf.FECHA_EDO_FINAN,to_date('31122012','ddmmrrrr')),'dd/mm/yyyy') FchEEFF ");
		stringSqlQuery.append("       , '3' TipoEEFF ");
		stringSqlQuery.append("       , '1' DenEEFF     ");
		stringSqlQuery.append("       , '0' MonEEFF     ");

		stringSqlQuery.append("       , nvl(edf.VENTAS_ANUALES,in_ec_mo.facturacion_ultimo_ejercicio)  Ingresos ");
		stringSqlQuery.append("       , nvl(edf.UTILIDAD_OPERATIVA ,case when in_ec_mo.utilidad_ultimo_ejercicio > 0 then in_ec_mo.utilidad_ultimo_ejercicio else 1 end) UtilidadOpe ");
		stringSqlQuery.append("       , nvl(in_ec_mo.otros_pasivos ,0) DepryAmor ");
		stringSqlQuery.append("       , nvl(edf.GASTOS_FINANCIEROS ,0)  GstFin ");
		stringSqlQuery.append("       , nvl(edf.UTIILIDAD_NETA ,case when in_ec_mo.utilidad_ultimo_ejercicio > 0 then in_ec_mo.utilidad_ultimo_ejercicio else 1 end)  UtilidadNet ");
		stringSqlQuery.append("       , nvl(edf.ACTIVO_TOTAL ,in_ec_mo.activo) ActivoTot ");
		stringSqlQuery.append("       , nvl(edf.ACTIVO_CIRCULANTE ,in_ec_mo.activo_circulante) ActivoCir ");
		stringSqlQuery.append("       , nvl(edf.PASIVO_CIRCULANTE ,in_ec_mo.pasivo) PasivoCir ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("      select distinct v.id_persona, v.rfc, v.tp ");
		stringSqlQuery.append("      from vw_clientes_prospecto v  ");
		stringSqlQuery.append("      inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = v.id_pros_oper and pr_op.cve_status in (:carteraViva)  ");
		stringSqlQuery.append("      inner join operaciones oper on oper.id_pros_oper = v.ID_PROS_OPER and oper.id_tipo_cartera = 2 and oper.id_propietario in (:propietario) ");
		stringSqlQuery.append("      inner join fmatf_t_cat_propietario cp on oper.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("      left join fisicas f on v.id_persona = f.id_persona and v.tp = 1 ");
		
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("  left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}
		stringSqlQuery.append("      where (v.tp = 2 or (v.tp = 1 and f.actividad_empresarial = 1)) ");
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
		stringSqlQuery.append(") vcp  ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     select pr_op.rfc ");
		stringSqlQuery.append("            , min(nvl(ccb.clave_banxico,0)) keep (dense_rank last order by  pr_op.fecha_entrada) clave_banxico  ");
		stringSqlQuery.append("            , min(nvl(iem.num_empleados,0)) keep (dense_rank last order by  pr_op.fecha_entrada) num_empleados ");
		stringSqlQuery.append("            , min(nvl(iem.activo,0)) keep (dense_rank last order by  pr_op.fecha_entrada) activo ");
		stringSqlQuery.append("            , min(nvl(iem.activo_circulante,0)) keep (dense_rank last order by  pr_op.fecha_entrada) activo_circulante ");
		stringSqlQuery.append("            , min(nvl(iem.pasivo,0)) keep (dense_rank last order by  pr_op.fecha_entrada) pasivo ");
		stringSqlQuery.append("            , min(nvl(iem.otros_pasivos,0)) keep (dense_rank last order by  pr_op.fecha_entrada) otros_pasivos ");
		stringSqlQuery.append("            , min(nvl(iem.utilidad_ultimo_ejercicio,0)) keep (dense_rank last order by  pr_op.fecha_entrada) utilidad_ultimo_ejercicio ");
		stringSqlQuery.append("            , min(nvl(iem.facturacion_ultimo_ejercicio,0)) keep (dense_rank last order by  pr_op.fecha_entrada) facturacion_ultimo_ejercicio ");
		stringSqlQuery.append("     from inf_economica_moral iem ");
		stringSqlQuery.append("     inner join prospecto p on iem.id_iem = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 15    ");
		stringSqlQuery.append("     inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = p.id_pros_oper and pr_op.cve_status in (:carteraViva)   ");
		stringSqlQuery.append("     left join cat_claves_banxico ccb on iem.cve_clave_banxico = ccb.cve_clave_banxico and ccb.CVE_TIPO_BANXICO = 7 and ccb.nombre_banxico like '%FINAN%' ");
		stringSqlQuery.append("     group by pr_op.rfc  ");
		stringSqlQuery.append(") in_ec_mo on vcp.rfc = in_ec_mo.rfc ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("     select ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append("      , min(ef.FECHA_EDO_FINAN) keep (dense_rank last order by ef.id_periodo) FECHA_EDO_FINAN  ");
		stringSqlQuery.append("      , min(ea.valor) keep (dense_rank last order by ef.id_periodo) AUDITADOS  ");
		stringSqlQuery.append("      , min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES  ");
		stringSqlQuery.append("      , min(ef.UTILIDAD_OPERATIVA) keep (dense_rank last order by ef.id_periodo) UTILIDAD_OPERATIVA  ");
		stringSqlQuery.append("      , min(ef.GASTOS_FINANCIEROS) keep (dense_rank last order by ef.id_periodo) GASTOS_FINANCIEROS  ");
		stringSqlQuery.append("      , min(ef.UTIILIDAD_NETA) keep (dense_rank last order by ef.id_periodo) UTIILIDAD_NETA  ");
		stringSqlQuery.append("      , min(ef.ACTIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) ACTIVO_TOTAL  ");
		stringSqlQuery.append("      , min(ef.ACTIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) ACTIVO_CIRCULANTE  ");
		stringSqlQuery.append("      , min(ef.PASIVO_TOTAL) keep (dense_rank last order by ef.id_periodo) PASIVO_TOTAL  ");
		stringSqlQuery.append("      , min(ef.PASIVO_CIRCULANTE) keep (dense_rank last order by ef.id_periodo) PASIVO_CIRCULANTE  ");
		stringSqlQuery.append("      , min(ef.CAPITAL_CONTABLE) keep (dense_rank last order by ef.id_periodo) CAPITAL_CONTABLE  ");
		stringSqlQuery.append("     from fmatf_t_edos_financieros ef   ");
		stringSqlQuery.append("     left join EEFF_Auditados ea on ef.auditados = ea.clave  ");
		stringSqlQuery.append("     group by  ef.id_persona, ef.tipo_persona  ");
		stringSqlQuery.append(") edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona "); 


		 
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			query.setParameter("periodo", periodo);
		}
		
		if (RptUniverso.CARTERA_VIVA.equals(universo)) {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		} else {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_COMPLETA);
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
		query.addEntity(SqlBajaware_113_EFComercial.class);
	}
}
