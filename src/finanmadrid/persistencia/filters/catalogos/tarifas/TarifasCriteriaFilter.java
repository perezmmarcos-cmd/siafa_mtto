package finanmadrid.persistencia.filters.catalogos.tarifas;

import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * 
 * 
 * @author amarroqu
 * 
 * @since 20170912
 */
public final class TarifasCriteriaFilter extends CriteriaFilter {

	private Long cveTarifa;
	private Long idTipoAutoTarifa;
	private Long idTipoPersonaTarifa;
	private Long idVariante;
	private String nombre;
	private Date fechaInicioVigencia;
	private Date fechaFinVigencia;
	private Long idClienteEmpleado;
	private Long antiguedad;

	public TarifasCriteriaFilter(Long cveTarifa, Long idTipoAutoTarifa, Long idTipoPersonaTarifa, Long idVariante, Long antiguedad, String nombre, Date fechaInicioVigencia, Date fechaFinVigencia,
			Long idClienteEmpleado) {
		super(VwTarifas.class, "t");
		this.cveTarifa = cveTarifa;
		this.idTipoAutoTarifa = idTipoAutoTarifa;		
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
		this.idVariante = idVariante;
		this.antiguedad = antiguedad;
		this.nombre = nombre;
		this.fechaInicioVigencia = fechaInicioVigencia;
		this.fechaFinVigencia = fechaFinVigencia;
		this.idClienteEmpleado = idClienteEmpleado;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
	}

	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {

		if (cveTarifa != null) {
			dc.add(Expression.eq("cveTarifa", cveTarifa));
		}

		if (StringUtils.isNotBlank(nombre)) {
			dc.add(Expression.like("nombre", nombre, MatchMode.ANYWHERE));
		}

		if (fechaInicioVigencia != null) {
			dc.add(Expression.ge("fechaInicioVigencia", fechaInicioVigencia));
		}

		if (fechaFinVigencia != null) {
			dc.add(Expression.le("fechaFinVigencia", fechaFinVigencia));
		}

		if (idTipoAutoTarifa != null) {
			dc.add(Expression.eq("idTipoAutoTarifa", idTipoAutoTarifa));
		}

		if (idTipoPersonaTarifa != null) {
			dc.add(Expression.eq("idTipoPersonaTarifa", idTipoPersonaTarifa));
		}

		if (idVariante != null) {
			dc.add(Expression.eq("idVariante", idVariante));
		}
		
		if (antiguedad != null) {
			dc.add(Expression.eq("antiguedad", antiguedad));
		}

		if (idClienteEmpleado != null) {
			dc.add(Expression.eq("idClienteEmpleado", idClienteEmpleado));
		}
		

	}

}
