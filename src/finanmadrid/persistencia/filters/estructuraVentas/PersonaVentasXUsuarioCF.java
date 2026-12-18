package finanmadrid.persistencia.filters.estructuraVentas;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;

import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

/**
 * Regresa los datos basicos del prescriptor de una solicitud
 * 
 * @author amarroqu
 */
public final class PersonaVentasXUsuarioCF extends CriteriaFilter {
	
	
	private Long idUsuario;
	
	
	public PersonaVentasXUsuarioCF(final Long idUsuario) {
		super(DatosPerNiveles.class,"dpn");
		this.idUsuario = idUsuario;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		dc.setProjection(Projections.projectionList()
		    .add(Projections.property("dpn.idDatosPerNivel").as("idPersona"))
		    .add(Projections.property("dpn.rfc").as("rfc"))
	        .add(Projections.property("dpn.nombre").as("nombre"))
	        .add(Projections.property("dpn.paterno").as("paterno"))
			.add(Projections.property("dpn.materno").as("materno"))
			
			.add(Projections.property("cn1.id.idNivel1").as("idNivel1"))
			.add(Projections.property("cn2.id.idNivel2").as("idNivel2"))
			.add(Projections.property("cn3.id.idNivel3").as("idNivel3"))
			.add(Projections.property("cn4.id.idNivel4").as("idNivel4"))
			.add(Projections.property("cn5.id.idNivel5").as("idNivel5"))
		);
		dc.setResultTransformer(Transformers.aliasToBean(PersonaVentasBean.class));
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
			dc.createAlias("dpn.relUsuarioNivels", "run");
			dc.createAlias("run.catUsuarios", "cu");
			dc.createAlias("dpn.catNivel1", "cn1");
			dc.createAlias("dpn.catNivel2", "cn2");
			dc.createAlias("dpn.catNivel3", "cn3");
			dc.createAlias("dpn.catNivel4", "cn4");
			dc.createAlias("dpn.catNivel5", "cn5");
			
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		dc.add(Restrictions.eq("cu.idUsuario", idUsuario));
	}

}
