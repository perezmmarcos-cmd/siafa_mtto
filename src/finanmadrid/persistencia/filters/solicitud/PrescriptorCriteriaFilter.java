package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;

import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * Regresa los datos basicos del prescriptor de una solicitud
 * 
 * @author amarroqu
 */
public final class PrescriptorCriteriaFilter extends CriteriaFilter {

	private Long idProsOper;
	
	
	public PrescriptorCriteriaFilter(final Long idProsOper) {
		super(ProspectoOperaciones.class,"po");
		this.idProsOper = idProsOper;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		dc.setProjection(Projections.projectionList()
		    .add(Projections.property("dpn.idDatosPerNivel").as("idPersona"))
		    .add(Projections.property("dpn.rfc").as("rfc"))
	        .add(Projections.property("dpn.nombre").as("nombre"))
	        .add(Projections.property("dpn.paterno").as("paterno"))
			.add(Projections.property("dpn.materno").as("materno"))
		);
		dc.setResultTransformer(Transformers.aliasToBean(PrescriptorBean.class));
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
			dc.createAlias("po.datosPerNiveles", "dpn");
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		dc.add(Restrictions.eq("po.idProsOper", idProsOper));
	}

}
