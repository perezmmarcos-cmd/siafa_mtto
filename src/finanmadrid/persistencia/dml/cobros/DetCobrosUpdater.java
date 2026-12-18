package finanmadrid.persistencia.dml.cobros;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.dml.Updater;

/**
 * .
 * 
 * @author amarroqu
 */
public class DetCobrosUpdater extends Updater {

	private Long idDetCobros;
	private Date fechaAplicacion;

	public DetCobrosUpdater(Long idDetCobros, Date fechaAplicacion) {
		super();
		this.idDetCobros = idDetCobros;
		this.fechaAplicacion = fechaAplicacion;
	}

	@Override
	protected void addUpdateTable(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("update  det_cobros dc ");
	}

	@Override
	protected void addSet(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("set dc.fecha_aplicacion = :fechaAplicacion  ");

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("where dc.id_det_cobro = :idDetCobros  ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idDetCobros", idDetCobros);
		query.setParameter("fechaAplicacion", fechaAplicacion);
	}

}
