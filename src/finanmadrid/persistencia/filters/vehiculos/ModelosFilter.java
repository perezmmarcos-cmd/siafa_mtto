package finanmadrid.persistencia.filters.vehiculos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatModelos;

/**
 * 
 * @author mperez
 * @author 
 */
public class ModelosFilter extends SqlFilter{

	private Long cveRamo;
	private Long cveMarca;
	private Long anio;
	private Long broker;
	
	public ModelosFilter(final Long cveRamo, final Long cveMarca, final Long anio,Long broker) {
		super();
		this.cveRamo = cveRamo;
		this.cveMarca = cveMarca ; 
		this.anio = anio;
		this.cveRamo = cveRamo ;
		this.broker =broker;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select cm.descripcion, cm.cve_modelo, cm.cve_marca, cm.anio, cm.cve_ramo ");
	}
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		stringSqlQuery.append(" from  cat_modelos cm ");
		stringSqlQuery.append(" inner join Fmatf_t_Cat_Modelo_Broker cmb ");
		stringSqlQuery.append(" on cm.cve_modelo = cmb.cve_modelo ");
		stringSqlQuery.append(" and cm.cve_marca = cmb.cve_marca ");
		stringSqlQuery.append(" and cm.anio = cmb.anio ");
		stringSqlQuery.append(" and cm.cve_ramo = cmb.cve_ramo ");
	}
	@Override
//	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" where cmb.id_tipo_broker = :broker ");
//		stringHqlQuery.append("and cm.cve_modelo = ");
		stringSqlQuery.append(" and cm.cve_marca = :cveMarca ");
		stringSqlQuery.append(" and cm.anio = :anio ");
		stringSqlQuery.append(" and cm.cve_ramo = :cveRamo ");
//		System.out.println(stringSqlQuery);
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("broker", broker);
		query.setParameter("cveRamo", cveRamo);
		query.setParameter("anio", anio);
		query.setParameter("cveMarca", cveMarca);
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		// TODO Auto-generated method stub
		query.addEntity(CatModelos.class);		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}


}
