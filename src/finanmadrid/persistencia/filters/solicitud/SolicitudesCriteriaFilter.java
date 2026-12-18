package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Criteria;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * Regresa una solicitud o coleccion de solicitudes según los criterios de filtrado.
 * 
 * @author amarroqu
 */
public final class SolicitudesCriteriaFilter extends CriteriaFilter {

	private Long idPersona;
	private TipoPersona tipoPersona;
	private boolean incluye;
	private Long[] estatusOperacionArray;
	private DatosPerNiveles preescriptor;	
	
	public SolicitudesCriteriaFilter(final Long idPersona, final TipoPersona tipoPersona,final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(ProspectoOperaciones.class,"po");
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	}	

	public SolicitudesCriteriaFilter(final DatosPerNiveles preescriptor) {
		super();
		setClase(ProspectoOperaciones.class,"po");
		this.preescriptor = preescriptor;
	} 
	
	public SolicitudesCriteriaFilter(final DatosPerNiveles preescriptor,final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(ProspectoOperaciones.class,"po");
		this.preescriptor = preescriptor;
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	} 
	

	@Override
	protected void addProjection(DetachedCriteria dc) {
		dc.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		if (idPersona != null && tipoPersona != null) {
			dc.createAlias("po.prospectos", "p");
		}
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (idPersona != null && tipoPersona != null) {
			dc.add(Restrictions.eq("p.id.idPersona", idPersona));
			dc.add(Restrictions.eq("p.id.catPersonas.tipoPersona", tipoPersona.getId()));
			if (TipoPersona.FISICA.equals(tipoPersona)){
				dc.add(Restrictions.eq("p.id.catAccesorios.tipoAccesorio", TipoAccesorio.PROSPECTO_FISICO.getIdLong()));
			} else if (TipoPersona.MORAL.equals(tipoPersona)){
				dc.add(Restrictions.eq("p.id.catAccesorios.tipoAccesorio", TipoAccesorio.PROSPECTOS_MORALES.getIdLong()));
			}
			dc.add(Restrictions.eq("p.statusActivo", SiafaConstantes.ACTIVO));
		}
		if (preescriptor != null) {
			dc.add(Restrictions.eq("po.datosPerNiveles", preescriptor));
		}
		if (estatusOperacionArray != null && estatusOperacionArray.length > 0) {
			if (incluye){
				dc.add(Restrictions.in("po.catStatusOperacion.cveStatus", estatusOperacionArray));	
			} else {
				dc.add(Restrictions.not(Restrictions.in("po.catStatusOperacion.cveStatus", estatusOperacionArray)));
			}
		}
	}

}
