package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaIne;

public class IneConsultaSqlFilter  extends SqlFilter{
	private String ine;
	private Long idProsOper;
	
	private String banderaConsulta;
	
	public IneConsultaSqlFilter(String ine, Long idProsOper,
			String banderaConsulta) {
		super();
		this.ine = ine;
		this.idProsOper = idProsOper;
		this.banderaConsulta = banderaConsulta;
	}

	public IneConsultaSqlFilter(String ine, Long idProsOper) {
		super();
		this.ine = ine;
		this.idProsOper = idProsOper;
	}

	public IneConsultaSqlFilter(String ine) {
		this.ine = ine;
	}
	
	public IneConsultaSqlFilter() {
		
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(banderaConsulta.equals("CONSULTA")){
			stringSqlQuery.append(" select  ");
			stringSqlQuery.append(" pp.id_pros_oper ");
			stringSqlQuery.append(" ,null estatus ");
			stringSqlQuery.append(" ,null cliente ");
			stringSqlQuery.append(" ,null tipo ");
			stringSqlQuery.append(" ,null fecha");
			stringSqlQuery.append(" ,null monto_financiado ");
			stringSqlQuery.append(" ,null saldos_Impagados ");
			stringSqlQuery.append(" ,null recibos ");
			stringSqlQuery.append(" ,null incidencias ");
			stringSqlQuery.append(" ,null insoluto ");	
			
		}else if(banderaConsulta.equals("RIO")){
			stringSqlQuery.append(" select  ");
			stringSqlQuery.append(" vw.id_pros_oper ");
			stringSqlQuery.append(" ,sta.DESCRIPCION estatus ");
			stringSqlQuery.append(" ,vw.nombre||' '||vw.paterno||' '||vw.materno cliente ");
			stringSqlQuery.append(" ,'TITULAR' tipo ");
			stringSqlQuery.append(" ,pro.FECHA_ENTRADA fecha");
			stringSqlQuery.append(" ,vww.MONTO monto_financiado ");
			stringSqlQuery.append(" ,DATO1.saldos_Impagados ");
			stringSqlQuery.append(" ,DATO1.recibos_Impagados recibos ");
			stringSqlQuery.append(" ,DATO2.incidencias ");
			stringSqlQuery.append(" ,DATO2.INSOLUTO insoluto ");	
		}
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		
		if(banderaConsulta.equals("CONSULTA")){
			
			stringSqlQuery.append(" from prospecto pp ");
			stringSqlQuery.append(" inner join prospectos_fisicos pf on pp.id_accesorio = pf.id_pros_fisico ");
			stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.TIPO_ACCESORIO = 4 and pf.NUMERO_IDENTIFICACION like '"+ine+"' and pp.id_pros_oper <> "+idProsOper+" ");	
			
		}else if(banderaConsulta.equals("RIO")){
			stringSqlQuery.append(" from vw_clientes_prospecto vw ");
			
			stringSqlQuery.append(" inner join prospecto ppp on ppp.id_pros_oper = vw.id_pros_oper and ppp.tipo_accesorio = 4 and ppp.status_activo = 'S' and ppp.id_rol = 1 ");
			stringSqlQuery.append(" inner join prospectos_fisicos prosfi on ppp.id_accesorio = prosfi.ID_PROS_FISICO ");
			
			stringSqlQuery.append(" inner join prospecto_operaciones pro on vw.id_pros_oper = pro.id_pros_oper ");
			stringSqlQuery.append(" inner join cat_status_operacion sta on pro.CVE_STATUS = sta.CVE_STATUS ");
			stringSqlQuery.append(" left join VW_MONTO_FINANCIADO vww on vw.id_pros_oper = vww.id_pros_oper ");

			stringSqlQuery.append(" left join( ");
			stringSqlQuery.append(" select   ");
			stringSqlQuery.append(" id_Oper  ");
			stringSqlQuery.append(" , saldo saldos_Impagados  ");
			stringSqlQuery.append(" , recibos recibos_Impagados  ");
			stringSqlQuery.append(" , ria num_Recibo_Ria  ");
			stringSqlQuery.append(" ,fecha_fin+1 Fecha_Impagado  ");
			stringSqlQuery.append(" ,id_pros_oper ");
			stringSqlQuery.append(" from   ");
			stringSqlQuery.append(" (  ");
			stringSqlQuery.append(" select   ");
			stringSqlQuery.append(" si.id_oper  ");
			stringSqlQuery.append(" , (sum(si.amortiza) + sum(si.pena)) - (sum(si.cobro_amortiza) + sum(si.cobro_pena)) saldo  ");
			stringSqlQuery.append(" , count(si.numero_recibo) recibos  ");
			stringSqlQuery.append(" , min(si.numero_recibo) ria   ");
			stringSqlQuery.append(" , min(si.fecha_fin) fecha_fin  ");
			stringSqlQuery.append(" ,si.id_pros_oper ");
			stringSqlQuery.append(" from   ");
			stringSqlQuery.append(" (   ");
			stringSqlQuery.append(" select a.id_oper  ");
			stringSqlQuery.append(" , a.numero_recibo  ");
			stringSqlQuery.append(" , a.amortizacion + a.extra + a.interes + a.iva amortiza  ");
			stringSqlQuery.append(" , nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0) cobro_amortiza  ");
			stringSqlQuery.append(" , nvl(p.importe,0) + nvl(p.iva,0) pena, nvl(cobro_pena,0) + nvl(cobro_iva_pena,0) cobro_pena  ");
			stringSqlQuery.append(" , a.fecha_fin ");
			stringSqlQuery.append(" , po.id_pros_oper ");
			stringSqlQuery.append(" from amortizaciones a   ");
			stringSqlQuery.append(" inner join operaciones o on a.id_oper = o.id_oper   ");
			stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper    ");
			stringSqlQuery.append(" left join   ");
			stringSqlQuery.append(" (   ");
			stringSqlQuery.append(" select   ");
			stringSqlQuery.append(" ca.id_oper  ");
			stringSqlQuery.append(" , ca.numero_recibo  ");
			stringSqlQuery.append(" , sum(ca.amortizacion) cobro_amortizacion  ");
			stringSqlQuery.append(" , sum(ca.interes) cobro_interes  ");
			stringSqlQuery.append(" , sum(ca.iva) cobro_iva   ");
			stringSqlQuery.append(" from cobros_amortizacion ca   ");
			stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo   ");
			stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro   ");
			stringSqlQuery.append(" in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
			stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo   ");
			stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo   ");
			stringSqlQuery.append(" left join penalizaciones p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo   ");
			stringSqlQuery.append(" left join   ");
			stringSqlQuery.append(" (   ");
			stringSqlQuery.append(" select   ");
			stringSqlQuery.append(" p.id_oper  ");
			stringSqlQuery.append(" , max(p.id_penalizacion) id_penalizacion  ");
			stringSqlQuery.append(" , aux_1 numero_recibo  ");
			stringSqlQuery.append(" , sum(cp.importe) cobro_pena  ");
			stringSqlQuery.append(" , sum(cp.iva) cobro_iva_pena   ");
			stringSqlQuery.append(" from penalizaciones p   ");
			stringSqlQuery.append(" left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion   ");
			stringSqlQuery.append(" inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
			stringSqlQuery.append(" group by p.id_oper, aux_1   ");
			stringSqlQuery.append(" )ccp on ccp.id_penalizacion = p.id_penalizacion   ");
			stringSqlQuery.append(" where ( round(a.amortizacion + a.extra + a.interes + a.iva ,1)> round(nvl(cobro_amortizacion, 0) + round(nvl(cobro_interes, 0) + nvl(cobro_iva, 0),1)) )   ");
			stringSqlQuery.append(" and fecha_fin + 1 < sysdate   ");
			stringSqlQuery.append(" ) si    ");
			stringSqlQuery.append(" group by si.id_oper ,si.id_pros_oper  ");
			stringSqlQuery.append(" )  ");
			stringSqlQuery.append(" )DATO1 on vw.id_pros_oper = DATO1.id_pros_oper ");

			stringSqlQuery.append(" left join( ");
			stringSqlQuery.append(" select  pi.ID_OPER   ");
			stringSqlQuery.append(" , pi.INSOLUTO   ");
			stringSqlQuery.append(" , nvl(inc.total,0) incidencias   ");
			stringSqlQuery.append(" , pro.id_pros_oper ");
			stringSqlQuery.append(" from FMATF_V_PAGOS_IMPAGOS pi   ");
			stringSqlQuery.append(" inner join operaciones o on pi.id_oper = o.id_oper  ");
			stringSqlQuery.append(" inner join prospecto_operaciones pro on pro.id_pros_oper = o.id_pros_oper ");

			stringSqlQuery.append(" left join (   ");
			stringSqlQuery.append(" select i.id_oper, count(*) total   ");
			stringSqlQuery.append(" from FMATF_V_INCIDENCIAS i   ");
			stringSqlQuery.append(" group by i.id_oper   ");
			stringSqlQuery.append(" ) inc on pi.id_oper = inc.id_oper  ");
			stringSqlQuery.append(" left join (   ");
			stringSqlQuery.append(" select dc.id_oper   ");
			stringSqlQuery.append(" , max(dc.impagados) peor_cartera    ");
			stringSqlQuery.append(" from detalle_cartera dc   ");
			stringSqlQuery.append(" group by dc.id_oper   ");
			stringSqlQuery.append(" ) cartera on pi.id_oper = cartera.id_oper   ");
			stringSqlQuery.append(" ) DATO2 on vw.id_pros_oper = DATO2.id_pros_oper ");
			stringSqlQuery.append(" where prosfi.numero_identificacion = '"+ine+"' ");
		}
		

		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaIne.class);
		
	}
	
}
