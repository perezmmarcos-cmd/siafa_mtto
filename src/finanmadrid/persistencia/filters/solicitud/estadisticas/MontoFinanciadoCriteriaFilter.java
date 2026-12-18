package finanmadrid.persistencia.filters.solicitud.estadisticas;

import org.hibernate.Criteria;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;

/**
 * Regresa el monto financiado de la solicitud(es).
 * 
 * @author amarroqu
 */
public final class MontoFinanciadoCriteriaFilter extends CriteriaFilter {

	private ProspectoOperaciones[] solicitudesArray;
	private boolean incluye;
	private Long[] estatusOperacionArray;
	private DatosPerNiveles datosPerNiveles;
	
	public MontoFinanciadoCriteriaFilter(final ProspectoOperaciones... solicitudes) {
		super();
		setClase(VwMontoFinanciado.class);
		this.solicitudesArray = solicitudes;
	}
		
	public MontoFinanciadoCriteriaFilter(final Long... estatusOperacion) {
		super();
		setClase(VwMontoFinanciado.class);
		this.estatusOperacionArray = estatusOperacion;
	}
	
	public MontoFinanciadoCriteriaFilter(final DatosPerNiveles datosPerNiveles) {
		super();
		setClase(VwMontoFinanciado.class);
		this.datosPerNiveles = datosPerNiveles;
	}
	
	public MontoFinanciadoCriteriaFilter(final DatosPerNiveles datosPerNiveles, final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(VwMontoFinanciado.class);
		this.datosPerNiveles = datosPerNiveles;
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	}
	
	public MontoFinanciadoCriteriaFilter(ProspectoOperaciones prospectoOperacion) {
		super();
		setClase(VwMontoFinanciado.class);
		this.solicitudesArray = new ProspectoOperaciones[1];
		this.solicitudesArray[0] = prospectoOperacion;
	}
	
	public MontoFinanciadoCriteriaFilter(ProspectoOperaciones prospectoOperacion, final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(VwMontoFinanciado.class);
		this.solicitudesArray = new ProspectoOperaciones[1];
		this.solicitudesArray[0] = prospectoOperacion;
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	}
	
	public MontoFinanciadoCriteriaFilter(ProspectoOperaciones[] solicitudesArray, final boolean incluye, final Long... estatusOperacion) {
		super();
		setClase(VwMontoFinanciado.class);
		this.solicitudesArray = solicitudesArray;
		this.incluye = incluye;
		this.estatusOperacionArray = estatusOperacion;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		dc.setResultTransformer(Criteria.DISTINCT_ROOT_ENTITY);
	}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("prospectoOperaciones", "po");
		dc.createAlias("po.datosPerNiveles", "dpn");
		dc.createAlias("po.catStatusOperacion", "so");
		dc.add(Restrictions.not(Restrictions.eq("so.cveStatus", EstatusOperacion.PARCIAL.getClave())));
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (solicitudesArray != null && solicitudesArray.length > 0){
			dc.add(Restrictions.in("prospectoOperaciones", solicitudesArray));
		}

		if (estatusOperacionArray != null && estatusOperacionArray.length > 0) {
			if (incluye){
				dc.add(Restrictions.in("po.catStatusOperacion.cveStatus", estatusOperacionArray));
			} else {
				dc.add(Restrictions.not(Restrictions.in("po.catStatusOperacion.cveStatus", estatusOperacionArray)));
			}
		}
		if (datosPerNiveles != null && datosPerNiveles.getIdDatosPerNivel() != null) {
			dc.add(Restrictions.eq("dpn.idDatosPerNivel", datosPerNiveles.getIdDatosPerNivel()));
		}
	}
	
}
