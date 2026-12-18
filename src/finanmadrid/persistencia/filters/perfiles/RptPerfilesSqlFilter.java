package finanmadrid.persistencia.filters.perfiles;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptPerfiles;

/**
 *
 *  
 * @author mpm
 *
 */
public class RptPerfilesSqlFilter extends SqlFilter {
	
	public RptPerfilesSqlFilter() {
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select rownum identificador, ");
		stringSqlQuery.append("       csi.descripcion Sistema,");
		stringSqlQuery.append("       cpe.cve_perfil cveperfil,");
		stringSqlQuery.append("       cpe.nombre Perfil,");
		stringSqlQuery.append("       cmo.cve_modulo cvemodulo,");
		stringSqlQuery.append("       cmo.nombre Modulo,");
		stringSqlQuery.append("       cpa.cve_pantalla cvepantalla,");
		stringSqlQuery.append("       cpa.nombre Pantalla,");
		stringSqlQuery.append("       cob.cve_objeto cveobjeto,");
		stringSqlQuery.append("       cob.descripcion Objeto,");
		stringSqlQuery.append("       cto.id_tipo_objeto idtipoobjeto,");
		stringSqlQuery.append("       cto.descripcion TipoObjeto     ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cat_perfiles cpe,  ");
		stringSqlQuery.append("     rel_perfil_objetos rpo,  ");
		stringSqlQuery.append("     cat_sistemas csi, ");
		stringSqlQuery.append("     cat_modulos cmo, ");
		stringSqlQuery.append("     cat_pantallas cpa, ");
		stringSqlQuery.append("     cat_objetos cob, ");
		stringSqlQuery.append("     fmatf_t_cat_tipos_objeto cto, ");
		stringSqlQuery.append("     cat_opciones_dash cod ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where cpe.cve_perfil = rpo.cve_perfil ");
		stringSqlQuery.append("  and rpo.cve_sistema = csi.cve_sistema ");
		stringSqlQuery.append("  and rpo.cve_modulo = cmo.cve_modulo ");
		stringSqlQuery.append("  and rpo.cve_pantalla = cpa.cve_pantalla ");
		stringSqlQuery.append("  and rpo.cve_objeto = cob.cve_objeto ");
		stringSqlQuery.append("  and cob.id_tipo_objeto = cto.id_tipo_objeto ");
		stringSqlQuery.append("  and cob.cve_objeto = cod.id_dash (+) ");
//		stringSqlQuery.append("  and rownum < 250");
//		stringSqlQuery.append("  and cpe.nombre like '%PRESCRIPTOR%' ");
		  
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by rpo.cve_sistema, rpo.cve_perfil, cmo.nombre, cpa.nombre, cob.descripcion ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptPerfiles.class);
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

}
