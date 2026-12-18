package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptExcepciones;

public class ReporteRiesgosOperacionExcepSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public ReporteRiesgosOperacionExcepSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public ReporteRiesgosOperacionExcepSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("SELECT OPE.NUMERO_CONTRATO CONTRATO,ope.id_pros_oper,fpc.ID_PERIODO,                     "
				+ " EXCEPCIONES.usu usuario, ");
		stringSqlQuery.append("       to_char(OPE.fecha_activacion,'dd/mm/yyyy') FEC_DISPOSICION,                                                  ");
		stringSqlQuery.append("       CASE                                                                              ");
		stringSqlQuery.append("         WHEN VWCP.TP = '1' THEN                                                         ");
		stringSqlQuery.append("          VWCP.nombre || ' ' || VWCP.paterno || ' ' || VWCP.materno                      ");
		stringSqlQuery.append("         ELSE                                                                            ");
		stringSqlQuery.append("          VWCP.nombre                                                                    ");
		stringSqlQuery.append("       END nOMBRE_cLIENTE,                                                               ");
		stringSqlQuery.append("       EXCEPCIONES.UNO,                                                                  ");
		stringSqlQuery.append("      EXCEPCIONES.DOS,                                                                   ");
		stringSqlQuery.append("      EXCEPCIONES.TRES,                                                                  ");
		stringSqlQuery.append("      EXCEPCIONES.CUATRO,                                                                ");
		stringSqlQuery.append("      EXCEPCIONES.CINCO,                                                                 ");
		stringSqlQuery.append("      EXCEPCIONES.SEIS,                                                                  ");
		stringSqlQuery.append("      EXCEPCIONES.SIETE,                                                                 ");
		stringSqlQuery.append("      EXCEPCIONES.OCHO,                                                                  ");
		stringSqlQuery.append("      EXCEPCIONES.NUEVE,                                                                 ");
		stringSqlQuery.append("      EXCEPCIONES.DIEZ,                                                                  ");
		stringSqlQuery.append("      EXCEPCIONES.ONCE,                                                                  ");
		stringSqlQuery.append("      EXCEPCIONES.DOCE,                                                                  ");
		stringSqlQuery.append("      EXCEPCIONES.TRECE,                                                                 ");
		stringSqlQuery.append("      EXCEPCIONES.CATORCE,                                                               ");
		stringSqlQuery.append("      EXCEPCIONES.QUINCE,                                                                ");
		stringSqlQuery.append("      EXCEPCIONES.DIEZYSEIS,                                                             ");
		stringSqlQuery.append("      excepciones.perf_excepcion,                                                        ");
		stringSqlQuery.append("       ofi.nombre oficina,                                                               ");
		stringSqlQuery.append("       datos_asesor.nombre || ' ' || datos_asesor.paterno || ' ' ||                      ");
		stringSqlQuery.append("       datos_asesor.materno ASESOR_FMM,                                                  ");
		stringSqlQuery.append("       mcot.monto MONTO_AUTORIZADO                                                       ");
		stringSqlQuery.append("  FROM PROSPECTO_OPERACIONES PO                                                          ");
		stringSqlQuery.append(" INNER JOIN OPERACIONES OPE                                                              ");
		stringSqlQuery.append("    ON PO.ID_PROS_OPER = OPE.ID_PROS_OPER                                                ");
		stringSqlQuery.append(" INNER JOIN VW_CLIENTES_PROSPECTO VWCP                                                   ");
		stringSqlQuery.append("    ON VWCP.ID_PROS_OPER = PO.ID_PROS_OPER                                               ");
		stringSqlQuery.append("  LEFT JOIN vw_monto_financiado mcot                                                     ");
		stringSqlQuery.append("    ON mcot.id_pros_oper = po.id_pros_oper                                               ");
		stringSqlQuery.append("  left outer join Datos_Per_Niveles dpnPre                                               ");
		stringSqlQuery.append("    on po.id_datos_per_nivel = dpnPre.id_datos_per_nivel                                 ");
		stringSqlQuery.append("  left outer join (select dp.id_datos_per_nivel,                                         ");
		stringSqlQuery.append("                          dp.id_nivel_1,                                                 ");
		stringSqlQuery.append("                          dp.id_nivel_2,                                                 ");
		stringSqlQuery.append("                          dp.nombre,                                                     ");
		stringSqlQuery.append("                          dp.paterno,                                                    ");
		stringSqlQuery.append("                          dp.materno                                                     ");
		stringSqlQuery.append("                     from Datos_Per_Niveles dp                                           ");
		stringSqlQuery.append("                    where dp.id_nivel_1 is not null                                      ");
		stringSqlQuery.append("                      and dp.id_nivel_2 is not null                                      ");
		stringSqlQuery.append("                      and dp.id_nivel_3 is null                                          ");
		stringSqlQuery.append("                      and dp.id_nivel_4 is null) datos_asesor                            ");
		stringSqlQuery.append("    on datos_asesor.id_nivel_1 = dpnPre.id_nivel_1                                       ");
		stringSqlQuery.append("   and datos_asesor.id_nivel_2 = dpnPre.Id_Nivel_2                                       ");
		stringSqlQuery.append("  left outer join (select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre                ");
		stringSqlQuery.append("                     from Datos_Per_Niveles dp                                           ");
		stringSqlQuery.append("                    where dp.id_nivel_2 is null                                          ");
		stringSqlQuery.append("                      and dp.id_nivel_3 is null                                          ");
		stringSqlQuery.append("                      and dp.id_nivel_4 is null                                          ");
		stringSqlQuery.append("                      and dp.id_nivel_5 is null) ofi                                     ");
		stringSqlQuery.append("    on ofi.id_nivel_1 = dpnPre.id_nivel_1                                                ");
		stringSqlQuery.append("  left join vw_fecha_periodo_conta fpc                                                   ");
		stringSqlQuery.append("    on trunc(OPE.fecha_activacion) between  trunc(fpc.Fecha_inicio) and trunc(fpc.Fecha_fin)  ");
		stringSqlQuery.append(" LEFT JOIN (select t.id_pros_oper id_pros_oper,                                         ");
		stringSqlQuery.append("                    pe.perfil_excepcion perf_excepcion,                                  ");
		stringSqlQuery.append("                    CU.USUARIO usu,                                                      ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                          WHEN T.ID_EXCEPCION = '1' THEN                                 ");
		stringSqlQuery.append("                           'X'                                                           ");
		stringSqlQuery.append("                        END) UNO,                                                        ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                          WHEN T.ID_EXCEPCION = '2' THEN                                 ");
		stringSqlQuery.append("                           'X'                                                           ");
		stringSqlQuery.append("                        END) DOS,                                                        ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                          WHEN T.ID_EXCEPCION = '3' THEN                                 ");
		stringSqlQuery.append("                           'X'                                                           ");
		stringSqlQuery.append("                        END) TRES,                                                       ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                          WHEN T.ID_EXCEPCION = '4' THEN                                 ");
		stringSqlQuery.append("                           'X'                                                           ");
		stringSqlQuery.append("                        END) CUATRO,                                                     ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                          WHEN T.ID_EXCEPCION = '5' THEN                                 ");
		stringSqlQuery.append("                           'X'                                                           ");
		stringSqlQuery.append("                        END) CINCO,                                                      ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                          WHEN T.ID_EXCEPCION = '6' THEN                                 ");
		stringSqlQuery.append("                           'X'                                                           ");
		stringSqlQuery.append("                        END) SEIS,                                                       ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                          WHEN T.ID_EXCEPCION = '7' THEN                                 ");
		stringSqlQuery.append("                           'X'                                                           ");
		stringSqlQuery.append("                        END) SIETE,                                                      ");
		stringSqlQuery.append("                    MAX(CASE                                                             ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '8' THEN                                   ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) OCHO,                                                       ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '9' THEN                                   ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) NUEVE,                                                      ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '10' THEN                                  ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                              END) DIEZ,                                                 ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '11' THEN                                  ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) ONCE,                                                       ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                                WHEN T.ID_EXCEPCION = '12' THEN                          ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) DOCE,                                                       ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '13' THEN                                  ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) TRECE,                                                      ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '14' THEN                                  ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) CATORCE,                                                    ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '15' THEN                                  ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) QUINCE,                                                     ");
		stringSqlQuery.append("                        MAX(CASE                                                         ");
		stringSqlQuery.append("                        WHEN T.ID_EXCEPCION = '16' THEN                                  ");
		stringSqlQuery.append("                        'X'                                                              ");
		stringSqlQuery.append("                        END) DIEZYSEIS                                                   ");
		stringSqlQuery.append("               from FMATF_T_REGISTRO_EXCEPCIONES t                                       ");
		stringSqlQuery.append("              inner join FMATF_T_CAT_PERFIL_EXCEPCION pe                                 ");
		stringSqlQuery.append("                 on pe.id_perf_excepcion = t.id_perf_excepcion                           ");
		stringSqlQuery.append("              INNER JOIN CAT_USUARIOS CU                                                 ");
		stringSqlQuery.append("                 ON CU.ID_USUARIO = t.id_usuario                                         ");
		stringSqlQuery.append("              GROUP BY t.id_pros_oper, pe.perfil_excepcion, CU.USUARIO) EXCEPCIONES      ");
		stringSqlQuery.append("    ON PO.ID_PROS_OPER = EXCEPCIONES.ID_PROS_OPER                                        ");
		
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    where ope.fecha_activacion is not null                                                 ");
		stringSqlQuery.append("    and po.cve_status in (7,8,9,18,19,21,25,58) "                                 );
		stringSqlQuery.append("    and trunc(po.fecha_entrada) >= to_date('"+fechaInicioreporteRiesgo+"','dd/mm/yyyy') and trunc(po.fecha_entrada) <= to_date('"+fechaFinreporteRiesgo+"','dd/mm/yyyy')  ");	



		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptExcepciones.class);
	}
	


}



