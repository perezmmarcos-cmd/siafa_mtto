package finanmadrid.persistencia.filters.catalogos;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.catalogos.SqlColonias;

/**
 * 
 * @author AMARROQUIN
 * @since 20170828
 *
 */
public final class ColoniasSqlFilter extends SqlFilter {
	
	private Long idEstado;
	private Long idCiudad;
	private String codigoPostal;
	private String asentamiento;
	private String tipoAsentamiento;
	private String municipio;
	
	
	
	public ColoniasSqlFilter(Long idEstado, Long idCiudad, String codigoPostal, String asentamiento, String tipoAsentamiento, String municipio) {
		this.idEstado = idEstado;
		this.idCiudad = idCiudad;
		this.codigoPostal = codigoPostal;
		this.asentamiento = asentamiento;
		this.tipoAsentamiento = tipoAsentamiento;
		this.municipio = municipio;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select c.id_cp ");
		stringSqlQuery.append(", c.cp codigo_postal ");
		stringSqlQuery.append(", ce.descripcion estado ");
		stringSqlQuery.append(", cc.descripcion ciudad ");
		stringSqlQuery.append(", c.municipio ");
		stringSqlQuery.append(", c.asenta asentamiento ");
		stringSqlQuery.append(", c.tipo_asenta tipoAsentamiento ");
		stringSqlQuery.append(", c.id_asenta_cpcons idAsentaCpcons ");
		stringSqlQuery.append(", cc.municipio_cnbv municipioCnbv ");
		stringSqlQuery.append(", count(d.id_domicilio) conteo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from CP c ");
		stringSqlQuery.append("left join cat_ciudades cc on c.cve_ciudad = cc.cve_ciudad ");
		stringSqlQuery.append("left join cat_estados ce on c.cve_estado = ce.cve_estado ");
		stringSqlQuery.append("left join domicilios d on c.id_cp = fmatf_f_es_numerico(d.colonia) ");

		
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String claus = "where ";
		if (idEstado != null) {
			stringSqlQuery.append(claus+ "c.cve_estado = :idEstado ");
			claus = "and ";
		}
		
		if (idCiudad != null) {
			stringSqlQuery.append(claus+ "c.cve_ciudad = :idCiudad ");
			claus = "and ";
		}
		
		if (StringUtils.isNotBlank(codigoPostal)) {
			stringSqlQuery.append(claus+ "c.cp like :codigoPostal ");
			claus = "and ";
		}
		
		if (StringUtils.isNotBlank(asentamiento)) {
			stringSqlQuery.append(claus+ "c.asenta like :asentamiento ");
			claus = "and ";
		}
		
		if (StringUtils.isNotBlank(tipoAsentamiento)) {
			stringSqlQuery.append(claus+ "c.tipo_asenta like :tipoAsentamiento ");
			claus = "and ";
		}
		
		if (StringUtils.isNotBlank(municipio)) {
			stringSqlQuery.append(claus+ "c.");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idEstado != null) {
			query.setParameter("idEstado", idEstado);
		}
		
		if (idCiudad != null) {
			query.setParameter("idCiudad", idCiudad);
		}
		
		if (StringUtils.isNotBlank(codigoPostal)) {
			query.setParameter("codigoPostal", "%"+codigoPostal+"%");
		}
		
		if (StringUtils.isNotBlank(asentamiento)) {
			query.setParameter("asentamiento", "%"+asentamiento+"%");
		}
		
		if (StringUtils.isNotBlank(tipoAsentamiento)) {
			query.setParameter("tipoAsentamiento", "%"+tipoAsentamiento+"%");
		}
		
		if (StringUtils.isNotBlank(municipio)) {
			query.setParameter("municipio", "%"+municipio+"%");
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by c.id_cp, c.cp, ce.descripcion , cc.descripcion , c.municipio, c.asenta , c.tipo_asenta, c.id_asenta_cpcons, cc.municipio_cnbv ");		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlColonias.class);
		
	}
	
}
