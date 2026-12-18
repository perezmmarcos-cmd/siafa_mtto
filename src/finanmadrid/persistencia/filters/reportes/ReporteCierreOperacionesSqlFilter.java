package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCierreOperaciones;

public class ReporteCierreOperacionesSqlFilter extends SqlFilter{

	private String fechaIni = "";
	private String fechaFin = "";
	
	public ReporteCierreOperacionesSqlFilter(){
		super();
	}
	
	public ReporteCierreOperacionesSqlFilter(String fechaIni, String fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteCierreOperaciones.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.numero_contrato ");
		stringSqlQuery.append(" , CASE WHEN vcp.paterno is NULL THEN vcp.nombre ELSE vcp.nombre ||' '|| vcp.paterno ||' '|| vcp.materno END CLIENTE ");
		stringSqlQuery.append(" , (cot.valor_vehiculo - cot.enganche) Pago_Agencia ");
		stringSqlQuery.append(" , vpa.Accesorios + vpa.Garantia_Extendida AccsGtia ");
		stringSqlQuery.append(" , vpa.Localizador localizador ");
		stringSqlQuery.append(" , vpa.Asistencia_Integral asistencia_integral ");
		stringSqlQuery.append(" , vpa.GARANTIA_ESTETICA GARANTIA_ESTETICA ");
		stringSqlQuery.append(" , vpa.PLUS_KEY PLUS_KEY ");
		stringSqlQuery.append(" , vpa.CERO_DEDUCIBLE CERO_DEDUCIBLE ");
		stringSqlQuery.append(" , cp.nombre agencia ");
		stringSqlQuery.append(" , cn1.descripcion Oficina ");
		stringSqlQuery.append(" , nvl(vw_monto.monto,0) Total_Financeado ");
		stringSqlQuery.append(" , po.id_pros_oper ");
		stringSqlQuery.append(" , op.poliza poliza_auto ");
		stringSqlQuery.append(" , fca.descripcion compania ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones op ");
		stringSqlQuery.append("	inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vcp on vcp.ID_PROS_OPER = po.id_pros_oper ");
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vpv on vpv.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("	inner join cotizaciones cot on cot.id_cotizacion = vpv.id_cotizacion ");
		stringSqlQuery.append("	inner join rel_pago_proveedor rpp on rpp.id_cotizacion = cot.id_cotizacion and rpp.id_opcion_accesorio = 1 ");
		stringSqlQuery.append("	inner join cat_proveedores cp on cp.id_proveedor = rpp.id_proveedor ");
		stringSqlQuery.append("	inner join vw_pros_accesorios_financiados vpa on vpa.id_pros_oper = vpv.id_pros_oper ");
		stringSqlQuery.append("	inner join fmatf_t_ref_polizas frp on frp.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" inner join fmatf_t_cat_aseguradoras fca on fca.id_aseguradora = op.id_aseguradora ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn on dpn.id_datos_per_nivel = po.id_datos_per_nivel ");
		stringSqlQuery.append(" inner join cat_nivel_1 cn1 on cn1.id_nivel_1 = dpn.id_nivel_1 ");

		stringSqlQuery.append(" inner join fmatf_t_cat_status_formatopago fsf on po.cve_status_formatopago = fsf.id_status_formatopago "
							+ " left join vw_monto_financiado vw_monto on po.id_pros_oper = vw_monto.id_pros_oper");
		stringSqlQuery.append("	where po.cve_status_formatopago = 5 and po.cve_status = 7 ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(!fechaIni.equals("") && !fechaFin.equals("")){
			stringSqlQuery.append("and op.fecha_activacion between TO_DATE(:fechaIni , 'dd/mm/yyyy hh24:mi:ss') and TO_DATE(:fechaFin , 'dd/mm/yyyy hh24:mi:ss') ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(!fechaIni.equals("")){
			query.setParameter("fechaIni", fechaIni);
		}
		if(!fechaFin.equals("")){
			query.setParameter("fechaFin", fechaFin);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
