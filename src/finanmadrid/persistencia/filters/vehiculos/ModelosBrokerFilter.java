package finanmadrid.persistencia.filters.vehiculos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.ModeloYBroker;

/**
 * 
 * @author mperez
 * @author 
 */
public class ModelosBrokerFilter extends SqlFilter{

	private Integer broker;
	private String idDescripcion;
	private String descripcion;
	private Long anio;
	private Long cveRamo;
	private Long cveMarca;
	private Long idTipo;
	
	public ModelosBrokerFilter(Integer broker,String idDescripcion,String descripcion,Long anio) {
		super();
		this.broker = broker;
		this.idDescripcion =idDescripcion ;
		this.descripcion =descripcion;
		this.anio = anio;
		this.cveRamo = null;
		this.cveMarca = null;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cmod.descripcion, cmod.cve_modelo,  " +
				" cmod.cve_marca, cmod.anio,cmod.cve_ramo," +
				" cmbo.id_descripcion,cmbo.id_tipo ");
	}
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		stringSqlQuery.append("  from fmatf_t_cat_modelo_broker cmbo ");
		stringSqlQuery.append("  inner join cat_modelos cmod  ");
		stringSqlQuery.append("    on cmod.cve_modelo = cmbo.cve_modelo ");
	}
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

		if(this.broker !=null){
			if(this.broker ==0){
				stringSqlQuery.append("where cmbo.id_tipo_broker in (2,4) ");
			}else{
				stringSqlQuery.append("where cmbo.id_tipo_broker =:broker ");
			}
		}
			
		if(this.idDescripcion !=null)
			stringSqlQuery.append(" and cmbo.id_descripcion =:idDescripcion ");
		if(this.anio != null &&this.anio !=0)
			stringSqlQuery.append(" and cmbo.anio = :anio ");
		
		if(this.descripcion !=null && !"".equals(this.descripcion))
			stringSqlQuery.append(" and cmod.descripcion like '%"+this.descripcion  +"%' ");
		
		if(this.cveMarca != null && this.cveMarca !=0)
			stringSqlQuery.append(" and cmod.cve_marca =:cveMarca  ");
		
		if(this.cveRamo != null  && this.cveRamo !=0)
			stringSqlQuery.append(" and cmod.cve_ramo =:cveRamo  ");
		
		if(this.idTipo!= null  )
			stringSqlQuery.append(" and cmbo.id_tipo = :idTipo  ");
		
//		System.out.println(stringSqlQuery);
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(this.broker !=null &&this.broker !=0 )
			query.setParameter("broker", broker);
		if(this.idDescripcion !=null)
			query.setParameter("idDescripcion", idDescripcion);
		if(this.anio !=null &&this.anio !=0)
			query.setParameter("anio", anio);
		if(this.cveMarca != null && this.cveMarca !=0)
			query.setParameter("cveMarca", cveMarca);
		if(this.cveRamo != null  && this.cveRamo !=0)
			query.setParameter("cveRamo", cveRamo);
		if(this.idTipo != null  )
			query.setParameter("idTipo", idTipo);
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		// TODO Auto-generated method stub
		query.addEntity(ModeloYBroker.class);		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	public Long getCveRamo() {
		return cveRamo;
	}

	public void setCveRamo(Long cveRamo) {
		this.cveRamo = cveRamo;
	}

	public Long getCveMarca() {
		return cveMarca;
	}

	public void setCveMarca(Long cveMarca) {
		this.cveMarca = cveMarca;
	}

	public Long getIdTipo() {
		return idTipo;
	}

	public void setIdTipo(Long idTipo) {
		this.idTipo = idTipo;
	}


}
