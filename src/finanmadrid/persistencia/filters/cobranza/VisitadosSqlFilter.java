package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlVisitados;


public class VisitadosSqlFilter extends SqlFilter {
	private String paso;
	private String aplicados;
	
	public VisitadosSqlFilter() {
	}
	
	public VisitadosSqlFilter(String paso, String aplicados) {
		super();
		this.paso = paso;
		this.aplicados = aplicados;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlVisitados.class);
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
		if(paso == null ){
			stringSqlQuery.append("		select distinct rdc.*, rdc.ID_REL_DETALLE_CARTERA as DETALLE, vw.NOMBRE || ' ' ||  vw.PATERNO || ' ' ||  vw.MATERNO as NAME_COMPLETE, null importe " );
		}
	
		
		if("uno".equals(paso)){

			stringSqlQuery.append("	select  ");
			stringSqlQuery.append("	max(ee.id_det_cobro) ID_REL_DETALLE_CARTERA");
			stringSqlQuery.append("	,ee.id_oper id_oper");
			
			stringSqlQuery.append("	,null DETALLE");
			stringSqlQuery.append("	,null id_empresa_cartera");
			stringSqlQuery.append("	,null id_cobrador");
			stringSqlQuery.append("	,null tipo_cobranza");
			stringSqlQuery.append("	,null id_cobranza");
			stringSqlQuery.append("	,null NAME_COMPLETE");
			stringSqlQuery.append("	,null importe");
			
			
			stringSqlQuery.append("	from VW_RESUMEN_COBROS ee");
			stringSqlQuery.append("	where ee.id_oper in(");
			stringSqlQuery.append("	 "+aplicados+" )");
			stringSqlQuery.append("	group by ee.id_oper");
		}
		
		if("dos".equals(paso)){
			stringSqlQuery.append("	select");
			
			
			stringSqlQuery.append("	ee.id_oper id_oper");
			stringSqlQuery.append("	,sum(ee.imp_disperso) importe");
			stringSqlQuery.append("	,ee.id_det_cobro ID_REL_DETALLE_CARTERA");
			
			stringSqlQuery.append("	,null DETALLE");
			stringSqlQuery.append("	,null id_empresa_cartera");
			stringSqlQuery.append("	,null tipo_cobranza");
			stringSqlQuery.append("	,null id_cobranza");
			stringSqlQuery.append("	,null NAME_COMPLETE");
			stringSqlQuery.append("	,null id_cobrador");
			
			stringSqlQuery.append("	from VW_RESUMEN_COBROS ee");
			stringSqlQuery.append("	where ee.id_det_cobro in(");
			stringSqlQuery.append("	 "+aplicados+" )");
			stringSqlQuery.append("	group by ee.id_oper,ee.id_det_cobro");
		}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if(paso == null){
		stringSqlQuery.append("		from rel_detalle_cartera rdc " +
					          "		inner join fmatf_t_historico_cartera hc on hc.activa = 'S' and hc.id_cobranza = rdc.id_cobranza and rdc.tipo_cobranza != 2  " + 
					          "		inner join acciones_cobranza ac on ac.id_seguimiento = 10 and ac.id_rel_detalle_cartera = rdc.id_rel_detalle_cartera " + 
							  "	    inner join operaciones oper on rdc.ID_OPER = oper.ID_OPER " + 
        					  "	    inner join vw_clientes_prospecto vw on oper.ID_PROS_OPER = vw.ID_PROS_OPER ");
		}
		
	
		
		
		
	}

}
