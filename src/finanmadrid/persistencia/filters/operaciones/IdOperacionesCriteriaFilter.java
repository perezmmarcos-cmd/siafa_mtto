package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;

import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * 
 * @author amarroqu
 */
public final class IdOperacionesCriteriaFilter extends CriteriaFilter {

	private Long idPersona;
	private TipoPersona tipoPersona;
	private boolean incluye;
	private Long[] estatusOperacionArray;
	private DatosPerNiveles preescriptor;	
	
	
	public IdOperacionesCriteriaFilter(final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(Operaciones.class,"op");
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	}
	
	
	public IdOperacionesCriteriaFilter(final Long idPersona, final TipoPersona tipoPersona,final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(Operaciones.class,"op");
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	}	

	public IdOperacionesCriteriaFilter(final DatosPerNiveles preescriptor, final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(Operaciones.class,"op");
		this.preescriptor = preescriptor;
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	} 

	@Override
	protected void addProjection(DetachedCriteria dc) {
			dc.setProjection(Projections.property("op.idOper"));
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("op.prospectoOperaciones", "po");
		
		if (idPersona != null && tipoPersona != null) {
			dc.createAlias("po.prospectos", "p");
			dc.add(Restrictions.eq("p.statusActivo", SiafaConstantes.ACTIVO));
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
