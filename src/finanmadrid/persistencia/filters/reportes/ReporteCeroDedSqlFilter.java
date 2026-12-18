package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteCeroDed;

public class ReporteCeroDedSqlFilter  extends SqlFilter {

	private Date fechaInicio;
	private String fechaMesAnio;
	private ArchivosExcelHoja reporte;
	
	public ReporteCeroDedSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio){
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteCeroDed.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" o.numero_contrato CONTRATO   ");
		stringSqlQuery.append(" ,to_char(o.fecha_activacion,'dd/mm/yyyy') FECHA_ACTIVACION  ");
		stringSqlQuery.append(" ,cate.descripcion STATUS   ");
		stringSqlQuery.append(" ,to_char(pro.fecha_entrada,'dd/mm/yyyy') INI_CREDITO   ");
		stringSqlQuery.append(" ,to_char(MAYOR.fecha_fin+1,'dd/mm/yyyy') FIN_CREDITO   ");
		stringSqlQuery.append(" ,co.plazo PLAZO_CREDITO   ");
		stringSqlQuery.append(" ,nvl(vw_monto.monto,0) SALDO_INSOLUTO   ");
		stringSqlQuery.append(" ,dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno ASESOR_FMM   ");
		stringSqlQuery.append(" ,dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno OFICINA   ");
		stringSqlQuery.append(" ,vwa.CERO_DEDUCIBLE CERO_DEDUCIBLE   ");
		//stringSqlQuery.append(" ,case when resi.id_forma_liquidacion = 1 then 'SI' else 'NO' end asistencia_financiado   ");
//		stringSqlQuery.append(" ,co.plazo CERO_financiado   ");
//		stringSqlQuery.append(" ,to_char(pro.fecha_entrada,'dd/mm/yyyy') fecha_inicio_CERO   ");
		stringSqlQuery.append(" ,decode(nvl(vwa.cero_deducible, 0),0,0,nvl(CERODED.comision_neta, 0)) UDI_CERO_DEDUCIBLE   ");
		stringSqlQuery.append(" ,prop.descripcion CARTERA   ");
		stringSqlQuery.append(" ,vwp.nombre||' '||vwp.paterno||' '||vwp.materno cliente   ");
		stringSqlQuery.append(" ,vwp.rfc rfc    ");
		stringSqlQuery.append(" ,JURI.representante_legal representante_legal   ");
		stringSqlQuery.append(" ,catmar.descripcion marca   ");
		stringSqlQuery.append(" ,catve.descripcion tipo   ");
		stringSqlQuery.append(" ,catmo.descripcion vehiculo   ");
		stringSqlQuery.append(" ,ve.anio modelo   ");		
		stringSqlQuery.append(" ,CASE WHEN fis.correo IS NOT NULL THEN fis.correo ELSE mor.correo END correo   ");

		stringSqlQuery.append(" from operaciones o   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario prop on o.id_propietario = prop.id_propietario   ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper and pro.cve_status in(7, 8, 19, 20, 23, 25)   ");
		stringSqlQuery.append(" inner join cat_status_operacion cate on pro.cve_status = cate.cve_status    ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on pro.id_pros_oper = vw.id_pros_oper   ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion   ");
		stringSqlQuery.append(" left join residencia_movtos_cotizacion resi on co.id_cotizacion = resi.id_cotizacion and resi.id_opcion_accesorio = 1   ");
		stringSqlQuery.append(" inner join vw_pros_accesorios_financiados vwa on pro.id_pros_oper = vwa.id_pros_oper and vwa.cero_deducible != 0    ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vwp on pro.id_pros_oper = vwp.id_pros_oper    ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1       ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null       ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5       ");
		stringSqlQuery.append(" inner join (   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" a.id_oper   ");
		stringSqlQuery.append(" ,max(a.fecha_fin) fecha_fin   ");
		stringSqlQuery.append(" from amortizaciones a   ");
		stringSqlQuery.append(" group by a.id_oper   ");
		stringSqlQuery.append(" )MAYOR on o.id_oper = MAYOR.id_oper   ");
		stringSqlQuery.append(" left join(   ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" pp.id_pros_oper   ");
		stringSqlQuery.append(" ,inf.representante_legal   ");
		stringSqlQuery.append(" from prospecto pp   ");
		stringSqlQuery.append(" inner join inf_juridica inf on pp.id_accesorio = inf.id_inf_juridica   ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 12 and pp.status_activo = 'S'   ");
		stringSqlQuery.append(" )JURI on o.id_pros_oper = JURI.id_pros_oper   ");
		stringSqlQuery.append(" inner join vehiculos ve on vw.id_vehiculo = ve.id_vehiculo   ");
		stringSqlQuery.append(" inner join cat_modelos catmo on ve.cve_modelo = catmo.cve_modelo and ve.cve_marca = catmo.cve_marca and ve.cve_ramo = catmo.cve_ramo and ve.anio = catmo.anio    ");
		stringSqlQuery.append(" inner join cat_marcas catmar on ve.cve_marca = catmar.cve_marca   ");
		stringSqlQuery.append(" inner join cat_tipos_ramo catra on ve.cve_ramo = catra.cve_ramo   ");
		stringSqlQuery.append(" inner join cat_tipo_vehiculo catve on ve.cve_tipo_vehiculo = catve.cve_tipo_vehiculo   ");

		stringSqlQuery.append(" left join (     ");
		stringSqlQuery.append(" select prof.id_pros_oper, pf.correo      ");
		stringSqlQuery.append(" from prospectos_fisicos pf      ");
		stringSqlQuery.append(" inner join prospecto prof on prof.id_accesorio = pf.id_pros_fisico and prof.tipo_accesorio = 4 and prof.id_rol = 1 and prof.status_activo = 'S'     ");
		stringSqlQuery.append(" ) fis on fis.id_pros_oper = o.id_pros_oper     ");
		stringSqlQuery.append(" left join (     ");
		stringSqlQuery.append(" select prom.id_pros_oper, pm.correo      ");
		stringSqlQuery.append(" from prospectos_morales pm      ");
		stringSqlQuery.append(" inner join prospecto prom on prom.id_accesorio = pm.id_pros_moral and prom.tipo_accesorio = 9 and prom.id_rol = 1 and prom.status_activo = 'S'     ");
		stringSqlQuery.append(" ) mor on mor.id_pros_oper = o.id_pros_oper   ");
		stringSqlQuery.append(" left join FMATF_T_CAT_CERO_DEDUCIBLE CERODED ON co.plazo = CERODED.ID_PLAZO AND DECODE(VE.USADO,'N',1,2) = CERODED.TIPO_AUTO "
				+ " and  trunc(o.fecha_activacion) between trunc(CERODED.fecha_ini_vig) and nvl(trunc(CERODED.fecha_fin_vig),sysdate+1)");

		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      "
				+ " left join vw_monto_financiado vw_monto on pro.id_pros_oper = vw_monto.id_pros_oper ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append("    where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)  ");

		stringSqlQuery.append("	   and to_char(o.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("    and to_char(o.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		
		stringSqlQuery.append("    and substr (o.numero_contrato,0,3) <> '004' ");
		
		  
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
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
		
	}

}
