package finanmadrid.persistencia.dml.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.dml.Updater;

/**
 * .
 * 
 * @author amarroqu
 */
public class CobrosAmortizacionDetalleUpdater extends Updater {

	private Long idOper;
	private Long numeroRecibo;
	private Long idAccesorio;
	private Long cveEstadoRecibo;

	

	public CobrosAmortizacionDetalleUpdater(Long idOper, Long numeroRecibo, Long idAccesorio, Long cveEstadoRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idAccesorio = idAccesorio;
		this.cveEstadoRecibo = cveEstadoRecibo;
	}

	@Override
	protected void addUpdateTable(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("update Fmatf_T_Amortizaciones_Detalle ad ");
	}

	@Override
	protected void addSet(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("set ad.cve_Estado_Recibo = :cveEstadoRecibo  ");

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("where ad.id_oper = :idOper ");
		stringSqlQuery.append("and ad.numero_recibo = :numeroRecibo ");
		stringSqlQuery.append("and ad.id_accesorio = :idAccesorio ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		query.setParameter("numeroRecibo", numeroRecibo);
		query.setParameter("idAccesorio", idAccesorio);
		query.setParameter("cveEstadoRecibo", cveEstadoRecibo);
	}

}
