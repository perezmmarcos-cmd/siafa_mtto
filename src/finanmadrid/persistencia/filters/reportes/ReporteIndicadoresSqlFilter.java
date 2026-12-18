package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadores;

public class ReporteIndicadoresSqlFilter extends SqlFilter{

	private String fechaIni = "";
	private String fechaFin = "";
	
	public ReporteIndicadoresSqlFilter(){
		super();
	}
	
	public ReporteIndicadoresSqlFilter(String fechaIni, String fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteIndicadores.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select rownum idprod, indicadores.usuario, ");
		stringSqlQuery.append(" indicadores.nombre, indicadores.paterno, indicadores.materno,  ");
		stringSqlQuery.append(" indicadores.subtotal, indicadores.descripcion ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM ");
		stringSqlQuery.append(" (select  ");
		stringSqlQuery.append("        cu.usuario usuario, ");
		stringSqlQuery.append("        dpn.nombre nombre, ");
		stringSqlQuery.append("        dpn.paterno paterno, ");
		stringSqlQuery.append("        dpn.materno materno, ");
		stringSqlQuery.append("        count(*) subtotal, ");
		stringSqlQuery.append("        CASE WHEN crc.id_resp_cliente = 4 THEN 'NEGATIVA DE PAGO' ");
		stringSqlQuery.append("        WHEN crc.id_resp_cliente = 15 THEN 'NO CONTESTA' ");
		stringSqlQuery.append("        WHEN crc.id_resp_cliente = 13 THEN 'ACLARACION' ");
		stringSqlQuery.append("        WHEN crc.id_resp_cliente = 21 THEN 'SEGUIMIENTO A PROMESA' ");
		stringSqlQuery.append("        WHEN crc.id_resp_cliente = 3 THEN 'NEGATIVA DE PAGO' ");
		stringSqlQuery.append("        WHEN crc.id_resp_cliente = 25 THEN 'MENSAJE TERCERO' ");
		stringSqlQuery.append("         WHEN crc.id_resp_cliente = 14 THEN 'ILOCALIZABLE' ");
		stringSqlQuery.append("        ELSE crc.descripcion END descripcion ");
		stringSqlQuery.append(" 		from acciones_cobranza ac ");
		stringSqlQuery.append(" 		inner join rel_detalle_cartera rdc on rdc.id_rel_detalle_cartera = ac.id_rel_detalle_cartera ");
		stringSqlQuery.append(" 		inner join cat_usuarios cu on cu.id_usuario = ac.id_usuario ");
		stringSqlQuery.append(" 		inner join rel_usuario_nivel run on run.id_usuario = cu.id_usuario ");
		stringSqlQuery.append(" 		inner join datos_per_niveles dpn on dpn.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append(" 		inner join cat_respuesta_cliente crc on crc.id_resp_cliente = ac.id_resp_cliente ");
		stringSqlQuery.append(" 		inner join operaciones op on op.id_oper = rdc.id_oper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(!fechaIni.equals("") && !fechaFin.equals("")){
			stringSqlQuery.append(" 		where ac.fecha between TO_DATE(:fechaIni, 'dd/mm/yyyy hh24:mi:ss') and ");
			stringSqlQuery.append(" 		TO_DATE(:fechaFin, 'dd/mm/yyyy hh24:mi:ss') ");
			//stringSqlQuery.append("			and dpn.nombre = 'DESPACHO MEZA' ");
			stringSqlQuery.append(" 		group by ");
			stringSqlQuery.append(" 		cu.usuario, ");
			stringSqlQuery.append(" 		dpn.nombre, ");
			stringSqlQuery.append(" 		dpn.paterno, ");
			stringSqlQuery.append(" 		dpn.materno, ");
			stringSqlQuery.append(" 		CASE WHEN crc.id_resp_cliente = 4 THEN 'NEGATIVA DE PAGO' ");
			stringSqlQuery.append("         WHEN crc.id_resp_cliente = 15 THEN 'NO CONTESTA' ");
			stringSqlQuery.append("         WHEN crc.id_resp_cliente = 13 THEN 'ACLARACION' ");
			stringSqlQuery.append("         WHEN crc.id_resp_cliente = 21 THEN 'SEGUIMIENTO A PROMESA' ");
			stringSqlQuery.append("         WHEN crc.id_resp_cliente = 3 THEN 'NEGATIVA DE PAGO' ");
			stringSqlQuery.append("         WHEN crc.id_resp_cliente = 25 THEN 'MENSAJE TERCERO' ");
			stringSqlQuery.append("         WHEN crc.id_resp_cliente = 14 THEN 'ILOCALIZABLE' ");
			stringSqlQuery.append("         ELSE crc.descripcion END ");
			stringSqlQuery.append(" ) indicadores ");
			stringSqlQuery.append(" order by indicadores.usuario ");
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
