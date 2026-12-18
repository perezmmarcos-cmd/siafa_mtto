package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.cobranza.SqlConsultaEncabezadoMoratorios;

public class ConsultaCobranzaEncabezadoMoratorioSqlFilter extends SqlFilter {
	private Long   idOper;

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	public ConsultaCobranzaEncabezadoMoratorioSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	public ConsultaCobranzaEncabezadoMoratorioSqlFilter() {
	
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaEncabezadoMoratorios.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	o.id_oper ");
		stringSqlQuery.append("	,o.numero_contrato ");
		stringSqlQuery.append("	,o.REFERENCIA_UNICA ");
		stringSqlQuery.append("	,vw.nombre||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre_completo ");
		stringSqlQuery.append("	,cat.nombre proveedor ");
		stringSqlQuery.append("	,cam.descripcion  marca ");
		stringSqlQuery.append("	,camo.descripcion modelo ");
		stringSqlQuery.append("	,camo.anio ");
		stringSqlQuery.append("	,co.PLAZO ");
		stringSqlQuery.append("	,cate.descripcion estatus ");
		stringSqlQuery.append("	,cond.tasa_base ");
		stringSqlQuery.append("	,pres.nombre || decode(pres.paterno,null,'',' ' ||pres.paterno) || decode(pres.materno,null,'',' ' ||pres.materno) prescriptor ");
		stringSqlQuery.append("	,NO_DEVENGA.No_Devengado insoluto ");
		stringSqlQuery.append("	,INCIDENCIAS.numero_incidencias ");
		stringSqlQuery.append("	,peor_cartera.impagados peor_cartera ");
		stringSqlQuery.append("	,to_char(FECHA_F.fecha_vencimiento,'dd/mm/yyyy') fecha_vencimiento ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("	inner join CAT_STATUS_OPERACION cate on pro.CVE_STATUS = cate.CVE_STATUS ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vpvc on o.ID_PROS_OPER = vpvc.id_pros_oper     ");
		stringSqlQuery.append("	inner join REL_PAGO_PROVEEDOR rel on vpvc.id_cotizacion = rel.id_cotizacion and rel.id_opcion_accesorio = 1     ");
		stringSqlQuery.append("	inner join cat_proveedores cat on rel.id_proveedor = cat.id_proveedor   ");
		stringSqlQuery.append("	inner join cotizaciones co on vpvc.id_cotizacion = co.ID_COTIZACION  ");
		stringSqlQuery.append("	inner join CONDICIONES_TARIFA cond on co.ID_CONDICION = cond.ID_CONDICION ");
		stringSqlQuery.append("	inner join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo     ");
		stringSqlQuery.append("	inner join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio     ");
		stringSqlQuery.append("	inner join cat_marcas cam on ve.cve_marca = cam.cve_marca     ");
		stringSqlQuery.append("	inner join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo ");
		stringSqlQuery.append("	left join datos_per_niveles pres on pro.id_datos_per_nivel = pres.id_datos_per_nivel  ");
		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	id_Oper ");
		stringSqlQuery.append("	, sum(Saldo_Amortizacion) Saldo_Insoluto ");
		stringSqlQuery.append("	, sum(Case When Fecha_Fin + 1 < Sysdate Then Saldo_Amortizacion Else 0 End) Vencido ");
		stringSqlQuery.append("	, sum(Case When Fecha_Fin + 1 >= Sysdate Then Saldo_Amortizacion Else 0 End) No_Devengado ");
		stringSqlQuery.append("	, sum(Case When Fecha_Fin + 1 < Sysdate Then Saldo_Amortizacion + Saldo_Interes + Saldo_iva Else 0 End) pendiente  ");
		stringSqlQuery.append("	from ( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	A.Id_Oper ");
		stringSqlQuery.append("	, fecha_fin ");
		stringSqlQuery.append("	, amortizacion + extra - Nvl(Cobro_Amortizacion,0) Saldo_Amortizacion ");
		stringSqlQuery.append("	, interes - Nvl(Cobro_interes,0) Saldo_interes ");
		stringSqlQuery.append("	, iva - Nvl(Cobro_iva,0) Saldo_iva  ");
		stringSqlQuery.append("	from Amortizaciones a  ");
		stringSqlQuery.append("	left Join(  ");
		stringSqlQuery.append("	select Id_Oper, Numero_Recibo, sum(Amortizacion) Cobro_Amortizacion, sum(Interes) Cobro_Interes, sum(iva) cobro_iva  ");
		stringSqlQuery.append("	from Cobros_Amortizacion  ");
		stringSqlQuery.append("	group By Id_Oper, Numero_Recibo  ");
		stringSqlQuery.append("	)Ca On A.Id_Oper = Ca.Id_Oper And A.Numero_Recibo = Ca.Numero_Recibo  ");
		stringSqlQuery.append("	) group by Id_Oper ");
		stringSqlQuery.append("	)NO_DEVENGA on o.id_oper = NO_DEVENGA.id_oper ");
		stringSqlQuery.append("	left join ( ");
		stringSqlQuery.append("	select count(*) numero_incidencias,inc.id_oper   ");
		stringSqlQuery.append("	from (     ");
		stringSqlQuery.append("	select a.id_oper    ");
		stringSqlQuery.append("	, a.numero_recibo    ");
		stringSqlQuery.append("	, a.fecha_fin + 1 fecha_vencimiento    ");
		stringSqlQuery.append("	, ccb.fecha_liquidacion    ");
		stringSqlQuery.append("	, nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) dias   ");
		stringSqlQuery.append("	, case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 then 1 else 0 end Se_pago_desp_gracia    ");
		stringSqlQuery.append("	, case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6 then 1 else 0 end Debe_menos_100_mas_30dias   ");
		stringSqlQuery.append("	, case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5 then 1 else 0 end Debe_mas_100_mas_5dias     ");
		stringSqlQuery.append("	from amortizaciones a    ");
		stringSqlQuery.append("	left outer join (   ");
		stringSqlQuery.append("	select cb.id_oper   ");
		stringSqlQuery.append("	, cb.numero_recibo   ");
		stringSqlQuery.append("	, sum(cb.amortizacion) cobro_amortizacion, sum(cb.interes) c_interes   ");
		stringSqlQuery.append("	, sum(cb.iva) c_Iva, max(cb.fecha_cobro) fecha_liquidacion    ");
		stringSqlQuery.append("	from vw_cobros_aplicados cb   ");
		stringSqlQuery.append("	group by cb.id_oper   ");
		stringSqlQuery.append("	, cb.numero_recibo   ");
		stringSqlQuery.append("	) ccb on a.id_oper = ccb.id_oper and a.numero_recibo = ccb.numero_recibo    ");
		stringSqlQuery.append("	where a.fecha_fin <= sysdate and ccb.fecha_liquidacion is not NULL   ");
		stringSqlQuery.append("	and (   ");
		stringSqlQuery.append("	(a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 )    ");
		stringSqlQuery.append("	or  (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5)   ");
		stringSqlQuery.append("	or  (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6)   ");
		stringSqlQuery.append("	)   ");
		stringSqlQuery.append("	) inc  ");
		stringSqlQuery.append("	group by inc.id_oper ");

		stringSqlQuery.append("	)INCIDENCIAS on o.id_oper = INCIDENCIAS.id_oper   ");
		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	max(de.impagados) impagados ");
		stringSqlQuery.append("	,de.id_oper ");
		stringSqlQuery.append("	from detalle_cartera  de ");
		stringSqlQuery.append("	group by de.id_oper ");
		stringSqlQuery.append("	)peor_cartera on o.id_oper = peor_cartera.id_oper ");
		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select ");
		stringSqlQuery.append("	aa.id_oper ");
		stringSqlQuery.append("	,max(aa.fecha_fin) fecha_vencimiento ");
		stringSqlQuery.append("	from amortizaciones aa ");
		stringSqlQuery.append("	group by aa.id_oper ");
		stringSqlQuery.append("	)FECHA_F on o.id_oper = FECHA_F.id_oper ");
		stringSqlQuery.append("	where o.id_oper = "+getIdOper()+" ");
		

		
		
	}



	
}
