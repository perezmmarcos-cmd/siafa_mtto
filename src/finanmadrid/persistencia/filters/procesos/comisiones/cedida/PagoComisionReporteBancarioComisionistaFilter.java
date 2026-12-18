package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.comision.PagoComisionistasTxtBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.persistencia.filters.SqlFilter;


/**
 * @author mchavez
 * 17/10/2014
 *
 */

public class PagoComisionReporteBancarioComisionistaFilter extends SqlFilter {

	private Date fechaIni;
	private Date fechaFin;
	private long banco;
	
	public PagoComisionReporteBancarioComisionistaFilter(Date fechaIni, Date fechaFin, long banco) {
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		this.banco = banco;
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		//stringHqlQuery.append("select new finanmadrid.beans.comision.PagoComisionistasTxtBean( ");
		stringHqlQuery.append("select ");
		stringHqlQuery.append(" cc.id_comisionista ");
		stringHqlQuery.append(", cc.num_cuenta ");
		stringHqlQuery.append(", sum(case when ac.naturaleza = 'C' then importe else - importe end) importe ");
		stringHqlQuery.append(", cb.cve_banco ");
		stringHqlQuery.append(",cb.participante_stp,"
				+ " cc.nombre||' '||cc.paterno||' '||cc.materno nombre ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from asientos_contables ac ");
		stringHqlQuery.append("inner join contabilidad con on con.id_contabilidad = ac.id_contabilidad ");
		stringHqlQuery.append("left join pago_comisiones pg on pg.id_pago_comision = ac.referencia ");
		stringHqlQuery.append("left join rel_comisionista_operaciones rco on rco.id_comisionista = pg.id_comisionista and rco.id_oper = pg.id_oper ");
		stringHqlQuery.append("left join cat_comisionistas cc on cc.id_comisionista = rco.id_comisionista ");
		stringHqlQuery.append("left join cat_bancos cb on cb.id_banco = cc.id_banco ");
		if (DataHard.BANCOMER.equals(banco)){
			//stringHqlQuery.append("where cb.cveBanco like :cveBanco");
			stringHqlQuery.append("where cb.cve_banco = :cveBanco");
		}else if (DataHard.CIBANCO.equals(banco)){
			stringHqlQuery.append("where cb.cve_banco not like :cveBanco");
		}else {
			//no se filtra por ningun 
			stringHqlQuery.append("where cb.cve_banco not like :cveBanco");
		}
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append(" and ac.id_transaccion = 500 ");
		stringHqlQuery.append(" and ac.id_cuenta IN ( 11020007, 11020008 ) ");
		if (fechaIni != null) {
			stringHqlQuery.append(" and pg.fecha_pago >= :fechaIni ");
		}
		
		if (fechaFin != null) {
			stringHqlQuery.append(" and pg.fecha_pago <= :fechaFin ");
		}
		stringHqlQuery.append("group by cc.id_comisionista,cc.num_cuenta,cb.cve_banco");
		stringHqlQuery.append(",cb.participante_stp, cc.nombre||' '||cc.paterno||' '||cc.materno ");
		System.out.println("Query:"+stringHqlQuery);
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("cveBanco", DataHard.BANCOMER_CLAVE);
		if (DataHard.CIBANCO.equals(banco)){
			query.setParameter("cveBanco", DataHard.CIBANCO_CLAVE);
		}
		if (fechaIni != null) {
			query.setParameter("fechaIni", fechaIni);
		}
		
		if (fechaFin != null) {
			query.setParameter("fechaFin", fechaFin);
		}
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(PagoComisionistasTxtBean.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
