package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.wfSeguimiento.FmatfTBitacoraSeguimOper;

public class GeneraSeguimientoOperaSqlFilter extends SqlFilter{

	
	private String listaContratos;

	public GeneraSeguimientoOperaSqlFilter(String listaContratos){
		super();
		this.listaContratos = listaContratos;
	}
	
	public GeneraSeguimientoOperaSqlFilter(){
		super();
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTBitacoraSeguimOper.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    select po.id_pros_oper AS ID_BITACORA_SEGUIMIENTO,  ");
		stringSqlQuery.append("        op.numero_contrato                                        AS numero_contrato, ");
		stringSqlQuery.append("        po.id_pros_oper                                           AS id_pros_oper, ");
		stringSqlQuery.append("           CASE ");
		stringSqlQuery.append("             WHEN vcp.paterno is NULL THEN ");
		stringSqlQuery.append("              vcp.nombre ");
		stringSqlQuery.append("             ELSE ");
		stringSqlQuery.append("              vcp.nombre || ' ' || vcp.paterno || ' ' || vcp.materno ");
		stringSqlQuery.append("           END                                                    AS CLIENTE, ");
		stringSqlQuery.append("           cn1.descripcion                                        AS Oficina, ");
		stringSqlQuery.append("           SYSDATE                                                AS FECHA_ESTATUS, ");
		stringSqlQuery.append("           1                                                      AS id_status_SEGUIMIENTO, ");
		stringSqlQuery.append("           'MESA DE CONTROL'                                      AS AREA, ");
		stringSqlQuery.append("           9                                                   AS id_CATEGORIA_OBS, ");
		stringSqlQuery.append("           'CARGA INICIAL'                                     AS OBSERVACION ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("      from operaciones op ");
		stringSqlQuery.append("     inner join prospecto_operaciones po ");
		stringSqlQuery.append("        on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("     inner join vw_clientes_prospecto vcp ");
		stringSqlQuery.append("        on vcp.ID_PROS_OPER = po.id_pros_oper ");
		stringSqlQuery.append("     inner join datos_per_niveles dpn ");
		stringSqlQuery.append("        on dpn.id_datos_per_nivel = po.id_datos_per_nivel ");
		stringSqlQuery.append("     inner join cat_nivel_1 cn1 ");
		stringSqlQuery.append("        on cn1.id_nivel_1 = dpn.id_nivel_1 ");
		stringSqlQuery.append("     where OP.NUMERO_CONTRATO IN ("+ this.listaContratos+ " ) and vcp.tp = 1 ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
//		if(idProsOper != null){
//			stringSqlQuery.append("and po.id_pros_oper = :idProsOper ");
//		}
//		if(oficina != null){
//			stringSqlQuery.append("and cn1.id_nivel_1 = :oficina ");
//		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
//		if(idProsOper != null){
//			query.setParameter("idProsOper",idProsOper);
//		}
//		if(oficina != null){
//			query.setParameter("oficina",oficina);
//		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
//		System.out.println("Query alta seguimiento: "  + stringSqlQuery);
	}

}
