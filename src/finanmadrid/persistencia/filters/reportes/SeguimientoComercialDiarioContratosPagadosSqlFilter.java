package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioContratosPagados;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioContratosPagadosSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioContratosPagadosSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.id_pros_oper SOLICITUD ");
		stringSqlQuery.append(" , o.numero_contrato CONTRATO ");
		stringSqlQuery.append(" , nvl(vw.NOMBRE,'')||' '||nvl(vw.PATERNO,'')||' '||nvl(vw.materno,'')TITULAR ");
		stringSqlQuery.append(" , ofi.nombre||' '|| ofi.paterno ||' '|| ofi.materno OFICINA ");
		stringSqlQuery.append(" , ase.nombre||' '|| ase.paterno ||' '|| ase.materno ASESOR_FMM  ");
		stringSqlQuery.append(" , to_char(o.FECHA_ACTIVACION,'yyyy/mm/dd') FECHA_PAGO ");
		stringSqlQuery.append(" , ta.nombre PRODUCTO ");
		stringSqlQuery.append(" , (con.TASA_BASE/100) TASA ");
		stringSqlQuery.append(" , c.plazo ");
		stringSqlQuery.append(" , finan.MONTO IMPORTE_FINANCIADO ");
		stringSqlQuery.append(" , case when vw.tp = 1 then ((acceso.comision_apertura)/1.16) else (acceso.comision_apertura) end COMISION_COBRADA ");
		stringSqlQuery.append(" , CASE WHEN comi.monto is NULL THEN 0 ELSE comi.monto END COMISION_PAGADA ");
		stringSqlQuery.append(" , c.VALOR_VEHICULO  VALOR_FACTURA ");
		stringSqlQuery.append(" , c.ENGANCHE ENGANCHE ");
		stringSqlQuery.append(" , round((c.enganche / c.valor_vehiculo),4) ENGANCHE_POR ");
		stringSqlQuery.append(" , cam.DESCRIPCION MARCA ");
		stringSqlQuery.append(" , camo.DESCRIPCION SUB_TIPO ");
		stringSqlQuery.append(" ,acceso.Auto AUTO_FINANCIAMIENTO   ");
		stringSqlQuery.append(" ,acceso.Accesorios ACCESORIOS ");
		stringSqlQuery.append(" ,acceso.Garantia_Extendida GARANTIA_EXTENDIDA   ");
		stringSqlQuery.append(" ,acceso.Seguro_Auto SEGURO_AUTO ");
		stringSqlQuery.append(" ,acceso.Seguro_Vida SEGURO_VIDA   ");
		stringSqlQuery.append(" ,acceso.Localizador LOCALIZADOR   ");
		stringSqlQuery.append(" ,acceso.Asistencia_Integral BENEFICIA   ");
		stringSqlQuery.append(" ,acceso.garantia_estetica GARANTIA_ESTETICA   ");
		stringSqlQuery.append(" ,acceso.plus_key   ");
		stringSqlQuery.append(" ,acceso.cero_deducible   ");
		stringSqlQuery.append(" ,acceso.llanta_rin   ");
		stringSqlQuery.append(" ,acceso.asistencia_funeraria   ");
		stringSqlQuery.append(" ,acceso.car_cover   ");
		stringSqlQuery.append(" ,acceso.Comision_Apertura COMISION_APERTURA   ");
		stringSqlQuery.append(" ,acceso.Otros_Gastos OTROS_GASTOS ");
		stringSqlQuery.append(" ,c.cat CAT  ");
		stringSqlQuery.append(" ,prcat.descripcion pr ");
		stringSqlQuery.append(" ,VENDEDOR.vendedor ");
		stringSqlQuery.append(" ,VENDEDOR.sucursal_ci ");
		stringSqlQuery.append(" ,VENDEDOR.regional_ci ");
		stringSqlQuery.append(" ,ve.anio ");
		stringSqlQuery.append(" ,ve.serie ");
		stringSqlQuery.append(" ,case when po.id_tipo_poliza = 3 then 'NIVELADO' else 'TRADICIONAL' end NIVELADO_TRADICIONAL ");
		stringSqlQuery.append(" ,case when nivela.modo_automatico_vida = 'S' then 'AUTOMATICO' else 'MANUAL' end MODO_RENOVACION_VIDA ");	
		stringSqlQuery.append(" ,case when nivela.modo_automatico_auto = 'S' then 'AUTOMATICO' else 'MANUAL' end MODO_RENOVACION_AUTO ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append(" left join fmatf_t_mensualidad_nivelada nivela on o.id_pros_oper = nivela.id_pros_oper  ");
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel  ");
		stringSqlQuery.append(" left join datos_per_niveles ofi ON ofi.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ofi.ID_NIVEL_2 is null  ");
		stringSqlQuery.append(" left join datos_per_niveles ase ON ase.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ase.ID_NIVEL_2 = dpn.ID_NIVEL_2 and ase.ID_NIVEL_3 is null  ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on o.ID_PROS_OPER = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" inner join condiciones_tarifa con on c.id_condicion = con.id_condicion ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO finan on o.id_pros_oper = finan.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_accesorios_financiados acceso on o.id_pros_oper = acceso.id_pros_oper ");
		stringSqlQuery.append(" left join vw_comision_cedida_inicial comi on o.id_oper = comi.id_oper ");
		stringSqlQuery.append(" inner join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo    ");
		stringSqlQuery.append(" inner join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio    ");
		stringSqlQuery.append(" inner join cat_marcas cam on ve.cve_marca = cam.cve_marca    ");
		stringSqlQuery.append(" inner join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo    ");
		stringSqlQuery.append(" left join fmatf_t_pr prbase on o.id_pros_oper = prbase.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_cat_pr prcat on prbase.id_pr_cat = prcat.id_pr_cat ");
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" po.id_pros_oper  ");
		stringSqlQuery.append(" ,c.ejecutivo_ci vendedor ");
		stringSqlQuery.append(" ,c.sucursal_ci ");
		stringSqlQuery.append(" ,c.regional_ci ");
		
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on po.ID_PROS_OPER = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel  ");
		stringSqlQuery.append(" left join datos_per_niveles ofi ON ofi.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ofi.ID_NIVEL_2 is null  ");
		stringSqlQuery.append(" where ofi.id_nivel_1 in(140)   ");
		stringSqlQuery.append(" )VENDEDOR on o.id_pros_oper = VENDEDOR.id_pros_oper  ");
		
		stringSqlQuery.append(" LEFT outer JOIN( ");
		stringSqlQuery.append(" 	select ree.id_pros_oper from fmatf_t_rel_reestructurados ree ");
		stringSqlQuery.append(" )REESTRUCTURA ON   o.id_pros_oper = REESTRUCTURA.id_pros_oper ");
		
		stringSqlQuery.append(" where to_char(o.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')  ");
		stringSqlQuery.append(" and to_char(o.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		stringSqlQuery.append(" and   po.cve_status not in (24,16)   ");
		stringSqlQuery.append(" and REESTRUCTURA.id_pros_oper is null ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by to_char(o.fecha_activacion,'YYYY/MM/DD'), ofi.nombre, ase.nombre ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioContratosPagados.class);
		
	}
}

