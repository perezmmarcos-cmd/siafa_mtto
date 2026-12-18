package finanmadrid.persistencia.filters.comun.domicilios;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.ProjectionList;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.Cp;

/**
 * Regresa los datos basicos del prescriptor de una solicitud
 * 
 * @author amarroqu
 */
public final class ColoniaCiudadEstadoCF extends CriteriaFilter {
	
	public enum ObjetoARegresar {
		COLONIA,CIUDAD,ESTADO;
	}
	
	private String cp;
	private ObjetoARegresar objetoARegresar;
	
	
	public ColoniaCiudadEstadoCF(final String cp, final ObjetoARegresar objetoARegresar) {
		super(Cp.class,"cp");
		this.cp = cp;
		this.objetoARegresar = objetoARegresar;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		ProjectionList projectionList = null;
	
		switch (objetoARegresar) {
		case COLONIA:
			projectionList = Projections.projectionList()
	        .add(Projections.property("cp.idCp").as("clave"))		
			.add(Projections.property("cp.asenta").as("descripcion"));
		break;
		case CIUDAD:
			projectionList = Projections.projectionList()		
		    .add(Projections.distinct(Projections.property("cc.cveCiudad").as("clave")))
		    .add(Projections.property("cc.descripcion").as("descripcion"));
		break;
		case ESTADO:
			projectionList = Projections.projectionList()
	        .add(Projections.distinct(Projections.property("ce.cveEstado").as("clave")))
	        .add(Projections.property("ce.descripcion").as("descripcion"));
		break;
		}

		
		dc.setProjection(projectionList);
		dc.setResultTransformer(Transformers.aliasToBean(ClaveDescripcion.class));
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
			dc.createAlias("cp.catCiudades", "cc");
			dc.createAlias("cp.catEstados", "ce");
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		dc.add(Restrictions.eq("cp.cp", cp));
		dc.add(Restrictions.isNotNull("cp.idAsentaCpcons"));
	}

}
