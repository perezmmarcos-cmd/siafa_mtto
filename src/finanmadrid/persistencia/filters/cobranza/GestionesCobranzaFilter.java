package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlGestionesCobranza;

public class GestionesCobranzaFilter extends SqlFilter {
	
	private Long idOper;
	
	public GestionesCobranzaFilter(Long idOper) {
		this.idOper = idOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlGestionesCobranza.class);
		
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


		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" o.id_oper    ");
		stringSqlQuery.append(" ,o.id_pros_oper    ");
		stringSqlQuery.append(" ,o.numero_contrato   ");
		stringSqlQuery.append(" ,vw.nombre||' '||vw.paterno||' '||vw.materno cliente   ");
		stringSqlQuery.append(" ,f_get_telefonos(o.id_pros_oper) telefonos   ");
		stringSqlQuery.append(" ,nvl(dat.nombre,'')||' '||nvl(dat.paterno,'')||' '||nvl(dat.materno,'') prescriptor   ");
		stringSqlQuery.append(" ,to_char(o.fecha_firma,'dd/mm/yyyy') fecha_firma   ");
		stringSqlQuery.append(" ,catp.nombre      proveedor   ");
		stringSqlQuery.append(" ,cam.descripcion||' '||camo.descripcion vehiculo   ");
		stringSqlQuery.append(" ,ban.descripcion||' '||co.num_cuenta domiciliado   ");
		stringSqlQuery.append(" ,o.referencia_unica   ");
		stringSqlQuery.append(" ,to_char(vwm.monto,'$9,999,999.99') total_financiar   ");
		stringSqlQuery.append(" ,to_char(nvl(INSOLUTO.insoluto,0),'$9,999,999.99') insoluto   ");
		stringSqlQuery.append(" ,TAMANIO.tamanio plazo   ");
		stringSqlQuery.append(" ,to_char(TERMINO_CONTRATO.fecha,'dd/mm/yyyy')   fecha_termino_contrato   ");
		stringSqlQuery.append(" ,IMPAGO.recibos_Impagados numero_impagados   ");
		stringSqlQuery.append(" ,to_char(IMPAGO.saldos_Impagados,'$9,999,999.99') saldos_Impagados   ");
		stringSqlQuery.append(" ,IMPAGO.saldos_Impagados saldos_Impagados_numerico   ");
		stringSqlQuery.append(" ,to_char(IMPAGO.fecha_impagado,'dd/mm/yyyy') fecha_impagado   ");
		stringSqlQuery.append(" ,to_char(COBRADO.fecha_cobro,'dd/mm/yyyy') fecha_ultimo_pago   ");
		stringSqlQuery.append(" ,to_char(nvl(COBRADO.imp_cobro,0),'$9,999,999.99')        pago   ");
		stringSqlQuery.append(" ,uu.descripcion           propietario_dato   ");
		stringSqlQuery.append(" ,to_char(nvl(REVERSO.IMP_COBRO,0),'$9,999,999.99') reverso   ");
		stringSqlQuery.append(" ,vw.id_persona    ");
		stringSqlQuery.append(" ,co.id_cotizacion   ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		

		stringSqlQuery.append(" from operaciones o   ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_PROPIETARIO uu on o.id_propietario = uu.id_propietario   ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper    ");
		stringSqlQuery.append(" inner join datos_per_niveles     dat on pro.id_datos_per_nivel = dat.id_datos_per_nivel   ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.ID_PROS_OPER   ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO vwm on o.id_pros_oper = vwm.id_pros_oper   ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vwp on o.id_pros_oper = vwp.id_pros_oper   ");
		stringSqlQuery.append(" inner join cotizaciones co on vwp.id_cotizacion = co.id_cotizacion   ");
		stringSqlQuery.append(" left join cat_bancos ban on co.id_banco = ban.id_banco   ");
		stringSqlQuery.append(" inner join rel_pago_proveedor relp on vwp.id_cotizacion = relp.id_cotizacion and relp.id_opcion_accesorio = 1   ");
		stringSqlQuery.append(" inner join cat_proveedores catp   on relp.id_proveedor = catp.id_proveedor   ");
		stringSqlQuery.append(" inner join vehiculos ve on vwp.id_vehiculo = ve.id_vehiculo   ");
		stringSqlQuery.append(" inner join cat_modelos camo on ve.cve_modelo =camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio   ");
		stringSqlQuery.append(" inner join cat_marcas cam on ve.cve_marca = cam.cve_marca   ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" id_Oper   ");
		stringSqlQuery.append(" , saldo saldos_Impagados   ");
		stringSqlQuery.append(" , recibos recibos_Impagados   ");
		stringSqlQuery.append(" , ria num_Recibo_Ria   ");
		stringSqlQuery.append(" ,fecha_fin+1 Fecha_Impagado    ");
		stringSqlQuery.append(" from    ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" si.id_oper   ");
		stringSqlQuery.append(" , (sum(si.amortiza) + sum(si.pena)) - (sum(si.cobro_amortiza) + sum(si.cobro_pena)) saldo   ");
		stringSqlQuery.append(" , count(si.numero_recibo) recibos   ");
		stringSqlQuery.append(" , min(si.numero_recibo) ria    ");
		stringSqlQuery.append(" , min(si.fecha_fin) fecha_fin   ");
		stringSqlQuery.append(" from    ");
		stringSqlQuery.append(" (    ");
		stringSqlQuery.append(" select a.id_oper   ");
		stringSqlQuery.append(" , a.numero_recibo   ");
		stringSqlQuery.append(" , a.amortizacion + a.extra + a.interes + a.iva amortiza   ");
		stringSqlQuery.append(" , nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0) cobro_amortiza   ");
		stringSqlQuery.append(" , nvl(p.importe,0) + nvl(p.iva,0) pena, nvl(cobro_pena,0) + nvl(cobro_iva_pena,0) cobro_pena   ");
		stringSqlQuery.append(" , a.fecha_fin     ");
		stringSqlQuery.append(" from amortizaciones a    ");
		stringSqlQuery.append(" inner join operaciones o on a.id_oper = o.id_oper    ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper     ");
		stringSqlQuery.append(" left join    ");
		stringSqlQuery.append(" (    ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" ca.id_oper   ");
		stringSqlQuery.append(" , ca.numero_recibo   ");
		stringSqlQuery.append(" , sum(ca.amortizacion) cobro_amortizacion   ");
		stringSqlQuery.append(" , sum(ca.interes) cobro_interes   ");
		stringSqlQuery.append(" , sum(ca.iva) cobro_iva    ");
		stringSqlQuery.append(" from cobros_amortizacion ca    ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo    ");
		stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro    ");
		stringSqlQuery.append(" in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)    ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo    ");
		stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo    ");
		stringSqlQuery.append(" left join penalizaciones p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo    ");
		stringSqlQuery.append(" left join    ");
		stringSqlQuery.append(" (    ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" p.id_oper   ");
		stringSqlQuery.append(" , max(p.id_penalizacion) id_penalizacion   ");
		stringSqlQuery.append(" , aux_1 numero_recibo   ");
		stringSqlQuery.append(" , sum(cp.importe) cobro_pena   ");
		stringSqlQuery.append(" , sum(cp.iva) cobro_iva_pena    ");
		stringSqlQuery.append(" from penalizaciones p    ");
		stringSqlQuery.append(" left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion    ");
		stringSqlQuery.append(" inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)    ");
		stringSqlQuery.append(" group by p.id_oper, aux_1    ");
		stringSqlQuery.append(" )ccp on ccp.id_penalizacion = p.id_penalizacion    ");
		stringSqlQuery.append(" where ( round( round(nvl(a.amortizacion,0),1) + round(nvl(a.extra,0),1) + round(nvl(a.interes,0),1) + round(nvl(a.iva,0),1) ,1) >   ");
		stringSqlQuery.append(" round( round(nvl(cobro_amortizacion, 0),1) + round(nvl(cobro_interes, 0),1) + round(nvl(cobro_iva, 0),1),1 )   ");
		stringSqlQuery.append(" )   ");
		stringSqlQuery.append(" and fecha_fin + 1 < sysdate    ");
		stringSqlQuery.append(" ) si     ");
		stringSqlQuery.append(" group by si.id_oper    ");
		stringSqlQuery.append(" )   ");
		stringSqlQuery.append(" )IMPAGO on o.id_oper = IMPAGO.id_oper   ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" a.id_oper   ");
		stringSqlQuery.append(" ,max(fecha_fin) + interval '1' day as fecha    ");
		stringSqlQuery.append(" from amortizaciones a    ");
		stringSqlQuery.append(" inner join    ");
		stringSqlQuery.append(" (    ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" min(numero_recibo) min_rec   ");
		stringSqlQuery.append(" , max(numero_recibo) max_rec   ");
		stringSqlQuery.append(" , id_oper from amortizaciones    ");
		stringSqlQuery.append(" group by id_oper    ");
		stringSqlQuery.append(" )ae on ae.id_oper = a.id_oper    ");
		stringSqlQuery.append(" and (min_rec=a.numero_Recibo or max_rec=a.numero_Recibo)    ");
		stringSqlQuery.append(" group by a.id_oper   ");
		stringSqlQuery.append(" )TERMINO_CONTRATO on o.id_oper = TERMINO_CONTRATO.id_oper     ");
		stringSqlQuery.append(" left join(    ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" o.id_oper   ");
		stringSqlQuery.append(" ,det.imp_cobro   ");
		stringSqlQuery.append(" ,det.fecha_aplicacion   ");
		stringSqlQuery.append(" ,coo.fecha_cobro   ");
		stringSqlQuery.append(" from operaciones o   ");
		stringSqlQuery.append(" inner join det_cobros det on o.referencia_unica = det.referencia   ");
		stringSqlQuery.append(" inner join cobros coo on det.id_cobro = coo.id_cobro   ");
		stringSqlQuery.append(" inner join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" max(det.id_det_cobro)id_det_cobro   ");
		stringSqlQuery.append(" ,o.id_oper    ");
		stringSqlQuery.append(" from det_cobros det   ");
		stringSqlQuery.append(" inner join operaciones o on o.referencia_unica = det.referencia   ");
		stringSqlQuery.append(" and det.fecha_aplicacion is not null and det.id_tipo_aplicacion_cobro <>13   ");
		stringSqlQuery.append(" group by o.id_oper   ");
		stringSqlQuery.append(" )DATO on o.id_oper = DATO.id_oper and det.id_det_cobro = DATO.id_det_cobro   ");
		stringSqlQuery.append(" )COBRADO on o.id_oper = COBRADO.id_oper   ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" o.id_oper   ");
		stringSqlQuery.append(" ,det.imp_cobro   ");
		stringSqlQuery.append(" ,det.fecha_aplicacion   ");
		stringSqlQuery.append(" ,coo.fecha_cobro   ");
		stringSqlQuery.append(" from operaciones o   ");
		stringSqlQuery.append(" inner join det_cobros det on o.referencia_unica = det.referencia   ");
		stringSqlQuery.append(" inner join cobros coo on det.id_cobro = coo.id_cobro   ");
		stringSqlQuery.append(" inner join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" max(det.id_det_cobro)id_det_cobro   ");
		stringSqlQuery.append(" ,o.id_oper    ");
		stringSqlQuery.append(" from det_cobros det   ");
		stringSqlQuery.append(" inner join operaciones o on o.referencia_unica = det.referencia   ");
		stringSqlQuery.append(" and det.fecha_aplicacion is not null and det.id_tipo_aplicacion_cobro = 13   ");
		stringSqlQuery.append(" group by o.id_oper   ");
		stringSqlQuery.append(" )DATO on o.id_oper = DATO.id_oper and det.id_det_cobro = DATO.id_det_cobro   ");
		stringSqlQuery.append(" )REVERSO on o.id_oper = REVERSO.id_oper    ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" zz.id_oper   ");
		stringSqlQuery.append(" ,count(distinct(zz.numero_recibo)) tamanio   ");
		stringSqlQuery.append(" from amortizaciones zz   ");
		stringSqlQuery.append(" group by zz.id_oper    ");
		stringSqlQuery.append(" )TAMANIO on o.id_oper = TAMANIO.id_oper   ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" zz.id_oper   ");
		stringSqlQuery.append(" ,zz.insoluto   ");
		stringSqlQuery.append(" from amortizaciones zz   ");
		stringSqlQuery.append(" where trunc(zz.fecha_inicio) <= trunc(sysdate) and trunc(zz.fecha_fin) >= trunc(sysdate)    ");
		stringSqlQuery.append(" )INSOLUTO on o.id_oper = INSOLUTO.id_oper   ");
		stringSqlQuery.append(" where  o.id_oper = "+idOper+" ");
		
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	
}
