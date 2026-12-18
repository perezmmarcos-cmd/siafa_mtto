package finanmadrid.persistencia.filters.solicitud.estadisticas;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SaldosImpagados;

/**
 * 
 * @author amarroqu
 */
public class ImpagadosCriteriaFilter extends CriteriaFilter {

	private Operaciones[] operaciones;
	
	private boolean incluye;
	private Long[] estatusOperacionArray;
	private DatosPerNiveles preescriptor;
	
	public ImpagadosCriteriaFilter(final Operaciones... operaciones) {
		setClase(SaldosImpagados.class);
		this.operaciones = operaciones;
	}
	
	public ImpagadosCriteriaFilter(final DatosPerNiveles preescriptor, final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(SaldosImpagados.class);
		this.preescriptor = preescriptor;
		this.incluye = incluye; 
		this.estatusOperacionArray = estatusOperacion;
	}
	
	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("operaciones", "op");
		dc.createAlias("op.prospectoOperaciones", "po");
		
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (operaciones != null && operaciones.length > 0) {
			dc.add(Restrictions.in("operaciones", operaciones));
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
