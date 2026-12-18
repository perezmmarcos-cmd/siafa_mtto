package finanmadrid.persistencia.filters.calidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.ModuloCredito;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCalidadDatos;

public class CalidadDatosSqlFilter extends SqlFilter {

	private Long idProsOper;
	private Long estatusCalidad;
	private Long oficina;
	private String fechaInicial;
	private String fechaFinal;
	private String calidad_analisis;
	private String repetitivo;
	
	public CalidadDatosSqlFilter(Long idProsOper, Long estatusCalidad,
			Long oficina, String fechaInicial, String fechaFinal,String calidad_analisis,String repetitivo) {
		super();
		this.idProsOper = idProsOper;
		this.estatusCalidad = estatusCalidad;
		this.oficina = oficina;
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.calidad_analisis =calidad_analisis;
		this.repetitivo =repetitivo;
	}

	public CalidadDatosSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select   ");
		stringSqlQuery.append("pro.id_pros_oper ");
		stringSqlQuery.append(",rrr.monto ");
		stringSqlQuery.append(",nvl(vww.nombre,'')||' '||nvl(vww.paterno,'')||' '||nvl(vww.materno,'') cliente ");
		stringSqlQuery.append(", (select dpn.nombre||' '|| dpn.paterno ||' '|| dpn.materno from datos_per_niveles dpn  ");
		stringSqlQuery.append("where dpn.id_nivel_1 = datpern.id_nivel_1  ");
		stringSqlQuery.append("and dpn.id_nivel_2 = datpern.id_nivel_2  ");
		stringSqlQuery.append("and dpn.id_nivel_3 is null) asesor  ");
		stringSqlQuery.append(", (select cnuno.descripcion from cat_nivel_1 cnuno  ");
		stringSqlQuery.append("where cnuno.id_nivel_1 = datpern.id_nivel_1  ");
		stringSqlQuery.append("and cnuno.id_compania = 1 and cnuno.id_pais= 1 ) oficina   ");
		stringSqlQuery.append(",pro.fecha_entrada fecha ");
		stringSqlQuery.append(",catt.usuario ");
		stringSqlQuery.append(",bita.fecha_programacion ");
		stringSqlQuery.append(",cat.descripcion estatus_calidad ");
		stringSqlQuery.append(",bita.fecha_analisis ");
		stringSqlQuery.append(",dpn2.e_mail ");
		stringSqlQuery.append(",catt.id_usuario ");
		stringSqlQuery.append(",rees.id_reestructura  ");
		
		
		if("ACTIVO".equals(repetitivo)) {
			stringSqlQuery.append(" ,case when repe.id_pros_oper is not null then 'REPETITIVO' else null end repetitivo ");
			stringSqlQuery.append(" ,case when buen.id_pros_oper is not null then 'BUEN_PERFIL' else null end buen_perfil ");
		}else {
			stringSqlQuery.append(" ,null repetitivo ");
			stringSqlQuery.append(" ,null buen_perfil ");
		}
		

		
	}
	

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		CatParametrosExtDAO rio = new CatParametrosExtDAO();
		stringSqlQuery.append(" from prospecto_operaciones pro ");
		
		if("ACTIVO".equals(repetitivo)) {
			stringSqlQuery.append("   inner join vw_clientes_prospecto vwpro on pro.id_pros_oper = vwpro.id_pros_oper  ");
			stringSqlQuery.append("   left join fmatf_t_repetitivos repe on pro.id_pros_oper = repe.id_pros_oper and vwpro.id_persona = repe.id_persona  ");
			
			stringSqlQuery.append("   left join(  ");
			stringSqlQuery.append("   select aa.id_pros_oper,vw.id_persona  ");
			stringSqlQuery.append("   from fmatf_t_scoring_tripartito aa  ");
			stringSqlQuery.append("   inner join vw_clientes_prospecto vw on aa.id_pros_oper = vw.id_pros_oper  ");
			stringSqlQuery.append("   where aa.id_dictamen_tripartito = 1 and vw.tp = 1  ");
			stringSqlQuery.append("   )buen on pro.id_pros_oper = buen.id_pros_oper  ");
		}
		
		stringSqlQuery.append(" left join fmatf_t_calidad_bitacora bita on pro.id_pros_oper = bita.id_pros_oper ");
		
		stringSqlQuery.append(" left join fmatf_t_rel_reestructurados rees on pro.id_pros_oper = rees.id_pros_oper "); 

		stringSqlQuery.append(" left join cat_usuarios catt on bita.id_usuario = catt.id_usuario ");
		stringSqlQuery.append(" left join fmatf_t_cat_status_calidad cat on bita.id_cat_status_calidad =  cat.id_cat_status_calidad  ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vww on pro.id_pros_oper = vww.id_pros_oper ");
		stringSqlQuery.append("inner join VW_MONTO_FINANCIADO rrr on pro.id_pros_oper = rrr.id_pros_oper ");
		stringSqlQuery.append("left join datos_per_niveles datpern on pro.id_datos_per_nivel = datpern.id_datos_per_nivel ");
		stringSqlQuery.append("inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel     ");
		stringSqlQuery.append("left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1    ");
		stringSqlQuery.append("and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null     ");
		stringSqlQuery.append("left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null     ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append("where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,140,138) ");
		stringSqlQuery.append("and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null ");
		
		if(ModuloCredito.AUTORIZACIONES.getDescripcion().equals(calidad_analisis)){
			stringSqlQuery.append(" and bita.id_cat_status_calidad in(1,2,3,4,5,6,7,8) ");
		}else if(ModuloCredito.CALIDAD.getDescripcion().equals(calidad_analisis)){
			stringSqlQuery.append(" "+rio.findParam(SiafaConstantes.PARAMETRO_CALIDAD).getValor()+"  ");
		}
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

		if (idProsOper != null) {
			stringSqlQuery.append(" and pro.id_pros_oper = :idProsOper ");
		}
		if (estatusCalidad != null) {
			stringSqlQuery.append(" and bita.id_cat_status_calidad = :idCatStatusCalidad ");
		}
		if (oficina != null) {
				if (AutorizacionesConstantes.OFICINA_CENTRAL.toString().equals(oficina)){
					stringSqlQuery.append("and (dpn1.id_nivel_1  is null  or dpn1.id_nivel_1  = :oficina) ");
				} else {
					stringSqlQuery.append("and dpn1.id_nivel_1 = :oficina ");	
				}
		}
		if (fechaInicial != null || fechaFinal != null) {
			if (!"".equals(fechaInicial) && !"".equals(fechaFinal)) {
				stringSqlQuery.append(" and trunc(pro.fecha_entrada) between trunc(:fechaInicial) and trunc(:fechaFinal) ");
			}
		}
		
		stringSqlQuery.append("order by bita.fecha_analisis desc ");

	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idProsOper != null) {
				query.setParameter("idProsOper",idProsOper);
		}
		 
		if (estatusCalidad != null) {
			 query.setParameter("idCatStatusCalidad",estatusCalidad);	 
		}
		 
		if (oficina != null) {
			 query.setParameter("oficina",oficina);	 
		}
		if (fechaInicial != null || fechaFinal != null) {
			if (!"".equals(fechaInicial) && !"".equals(fechaFinal)) {
				 query.setParameter("fechaInicial",Parser.mkDate(fechaInicial, "dd/MM/yyyy"));	
				 query.setParameter("fechaFinal",Parser.mkDate(fechaFinal, "dd/MM/yyyy"));	 
			}
		}		
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCalidadDatos.class);

	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getEstatusCalidad() {
		return estatusCalidad;
	}

	public void setEstatusCalidad(Long estatusCalidad) {
		this.estatusCalidad = estatusCalidad;
	}

	public Long getOficina() {
		return oficina;
	}

	public void setOficina(Long oficina) {
		this.oficina = oficina;
	}

	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	
	
}
