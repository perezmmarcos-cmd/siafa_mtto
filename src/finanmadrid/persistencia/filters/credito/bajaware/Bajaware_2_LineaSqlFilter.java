package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_2_Linea;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_2_LineaSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private RptUniverso universo;
	
	public Bajaware_2_LineaSqlFilter(Long periodo, Propietario propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}

	public Bajaware_2_LineaSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("select 'FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,2,'M.2270.',decode(fi.actividad_empresarial,1,'F.2270.','F.2120.')) || trim(to_char (oper.id_pros_oper,'000000')) IdLine ");
		stringSqlQuery.append("       , 'FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,1,'F','M') IdCli ");
		stringSqlQuery.append("       , decode(oper.id_tipo_cartera,1,'2','1') Cartera ");
		stringSqlQuery.append("       , '7' Orig ");
		stringSqlQuery.append("       , '4' TLine ");
		stringSqlQuery.append("       , to_char(oper.fecha_firma,'dd/mm/yyyy') FchAutLin ");
		stringSqlQuery.append("       , to_char(oper.fecha_activacion,'dd/mm/yyyy') FchLimDis ");
		stringSqlQuery.append("       , to_char(a.fecha_vto,'dd/mm/yyyy') FchVtoLin ");
		stringSqlQuery.append("       , to_char (mf.monto,'999999999') MontoLin ");
		stringSqlQuery.append("       , '0' DivLin ");
		stringSqlQuery.append("       , '1' PrelPag ");
		stringSqlQuery.append("       , '1' Revocab ");
		stringSqlQuery.append("       , 'CR_Auto' ProdLin ");
		stringSqlQuery.append("       , case when ve.usado <> 'N' then '13' else '14' end  Destino ");
		stringSqlQuery.append("       , '5' FrecPagCap ");
		stringSqlQuery.append("       , '5' FrecPagInt ");
		stringSqlQuery.append("       , 'FIJA' TTasa ");
		stringSqlQuery.append("       , '999' TasaRef ");
		stringSqlQuery.append("       , '0' AjusTasa ");
		stringSqlQuery.append("       , '110' OpAjust ");
		stringSqlQuery.append("       , '0' GraciaCap     ");
		stringSqlQuery.append("       , '0' GraciaInt ");
		stringSqlQuery.append("       , paf.Comision_Apertura ComxApertMnt ");
		stringSqlQuery.append("       , co_ta.comision_apertura ComxApertPrcn ");
		stringSqlQuery.append("       , oper.id_pros_oper ConsecLin ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospecto_operaciones po   ");
		stringSqlQuery.append("inner join operaciones oper on po.id_pros_oper = oper.id_pros_oper and oper.id_propietario in (:propietario) ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on oper.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left outer join fisicas fi on vcp.id_persona = fi.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("left outer join vw_pros_accesorios_financiados paf on po.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append("left outer join vw_monto_financiado mf on po.id_pros_oper = mf.id_pros_oper ");
		stringSqlQuery.append("left outer join vw_pros_vehiculo_cotizacion ve_co on po.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("left outer join vehiculos ve on ve_co.id_vehiculo = ve.id_vehiculo ");
		stringSqlQuery.append("left outer join cotizaciones cot on ve_co.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("left outer join condiciones_tarifa co_ta on cot.id_condicion = co_ta.id_condicion ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("      select amo.id_oper, max(amo.fecha_fin) fecha_vto ");
		stringSqlQuery.append("      from amortizaciones amo  ");
		stringSqlQuery.append("      group by amo.id_oper ");
		stringSqlQuery.append(") a on oper.id_oper = a.id_oper ");
		
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
				
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario){
			case FINANMADRID:
				stringSqlQuery.append("where trunc(oper.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes			
				break;
			case CIBANCO:
			case MULTIVA:
				stringSqlQuery.append("where (trunc(cp.fecha_venta) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes
				stringSqlQuery.append("or trunc(oper.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin) ");//Altas del mes
				break;
			}
		} else if (RptUniverso.CARTERA_VIVA.equals(universo)) {
			stringSqlQuery.append("where po.cve_status in (:carteraViva) ");//CarteraViva
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			query.setParameter("periodo", periodo);
		}
		
		if (RptUniverso.CARTERA_VIVA.equals(universo)) {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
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
		query.addEntity(SqlBajaware_2_Linea.class);
	}
}
