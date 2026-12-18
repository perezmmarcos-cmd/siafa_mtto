package finanmadrid.persistencia.filters.cartera;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCarteraContable;

/**
 * Extrae información base para el calculo de reservas preventicas EPRC
 *  
 * @author amarroqu
 *
 */
public class ReporteCarteraContaConsolidadaSqlFilter extends SqlFilter {
	
	private Date fechaFinPeriodo;
	private Long idPropietario;
	private Long estatusCartera;

	public ReporteCarteraContaConsolidadaSqlFilter(Date fechaFinPeriodo, Long idPropietario, Long estatusCartera) {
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
		stringSqlQuery.append(", nvl(conta.cap_vig_no_ex,0)  cap_vig_no_ex ");
		stringSqlQuery.append(", nvl(conta.cap_vig_ex,0)  cap_vig_ex ");
		stringSqlQuery.append(", nvl(conta.cap_ven_no_ex,0)  cap_ven_no_ex ");
		stringSqlQuery.append(", nvl(conta.cap_ven_ex,0)  cap_ven_ex ");
		stringSqlQuery.append(", nvl(conta.int_vig_no_ex,0)  int_vig_no_ex ");
		stringSqlQuery.append(", nvl(conta.int_vig_ex,0)  int_vig_ex  ");
		stringSqlQuery.append(", nvl(conta.int_ven_no_ex,0)  int_ven_no_ex ");
		stringSqlQuery.append(", nvl(conta.int_ven_ex,0)  int_ven_ex ");
		stringSqlQuery.append(", nvl(conta.iva_vig_no_ex,0)  iva_vig_no_ex ");
		stringSqlQuery.append(", nvl(conta.iva_vig_ex,0)  iva_vig_ex ");
		stringSqlQuery.append(", nvl(conta.iva_ven_no_ex,0)  iva_ven_no_ex ");
		stringSqlQuery.append(", nvl(conta.iva_ven_ex,0)  iva_ven_ex "); 
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left JOIN ( ");
		stringSqlQuery.append("      SELECT pvc.id_pros_oper ");
		stringSqlQuery.append("      , ct.plazo plazo ");
		stringSqlQuery.append("      , ts.tasa_anual ");
		stringSqlQuery.append("      FROM vw_pros_vehiculo_cotizacion pvc ");
		stringSqlQuery.append("      inner JOIN vw_tasas_operaciones ts ON  pvc.id_pros_oper = ts.id_pros_oper ");
		stringSqlQuery.append("      INNER JOIN cotizaciones ct ON pvc.id_cotizacion = ct.id_cotizacion ");
		stringSqlQuery.append(") af  ON  op.id_pros_oper = af.id_pros_oper ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("         select c.id_oper ");
		stringSqlQuery.append("             , sum(nvl(c.c_13120200,0))  cap_vig_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13120100,0))  cap_vig_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13533200,0))  cap_ven_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13530300,0))  cap_ven_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13190800,0))  int_vig_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13190500,0))  int_vig_ex  ");
		stringSqlQuery.append("             , sum(nvl(c.c_13720200,0))  int_ven_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13720100,0))  int_ven_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14030002,0))  iva_vig_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14030100,0))  iva_vig_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14040200,0))  iva_ven_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14030200,0))  iva_ven_ex ");
		stringSqlQuery.append("         from  ( ");
		stringSqlQuery.append("             select op.id_oper, vf.id_periodo ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13120200,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13120200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13120100,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13120100 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13533200,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13533200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13530300,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13530300 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13190800,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13190800 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13190500,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13190500 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13720200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13720100,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720100 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030002,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030002 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030100, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030100 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14040200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14040200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030200 ");
		stringSqlQuery.append("            from asientos_txt a ");
		stringSqlQuery.append("            inner join operaciones op on a.contrato = to_number(op.numero_contrato) ");
		
		if (idPropietario != null) {
			stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
		}
		
		stringSqlQuery.append("            inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
		stringSqlQuery.append("            inner join vw_fecha_periodo_conta vf on concat(substr(to_char(a.periodo),1,4),substr(to_char(a.periodo),6,7)) = vf.periodo  and vf.Fecha_fin <= :fechaFinPeriodo ");
		stringSqlQuery.append("            group by  op.id_oper, vf.id_periodo ");
		stringSqlQuery.append("            union all ");
		stringSqlQuery.append("            select sid.id_oper ");
		stringSqlQuery.append("            , 0 id_periodo ");
		stringSqlQuery.append("            , sid.c_13120200 capital_no_exigible ");
		stringSqlQuery.append("            , sid.c_13120100 capital_exigible ");
		stringSqlQuery.append("            , sid.c_13533200 capital_vdo_no_exigible ");
		stringSqlQuery.append("            , sid.c_13530300 capital_vdo_exigible ");
		stringSqlQuery.append("            , sid.c_13190800 interes_no_exigible ");
		stringSqlQuery.append("            , sid.c_13190500 interes_exigible  ");
		stringSqlQuery.append("            , sid.c_13720200 interes_vdo_no_exigible ");
		stringSqlQuery.append("            , sid.c_13720100 interes_vdo_exigible ");
		stringSqlQuery.append("            , sid.c_14030002 iva_interes_no_exigible ");
		stringSqlQuery.append("            , sid.c_14030100 iva_interes_exigible  ");
		stringSqlQuery.append("            , sid.c_14040200 iva_interes_vdo_no_exigible ");
		stringSqlQuery.append("            , sid.c_14030200 iva_interes_vdo_exigible ");
		stringSqlQuery.append("            from saldos_iniciales_diciembre sid ");
		stringSqlQuery.append("            inner join operaciones op on op.id_oper = sid.id_oper ");
		
		if (idPropietario != null) {
			stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
		}
		
		
		stringSqlQuery.append("            inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
		stringSqlQuery.append("        ) c ");
		stringSqlQuery.append("        group by c.id_oper ");
		stringSqlQuery.append(") conta on op.id_oper = conta.id_oper ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("        select a.id_oper ");
		stringSqlQuery.append("        , min(a.fecha_fin + 1) fecha_exigibilidad, MONTHS_BETWEEN(ADD_MONTHS(:fechaFinPeriodo,-2),min(a.fecha_fin)) meses_vencimiento ");
		stringSqlQuery.append("        from  amortizaciones a  ");
		stringSqlQuery.append("        inner join operaciones op on a.id_oper =op.id_oper ");
		
		if (idPropietario != null) {
			stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
		}		
		
		stringSqlQuery.append("        inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva,31) ");
		stringSqlQuery.append("        left outer join ( ");
		stringSqlQuery.append("             select ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("             , sum(ca.amortizacion) capital ");
		stringSqlQuery.append("             , sum(ca.interes) interes ");
		stringSqlQuery.append("             , sum(ca.iva) iva ");
		stringSqlQuery.append("             from cobros_amortizacion ca  ");
		stringSqlQuery.append("             inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("             inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= :fechaFinPeriodo  ");
		stringSqlQuery.append("             group by ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("        ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("        where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) ");
		stringSqlQuery.append("        group by a.id_oper ");
		stringSqlQuery.append(") ria on op.id_oper = ria.id_oper ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("WHERE op.fecha_activacion < :fechaFinPeriodo +1 ");
		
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
