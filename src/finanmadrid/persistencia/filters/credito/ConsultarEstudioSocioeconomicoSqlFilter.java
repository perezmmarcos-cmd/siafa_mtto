package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlEstudioSocioeconomico;

public class ConsultarEstudioSocioeconomicoSqlFilter extends SqlFilter {
	private String fechaInicio;
	private String fechaFin;
	
	
	public ConsultarEstudioSocioeconomicoSqlFilter(String fechaInicio, String fechaFin) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}


	public ConsultarEstudioSocioeconomicoSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" nvl(vw.nombre,'')||''||nvl(vw.paterno,'')||''||nvl(vw.MATERNO,'') nombre ");
		stringSqlQuery.append(" ,soc.ID_PROS_OPER ");
		stringSqlQuery.append(" ,to_char(soc.FECHA,'dd/mm/yyyy') fecha ");
		stringSqlQuery.append(" ,o.NUMERO_CONTRATO ");
		stringSqlQuery.append(" ,aa.descripcion estudio ");
		stringSqlQuery.append(" ,null tipo ");
		stringSqlQuery.append(" ,soc.casa_opcion ");
		stringSqlQuery.append(" ,soc.casa_finanmadrid ");
		stringSqlQuery.append(" ,soc.casa_prospecto ");
		stringSqlQuery.append(" ,soc.empleo_opcion ");
		stringSqlQuery.append(" ,soc.empleo_finanmadrid ");
		stringSqlQuery.append(" ,soc.empleo_prospecto ");
		stringSqlQuery.append(" ,soc.observaciones_analisis ");
		stringSqlQuery.append(" ,ASESOR.asesor ");
		stringSqlQuery.append(" ,catu.usuario ");
		stringSqlQuery.append(" ,ASESOR.oficina ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


		stringSqlQuery.append(" from fmatf_t_estudio_socioeconomico soc ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vw on soc.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" left join operaciones o on soc.id_pros_oper = o.ID_PROS_OPER ");
		stringSqlQuery.append(" left join  fmatf_cat_clasifica_socioeconomico aa on soc.id_clasifica_socioeconomico = aa.id_clasifica_socioeconomico ");
		stringSqlQuery.append(" inner join cat_usuarios catu on soc.id_usuario = catu.id_usuario ");
		stringSqlQuery.append(" inner join(   ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pro.id_pros_oper  ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina     ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor    ");
		stringSqlQuery.append(" from prospecto_operaciones pro   ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1       ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null       ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5       ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)      ");
		stringSqlQuery.append(" )ASESOR on soc.id_pros_oper = ASESOR.id_pros_oper   ");
		
		stringSqlQuery.append(" where soc.fecha between to_date('"+fechaInicio+"','dd/mm/yyyy') and to_date('"+fechaFin+"','dd/mm/yyyy')  ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEstudioSocioeconomico.class);

	}
	
}
