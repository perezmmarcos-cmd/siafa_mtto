package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroAutenticadoDatos;

public class BuroAutenticadoDatosSqlFilter extends SqlFilter {
	private Long idProsOper;
	
	public BuroAutenticadoDatosSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBuroAutenticadoDatos.class);
		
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

		    stringSqlQuery.append("		select  ");
			stringSqlQuery.append("		pro.id_pros_oper ");
			stringSqlQuery.append("		,bu.fecha_autenticacion ");
			stringSqlQuery.append("		,bu.num_control_bc ");
			stringSqlQuery.append("		,vw.nombre||' '||vw.paterno||' '||vw.materno cliente ");
			stringSqlQuery.append("		,vw.rfc rfc_cliente ");
			stringSqlQuery.append("		from prospecto pro  ");
			stringSqlQuery.append("		inner join buros_autenticados bu on pro.id_accesorio = bu.id_autenticacion and pro.tipo_accesorio = 11 and pro.status_activo = 'S' ");
			stringSqlQuery.append("		inner join vw_clientes_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER ");
			stringSqlQuery.append("		where pro.id_pros_oper = "+getIdProsOper()+" ");
				
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	


}
