package finanmadrid.persistencia.filters.catalogos;

import org.apache.commons.lang.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.catalogos.SqlColonias;

/**
 * 
 * 
 * @author amarroqu
 */
public final class ColoniasCriteriaFilter extends CriteriaFilter {
	
	private Long idEstado;
	private Long idCiudad;
	private String codigoPostal;
	private String asentamiento;
	private String tipoAsentamiento;
	private String municipio;
	
	
	
	public ColoniasCriteriaFilter(Long idEstado, Long idCiudad, String codigoPostal, String asentamiento, String tipoAsentamiento, String municipio) {
		super(Cp.class,"c");
		this.idEstado = idEstado;
		this.idCiudad = idCiudad;
		this.codigoPostal = codigoPostal;
		this.asentamiento = asentamiento;
		this.tipoAsentamiento = tipoAsentamiento;
		this.municipio = municipio;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		dc.setProjection(Projections.projectionList()
				.add(Projections.property("c.idCp").as("idCp"))
			    .add(Projections.property("c.cp").as("codigoPostal"))
			    .add(Projections.property("c.asenta").as("asentamiento"))
		        .add(Projections.property("c.tipoAsenta").as("tipoAsentamiento"))
		        .add(Projections.property("c.municipio").as("municipio"))
				.add(Projections.property("ce.descripcion").as("estado"))
				.add(Projections.property("cc.descripcion").as("ciudad"))
			);
			dc.setResultTransformer(Transformers.aliasToBean(SqlColonias.class));
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("c.catEstados", "ce");
		dc.createAlias("c.catCiudades", "cc");
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {

		if (idEstado != null) {
			dc.add(Restrictions.eq("ce.cveEstado", idEstado));
		}
		
		if (idCiudad != null) {
			dc.add(Restrictions.eq("cc.cveCiudad", idCiudad));
		}
		
		if (StringUtils.isNotBlank(codigoPostal)) {
			dc.add(Restrictions.ilike("c.cp", "%"+codigoPostal.toUpperCase()+"%"));
		}
		
		if (StringUtils.isNotBlank(asentamiento)) {
			dc.add(Restrictions.ilike("c.asenta", "%"+asentamiento.toUpperCase()+"%"));
		}
		
		if (StringUtils.isNotBlank(tipoAsentamiento)) {
			dc.add(Restrictions.ilike("c.tipoAsenta", "%"+tipoAsentamiento.toUpperCase()+"%"));
		}
		
		if (StringUtils.isNotBlank(municipio)) {
			dc.add(Restrictions.ilike("c.municipio", "%"+municipio.toUpperCase()+"%"));
		}
	}
	
}
