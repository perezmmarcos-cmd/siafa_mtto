package finanmadrid.persistencia.filters.operaciones;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuario;

public class RelTarifaUsuarioHqlFilter extends HqlFilter {

	private RelTarifaUsuario find;
	private Long ant;
	private Long tpPer;
	
	public RelTarifaUsuarioHqlFilter(RelTarifaUsuario find){
		super();
		this.find = find;
		try {
			ant = find.getId().getCatTarifas().getAntiguedad();
		} catch (Exception e) {
			ant = null;
		}
		
		try {
			tpPer = find.getId().getCatTarifas().getCatTipoPersonaTarifa().getIdTipoPersonaTarifa();
		} catch (Exception e) {
			tpPer = null;
		}
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select rtu ");
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from RelTarifaUsuario as rtu ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where id.catTarifas.fechaInicioVigencia < :fechaIni and id.catTarifas.fechaFinVigencia > :fechaFin ");
		if (find.getId().getCatUsuarios() != null)
			stringHqlQuery.append("and id.catUsuarios=:catUsu ");
		if (ant != null)
			stringHqlQuery.append("and (id.catTarifas.antiguedad<=:ant or id.catTarifas.antiguedad is null) ");
		if (tpPer != null)
			stringHqlQuery.append("and (id.catTarifas.catTipoPersonaTarifa.idTipoPersonaTarifa=:tpPer or id.catTarifas.catTipoPersonaTarifa.idTipoPersonaTarifa=3) ");
		stringHqlQuery.append("order by id.catTarifas.nombre");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaIni", new Date());
		query.setParameter("fechaFin", new Date());
		
		if (find.getId().getCatUsuarios() != null)
			query.setParameter("catUsu", find.getId().getCatUsuarios());
		if (ant != null)
			query.setParameter("ant", ant);
		if (tpPer != null)
			query.setParameter("tpPer", tpPer);
	}
	
}
