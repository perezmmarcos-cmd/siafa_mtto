package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosComercial;

/**
 * @since 18/05/2017
 * @version 1.0.0
 * @author MCHAVEZ
 */
public class ContratosComercialFisicasSqlFilter extends SqlFilter {

	public ContratosComercialFisicasSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaContratosComercial.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by f.nombre ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where oper.id_tipo_cartera = 2 and po.cve_status = 7 and pros.id_rol = 1 ");
		stringSqlQuery.append("and pros.status_activo = 'S' and pros.tipo_accesorio = 1 and oper.id_propietario = 1 ");
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 'X' || f.id_persona || 'F' CODIGO_CLIENTE ");
		stringSqlQuery.append(",'F' TIPO_PERSONA ");
		stringSqlQuery.append(", f.rfc RFC ");
		stringSqlQuery.append(", f.paterno || ' ' || f.materno || ' ' || f.nombre NOMBRE_EMPRESA ");
		stringSqlQuery.append(", dom.calle || ' ' || dom.numero_ext || ' ' || dom.numero_int DIREC ");
		stringSqlQuery.append(", '' DIREC_2 ");
		stringSqlQuery.append(", dom.cp CP ");
		stringSqlQuery.append(", decode(cp.cp, null, dom.colonia, cp.asenta) COLONIA ");
		stringSqlQuery.append(", cac.descripcion CIUDAD ");
		stringSqlQuery.append(", ce.abreviatura ESTADO ");
		stringSqlQuery.append(", 'MX' PAIS ");
		stringSqlQuery.append(", oper.numero_contrato CONTRATO ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	
		stringSqlQuery.append("from operaciones oper ");
		stringSqlQuery.append("inner join prospecto pros on pros.id_pros_oper = oper.id_pros_oper ");
		stringSqlQuery.append("inner join prospecto_operaciones po on po.id_pros_oper = oper.id_pros_oper ");
		stringSqlQuery.append("inner join vw_pros_domicilio_persona vpd on vpd.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join fisicas f on f.id_persona = vpd.id_persona and f.actividad_empresarial = 1 ");
		stringSqlQuery.append("inner join domicilios dom on dom.id_domicilio = vpd.id_domicilio ");
		stringSqlQuery.append("inner join cat_ciudades cac on cac.cve_ciudad = dom.cve_ciudad and cac.cve_estado = dom.cve_estado ");
		stringSqlQuery.append("inner join cat_estados ce on ce.cve_estado = dom.cve_estado ");
		stringSqlQuery.append("left outer join cp on cp.id_cp = fmatf_f_es_numerico(dom.colonia) ");
		
	}

	
	
}
