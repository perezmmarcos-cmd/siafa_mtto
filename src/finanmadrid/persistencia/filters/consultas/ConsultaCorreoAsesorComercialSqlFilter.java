package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaAsesorComercial;

public class ConsultaCorreoAsesorComercialSqlFilter extends SqlFilter{

	private String numeroContrato;

	public ConsultaCorreoAsesorComercialSqlFilter(){
		super();
	}

	public ConsultaCorreoAsesorComercialSqlFilter(String numeroContrato){
		super();
		this.numeroContrato = numeroContrato;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaAsesorComercial.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.id_oper, ");
		stringSqlQuery.append(" op.numero_contrato,  ");
		stringSqlQuery.append(" ase.id_datos_per_nivel,  ");
		stringSqlQuery.append(" ase.id_nivel_2 id_nivel,  ");
		stringSqlQuery.append(" ase.nombre,  ");
		stringSqlQuery.append(" ase.e_mail  ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn on dpn.id_datos_per_nivel = po.id_datos_per_nivel ");
		stringSqlQuery.append(" left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel = dpnPre.id_datos_per_nivel ");
		stringSqlQuery.append(" left outer join  ");
		stringSqlQuery.append(" (select dp.id_datos_per_nivel, dp.id_nivel_2, dp.nombre, dp.e_mail from Datos_Per_Niveles dp  ");
		stringSqlQuery.append(" where dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null)  ");
		stringSqlQuery.append(" ase on ase.id_nivel_2 = dpnPre.id_nivel_2 ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(numeroContrato != null){
			stringSqlQuery.append(" where op.numero_contrato = :numeroContrato ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(numeroContrato != null){
			query.setParameter("numeroContrato",numeroContrato);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	order by po.fecha_formatopago ");
	}

}
