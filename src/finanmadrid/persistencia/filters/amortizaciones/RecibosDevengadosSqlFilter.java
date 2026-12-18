package finanmadrid.persistencia.filters.amortizaciones;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboProvision;

/**
 * 
 * @author amarroqu
 *
 */
@Deprecated
public class RecibosDevengadosSqlFilter extends SqlFilter {

	private Long idOper;
	private Date fechaCobro;
	private Long numeroRecibo;
	private Double pendiente;

	public RecibosDevengadosSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	
	public RecibosDevengadosSqlFilter(Long idOper, Date fechaCobro) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
	}
	
	public RecibosDevengadosSqlFilter(Long idOper, Date fechaCobro,Long numeroRecibo, Double pendiente) {
		super();
		this.idOper = idOper;
		this.fechaCobro = fechaCobro;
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
		stringSqlQuery.append("        		group by A.Id_Oper, A.Numero_Recibo ");
		stringSqlQuery.append("        ) ins on am.id_oper = ins.id_oper and am.numero_recibo = ins.numero_recibo ");
		stringSqlQuery.append("        left outer join residencia_movtos_cotizacion rmc on vpvc.id_cotizacion = rmc.id_cotizacion and rmc.id_opcion_accesorio = 4 ");
		stringSqlQuery.append("        left join cat_iva ci on cot.cve_iva = ci.cve_iva ");		
		stringSqlQuery.append("        left join (   ");
		stringSqlQuery.append("                     select ac.id_oper ");
		stringSqlQuery.append("                      , vf.Fecha_fin ");
		stringSqlQuery.append("                      , nvl(sum(case when ac.id_cuenta = 53050002 then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end),0)  provision ");
		stringSqlQuery.append("                      , nvl(sum(case when ac.id_cuenta = 24030702 then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end),0)  provision_iva ");
		stringSqlQuery.append("                    from contabilidad co ");
		stringSqlQuery.append("                    inner join asientos_contables ac on ac.id_contabilidad = co.id_contabilidad ");
		stringSqlQuery.append("                    inner join vw_fecha_periodo_conta vf on co.id_periodo = vf.ID_PERIODO       ");
		stringSqlQuery.append("                    where ac.id_cuenta in (53050002,14080200,24030702,14080201)              ");
		stringSqlQuery.append("                    group by vf.Fecha_fin, ac.id_oper ");
		
		stringSqlQuery.append("        ) cm on am.id_oper = cm.id_oper and last_day(trunc(am.fecha_fin)) = cm.fecha_fin and am.interes > 0 ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
//		stringSqlQuery.append("where trunc(am.fecha_inicio) < trunc(am.fecha_fin) ");
		
		String aux = "where ";
		if (idOper != null) {
			stringSqlQuery.append(aux + "am.id_oper = :idOper ");
			aux = "and ";
		}
		if (fechaCobro != null) {
			stringSqlQuery.append(aux + "trunc(am.fecha_fin) < trunc(:fechaCobro) ");
			aux = "and ";
		}
		if (numeroRecibo != null) {
			stringSqlQuery.append(aux + "am.numero_recibo >= :numeroRecibo ");
		}
				
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper != null) {
			query.setParameter("idOper",idOper);
		}
		 
		 if (fechaCobro != null) {
			 query.setParameter("fechaCobro",fechaCobro);	 
		 }
		 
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
