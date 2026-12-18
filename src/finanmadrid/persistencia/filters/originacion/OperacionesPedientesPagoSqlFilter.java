package finanmadrid.persistencia.filters.originacion;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlFormatoPagoTesoreria;

/**
 * Regresa coleccion de operaciones pendientes de pago
 * 
 * @author AMARROQUIN
 * @Since 20190325	
 *
 */
public class OperacionesPedientesPagoSqlFilter extends SqlFilter{

	private Long idOper;
	
	private String contrato;
	private String cliente;
	private Long oficina;

	public OperacionesPedientesPagoSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public OperacionesPedientesPagoSqlFilter(String contrato, String cliente, Long oficina) {
		super();
		this.contrato = contrato;
		this.cliente = cliente;
		this.oficina = oficina;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select op.numero_contrato ");
		stringSqlQuery.append("	, op.id_oper ");
		stringSqlQuery.append("	, op.fecha_firma ");
		stringSqlQuery.append("	, po.id_pros_oper ");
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
		stringSqlQuery.append(" , vpa.CERO_DEDUCIBLE ");
		stringSqlQuery.append(" , vpa.LLANTA_RIN ");
		stringSqlQuery.append(" , vpa.ASISTENCIA_FUNERARIA "); 
		stringSqlQuery.append(" , vpa.car_cover ");
		stringSqlQuery.append("	, (cot.valor_vehiculo - cot.enganche + vpa.Accesorios + vpa.Garantia_Extendida) ");
		stringSqlQuery.append("	+ (CASE WHEN vpa.Seguro_Auto = 0 THEN vpa.Otros_Gastos else vpa.Seguro_Auto END + vpa.Seguro_Vida + vpa.Comision_Apertura) ");
		stringSqlQuery.append("	+ vpa.Localizador + vpa.asistencia_integral + vpa.GARANTIA_ESTETICA + vpa.PLUS_KEY + vpa.CERO_DEDUCIBLE + vpa.LLANTA_RIN + vpa.ASISTENCIA_FUNERARIA + vpa.car_cover  Total_A_Financiar ");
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
		
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vpv on op.id_pros_oper = vpv.ID_PROS_OPER ");
		stringSqlQuery.append("	inner join rel_pago_proveedor rpp on rpp.id_cotizacion = vpv.id_cotizacion and rpp.id_opcion_accesorio = 1 ");
		stringSqlQuery.append("	left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("	left join vw_clientes_prospecto vcp on op.ID_PROS_OPER = vcp.id_pros_oper ");
		stringSqlQuery.append("	left join fisicas fi on vcp.id_persona = fi.id_persona ");
		
		stringSqlQuery.append("	left join cotizaciones cot on cot.id_cotizacion = vpv.id_cotizacion ");
		stringSqlQuery.append("	left join cat_proveedores cp on cp.id_proveedor = rpp.id_proveedor ");
		stringSqlQuery.append("	left join vw_pros_accesorios_financiados vpa on vpa.id_pros_oper = vpv.id_pros_oper ");
		stringSqlQuery.append("	left join fmatf_t_ref_polizas frp on frp.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" left join fmatf_t_cat_aseguradoras fca on fca.id_aseguradora = op.id_aseguradora ");
		stringSqlQuery.append(" left join datos_per_niveles dpn on dpn.id_datos_per_nivel = po.id_datos_per_nivel ");
		stringSqlQuery.append(" left join cat_nivel_1 cn1 on cn1.id_nivel_1 = dpn.id_nivel_1 ");
		stringSqlQuery.append(" left join fmatf_t_cat_status_formatopago fsf on po.cve_status_formatopago = fsf.id_status_formatopago ");
		stringSqlQuery.append("	where po.cve_status_formatopago = 3 and po.cve_status = 11 ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

		if( idOper != null) {
			stringSqlQuery.append("and op.id_oper like :idOper ");
		}
			
		if(StringUtils.isNotBlank(contrato)) {
			stringSqlQuery.append("and op.numero_contrato like :contrato ");
		}
		
		if(StringUtils.isNotBlank(cliente)) {
			stringSqlQuery.append("and UPPER(vcp.nombre ||  vcp.paterno || vcp.materno) like UPPER(:cliente) ");
		}
		
		if(oficina != null) {
			stringSqlQuery.append("and cn1.id_nivel_1 = :oficina ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if( idOper != null) {
			query.setParameter("idOper",idOper);
		}
		
		if(StringUtils.isNotBlank(contrato)) {
			query.setParameter("contrato","%"+contrato+"%");
		}
		
		if(StringUtils.isNotBlank(cliente)) {
			query.setParameter("cliente","%"+cliente+"%");
		}
		
		if(oficina != null){
			query.setParameter("oficina",oficina);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	order by po.fecha_formatopago ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlFormatoPagoTesoreria.class);
		
	}

}
