package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboProvision;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosDevengados2SqlFilter extends SqlFilter {

	private Long idOper;
	private Long numeroRecibo;
	private Double pendiente;

	public RecibosDevengados2SqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public RecibosDevengados2SqlFilter(Long idOper,Long numeroRecibo, Double pendiente) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.pendiente = pendiente;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        select am.id_oper, am.numero_recibo, am.fecha_inicio, am.fecha_fin ");
		stringSqlQuery.append("        , am.insoluto ");
		stringSqlQuery.append("        , am.amortizacion capital ");
		stringSqlQuery.append("        , am.extra extraordinario  ");
		stringSqlQuery.append("        , am.interes ");
		stringSqlQuery.append("        , am.iva ");
		if (pendiente != null){
			stringSqlQuery.append("        , nvl(:pendiente,0) + nvl(cm.provision,0) - sum(nvl(cm.provision,0)) over (partition by am.id_oper order by am.numero_recibo asc rows unbounded preceding) pendiente ");
			stringSqlQuery.append("        , nvl((:pendiente) * ci.valor,0) + (nvl(cm.provision,0)* ci.valor) - sum((nvl(cm.provision,0)* ci.valor)) over (partition by am.id_oper order by am.numero_recibo asc rows unbounded preceding) pendiente_iva ");			
		} else {			
			stringSqlQuery.append("        , nvl(rmc.monto/ (ci.valor + 1),0) + nvl(cm.provision,0) - sum(nvl(cm.provision,0)) over (partition by am.id_oper order by am.numero_recibo asc rows unbounded preceding) pendiente ");
			stringSqlQuery.append("        , nvl((rmc.monto/ (ci.valor + 1)) * ci.valor,0) + (nvl(cm.provision,0)* ci.valor) - sum((nvl(cm.provision,0)* ci.valor)) over (partition by am.id_oper order by am.numero_recibo asc rows unbounded preceding) pendiente_iva ");
		}
//		stringSqlQuery.append("        , nvl((rmc.monto/ (ci.valor + 1))* ci.valor,0) + nvl(cm.provision_iva,0) - sum(nvl(cm.provision_iva,0)) over (partition by am.id_oper order by am.numero_recibo asc rows unbounded preceding) pendiente_iva ");
		stringSqlQuery.append("        , nvl(cm.provision,0) provision ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("        , nvl(cm.provision,0) * ci.valor provision_iva ");
//		stringSqlQuery.append("        , nvl(cm.provision_iva,0) provision_iva ");		
		stringSqlQuery.append("        , ins.Incremento_Seguro_Auto ");
		stringSqlQuery.append("        , ins.Incremento_Seguro_vida ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        from operaciones op ");
		stringSqlQuery.append("        inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("        inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("        inner join amortizaciones am on op.id_oper = am.id_oper ");
		stringSqlQuery.append("        left join (   ");
		stringSqlQuery.append("        		Select A.Id_Oper, A.Numero_Recibo ");
		stringSqlQuery.append("        		, Sum(Case When Ps.Id_Tipo_Seguro = 1 Then Cs.Prima_Total Else 0 End) Incremento_Seguro_Auto ");
		stringSqlQuery.append("        		, sum(case when ps.id_tipo_seguro = 2 then cs.prima_total else 0 end) incremento_seguro_vida ");
		stringSqlQuery.append("        		From Amortizaciones A ");
		stringSqlQuery.append("        		Left Join Fmatf_T_Rel_Amortiza_Seguro Ras On A.Id_Oper = Ras.Id_Oper And A.Numero_Recibo = Ras.Numero_Recibo ");
		stringSqlQuery.append("        		Left Join Fmatf_T_Poliza_Seguros Ps on ras.ID_POLIZA_SEGUROS = ps.ID_POLIZA_SEGUROS ");
		stringSqlQuery.append("        		left join Fmatf_T_Cotizacion_Seguro cs on ps.id_cotizacion_seguro = cs.id_cotizacion_seguro ");
		stringSqlQuery.append("        		where ps.id_estatus_poliza = 1 and ras.numero_recibo > 1 ");
		stringSqlQuery.append("        		and a.id_oper = :idOper ");
		stringSqlQuery.append("        		group by A.Id_Oper, A.Numero_Recibo ");
		stringSqlQuery.append("        ) ins on am.id_oper = ins.id_oper and am.numero_recibo = ins.numero_recibo ");
		stringSqlQuery.append("        left outer join residencia_movtos_cotizacion rmc on vpvc.id_cotizacion = rmc.id_cotizacion and rmc.id_opcion_accesorio = 4 ");
		stringSqlQuery.append("        left join cat_iva ci on cot.cve_iva = ci.cve_iva ");		
		stringSqlQuery.append("        left join (   ");
		
		stringSqlQuery.append("              Select D.Id_Oper, D.Fecha_Fin ");
		stringSqlQuery.append("              , Sum(Nvl(D.Provision,0)) Provision ");
		stringSqlQuery.append("              , max(d.Fecha_ult_provision) Fecha_ult_provision ");
		stringSqlQuery.append("              From ( ");
		stringSqlQuery.append("                    select Am.Id_Oper, am.Fecha_Fin, nvl(c.Provision,0) Provision, c.Fecha_ult_provision ");
		stringSqlQuery.append("                    From ( ");
		stringSqlQuery.append("                        Select A.Id_Oper, Last_Day(A.Fecha_Fin) Fecha_Fin     ");
		stringSqlQuery.append("                        From Amortizaciones A      ");
		stringSqlQuery.append("        				   where a.id_oper = :idOper ");
		stringSqlQuery.append("                        Group By A.Id_Oper, Last_Day(A.Fecha_Fin)     ");
		stringSqlQuery.append("                    ) Am  ");
		stringSqlQuery.append("                    Left Join ( ");
		stringSqlQuery.append("                           Select Ac.Id_Oper, Vf.Fecha_Fin  ");
		stringSqlQuery.append("                          , Sum(Nvl(Case When Ac.Naturaleza = 'D' Then -Ac.Importe Else Ac.Importe End,0))  Provision        ");
		stringSqlQuery.append("                          , Max( Vf.Fecha_Fin) Over () Fecha_ult_provision ");
		stringSqlQuery.append("                          From Contabilidad Co   ");
		stringSqlQuery.append("                          Inner Join Asientos_Contables Ac On Ac.Id_Contabilidad = Co.Id_Contabilidad   ");
		stringSqlQuery.append("                          Inner Join Vw_Fecha_Periodo_Conta Vf On Co.Id_Periodo = Vf.Id_Periodo    ");
		stringSqlQuery.append("                          Where Ac.Id_Cuenta = 53050002        ");
		stringSqlQuery.append("        				     and ac.id_oper = :idOper ");
		stringSqlQuery.append("                          Group By Vf.Fecha_Fin, Ac.Id_Oper   ");
		stringSqlQuery.append("                    ) C On Am.Id_Oper = C.Id_Oper And Am.Fecha_Fin = C.Fecha_Fin         ");
		stringSqlQuery.append("                    union all ");
		stringSqlQuery.append("                    Select Ac.Id_Oper, Am.Fecha_Fin_Credito  ");
		stringSqlQuery.append("                    , Sum(Nvl(Case When Ac.Naturaleza = 'D' Then -Ac.Importe Else Ac.Importe End ,0))  Provision        ");
		stringSqlQuery.append("                    , Am.Fecha_Fin_credito Fecha_ult_provision ");
		stringSqlQuery.append("                    From Contabilidad Co   ");
		stringSqlQuery.append("                    Inner Join Asientos_Contables Ac On Ac.Id_Contabilidad = Co.Id_Contabilidad   ");
		stringSqlQuery.append("                    Inner Join Vw_Fecha_Periodo_Conta Vf On Co.Id_Periodo = Vf.Id_Periodo   ");
		stringSqlQuery.append("                    Left Join ( ");
		stringSqlQuery.append("                          Select A.Id_Oper ");
		stringSqlQuery.append("                          , Max(Last_Day(A.Fecha_Fin)) Fecha_Fin_credito ");
		stringSqlQuery.append("                          From Amortizaciones A          ");
		stringSqlQuery.append("        				     where a.id_oper = :idOper ");
		stringSqlQuery.append("                          Group By A.Id_Oper         ");
		stringSqlQuery.append("                    ) Am On Ac.Id_Oper = Am.Id_Oper          ");
		stringSqlQuery.append("                     Where Ac.Id_Cuenta = 53050002   ");
		stringSqlQuery.append("        				and ac.id_oper = :idOper ");
		stringSqlQuery.append("                    and Vf.Fecha_Fin  > Am.Fecha_Fin_credito        ");
		stringSqlQuery.append("                    Group By Ac.Id_Oper, Am.Fecha_Fin_Credito   ");
		stringSqlQuery.append("              ) D  ");
		stringSqlQuery.append("              Group By  D.Id_Oper, D.Fecha_Fin ");				
		stringSqlQuery.append("        ) cm on am.id_oper = cm.id_oper and last_day(trunc(am.fecha_fin)) = cm.fecha_fin and am.interes > 0 ");
		stringSqlQuery.append("         Left Join ( ");
		stringSqlQuery.append("               Select Ac.Id_Oper,  max(Vf.Fecha_Fin) Fecha_ult_provision ");
		stringSqlQuery.append("              From Contabilidad Co   ");
		stringSqlQuery.append("              Inner Join Asientos_Contables Ac On Ac.Id_Contabilidad = Co.Id_Contabilidad   ");
		stringSqlQuery.append("              Inner Join Vw_Fecha_Periodo_Conta Vf On Co.Id_Periodo = Vf.Id_Periodo    ");
		stringSqlQuery.append("              Where Ac.Id_Cuenta = 53050002        ");
		stringSqlQuery.append("        		 and ac.id_oper = :idOper ");
		stringSqlQuery.append("              Group By Ac.Id_Oper   ");
		stringSqlQuery.append("        ) p On Am.Id_Oper = p.Id_Oper  ");		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where Trunc(Am.Fecha_Fin) <= Trunc(p.Fecha_ult_provision)  ");		
		stringSqlQuery.append("and am.id_oper = :idOper ");
		
		if (numeroRecibo != null) {
			stringSqlQuery.append("and am.numero_recibo >= :numeroRecibo ");
		}
				
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper",idOper);
		 
		 if (numeroRecibo != null) {
			 query.setParameter("numeroRecibo",numeroRecibo);	 
		 }
		 if (pendiente != null) {
			 query.setParameter("pendiente",pendiente);	
		 }
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReciboProvision.class);
		
	}

}
