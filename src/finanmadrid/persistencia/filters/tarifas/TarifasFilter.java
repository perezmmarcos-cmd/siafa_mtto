package finanmadrid.persistencia.filters.tarifas;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

/**
 * Regresa las tarifas disponibles para el usuario indicado
 * 
 * 
 * @author mpm 
 * @version 1.0 12/02/2014
 * 
 * 
 */
public class TarifasFilter extends SqlFilter {

	private 
	CatUsuarios usuario;
			
	public TarifasFilter(CatUsuarios usuario) {
		this.usuario = usuario;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {


			stringSqlQuery.append("select ct.CVE_TARIFA, " );
			stringSqlQuery.append("       ct.ID_TIPO_AUTO_TARIFA, " );
			stringSqlQuery.append("       ct.ID_TIPO_PERSONA_TARIFA, " ); 
			stringSqlQuery.append("       ct.NOMBRE, " );
			stringSqlQuery.append("       ct.FECHA_FIN_VIGENCIA," );
			stringSqlQuery.append("       ct.FECHA_INICIO_VIGENCIA, " );
			stringSqlQuery.append("       ct.ANTIGUEDAD," );
			stringSqlQuery.append("       ct.ID_ESTATUS_TARIFA, ");
			stringSqlQuery.append("       ct.id_cliente_empleado, ");
			stringSqlQuery.append("       ct.tipo_poliza_tarifa ");
			stringSqlQuery.append("  from CAT_TARIFAS ct " );
//		System.out.println(stringSqlQuery.toString());
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" where ct.FECHA_INICIO_VIGENCIA < :fechaInicio " );
		stringSqlQuery.append("   and ct.FECHA_FIN_VIGENCIA > :fechaFin " ); 
		stringSqlQuery.append("   and (ct.CVE_TARIFA not in " );
		stringSqlQuery.append("       (select rtu.CVE_TARIFA " );
		stringSqlQuery.append("           from REL_TARIFA_USUARIO rtu" );
		stringSqlQuery.append("          where rtu.ID_USUARIO = :idUsuario)) " ); 
		stringSqlQuery.append(" order by ct.NOMBRE");	
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", new Date());
		query.setParameter("fechaFin", new Date());
		query.setParameter("idUsuario", usuario.getIdUsuario());
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(CatTarifas.class);
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
			
//		System.out.println(stringSqlQuery.toString());
	}

}