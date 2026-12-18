package finanmadrid.persistencia.dml.saldos;

import org.hibernate.Query;

import finanmadrid.persistencia.dml.Updater;

/**
 * .
 * 
 * @author amarroqu
 */
public class SaldosImpagadosUpdater extends Updater {

	private Long idOper;
	private Double saldosImpagados;
	private Long recibosImpagados;
	private Long numReciboRia;

	
	public SaldosImpagadosUpdater(Long idOper, Double saldosImpagados) {
		super();
		this.idOper = idOper;
		this.saldosImpagados = saldosImpagados;
	}
	
	public SaldosImpagadosUpdater(Long idOper, Double saldosImpagados, Long recibosImpagados) {
		super();
		this.idOper = idOper;
		this.saldosImpagados = saldosImpagados;
		this.recibosImpagados = recibosImpagados;
	}
	
	public SaldosImpagadosUpdater(Long idOper, Double saldosImpagados, Long recibosImpagados, Long numReciboRia) {
		super();
		this.idOper = idOper;
		this.saldosImpagados = saldosImpagados;
		this.recibosImpagados = recibosImpagados;
		this.numReciboRia = numReciboRia;
	}

	@Override
	protected void addUpdateTable(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("update  saldos_impagados si ");
	}

	@Override
	protected void addSet(StringBuilder stringSqlQuery) {
		String  aux = "set ";
		if (saldosImpagados != null) {
			stringSqlQuery.append(aux +"si.SALDOS_IMPAGADOS = :saldosImpagados  ");
			aux = ", ";
		}
		
		if (recibosImpagados != null) {
			stringSqlQuery.append(aux +"si.RECIBOS_IMPAGADOS = :recibosImpagados  ");
			aux = ", ";
		}
		
		if (numReciboRia != null) {
			stringSqlQuery.append(aux +"si.NUM_RECIBO_RIA = :numReciboRia  ");
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where si.id_oper = :idOper  ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		if (saldosImpagados != null) {
			query.setParameter("saldosImpagados", saldosImpagados);
		}
		if (recibosImpagados != null) {
			query.setParameter("recibosImpagados", recibosImpagados);
		}
		if (numReciboRia != null) {
			query.setParameter("numReciboRia", numReciboRia);
		}
		
	}

}
