package finanmadrid.persistencia.filters.reportes;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptSolicitudesComercial;

public class RptSolicitudesComercialSqlFilter extends SqlFilter {
	private String fechaEntradaInicial;
	private String fechaEntradaFinal;
	private String fechaFirmaInicial;
	private String fechaFirmaFinal;
	private String fechaActivacionInicial;
	private String fechaActivacionFinal;
	
	public RptSolicitudesComercialSqlFilter(String fechaEntradaInicial,
			String fechaEntradaFinal, String fechaFirmaInicial,
			String fechaFirmaFinal, String fechaActivacionInicial,
			String fechaActivacionFinal) {
		super();
		this.fechaEntradaInicial = fechaEntradaInicial;
		this.fechaEntradaFinal = fechaEntradaFinal;
		this.fechaFirmaInicial = fechaFirmaInicial;
		this.fechaFirmaFinal = fechaFirmaFinal;
		this.fechaActivacionInicial = fechaActivacionInicial;
		this.fechaActivacionFinal = fechaActivacionFinal;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select     ");
		stringSqlQuery.append("po.id_pros_oper  ");
		stringSqlQuery.append(",o.numero_contrato  ");
		stringSqlQuery.append(", CASE WHEN vcp.TP = 1 THEN vcp.NOMBRE || ' ' || vcp.PATERNO || ' ' || vcp.MATERNO else vcp.NOMBRE END nombre_cliente     ");
		stringSqlQuery.append(", dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor   ");
		stringSqlQuery.append(", dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina   ");
		stringSqlQuery.append(", catt.descripcion  estatus  ");
		stringSqlQuery.append(",nvl(paf.Auto,0)+nvl(paf.Seguro_Vida,0)+nvl(paf.Seguro_Auto,0)+nvl(paf.Comision_Apertura,0)+nvl(paf.Localizador,0)+"
				+ " nvl(paf.Garantia_Extendida,0)+nvl(paf.Accesorios,0)+nvl(paf.Otros_Gastos,0) + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.CERO_DEDUCIBLE financiado    ");
		stringSqlQuery.append(",To_char(po.fecha_entrada,'dd-mm-yy')  fecha_entrada  ");
		stringSqlQuery.append(",To_char(o.fecha_activacion,'dd-mm-yy')fecha_activacion  ");
		stringSqlQuery.append(",To_char(o.fecha_firma,'dd-mm-yy')     fecha_firma  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from prospecto_operaciones po   ");
		stringSqlQuery.append("left join operaciones o on po.id_pros_oper = o.id_pros_oper   ");
		stringSqlQuery.append("left join cat_status_operacion catt on po.cve_status = catt.cve_status  ");
		stringSqlQuery.append("left join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER     ");
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion vwco on po.id_pros_oper = vwco.id_pros_oper     ");
		stringSqlQuery.append("left join vehiculos v on vwco.id_vehiculo = v.id_vehiculo    ");
		stringSqlQuery.append("left join FMATF_T_REF_POLIZAS poliv on vwco.id_cotizacion = poliv.id_cotizacion     ");
		stringSqlQuery.append("left join vw_pros_accesorios_financiados paf on po.id_pros_oper = paf.id_pros_oper     ");
		stringSqlQuery.append("left join (     ");
		stringSqlQuery.append("		select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo,c.plazo,    ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto,     ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida,     ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto,     ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura,     ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador,     ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida,     ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios,     ");
		stringSqlQuery.append("		sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) seguro_especial     ");
		stringSqlQuery.append("		from prospecto_operaciones po     ");
		stringSqlQuery.append("		left join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper     ");
		stringSqlQuery.append("		left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion     ");
		stringSqlQuery.append("		left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion     ");
		stringSqlQuery.append("		group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo,c.plazo    ");
		stringSqlQuery.append(") m on po.id_pros_oper = m.id_pros_oper     ");
		stringSqlQuery.append("left join fmatf_t_cat_tipo_poliza ctp on po.id_tipo_poliza = ctp.id_tipo_poliza     ");
		stringSqlQuery.append("left join(     ");
		stringSqlQuery.append("		select vw1.id_pros_oper, cat2.descripcion     ");
		stringSqlQuery.append("		from vw_pros_vehiculo_cotizacion vw1    ");
		stringSqlQuery.append("		left join residencia_movtos_cotizacion re on vw1.id_cotizacion = re.id_cotizacion     ");
		stringSqlQuery.append("		left join cat_opciones_accesorios cat on re.id_opcion_accesorio = cat.id_opcion_accesorio    ");
		stringSqlQuery.append("		left join cat_accesorios_financiados cat2 on cat.id_accesorio_financiado = cat2.id_accesorio_financiado    ");
		stringSqlQuery.append("		where         cat.id_accesorio_financiado = 8    ");
		stringSqlQuery.append(") ESPECIAL on po.id_pros_oper = ESPECIAL.id_pros_oper    ");
		stringSqlQuery.append("left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel    ");
		stringSqlQuery.append("left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null    ");
		stringSqlQuery.append("left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null    ");
		stringSqlQuery.append("left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2 and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null    ");
		stringSqlQuery.append("left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null    ");
		stringSqlQuery.append("left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2 and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5    ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append("where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)   ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(StringUtils.isNotBlank(fechaEntradaInicial) && StringUtils.isNotBlank(fechaEntradaFinal)) {
			stringSqlQuery.append("	and trunc(po.fecha_entrada) between to_date( :fechaEntradaInicial,'ddmmrrrr') and to_date(:fechaEntradaFinal,'ddmmrrrr') ");
		}

		if(StringUtils.isNotBlank(fechaFirmaInicial) && StringUtils.isNotBlank(fechaFirmaFinal)) {
				stringSqlQuery.append("	and trunc(o.fecha_firma) between to_date(:fechaFirmaInicial,'ddmmrrrr') and to_date(:fechaFirmaFinal,'ddmmrrrr') ");
		}

		if(StringUtils.isNotBlank(fechaActivacionInicial) && StringUtils.isNotBlank(fechaActivacionFinal)) {
			stringSqlQuery.append("	and trunc(o.fecha_activacion) between to_date(:fechaActivacionInicial,'ddmmrrrr') and to_date(:fechaActivacionFinal,'ddmmrrrr') ");
		}
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
		if(StringUtils.isNotBlank(fechaEntradaInicial) && StringUtils.isNotBlank(fechaEntradaFinal)) {
			query.setParameter("fechaEntradaInicial", fechaEntradaInicial);
			query.setParameter("fechaEntradaFinal", fechaEntradaFinal);
		}

		if(StringUtils.isNotBlank(fechaFirmaInicial) && StringUtils.isNotBlank(fechaFirmaFinal)) {
			query.setParameter("fechaFirmaInicial", fechaFirmaInicial);
			query.setParameter("fechaFirmaFinal", fechaFirmaFinal);
		}

		if(StringUtils.isNotBlank(fechaActivacionInicial) && StringUtils.isNotBlank(fechaActivacionFinal)) {
			query.setParameter("fechaActivacionInicial", fechaActivacionInicial);
			query.setParameter("fechaActivacionFinal", fechaActivacionFinal);
		}
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptSolicitudesComercial.class);
	}

}



