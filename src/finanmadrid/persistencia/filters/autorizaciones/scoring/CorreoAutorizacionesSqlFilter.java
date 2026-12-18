package finanmadrid.persistencia.filters.autorizaciones.scoring;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCalidadDatos;

public class CorreoAutorizacionesSqlFilter extends SqlFilter {
	private Long idProsOper;

	public CorreoAutorizacionesSqlFilter(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}

	public CorreoAutorizacionesSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select     ");
		stringSqlQuery.append("pro.id_pros_oper   ");
		stringSqlQuery.append(",nvl(vww.nombre,'')||' '||nvl(vww.paterno,'')||' '||nvl(vww.materno,'') cliente   ");
		stringSqlQuery.append(", (select dpn.nombre||' '|| dpn.paterno ||' '|| dpn.materno from datos_per_niveles dpn    ");
		stringSqlQuery.append("where dpn.id_nivel_1 = datpern.id_nivel_1    ");
		stringSqlQuery.append("and dpn.id_nivel_2 = datpern.id_nivel_2    ");
		stringSqlQuery.append("and dpn.id_nivel_3 is null) asesor    ");
		stringSqlQuery.append(", (select cnuno.descripcion from cat_nivel_1 cnuno    ");
		stringSqlQuery.append("where cnuno.id_nivel_1 = datpern.id_nivel_1    ");
		stringSqlQuery.append("and cnuno.id_compania = 1 and cnuno.id_pais= 1 ) oficina     ");
		stringSqlQuery.append(",pro.fecha_entrada fecha   ");
		stringSqlQuery.append(",dpn2.e_mail   ");
		stringSqlQuery.append(", null usuario  ");
		stringSqlQuery.append(", null fecha_programacion  ");
		stringSqlQuery.append(", null estatus_calidad  ");
		stringSqlQuery.append(", null fecha_analisis  ");
		stringSqlQuery.append(", null id_usuario  ");
		stringSqlQuery.append(", null monto  ");
		stringSqlQuery.append(", null id_reestructura  ");
	}
	

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospecto_operaciones pro   ");
		stringSqlQuery.append("left join fmatf_t_calidad_bitacora bita on pro.id_pros_oper = bita.id_pros_oper   ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vww on pro.id_pros_oper = vww.id_pros_oper   ");
		stringSqlQuery.append("left join datos_per_niveles datpern on pro.id_datos_per_nivel = datpern.id_datos_per_nivel   ");
		stringSqlQuery.append("inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel       ");
		stringSqlQuery.append("left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1      ");
		stringSqlQuery.append("and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null       ");
		stringSqlQuery.append("left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null       ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append("where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140)   ");
		stringSqlQuery.append("and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null   ");
		stringSqlQuery.append("and pro.id_pros_oper ="+idProsOper+" ");
		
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
		query.addEntity(SqlCalidadDatos.class);

	}

	
	
	
}
