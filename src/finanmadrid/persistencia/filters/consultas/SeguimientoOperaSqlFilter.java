package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.wfSeguimiento.SQLBitacoraSeguimiento;

public class SeguimientoOperaSqlFilter extends SqlFilter{

	
	private String cadStatus;

	public SeguimientoOperaSqlFilter(String cadStatus){
		super();
		this.cadStatus = cadStatus;
	}
	
	public SeguimientoOperaSqlFilter(){
		super();
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SQLBitacoraSeguimiento.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    SELECT  BITSEG.ID_BITACORA_SEGUIMIENTO                            AS ID_BITACORA_SEGUIMIENTO, "); 
		stringSqlQuery.append("    BITSEG.numero_contrato                                        AS numero_contrato, ");
		stringSqlQuery.append("    BITSEG.id_pros_oper                                           AS id_pros_oper, ");
		stringSqlQuery.append("    BITSEG.CLIENTE                                                AS CLIENTE, ");
		stringSqlQuery.append("    BITSEG.OFICINA                                                AS Oficina, ");
		stringSqlQuery.append("    BITSEG.FECHA_ESTATUS                                          AS FECHA_ESTATUS,      ");
		stringSqlQuery.append("    csseg.id_status_seguimiento                                   AS id_status_SEGUIMIENTO, ");
		stringSqlQuery.append("    csseg.descripcion                                             AS status_SEGUIMIENTO, ");
		stringSqlQuery.append("    BITSEG.Area                                                   AS AREA, ");
		stringSqlQuery.append("    fcobs.id_categoria_obs                                        as id_categoria_obs, ");
		stringSqlQuery.append("    fcobs.descripcion                                             AS CATEGORIA_OBS, ");
		stringSqlQuery.append("    BITSEG.OBSERVACION                                            AS OBSERVACION, ");
		stringSqlQuery.append("    cu.id_usuario                                                 AS id_usuario, ");
		stringSqlQuery.append("    datp.nombre || ' ' || datp.paterno                            AS usuario ");


	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM Fmatf_t_Bitacora_SEGUIM_OPER BITSEG ");
		stringSqlQuery.append("  INNER JOIN  (SELECT MAX(ID_BITACORA_SEGUIMIENTO) AS ID_BITACORA_SEGUIMIENTO ,numero_contrato   FROM " ); 
		stringSqlQuery.append(" Fmatf_t_Bitacora_SEGUIM_OPER GROUP BY numero_contrato ) BITSEG_MAX "); 
		stringSqlQuery.append(" ON BITSEG.ID_BITACORA_SEGUIMIENTO = BITSEG_MAX.ID_BITACORA_SEGUIMIENTO ");
		
		stringSqlQuery.append("  left join fmatf_t_ASIGNA_OPER_USUARIO opEUSU ");
		stringSqlQuery.append("    on BITSEG.ID_BITACORA_SEGUIMIENTO= opEUSU.Id_Bitacora_Seguimiento ");
		stringSqlQuery.append("  left join cat_usuarios cu ");
		stringSqlQuery.append("    on cu.Id_Usuario = opEUSU.Id_Usuario ");
		stringSqlQuery.append("  left join rel_usuario_nivel rul ");
		stringSqlQuery.append("    on rul.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("  left join datos_per_niveles datp ");
		stringSqlQuery.append("    on datp.id_datos_per_nivel = rul.id_datos_per_nivel ");
		stringSqlQuery.append("  left join FMATF_T_CAT_OBS fcobs ");
		stringSqlQuery.append("    on fcobs.id_categoria_obs = BITSEG.Id_Categoria_Obs ");
		stringSqlQuery.append("  left join FMATF_T_CAT_STATUS_SEGUIMIENTO csseg ");
		stringSqlQuery.append("    on csseg.id_status_seguimiento = BITSEG.ID_STATUS_SEGUIMIENTO ");
		if(this.cadStatus!=null){
			stringSqlQuery.append("WHERE BITSEG.ID_STATUS_SEGUIMIENTO in ("+this.cadStatus+")");			
		}

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	order by BITSEG.id_pros_oper desc ");
//		System.out.println("Query consulta seguimiento: "  + stringSqlQuery);
	}

}
