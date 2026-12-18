package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlFormatoPago;
import finanmadrid.persistencia.pojo.SqlFormatoPagoTesoreria;

public class ConsultaFormatoPagoTesoreriaSqlFilter extends SqlFilter{

	private Long idProsOper;
	private Long oficina;

	public ConsultaFormatoPagoTesoreriaSqlFilter(){
		super();
	}
	
	public ConsultaFormatoPagoTesoreriaSqlFilter(Long idProsOper, Long oficina){
		super();
		this.idProsOper = idProsOper;
		this.oficina = oficina;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlFormatoPagoTesoreria.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select op.id_oper ");
		stringSqlQuery.append("	, op.numero_contrato ");
		stringSqlQuery.append("	, po.id_pros_oper ");
		stringSqlQuery.append("	, op.fecha_firma ");
		stringSqlQuery.append("	, CASE WHEN vcp.paterno is NULL THEN vcp.nombre ELSE vcp.nombre ||' '|| vcp.paterno ||' '|| vcp.materno END NOMBRE_CLIENTE ");
		stringSqlQuery.append("	, cp.nombre PROVEEDOR ");
		stringSqlQuery.append("	, cot.plazo ");
		stringSqlQuery.append("	, cot.valor_vehiculo ");
		stringSqlQuery.append("	, cot.enganche ");
		stringSqlQuery.append("	, vpa.Accesorios ");
		stringSqlQuery.append("	, vpa.Garantia_Extendida ");
		stringSqlQuery.append("	, cot.valor_vehiculo - cot.enganche + vpa.Accesorios + vpa.Garantia_Extendida Total_A_Pagar ");
		stringSqlQuery.append("	, CASE WHEN vpa.Seguro_Auto = 0 THEN vpa.Otros_Gastos else vpa.Seguro_Auto END Seguro_Auto ");
		stringSqlQuery.append("	, vpa.Seguro_Vida ");
		stringSqlQuery.append("	, vpa.Comision_Apertura ");
		stringSqlQuery.append("	, CASE WHEN vpa.Seguro_Auto = 0 THEN vpa.Otros_Gastos else vpa.Seguro_Auto END + vpa.Seguro_Vida + vpa.Comision_Apertura Subtotal ");
		stringSqlQuery.append("	, vpa.Localizador ");
		stringSqlQuery.append(" , vpa.Asistencia_Integral ");
		stringSqlQuery.append(" , vpa.GARANTIA_ESTETICA ");
		stringSqlQuery.append(" , vpa.PLUS_KEY ");
		stringSqlQuery.append(" , vpa.llanta_rin ");
		stringSqlQuery.append(" , vpa.cero_deducible ");
		stringSqlQuery.append(" , vpa.asistencia_funeraria ");
		stringSqlQuery.append(" , vpa.car_cover ");		
		stringSqlQuery.append("	, (cot.valor_vehiculo - cot.enganche + vpa.Accesorios + vpa.Garantia_Extendida) ");
		stringSqlQuery.append("	+ (CASE WHEN vpa.Seguro_Auto = 0 THEN vpa.Otros_Gastos else vpa.Seguro_Auto END + vpa.Seguro_Vida + vpa.Comision_Apertura) "
							+ " + vpa.Localizador + vpa.asistencia_integral + vpa.GARANTIA_ESTETICA + vpa.PLUS_KEY + vpa.CERO_DEDUCIBLE + vpa.llanta_rin + vpa.asistencia_funeraria + vpa.car_cover  Total_A_Financiar ");
		stringSqlQuery.append("	, op.poliza ");
		stringSqlQuery.append("	, frp.ref_poliza ");
		stringSqlQuery.append("	, fca.descripcion Agente_Danios ");
		stringSqlQuery.append("	, 3315 Agente_Vida ");
		stringSqlQuery.append("	, cn1.descripcion Oficina ");
		stringSqlQuery.append("	, po.fecha_formatopago Fecha_Envio_Analista ");
		stringSqlQuery.append("	, fsf.descripcion Estatus_Formato ");
		stringSqlQuery.append("	, po.fecha_tesoreria Fecha_Envio_Mesa ");
		stringSqlQuery.append("	, ' ' usuario ");
		stringSqlQuery.append("	, ' ' rechazo ");
		stringSqlQuery.append(" , null id_reestructura  ");
		
		stringSqlQuery.append(" , pld_bio.id_biometria  ");
		stringSqlQuery.append(" , fi.id_puc  ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones op ");
		stringSqlQuery.append("	left join fmatf_t_pld pld_bio on op.id_pros_oper = pld_bio.id_pros_oper and pld_bio.id_tipo_per_pld = 1 ");
		
		stringSqlQuery.append("	inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vcp on vcp.ID_PROS_OPER = po.id_pros_oper ");
		stringSqlQuery.append("	left join fisicas fi on vcp.id_persona = fi.id_persona ");
		
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vpv on vpv.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("	inner join cotizaciones cot on cot.id_cotizacion = vpv.id_cotizacion ");
		stringSqlQuery.append("	inner join rel_pago_proveedor rpp on rpp.id_cotizacion = cot.id_cotizacion and rpp.id_opcion_accesorio = 1 ");
		stringSqlQuery.append("	inner join cat_proveedores cp on cp.id_proveedor = rpp.id_proveedor ");
		stringSqlQuery.append("	inner join vw_pros_accesorios_financiados vpa on vpa.id_pros_oper = vpv.id_pros_oper ");
		stringSqlQuery.append("	inner join fmatf_t_ref_polizas frp on frp.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" inner join fmatf_t_cat_aseguradoras fca on fca.id_aseguradora = op.id_aseguradora ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn on dpn.id_datos_per_nivel = po.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_nivel_1 cn1 on cn1.id_nivel_1 = dpn.id_nivel_1 ");
		stringSqlQuery.append(" inner join fmatf_t_cat_status_formatopago fsf on po.cve_status_formatopago = fsf.id_status_formatopago ");
		stringSqlQuery.append("	where po.cve_status_formatopago = 3 and po.cve_status = 11 ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idProsOper != null){
			stringSqlQuery.append("and po.id_pros_oper = :idProsOper ");
		}
		if(oficina != null){
			stringSqlQuery.append("and cn1.id_nivel_1 = :oficina ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(idProsOper != null){
			query.setParameter("idProsOper",idProsOper);
		}
		if(oficina != null){
			query.setParameter("oficina",oficina);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	order by po.fecha_formatopago ");
	}

}
