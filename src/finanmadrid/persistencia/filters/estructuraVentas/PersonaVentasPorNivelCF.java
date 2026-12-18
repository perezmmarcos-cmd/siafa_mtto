package finanmadrid.persistencia.filters.estructuraVentas;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;

import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;

/**
 * Regresa una perasona o lista de personas pertenecientes a la estructura de ventas de Finanmadrid de acuerdo a su nivel. 
 * 
 * @author amarroqu
 */
public final class PersonaVentasPorNivelCF extends CriteriaFilter {

	private Long[] idNivelArray;
	
	public PersonaVentasPorNivelCF(final Long... idNivelArray) {
		super(DatosPerNiveles.class,"dpn");
		this.idNivelArray = idNivelArray;
		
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
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (idNivelArray == null || idNivelArray.length <= 0 || idNivelArray[0] == null) {
			dc.add(Restrictions.isNull("cn1.id.idNivel1"));			
		} else {
			dc.add(Restrictions.eq("cn1.id.idNivel1", idNivelArray[0]));
			if (idNivelArray.length <= 1 ||  idNivelArray[1] == null) {
				dc.add(Restrictions.isNull("cn2.id.idNivel2"));
			} else {
				dc.add(Restrictions.eq("cn2.id.idNivel2", idNivelArray[1]));
				if (idNivelArray.length <= 2 ||  idNivelArray[2] == null) {
					dc.add(Restrictions.isNull("cn3.id.idNivel3"));
				} else {
					dc.add(Restrictions.eq("cn3.id.idNivel3", idNivelArray[2]));
					if (idNivelArray.length <= 3 ||  idNivelArray[3] == null) {
						dc.add(Restrictions.isNull("cn4.id.idNivel4"));
					} else {
						dc.add(Restrictions.eq("cn4.id.idNivel4", idNivelArray[3]));
						if (idNivelArray.length <= 4 ||  idNivelArray[4] == null) {
							dc.add(Restrictions.isNull("cn5.id.idNivel5"));
						} else {
							dc.add(Restrictions.eq("cn5.id.idNivel5", idNivelArray[4]));
						}
					}
				}
			}
		}
	}

}
