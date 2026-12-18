package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_4_Credito;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_4_CreditoSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private RptUniverso universo;
	
	public Bajaware_4_CreditoSqlFilter(Long periodo, Propietario propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}

	public Bajaware_4_CreditoSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("       Select oper.numero_contrato IdCred ");
		stringSqlQuery.append("       , 'FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,2,'M.2270.',decode(fi.actividad_empresarial,1,'F.2270.','F.2120.')) || trim(to_char (oper.id_pros_oper,'000000')) IdLine ");
		stringSqlQuery.append("       , '132' TipoAlta ");
		stringSqlQuery.append("       , to_char(oper.fecha_activacion,'dd/mm/yyyy') FchDisp ");
		stringSqlQuery.append("       , to_char((select max(amo.fecha_fin) from amortizaciones amo where amo.id_oper = oper.id_oper ),'dd/mm/yyyy') FchVnto ");
		stringSqlQuery.append("       , '0' Mon ");
		stringSqlQuery.append("       , to_char(mf.monto,'999999999') MontoOr ");
		stringSqlQuery.append("       , ppa.ppa totPags ");
		stringSqlQuery.append("       , 'FALSE' Reest ");
		stringSqlQuery.append("       , null    NumRes ");
		stringSqlQuery.append("       , null    CredRes ");
		stringSqlQuery.append("       , case when pr_op.cve_status = 19 then '7' when pr_op.cve_status = 23 then '4' else '0' end SitLeg ");
		stringSqlQuery.append("		  , trim(oper.identificador_cnbv) || case when length(to_char(oper.consecutivo_cnbv)) < 4 then lpad(to_char(oper.consecutivo_cnbv),3,'0') else to_char(oper.consecutivo_cnbv) end  Ident_Credito_CNBV  ");
		stringSqlQuery.append("		  , to_char(t.tasa_anual,'0.999999') tasa_anual ");
		stringSqlQuery.append("		  , to_char(cat.originacion,'0.999999') cat_originacion ");
		stringSqlQuery.append("		  , to_char(cat.promocion,'0.999999') cat_promocion ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones oper ");
		stringSqlQuery.append("inner join prospecto_operaciones pr_op on pr_op.id_pros_oper = oper.id_pros_oper and pr_op.cve_status in (:carteraViva) ");
		stringSqlQuery.append("left join fmatf_t_cat_propietario cp on oper.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("left join vw_clientes_prospecto vcp on pr_op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left join vw_monto_financiado mf on pr_op.id_pros_oper = mf.id_pros_oper ");
		stringSqlQuery.append("left join fisicas fi on vcp.id_persona = fi.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("left join vw_pros_accesorios_financiados paf on pr_op.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append("left join fmatf_t_ppa ppa on  oper.id_oper = ppa.id_oper ");
		stringSqlQuery.append("left join vw_tasas_operaciones t on oper.id_oper = t.id_oper ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("		select op.id_oper, c.cat/100 originacion, nvl(ct.cat,c.cat/100) promocion ");
		stringSqlQuery.append("		from operaciones op ");
		stringSqlQuery.append("		left join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("		left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("		left join ( ");
		stringSqlQuery.append("		    select ccd.id_oper, max(ccd.cat) keep (dense_rank first order by cc.fecha desc) cat "); 
		stringSqlQuery.append("		    from fmatf_t_calculo_cat_detalle ccd ");
		stringSqlQuery.append("		    left join fmatf_t_calculo_cat cc on ccd.id_cat = cc.id_cat "); 
		stringSqlQuery.append("		    group by ccd.id_oper ");
		stringSqlQuery.append("		) ct on op.id_oper = ct.id_oper ");
		stringSqlQuery.append(") cat on oper.id_oper = cat.id_oper ");
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where oper.id_propietario in (:propietario)  ");
		
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario) {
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
		stringSqlQuery.append("order by IdCred ");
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
		
		if (propietario != null) {
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBajaware_4_Credito.class);
	}
}
