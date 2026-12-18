package finanmadrid.persistencia.filters.cartera;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCarteraContable;

/**
 * Regresa la cartera interpretada de tablas de amortización
 *  
 * @author amarroqu
 *
 */
public class ReporteCarteraAmortizacionesSqlFilter extends SqlFilter {
	
	private Date fechaFinPeriodo;
	private Long idPropietario;
	private Long estatusCartera;

	public ReporteCarteraAmortizacionesSqlFilter(Date fechaFinPeriodo, Long idPropietario, Long estatusCartera) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
		this.idPropietario = idPropietario;
		this.estatusCartera = estatusCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

			
		stringSqlQuery.append("select op.id_oper, to_number(op.numero_contrato) numero_contrato ");
		stringSqlQuery.append(", cp.descripcion cartera ");
		stringSqlQuery.append(", OP.FECHA_FIRMA ");
		stringSqlQuery.append(", OP.Fecha_Activacion ");
		stringSqlQuery.append(", case when vcp.tp = 1 then 'FISICAS' else 'MORALES' end TIPO_PERSONA ");
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", af.plazo ");
		stringSqlQuery.append(", af.tasa_anual "); 
		stringSqlQuery.append(", case when nvl(ria.meses_vencimiento,0) < 3 then 'VIGENTE' else 'VENCIDO' end estatus_RIA ");

		stringSqlQuery.append(", case when nvl(ria.meses_vencimiento,0) < 3 then nvl(cap.capital_NO_EXIGIBLE,0) else 0 end cap_vig_no_ex ");
		stringSqlQuery.append(", case when nvl(ria.meses_vencimiento,0) < 3 then nvl(cap.capital_EXIGIBLE,0)  else 0 end cap_vig_ex ");
		stringSqlQuery.append(", case when nvl(ria.meses_vencimiento,0) >= 3 then  nvl(cap.capital_NO_EXIGIBLE,0) else 0 end cap_ven_no_ex ");
		stringSqlQuery.append(", case when nvl(ria.meses_vencimiento,0) >= 3 then nvl(cap.capital_EXIGIBLE,0)  else 0 end  cap_ven_ex ");

		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) < 3 then nvl(ine.interes_NO_EXIGIBLE,0) else 0 end int_vig_no_ex ");
		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) < 3 then nvl(ie.INTERES_EXIGIBLE,0)  else 0 end int_vig_ex ");
		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) >= 3 then nvl(ine.interes_NO_EXIGIBLE,0) else 0 end int_ven_no_ex ");
		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) >= 3 then nvl(ie.INTERES_EXIGIBLE,0)  else 0 end  int_ven_ex ");

		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) < 3 then nvl(ine.IVA_NO_EXIGIBLE,0) else 0 end iva_vig_no_ex ");
		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) < 3 then nvl(ie.IVA_EXIGIBLE,0)  else 0 end iva_vig_ex ");
		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) >= 3 then nvl(ine.IVA_NO_EXIGIBLE,0) else 0 end iva_ven_no_ex ");
		stringSqlQuery.append(", case when nvl(ie.ria_mv,0) >= 3 then nvl(ie.IVA_EXIGIBLE,0)  else 0 end  iva_ven_ex ");    
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) { 
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left JOIN ( ");
			stringSqlQuery.append("SELECT pvc.id_pros_oper ");
			stringSqlQuery.append(", ct.plazo plazo ");
			stringSqlQuery.append(", ts.tasa_anual ");
			stringSqlQuery.append("FROM vw_pros_vehiculo_cotizacion pvc ");
			stringSqlQuery.append("inner JOIN vw_tasas_operaciones ts ON  pvc.id_pros_oper = ts.id_pros_oper ");
			stringSqlQuery.append("INNER JOIN cotizaciones ct ON pvc.id_cotizacion = ct.id_cotizacion ");      
		stringSqlQuery.append(") af  ON  op.id_pros_oper = af.id_pros_oper ");
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("select a.id_oper ");
			stringSqlQuery.append(", min(a.fecha_fin + 1) fecha_exigibilidad ");
			stringSqlQuery.append(", sum(case when a.fecha_fin > add_months(:fechaFinPeriodo,-1) then (nvl(a.amortizacion,0) + nvl(a.extra,0)) - (nvl(cobros_a.capital,0)) else 0 end) capital_NO_EXIGIBLE ");
			stringSqlQuery.append(", sum(case when a.fecha_fin <= add_months(:fechaFinPeriodo,-1) then (nvl(a.amortizacion,0) + nvl(a.extra,0)) - (nvl(cobros_a.capital,0)) else 0 end) capital_EXIGIBLE ");      
			stringSqlQuery.append("from amortizaciones a ");
			stringSqlQuery.append("inner join operaciones op on a.id_oper =op.id_oper ");
			
			if (idPropietario != null) {
				stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
			}
			
			stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
			stringSqlQuery.append("left outer join ( ");
				stringSqlQuery.append("select ca.id_oper, ca.numero_recibo ");
				stringSqlQuery.append(", sum(ca.amortizacion) capital ");
				stringSqlQuery.append(", sum(ca.interes) interes ");
				stringSqlQuery.append(", sum(ca.iva) iva ");
				stringSqlQuery.append("from cobros_amortizacion ca "); 
				stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
				stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo "); 
				stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo ");
				stringSqlQuery.append(") cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
				stringSqlQuery.append("where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) ");
				stringSqlQuery.append("group by a.id_oper ");
			stringSqlQuery.append(") cap on op.id_oper = cap.id_oper ");
			stringSqlQuery.append("left outer join ( ");
					stringSqlQuery.append("      select a.id_oper ");
					stringSqlQuery.append("      , sum( case when a.fecha_fin < vfpc.Fecha_fin or nvl(cobros_a.iva,0) > 0 then nvl(a.interes,0) - nvl(cobros_a.interes,0) else 0 end) interes_NO_EXIGIBLE ");
					stringSqlQuery.append("      , sum( case when a.fecha_fin < vfpc.Fecha_fin or nvl(cobros_a.iva,0) > 0 then nvl(a.iva,0) - nvl(cobros_a.iva,0) else 0 end) iva_NO_EXIGIBLE ");
					stringSqlQuery.append("      from amortizaciones a ");
					stringSqlQuery.append("      inner join operaciones op on a.id_oper =op.id_oper ");
					
					if (idPropietario != null) {
						stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
					}
					
					stringSqlQuery.append("      inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
					stringSqlQuery.append("      left outer join ( ");
					stringSqlQuery.append("             select ca.id_oper, ca.numero_recibo ");
					stringSqlQuery.append("             , sum(ca.amortizacion) capital ");
					stringSqlQuery.append("             , sum(ca.interes) interes ");
					stringSqlQuery.append("             , sum(ca.iva) iva ");
					stringSqlQuery.append("             from cobros_amortizacion ca  ");
					stringSqlQuery.append("             inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
					stringSqlQuery.append("             inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo  ");
					stringSqlQuery.append("             group by ca.id_oper, ca.numero_recibo ");
					stringSqlQuery.append("      ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
					stringSqlQuery.append("      left outer join vw_fecha_periodo_conta vfpc on vfpc.ABIERTO = 'S' ");
					stringSqlQuery.append("      where a.fecha_fin = :fechaFinPeriodo  ");
					stringSqlQuery.append("      group by a.id_oper      ");
			stringSqlQuery.append(") ine on op.id_oper = ine.id_oper ");
			stringSqlQuery.append("left outer join ( ");
				stringSqlQuery.append("select a.id_oper ");
				stringSqlQuery.append(", ria.meses_vencimiento ria_mv ");
				stringSqlQuery.append(", min(a.fecha_fin + 1) fecha_exigibilidad ");
				stringSqlQuery.append(", sum(nvl(a.interes,0)) - sum(nvl(cobros_a.interes,0)) interes_EXIGIBLE ");
				stringSqlQuery.append(", sum(nvl(a.iva,0)) - sum(nvl(cobros_a.iva,0)) iva_EXIGIBLE ");
				stringSqlQuery.append("from amortizaciones a ");
				stringSqlQuery.append("inner join operaciones op on a.id_oper =op.id_oper ");
				
				if (idPropietario != null) {
					stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
				}
				
				stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
				stringSqlQuery.append("left outer join ( ");
					stringSqlQuery.append("select ca.id_oper, ca.numero_recibo ");
					stringSqlQuery.append(", sum(ca.amortizacion) capital ");
					stringSqlQuery.append(", sum(ca.interes) interes ");
					stringSqlQuery.append(", sum(ca.iva) iva ");
					stringSqlQuery.append("from cobros_amortizacion ca "); 
					stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
					stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo "); 
					stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo ");
				stringSqlQuery.append(") cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
				stringSqlQuery.append("left outer join ( ");
					stringSqlQuery.append("select a.id_oper ");
					stringSqlQuery.append(", min(a.fecha_fin + 1) fecha_exigibilidad ");
					stringSqlQuery.append(", MONTHS_BETWEEN(ADD_MONTHS(:fechaFinPeriodo,-2),min(a.fecha_fin)) meses_vencimiento ");
					stringSqlQuery.append("from  amortizaciones a "); 
					stringSqlQuery.append("inner join operaciones op on a.id_oper =op.id_oper ");
					
					if (idPropietario != null) {
						stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
					}
					
					stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");            
					stringSqlQuery.append("left outer join ( ");
						stringSqlQuery.append("select ca.id_oper, ca.numero_recibo ");
						stringSqlQuery.append(", sum(ca.amortizacion) capital ");
						stringSqlQuery.append(", sum(ca.interes) interes ");
						stringSqlQuery.append(", sum(ca.iva) iva ");
						stringSqlQuery.append("from cobros_amortizacion ca ");
						stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
						stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo "); 
						stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo ");
					stringSqlQuery.append(") cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
					stringSqlQuery.append("where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) ");
					stringSqlQuery.append("group by a.id_oper ");
				stringSqlQuery.append(") ria on a.id_oper = ria.id_oper ");
				stringSqlQuery.append("where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) ");
				stringSqlQuery.append("and a.fecha_fin <= ADD_MONTHS(:fechaFinPeriodo,-1) ");
				stringSqlQuery.append("and a.fecha_fin+1 <= add_months(ria.fecha_exigibilidad,3) ");
				stringSqlQuery.append("group by a.id_oper, ria.meses_vencimiento ");      
			stringSqlQuery.append(") ie on op.id_oper = ie.id_oper "); 
			stringSqlQuery.append("left outer join ( ");
				stringSqlQuery.append("select a.id_oper ");
				stringSqlQuery.append(", min(a.fecha_fin + 1) fecha_exigibilidad, MONTHS_BETWEEN(ADD_MONTHS(:fechaFinPeriodo,-2),min(a.fecha_fin)) meses_vencimiento ");
				stringSqlQuery.append("from  amortizaciones a ");
				stringSqlQuery.append("inner join operaciones op on a.id_oper = op.id_oper ");
				
				if (idPropietario != null) {
					stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
				}
				
				stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");        
				stringSqlQuery.append("left outer join ( ");
					stringSqlQuery.append("select ca.id_oper, ca.numero_recibo ");
					stringSqlQuery.append(", sum(ca.amortizacion) capital ");
					stringSqlQuery.append(", sum(ca.interes) interes ");
					stringSqlQuery.append(", sum(ca.iva) iva ");
					stringSqlQuery.append("from cobros_amortizacion ca ");
					stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
					stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo "); 
					stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo ");
				stringSqlQuery.append(") cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
				stringSqlQuery.append("where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) ");
				stringSqlQuery.append("group by a.id_oper ");
			stringSqlQuery.append(") ria on op.id_oper = ria.id_oper ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("WHERE op.fecha_activacion < :fechaFinPeriodo+1 ");
		if (idPropietario != null) {
			stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("fechaFinPeriodo", fechaFinPeriodo);				
		
		if (estatusCartera != null) {
			EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(estatusCartera);
			query.setParameterList("carteraViva", estatusOperacionGrupo.getGroup());
		} 
		
		if (idPropietario != null) {
			Propietario propietario = Propietario.getById(idPropietario);
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCarteraContable.class);
	}


	



}
