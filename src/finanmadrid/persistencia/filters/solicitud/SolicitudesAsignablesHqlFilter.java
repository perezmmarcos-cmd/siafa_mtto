package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class SolicitudesAsignablesHqlFilter extends HqlFilter {
	String estatusAsignablesCadena;
	
	public SolicitudesAsignablesHqlFilter(String estatusAsignablesCadena) {
		super();
		this.estatusAsignablesCadena = estatusAsignablesCadena;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select ");
		stringHqlQuery.append("po.idProsOper, ");
		stringHqlQuery.append("po.datosPerNiveles.catNivel1.id.idNivel1 ");
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from AsignaSolPrescriptor as asp ");
		stringHqlQuery.append("right join asp.prospectoOperaciones as po ");
		stringHqlQuery.append("where po.catStatusOperacion.cveStatus in ("+estatusAsignablesCadena+") ");
		stringHqlQuery.append("and asp.prospectoOperaciones.idProsOper is null ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {	
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}
	
	
	
}
