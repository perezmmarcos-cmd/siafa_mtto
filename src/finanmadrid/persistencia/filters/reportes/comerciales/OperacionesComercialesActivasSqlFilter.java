package finanmadrid.persistencia.filters.reportes.comerciales;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlOperacionesComercialesActivas;

public class OperacionesComercialesActivasSqlFilter  extends SqlFilter{
	private String fechaInicial;
	private String fechaFinal;
	
	public OperacionesComercialesActivasSqlFilter() {

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlOperacionesComercialesActivas.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select letrero,desde, hasta , porcentaje,periodo, ROWNUM serie ");
		stringSqlQuery.append(" from ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" 'MONTO FINANCIADO' letrero,a.desde, a.hasta , a.porcentaje,a.periodo ");
		stringSqlQuery.append(" from fmatf_t_baremo_importe_finan a ");
		stringSqlQuery.append(" where a.activo = 'S' ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" 'NUMERO OPERACIONES' letrero,b.desde, b.hasta , b.porcentaje , b.periodo ");
		stringSqlQuery.append(" from fmatf_t_baremo_operaciones b ");
		stringSqlQuery.append(" where b.activo = 'S' ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" 'LOCALIZADORES' letrero,c.desde, c.hasta , c.porcentaje , c.periodo ");
		stringSqlQuery.append(" from fmatf_t_baremo_localizadores c ");
		stringSqlQuery.append(" where c.activo = 'S' ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" 'GARANTIA ESTETICA' letrero,d.asesores, d.coordinadores, null porcentaje , d.periodo ");
		stringSqlQuery.append(" from fmatf_t_baremo_garantia_est d ");
		stringSqlQuery.append(" where d.activo = 'S' ");
		stringSqlQuery.append(" ) ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

			
		
	}
		
	
}
