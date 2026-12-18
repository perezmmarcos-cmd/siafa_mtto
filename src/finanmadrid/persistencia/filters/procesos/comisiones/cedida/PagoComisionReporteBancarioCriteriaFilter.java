package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class PagoComisionReporteBancarioCriteriaFilter extends HqlFilter {

	private Date fechaIni;
	private Date fechaFin;
	private long banco;
	
	
	public PagoComisionReporteBancarioCriteriaFilter(Date fechaIni, Date fechaFin, long banco) {
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		this.banco = banco;
	}
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.beans.comision.PagoComisionistasTxtBean( ");
		stringHqlQuery.append(" pc.idPagoComision ");
		stringHqlQuery.append(", op.idOper ");
		stringHqlQuery.append(", po.idProsOper ");
		stringHqlQuery.append(", cc.idComisionista ");
		//stringHqlQuery.append(" cc.idComisionista ");
		stringHqlQuery.append(", op.numeroContrato ");
		stringHqlQuery.append(", cc.numCuenta ");
		stringHqlQuery.append(", pc.fechaPago ");
		//stringHqlQuery.append(", sum(pc.importePago) ");
		stringHqlQuery.append(", pc.importePago ");
		stringHqlQuery.append(", cb.cveBanco ");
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
		if (DataHard.BANCOMER.equals(banco)){
			//stringHqlQuery.append("where cb.cveBanco like :cveBanco");
			stringHqlQuery.append("where cb.cveBanco = :cveBanco");
		} else {
			stringHqlQuery.append("where cb.cveBanco not like :cveBanco");
		}
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (fechaIni != null) {
			stringHqlQuery.append(" and pc.fechaPago >= :fechaIni ");
		}
		
		if (fechaFin != null) {
			stringHqlQuery.append(" and pc.fechaPago <= :fechaFin ");
		}
		//stringHqlQuery.append("group by cc.idComisionista,cc.numCuenta,cb.cveBanco");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("cveBanco", DataHard.BANCOMER_CLAVE);
		
		if (fechaIni != null) {
			query.setParameter("fechaIni", fechaIni);
		}
		
		if (fechaFin != null) {
			query.setParameter("fechaFin", fechaFin);
		}
	}

}
