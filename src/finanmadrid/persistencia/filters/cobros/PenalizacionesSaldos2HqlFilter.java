package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class PenalizacionesSaldos2HqlFilter extends HqlFilter {

	private Long tipoPenalizacion;
	private Long idOper;
	private Long recibo;
	

	public PenalizacionesSaldos2HqlFilter(Long tipoPenalizacion, Long idOper, Long recibo) {
		super();
		this.tipoPenalizacion = tipoPenalizacion;
		this.idOper = idOper;
		this.recibo = recibo;
	}
	

	public PenalizacionesSaldos2HqlFilter(Long tipoPenalizacion, Long idOper) {
		super();
		this.tipoPenalizacion = tipoPenalizacion;
		this.idOper = idOper;
		
	}


	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select  new Penalizaciones(p.idPenalizacion ");
		stringHqlQuery.append("		, p.catTiposPenalizacion.idTipoPenalizacion ");
		stringHqlQuery.append("		, p.operaciones.idOper ");
		stringHqlQuery.append("		, p.aux1 ");
		stringHqlQuery.append("		, max(nvl(p.importe,0)) - sum(nvl(cp.importe,0)) ");
		stringHqlQuery.append("		, max(nvl(p.iva,0)) - sum(nvl(cp.iva,0)) ");
		stringHqlQuery.append("		, p.importeAnterior ");
		stringHqlQuery.append("		, p.fechaVigencia ) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Penalizaciones as p ");
		stringHqlQuery.append("left join p.cobrosPenalizacions as cp  ");
		stringHqlQuery.append("where p.catTiposPenalizacion.idTipoPenalizacion = :tipoPenalizacion and  p.operaciones.idOper = :idOper ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (recibo != null) {
			stringHqlQuery.append("and p.aux1 = :recibo ");	
		}
		
		stringHqlQuery.append("group by p.idPenalizacion, p.catTiposPenalizacion.idTipoPenalizacion, p.operaciones.idOper, p.aux1,  p.importeAnterior, p.fechaVigencia ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("tipoPenalizacion",tipoPenalizacion);
		 query.setParameter("idOper",idOper);
		 if (recibo != null) {
			 query.setParameter("recibo",recibo);
		 }
	}

}
