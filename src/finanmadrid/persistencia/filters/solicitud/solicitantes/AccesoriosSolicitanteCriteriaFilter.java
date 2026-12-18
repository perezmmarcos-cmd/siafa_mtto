package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.Prospecto;

/**
 * Regresa los accesorios (Prospecto) indicados de un solicitante de una operación. 
 * 
 * @author amarroqu
 */
public final class AccesoriosSolicitanteCriteriaFilter extends CriteriaFilter {

	private Long idProsOper;
	private Long idPersona;
	private TipoPersona tipoPersona;
	private Rol rol;
	private boolean incluye;
	private Long[] tipoAccesoriosArray;
	
	public AccesoriosSolicitanteCriteriaFilter(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol) {
		super(Prospecto.class,"p");
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.rol = rol;
	}
	
	public AccesoriosSolicitanteCriteriaFilter(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol ,final boolean incluye, final Long... tipoAccesorio) {
		super(Prospecto.class,"p");
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.tipoPersona = tipoPersona;
		this.rol = rol;
		this.incluye = incluye;
		this.tipoAccesoriosArray = tipoAccesorio;
	}	

	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.add(Restrictions.eq("p.id.prospectoOperaciones.idProsOper", idProsOper));
		dc.add(Restrictions.eq("p.id.idPersona", idPersona));
		dc.add(Restrictions.eq("p.id.catPersonas.tipoPersona", tipoPersona.getId()));
		dc.add(Restrictions.eq("p.id.catRoles.idRol", rol.getIdLong()));
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		
		if (tipoAccesoriosArray != null && tipoAccesoriosArray.length > 0) {
			if (incluye){
				dc.add(Restrictions.in("p.id.catAccesorios.tipoAccesorio", tipoAccesoriosArray));
			} else {
				dc.add(Restrictions.not(Restrictions.in("p.id.catAccesorios.tipoAccesorio", tipoAccesoriosArray)));
			}
		}
	}

}
