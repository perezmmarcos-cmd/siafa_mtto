package finanmadrid.persistencia.filters.catalogos.tarifas;

import org.hibernate.Query;

import finanmadrid.constantes.AperturaConstantes.EstatusTarifa;
import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * 
 * @author amarroqu
 * 
 * @since 20170914
 */
public final class TarifasActivasHqlFilter extends HqlFilter {
	


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.persistencia.pojo.tarifas.SqlTarifas(");
		stringHqlQuery.append(" t.cveTarifa");
		stringHqlQuery.append(", t.nombre ");
		stringHqlQuery.append(", t.fechaInicioVigencia ");
		stringHqlQuery.append(", t.fechaFinVigencia ");
		stringHqlQuery.append(", t.antiguedad ");
		stringHqlQuery.append(", tat.descripcion ");
		stringHqlQuery.append(", tpt.descripcion ");
		stringHqlQuery.append(", ce.descripcion ");
		stringHqlQuery.append(", c.plazoInicial ");
		stringHqlQuery.append(", c.plazoFinal ");
		stringHqlQuery.append(", c.tasaBase ");
		stringHqlQuery.append(", c.sobreTasa ");
		stringHqlQuery.append(", c.enganche ");
		stringHqlQuery.append(", c.comisionPrescriptor ");
		stringHqlQuery.append(", c.comisionApertura ");
		stringHqlQuery.append(", c.comisionUDI ");
		stringHqlQuery.append(", ta.descripcion ");
		stringHqlQuery.append(", LISTAGG(ct.descripcion, ' ; ') WITHIN GROUP (ORDER BY ct.descripcion) "); 
		stringHqlQuery.append(") ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CondicionesTarifa c ");
		stringHqlQuery.append("left join c.catTasas ta ");
		stringHqlQuery.append("left join c.catTarifas t ");
		stringHqlQuery.append("left join t.catTipoAutoTarifa tat ");
		stringHqlQuery.append("left join t.catTipoPersonaTarifa tpt ");
		stringHqlQuery.append("left join t.fmatfTCatClienteEmpleado ce ");
		stringHqlQuery.append("left join t.fmatfTCatEstatusTarifa et ");
		stringHqlQuery.append("left join t.relTarifaCanals rtc ");
		stringHqlQuery.append("left join rtc.id.catCanales ct ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where et.idEstatus = :idEstatus ");
		
		
		stringHqlQuery.append("group by  ");
		stringHqlQuery.append(" t.cveTarifa");
		stringHqlQuery.append(", t.nombre ");
		stringHqlQuery.append(", t.fechaInicioVigencia ");
		stringHqlQuery.append(", t.fechaFinVigencia ");
		stringHqlQuery.append(", t.antiguedad ");
		stringHqlQuery.append(", tat.descripcion ");
		stringHqlQuery.append(", tpt.descripcion ");
		stringHqlQuery.append(", ce.descripcion ");
		stringHqlQuery.append(", c.plazoInicial ");
		stringHqlQuery.append(", c.plazoFinal ");
		stringHqlQuery.append(", c.tasaBase ");
		stringHqlQuery.append(", c.sobreTasa ");
		stringHqlQuery.append(", c.enganche ");
		stringHqlQuery.append(", c.comisionPrescriptor ");
		stringHqlQuery.append(", c.comisionApertura ");
		stringHqlQuery.append(", c.comisionUDI ");
		stringHqlQuery.append(", ta.descripcion ");
		stringHqlQuery.append("order by t.fechaFinVigencia desc, t.nombre ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idEstatus", EstatusTarifa.AUTORIZADA.getId());
	}
	
	
}
