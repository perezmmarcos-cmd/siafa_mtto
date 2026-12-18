package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlFormatoPago;

public class ConsultaFormatoPagoSqlFilter extends SqlFilter{

	private Long idProsOper;
	private Long oficina;
	private Boolean moral;
	private String repetitivo;

	public ConsultaFormatoPagoSqlFilter(){
		super();
		this.moral = null;
	}
	
	public ConsultaFormatoPagoSqlFilter(String repetitivo){
		super();
		this.moral = null;
		this.repetitivo =repetitivo;
	}
	
	public ConsultaFormatoPagoSqlFilter(boolean moral, String repetitivo){
		super();
		this.moral = moral;
		this.repetitivo = repetitivo;
	}
	
	public ConsultaFormatoPagoSqlFilter(Long idProsOper, Long oficina,Boolean moral, String repetitivo){
		super();
		this.moral = moral;
		this.idProsOper = idProsOper;
		this.oficina = oficina;
		this.repetitivo = repetitivo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlFormatoPago.class);
		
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
		stringSqlQuery.append("	, CASE WHEN vpa.Seguro_Auto = 0 THEN vpa.Otros_Gastos else vpa.Seguro_Auto END  + vpa.Seguro_Vida + vpa.Comision_Apertura Subtotal ");
		stringSqlQuery.append("	, vpa.Localizador ");
		stringSqlQuery.append(" , vpa.Asistencia_Integral ");
		stringSqlQuery.append(" , vpa.GARANTIA_ESTETICA ");
		stringSqlQuery.append(" , vpa.PLUS_KEY ");
		stringSqlQuery.append(" , vpa.cero_deducible ");
		stringSqlQuery.append(" , vpa.llanta_rin ");
		stringSqlQuery.append(" , vpa.asistencia_funeraria ");
		stringSqlQuery.append(" , vpa.car_cover ");		
		stringSqlQuery.append("	, (cot.valor_vehiculo - cot.enganche + vpa.Accesorios + vpa.Garantia_Extendida) ");
		stringSqlQuery.append("	+ (CASE WHEN vpa.Seguro_Auto = 0 THEN vpa.Otros_Gastos else vpa.Seguro_Auto END  + vpa.Seguro_Vida + vpa.Comision_Apertura) + "
							+ "   vpa.Localizador + vpa.asistencia_integral + vpa.GARANTIA_ESTETICA + vpa.PLUS_KEY + vpa.CERO_DEDUCIBLE+vpa.llanta_rin + vpa.asistencia_funeraria + vpa.car_cover Total_A_Financiar ");
		stringSqlQuery.append("	, op.poliza ");
		stringSqlQuery.append("	, frp.ref_poliza ");
		stringSqlQuery.append("	, fca.descripcion Agente_Danios ");
		stringSqlQuery.append("	, 3315 Agente_Vida ");
		stringSqlQuery.append("	, cn1.descripcion Oficina ");
		stringSqlQuery.append("	, po.fecha_formatopago Fecha_Envio_Analista ");
		stringSqlQuery.append("	, fsf.descripcion Estatus_Formato ");
		stringSqlQuery.append("	, po.fecha_tesoreria Fecha_Envio_Mesa ");
		stringSqlQuery.append(" , datp.nombre||' '||datp.paterno usuario ");
		stringSqlQuery.append(" , '0' rechazo  ");
		stringSqlQuery.append(" , 0 seleccionada  ");
		stringSqlQuery.append(" , rees.id_reestructura  ");
		
		stringSqlQuery.append(" , pld_bio.id_biometria  ");
		stringSqlQuery.append(" , fi.id_puc  ");
		
		if("ACTIVO".equals(repetitivo)) {
			System.out.println("ortega");
			stringSqlQuery.append(" ,case when repe.id_pros_oper is not null then 'REPETITIVO' else null end repetitivo ");
			stringSqlQuery.append(" ,case when buen.id_pros_oper is not null then 'BUEN_PERFIL' else null end buen_perfil ");
			
		}else {
			stringSqlQuery.append(" ,null repetitivo ");
			stringSqlQuery.append(" ,null buen_perfil ");
		}

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones op ");
		
		if("ACTIVO".equals(repetitivo)) {
			stringSqlQuery.append("   inner join vw_clientes_prospecto vwpro on op.id_pros_oper = vwpro.id_pros_oper  ");
			stringSqlQuery.append("   left join fmatf_t_repetitivos repe on op.id_pros_oper = repe.id_pros_oper  and vwpro.id_persona = repe.id_persona  ");
			
			stringSqlQuery.append("   left join(  ");
			stringSqlQuery.append("   select aa.id_pros_oper,vw.id_persona  ");
			stringSqlQuery.append("   from fmatf_t_scoring_tripartito aa  ");
			stringSqlQuery.append("   inner join vw_clientes_prospecto vw on aa.id_pros_oper = vw.id_pros_oper  ");
			stringSqlQuery.append("   where aa.id_dictamen_tripartito = 1 and vw.tp = 1  ");
			stringSqlQuery.append("   )buen on op.id_pros_oper = buen.id_pros_oper  ");
			
		}
		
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
		stringSqlQuery.append("  left join fmatf_t_bit_operaciones_pend opend on op.numero_contrato= opend.numero_contrato  ");
		
		stringSqlQuery.append("  left join cat_usuarios cu on cu.usuario = opend.usuario 	");
		stringSqlQuery.append("  left join rel_usuario_nivel rul on rul.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("  left join datos_per_niveles datp on datp.id_datos_per_nivel = rul.id_datos_per_nivel ");  
		
		stringSqlQuery.append("  left join fmatf_t_rel_reestructurados rees on op.id_pros_oper = rees.id_pros_oper "); 
		
		stringSqlQuery.append("	where po.cve_status_formatopago = 2 and po.cve_status = 11 ");
		//solo si se envia el parametro de moral restringe por tipo de persona
		if(this.moral!=null){
			if( this.moral){//se considera a las personas morales incluyendo a las pfae
				//TODO: Validar factor IVA
				stringSqlQuery.append("	 and (vcp.tp = 2 or (vcp.tp = 1 and op.id_tipo_cartera = 2)) ");//stringSqlQuery.append("	 AND COT.CVE_IVA = 5 ");
			}else
				stringSqlQuery.append("	 and op.id_tipo_cartera = 1 ");//stringSqlQuery.append("	 AND COT.CVE_IVA <> 5 ");	
		}
		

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
