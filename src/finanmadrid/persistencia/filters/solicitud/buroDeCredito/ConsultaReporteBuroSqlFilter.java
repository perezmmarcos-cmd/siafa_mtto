package finanmadrid.persistencia.filters.solicitud.buroDeCredito;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteBuroAutorizaciones;

public class ConsultaReporteBuroSqlFilter extends SqlFilter {
	private Date fechaInicial;
	private Date fechaFinal;
	
	
	
	public ConsultaReporteBuroSqlFilter(Date fechaInicial, Date fechaFinal){
		super();
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
	}



	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append("  bu.id_autenticacion                                                     id_autenticacion ");
		stringSqlQuery.append(" , to_char(bu.fecha_autenticacion,'dd/mm/yyyy')                           fecha_autenticacion ");
		stringSqlQuery.append(" , bu.num_control_bc                                                      num_control ");
		stringSqlQuery.append(" , bu.usuario                                                             USUARIO ");
		stringSqlQuery.append(" , nvl(f.nombre,'')||' '||nvl(f.paterno,'')||' '||nvl(f.materno,'')       CLIENTE ");
		stringSqlQuery.append(" , decode(pro.id_rol,1,'TITULAR','AVAL')                                  TIPO_PROSPECTO ");
		stringSqlQuery.append(" , cat.descripcion                                                        FORMA_AUTENTICACION ");
		stringSqlQuery.append(" , pro.id_pros_oper                                                       id_pros_oper ");
		stringSqlQuery.append(" , cat0.descripcion                                                       ESTATUS ");
		stringSqlQuery.append(" , dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno                      OFICINA ");
		stringSqlQuery.append(" , dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno                      ASESOR ");
		stringSqlQuery.append(" , cso.descripcion 														 ESTATUS_OPERACION");
		stringSqlQuery.append(" , VENDEDOR.vendedor 													 "); 
		stringSqlQuery.append(" , VENDEDOR.sucursal_ci 													 "); 
		stringSqlQuery.append(" , VENDEDOR.regional_ci 													 "); 
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from ( ");
		stringSqlQuery.append("      select p.id_pros_oper, p.id_rol, p.id_persona, p.id_accesorio id_autenticacion ");
		stringSqlQuery.append("      from prospecto p ");
		stringSqlQuery.append("      where p.tipo_accesorio = 11 and p.id_rol in (1,2)  ");
//		stringSqlQuery.append("      group by p.id_pros_oper, p.id_rol, p.id_persona ");
//		stringSqlQuery.append("      select p.id_pros_oper, p.id_rol, p.id_persona, p.id_accesorio id_autenticacion ");
//		stringSqlQuery.append("      from prospecto p ");
//		stringSqlQuery.append("      where p.tipo_accesorio = 11 and p.status_activo = 'S' and p.id_rol in (1,2)              ");
		stringSqlQuery.append(" ) pro ");
		stringSqlQuery.append(" inner join buros_autenticados bu on pro.id_autenticacion = bu.id_autenticacion    ");
		stringSqlQuery.append(" inner join cat_estatus_autenticacion cat0 on bu.id_estatus_autenticacion = cat0.id_estatus_autenticacion    ");
		stringSqlQuery.append(" inner join cat_forma_autenticacion cat on bu.id_forma_autenticacion = cat.id_forma_autenticacion    ");
		stringSqlQuery.append(" left join fisicas f on pro.id_persona = f.id_persona  ");
		stringSqlQuery.append(" left join prospecto_operaciones po on pro.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel       ");
		stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn1.ID_NIVEL_2 is null  ");
		stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 = dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null  ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on cso.cve_status = po.cve_status ");
		
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" po.id_pros_oper  ");
		stringSqlQuery.append(" ,c.ejecutivo_ci vendedor ");
		stringSqlQuery.append(" ,c.sucursal_ci ");
		stringSqlQuery.append(" ,c.regional_ci ");
		
		
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on po.ID_PROS_OPER = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel  ");
		stringSqlQuery.append(" left join datos_per_niveles ofi ON ofi.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ofi.ID_NIVEL_2 is null  ");
		stringSqlQuery.append(" where ofi.id_nivel_1 in(140)   ");
		stringSqlQuery.append(" )VENDEDOR ON  PO.ID_PROS_OPER = VENDEDOR.ID_PROS_OPER   ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)      ");
		stringSqlQuery.append(" and bu.fecha_autenticacion between to_date('"+Parser.shDate(fechaInicial)+" 00:00:00','dd/mm/yyyy HH24:MI:SS') and to_date('"+Parser.shDate(fechaFinal)+" 23:59:59','dd/mm/yyyy HH24:MI:SS') "
				+ " AND bu.Num_Control_Bc IS NOT NULL ");  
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
		query.addEntity(SqlReporteBuroAutorizaciones.class);
	}	

}
