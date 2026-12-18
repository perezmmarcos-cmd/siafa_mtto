package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class ProspectoHqlFilter extends HqlFilter{
	private Long idProsOper;
	private Long idPersona;
	private Long idRol;
	
	public ProspectoHqlFilter() {
	}
	
	public ProspectoHqlFilter(Long idProsOper,Long idPersona,Long idRol) {
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.idRol = idRol;
	
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select caf ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from Prospecto as caf ");
		
	}


	
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where  id.catRoles.idRol = :idRol and id.idPersona =:idPersona  and id.prospectoOperaciones.idProsOper = :idProsOper and  id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ");
		stringHqlQuery.append("order by caf.id.idAccesorio desc ");

		//stringHqlQuery.append("where plazoMax = (select min(plazoMax) from CatPagosLocalizador where plazoMax >= :plMax and catProveedores.idProveedor = :idProv) and catProveedores.idProveedor = :idProv ");
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", getIdProsOper());
		query.setParameter("idPersona", getIdPersona());
		query.setParameter("idRol", getIdRol());
		
		
	}

	
	
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getIdRol() {
		return idRol;
	}

	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}
	
}
