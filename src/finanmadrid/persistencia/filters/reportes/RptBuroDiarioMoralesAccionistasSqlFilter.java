/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioAccIntf;

/**
 * @author MCHAVEZ
 * @since 16/01/2019
 * Consulta de accionistas (personas físicas o PFAE) de las empresas
 */
public class RptBuroDiarioMoralesAccionistasSqlFilter extends SqlFilter {

	private Long idOper;
	
	public RptBuroDiarioMoralesAccionistasSqlFilter(final Long idOper){
		this.idOper = idOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBuroDiarioAccIntf.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" 	select rownum consecutivo, id_oper, ");
//		stringSqlQuery.append("       "+idPeriodo+" id_periodo, ");
		stringSqlQuery.append(" 	                   F_FORMAT_MORALES('AC', 'AC', 02, 'T') ");
		stringSqlQuery.append(" 	                   ||F_FORMAT_MORALES(RFC_ACC, '00', 13, 'T') ");
		stringSqlQuery.append(" 	                   ||F_FORMAT_MORALES(' ', '01', 18, 'T') ");
		stringSqlQuery.append(" 	                   ||F_FORMAT_MORALES('0000000000', '02', 10, 'N') ");
		stringSqlQuery.append(" 	                   ||F_FORMAT_MORALES(' ', '03', 150, 'T') ");
		stringSqlQuery.append(" 	                   ||F_FORMAT_MORALES(NOMBRE_1, '04', 30, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(NOMBRE_2, '05', 30, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(PATERNO_ACC, '06', 25, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(MATERNO_ACC, '07', 25, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(PARTICIPACION_ACC, '08', 02, 'N') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '09', 40, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '10', 40, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '11', 60, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '12', 40, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '13', 40, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '14', 04, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '15', 10, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '16', 11, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '17', 08, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '18', 11, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(TIPO_PERSONA, '19', 01, 'N') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '20', 40, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES('MX', '21', 02, 'T') ");
		stringSqlQuery.append("                        ||F_FORMAT_MORALES(' ', '22', 40, 'T') accionistas ");
		stringSqlQuery.append("		from ( ");
		stringSqlQuery.append("             select ");
		stringSqlQuery.append("             P.ID_PROS_OPER ID_OPER, ");
		stringSqlQuery.append("             P.ID_PERSONA ID_PERSONA, ");
		stringSqlQuery.append("             CASE WHEN INSTR (TRIM (F.NOMBRE), ' ') = 0 THEN SUBSTR (F.NOMBRE, 1, 26) ELSE SUBSTR (TRIM (F.NOMBRE), 1, INSTR (F.NOMBRE, ' ')) END NOMBRE_1, ");
		stringSqlQuery.append("             NVL(CASE WHEN INSTR (TRIM (F.NOMBRE), ' ') = 0 THEN '' ELSE SUBSTR (TRIM (F.NOMBRE), INSTR (F.NOMBRE, ' ') + 1, 26 ) END, ' ') NOMBRE_2, ");
		stringSqlQuery.append("             NVL(F.MATERNO,' ') MATERNO_ACC, ");
		stringSqlQuery.append("             nvl(F.PATERNO,' ') PATERNO_ACC, ");
		stringSqlQuery.append("             F.RFC RFC_ACC, ");
		stringSqlQuery.append("             A.PARTICIPACION_PORCENTAJE PARTICIPACION_ACC, ");
		stringSqlQuery.append("             '2' TIPO_PERSONA, ");
		stringSqlQuery.append("             '' Filler_AC ");
		stringSqlQuery.append("            from PROSPECTO P ");
		stringSqlQuery.append("            inner join FMATF_T_PROSPECTOS_ACCIONISTAS A on P.ID_ACCESORIO = A.ID_PROS_ACCIONISTA ");
		stringSqlQuery.append("            AND P.TIPO_ACCESORIO = 23 AND P.ID_ROL = 11 AND A.PARTICIPACION_PORCENTAJE >=10 ");
		stringSqlQuery.append("            left join FISICAS F on P.ID_PERSONA = F.ID_PERSONA ");
		stringSqlQuery.append("            group by  P.ID_PROS_OPER,P.ID_PERSONA,F.NOMBRE,F.MATERNO,F.PATERNO,F.RFC,a.PARTICIPACION_PORCENTAJE ");
		stringSqlQuery.append("            order by 1 ");
		stringSqlQuery.append("		)  ");
		stringSqlQuery.append(" 	where id_oper = "+idOper+" ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	

}
