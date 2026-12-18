package finanmadrid.persistencia.filters.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosApertura;

public class DatosGeneralesAperturaSqlFilter extends SqlFilter {

	private Long   idProsOper;
	
	public DatosGeneralesAperturaSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select  ");

		stringSqlQuery.append(" pro.id_pros_oper ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor ");
		
		stringSqlQuery.append(" , crecu.descripcion tipo_proveedor ");
		stringSqlQuery.append(" , recu.otros_tipo_proveedor ");
		
		stringSqlQuery.append(" , recu.nombre ");
		stringSqlQuery.append(" , recu.paterno ");
		stringSqlQuery.append(" , recu.materno ");
		stringSqlQuery.append(" , recu.rfc ");
		stringSqlQuery.append(" , recu.numero_identif_fiscal ");
		
		
		stringSqlQuery.append(" , na.descripcion nacionalidad ");
		stringSqlQuery.append(" , recu.efirma ");
		stringSqlQuery.append(" , domi.descripcion tipo_domicilio ");
		stringSqlQuery.append(" , recu.calle ");
		stringSqlQuery.append(" , tipoc.descripcion tipo_calle ");
		stringSqlQuery.append(" , recu.no_ext ");
		stringSqlQuery.append(" , recu.no_int ");
		
		stringSqlQuery.append(" ,CASE WHEN cpp.asenta IS NOT NULL   ");
		stringSqlQuery.append(" THEN cpp.asenta  ");
		stringSqlQuery.append(" ELSE recu.colonia ");
		stringSqlQuery.append(" END colonia ");
		
		stringSqlQuery.append(" , ciu.descripcion ciudad ");
		stringSqlQuery.append(" , est.descripcion estado ");
		stringSqlQuery.append(" , recu.cp ");
		stringSqlQuery.append(" , na2.descripcion pais ");
		stringSqlQuery.append(" , nvl(vwp.nombre,' ')||' '||nvl(vwp.paterno,' ')||' '||nvl(vwp.materno,' ') nombre_completo ");
		stringSqlQuery.append(" , pro.fecha_entrada ");
	
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		
		stringSqlQuery.append(" left join fmatf_t_proveedor_recursos recu on pro.id_pros_oper = recu.id_pros_oper   ");
		
		stringSqlQuery.append(" inner join cat_nacionalidades na on recu.cve_nacionalidad = na.cve_nacionalidad ");
		stringSqlQuery.append(" inner join fmatf_t_cat_Tipos_Domicilios domi on recu.id_tipos_domicilios = domi.id_tipos_domicilios ");
		stringSqlQuery.append(" inner join CAT_TIPOS_CALLE tipoc on recu.cve_tipo_calle = tipoc.cve_tipo_calle ");
		stringSqlQuery.append(" inner join cat_ciudades ciu on recu.cve_ciudad = ciu.cve_ciudad ");
		stringSqlQuery.append(" inner join cat_estados est on recu.cve_estado = est.cve_estado ");
		stringSqlQuery.append(" inner join cat_nacionalidades na2 on recu.cve_nacionalidad_2 = na2.cve_nacionalidad ");
		stringSqlQuery.append(" left join cp cpp on fmatf_f_es_numerico(recu.colonia) = cpp.id_cp  ");
		
		
		stringSqlQuery.append(" inner join fmatf_t_tipo_provee_recursos crecu on recu.id_tipo_provee_recu = crecu.id_tipo_provee_recu  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vwp on pro.id_pros_oper = vwp.id_pros_oper   ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1      ");
		stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null      ");
		stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2      ");
		stringSqlQuery.append(" and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2      ");
		stringSqlQuery.append(" and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null      ");
		stringSqlQuery.append(" left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2      ");
		stringSqlQuery.append(" and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5      ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)   ");
		stringSqlQuery.append(" and pro.id_pros_oper = "+idProsOper+" ");    
		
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
		query.addEntity(SqlDatosApertura.class);
	}

}



