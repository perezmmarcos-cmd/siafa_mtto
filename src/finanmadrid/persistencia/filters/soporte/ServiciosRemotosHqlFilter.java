package finanmadrid.persistencia.filters.soporte;

import org.hibernate.Query;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * 
 * @author amarroqu
 * 
 * @since 20180521
 */
public final class ServiciosRemotosHqlFilter extends HqlFilter {
	
	private Long idTipoServicio;
	private Long idAmbiente;
	private Long idProveedor;
	private String uri;
	private String descripcion;

	
	public ServiciosRemotosHqlFilter(final Long idTipoServicio, final Long idAmbiente, final Long idProveedor,final String uri, final String descripcion) {
		super();
		this.idTipoServicio = idTipoServicio;
		this.idAmbiente = idAmbiente;
		this.idProveedor = idProveedor;
		this.uri = uri;
		this.descripcion = descripcion;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select s ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from org.fmm.sc.Servicio s ");
		stringHqlQuery.append("left join s.tipoServicio ts ");
		stringHqlQuery.append("left join s.ambiente a ");
		stringHqlQuery.append("left join s.proveedorServicio ps ");
		
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		
		String aux = "where ";
		if (idTipoServicio != null) {
			stringHqlQuery.append(aux + "ts.idTipoServicio = :idTipoServicio ");
			aux = " and ";
		}
		
		if (idAmbiente != null) {
			stringHqlQuery.append(aux + "a.idAmbiente = :idAmbiente ");
			aux = " and ";
		}
		
		if (idProveedor != null) {
			stringHqlQuery.append(aux + "ps.idProveedor = :idProveedor ");
			aux = " and ";
		}
		
		if (StringUtils.isNotEmpty(uri)) {
			stringHqlQuery.append(aux + "s.uri like :uri ");
			aux = " and ";
		}
		
		if (StringUtils.isNotEmpty(descripcion)) {
			stringHqlQuery.append(aux + "s.descripcion like :descripcion ");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idTipoServicio != null) {
			query.setParameter("idTipoServicio", idTipoServicio);
			
		}
		if (idAmbiente != null) {
			query.setParameter("idAmbiente", idAmbiente);
			
		}
		if (idProveedor != null) {
			query.setParameter("idProveedor", idProveedor);
			
		}
		if (StringUtils.isNotEmpty(uri)) {
			query.setParameter("uri", "%"+uri+"%");
			
		}
		if (StringUtils.isNotEmpty(descripcion)) {
			query.setParameter("descripcion", "%"+descripcion+"%");
		}
		
	}
	
	
}
