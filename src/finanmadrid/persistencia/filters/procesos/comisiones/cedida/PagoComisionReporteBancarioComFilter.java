package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class PagoComisionReporteBancarioComFilter extends HqlFilter {

	private Date fechaIni;
	private Date fechaFin;
	private long idComisionista;
	
	public PagoComisionReporteBancarioComFilter(Date fechaIni, Date fechaFin, long idComisionista) {
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		this.idComisionista = idComisionista;
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.beans.comision.PagoComisionistasTxtBean( ");
		stringHqlQuery.append(" op.idOper ");
		stringHqlQuery.append(", cc.idComisionista ");
		stringHqlQuery.append(", cc.numCuenta ");
		stringHqlQuery.append(", pc.fechaPago ");
		stringHqlQuery.append(", pc.importePago ");
		stringHqlQuery.append(") ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from PagoComisiones as pc ");
		stringHqlQuery.append("left join pc.relComisionistaOperaciones as rco ");
		stringHqlQuery.append("left join rco.id.operaciones as op ");
		stringHqlQuery.append("left join op.prospectoOperaciones as po ");
		stringHqlQuery.append("left join rco.id.catComisionistas as cc ");
		stringHqlQuery.append("left join cc.catBancos as cb ");
		stringHqlQuery.append("where cc.idComisionista = :idComisionista");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (fechaIni != null) {
			stringHqlQuery.append(" and pc.fechaPago >= :fechaIni ");
		}
		
		if (fechaFin != null) {
			stringHqlQuery.append(" and pc.fechaPago <= :fechaFin ");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idComisionista", idComisionista);
		if (fechaIni != null) {
			query.setParameter("fechaIni", fechaIni);
		}
		
		if (fechaFin != null) {
			query.setParameter("fechaFin", fechaFin);
		}
	}

}
