package finanmadrid.persistencia.filters.operadores;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Regresa un arreglo [idProsOper,count(Solicitudes)] con el conteo de solicitudes asignadas a todos los analistas pertenecientes a la oficina especificada en el parametro nivel_1
 * 
 * @author amarroqu
 */
public class ConteoDeSolicitudesAsignadasPorOperadorSqlFilter extends SqlFilter {
	
	private final static String ACTIVO = "1";
	private Long nivel_1;
	private String estatus;
	
	public ConteoDeSolicitudesAsignadasPorOperadorSqlFilter(Long nivel_1, String estatus) {
		super();
		this.nivel_1 = nivel_1;
		this.estatus = estatus;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select dpn.id_datos_per_nivel, count(*) ");
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from asigna_sol_prescriptor asp ");
		stringSqlQuery.append("left outer join Datos_Per_Niveles dpn on asp.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join limite_autorizado_analista laa on asp.id_datos_per_nivel =  laa.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join fmatf_t_rel_opera_ofi_aux rooa on laa.id_datos_per_nivel = rooa.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join rel_usuario_nivel run on asp.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join cat_usuarios cu on run.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("left outer join rel_usuario_perfiles rup on cu.id_usuario = rup.id_usuario ");
		stringSqlQuery.append("left outer join cat_perfiles cp on rup.cve_perfil = cp.cve_perfil ");
		stringSqlQuery.append("left outer join prospecto_operaciones po on asp.id_pros_oper = po.id_pros_oper ");		
		stringSqlQuery.append("where dpn.id_nivel_3 is null ");
		stringSqlQuery.append("and dpn.id_nivel_4 is null ");
		stringSqlQuery.append("and dpn.id_nivel_5 is null ");
		stringSqlQuery.append("and rooa.id_datos_per_nivel is not null ");
		stringSqlQuery.append("and laa.id_datos_per_nivel is not null "); // Debe tener atribuciones de analista
//		stringSqlQuery.append("and cp.cve_perfil in ("+SingleCatParametros.getInstance().getPerfilAnalista().toString()+") ");	
		stringSqlQuery.append("and cp.cve_perfil in ("+ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ANALISTA_CREDITO)+") ");
		stringSqlQuery.append("and cu.cve_status_usuario = "+ACTIVO+" "); // Debe serun usuario activo en la aplicación
		stringSqlQuery.append("and po.cve_status in ("+estatus+") "); // Para que las solicitud cuente como asignada (actual) deberá tener estatus INGRESADA ó RECONSIDERAR
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {	
		if (nivel_1 != null){
			if (AutorizacionesConstantes.OFICINA_CENTRAL.equals(nivel_1)){
				stringSqlQuery.append("and (rooa.id_nivel_1 = :nivel_1 or rooa.id_nivel_1 is null) ");
			} else {
				stringSqlQuery.append("and rooa.id_nivel_1 = :nivel_1 ");
			}
		}
		else {
			stringSqlQuery.append("and (rooa.id_nivel_1 in ("+AutorizacionesConstantes.OFICINA_CENTRAL+") or rooa.id_nivel_1 is null) ");
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by dpn.id_datos_per_nivel, ");
		stringSqlQuery.append("decode(nvl(dpn.id_nivel_2, 0), 0, 2, 1 ) ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (nivel_1 != null){
			query.setParameter("nivel_1",nivel_1.toString());	
		}
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {		
	}

		
}
