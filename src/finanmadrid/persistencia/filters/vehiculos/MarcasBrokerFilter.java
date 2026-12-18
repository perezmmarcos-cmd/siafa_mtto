package finanmadrid.persistencia.filters.vehiculos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.MarcaDetalle;

/**
 * 
 * @author mperez
 * @author 
 */
public class MarcasBrokerFilter extends SqlFilter{

	private Integer broker;
	private String descripcion;
	private Integer idMarca;
	
	
	public MarcasBrokerFilter(Integer broker,Integer idMarca, String descripcion) {
		super();
		this.broker = broker;
		this.idMarca =idMarca ;
		this.descripcion= descripcion;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select distinct cm.cve_marca, cm.descripcion, cm.bloqueado, cmb.id_marca_broker,"
				+ "case when cm.bloqueado = 1 then 'BLOQUEADO' else 'DESBLOQUEADO' end bloqueado_desc ");
	}
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		stringSqlQuery.append("  from CAT_MARCAS cm ");
		stringSqlQuery.append("  left outer join fmatf_t_cat_marca_broker cmb ");
		stringSqlQuery.append("    on cmb.cve_marca = cm.cve_marca ");
	}
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(this.broker ==0)
			stringSqlQuery.append(" where cmb.id_tipo_broker in (2, 4) ");
		else
			stringSqlQuery.append(" WHERE cmb.id_tipo_broker = :broker");
		
		if(this.descripcion!=null)
			stringSqlQuery.append("  and  upper(cm.descripcion) like '%"+descripcion+"%' ");

		if(this.idMarca!=null)
			stringSqlQuery.append("  and  cmb.id_marca_broker = :idMarca");
		

		System.out.println(stringSqlQuery);
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		if(this.broker >0)
			query.setParameter("broker", broker);
//		if(this.descripcion!=null)
//			query.setParameter("descripcion", descripcion);
		
		if(this.idMarca!=null)
			query.setParameter("idMarca", idMarca);
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		// TODO Auto-generated method stub
		query.addEntity(MarcaDetalle.class);		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}


}
