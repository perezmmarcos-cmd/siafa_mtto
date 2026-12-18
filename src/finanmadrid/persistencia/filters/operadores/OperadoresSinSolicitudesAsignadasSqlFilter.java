package finanmadrid.persistencia.filters.operadores;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.util.singleton.SingleCatParametros;

/**
 * 
 * @author amarroqu
 *
 */
public class OperadoresSinSolicitudesAsignadasSqlFilter extends SqlFilter {
	private Long claveOficina;
	private String estatus;
	
	public OperadoresSinSolicitudesAsignadasSqlFilter() {
		super();	
	}
	
	public OperadoresSinSolicitudesAsignadasSqlFilter(Long claveOficina, String estatus) {
		super();
		this.claveOficina = claveOficina;
		this.estatus = estatus;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select distinct (laa.id_datos_per_nivel) ");
        
	}	
		
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from limite_autorizado_analista laa ");
		stringSqlQuery.append("left outer join datos_per_niveles dpn on laa.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join fmatf_t_rel_opera_ofi_aux rooa on laa.id_datos_per_nivel = rooa.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join rel_usuario_nivel run  on laa.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join cat_usuarios cu on run.id_usuario = cu.id_usuario ");				
		stringSqlQuery.append("left outer join rel_usuario_perfiles rup on cu.id_usuario = rup.id_usuario ");
		stringSqlQuery.append("left outer join cat_perfiles cp on rup.cve_perfil = cp.cve_perfil ");
		stringSqlQuery.append("where laa.id_datos_per_nivel not in ( ");
		stringSqlQuery.append("select asp.id_datos_per_nivel  ");
		stringSqlQuery.append("from asigna_sol_prescriptor asp  ");
		stringSqlQuery.append("left outer join prospecto_operaciones po on asp.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("where po.cve_status in ("+estatus+")  ) ");
		stringSqlQuery.append("and cu.cve_status_usuario = 1 ");
		stringSqlQuery.append("and rooa.id_datos_per_nivel is not null ");
//		stringSqlQuery.append("and cp.cve_perfil in ("+SingleCatParametros.getInstance().getPerfilAnalista().toString()+") ");	
		stringSqlQuery.append("and cp.cve_perfil in ("+ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ANALISTA_CREDITO)+") ");
		stringSqlQuery.append("and dpn.id_nivel_3 is null ");
		stringSqlQuery.append("and dpn.id_nivel_4 is null ");
		stringSqlQuery.append("and dpn.id_nivel_5 is null ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (claveOficina != null){
			if (AutorizacionesConstantes.OFICINA_CENTRAL.equals(claveOficina)){
				stringSqlQuery.append("and (rooa.id_nivel_1 in (:claveOficina) or rooa.id_nivel_1 is null) ");
			} else {
				stringSqlQuery.append("and rooa.id_nivel_1 = :claveOficina ");
			}
		}
		else {
			stringSqlQuery.append("and (rooa.id_nivel_1 in ("+AutorizacionesConstantes.OFICINA_CENTRAL+") or rooa.id_nivel_1 is null) ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (claveOficina != null) {
			query.setParameter("claveOficina",claveOficina);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	@Override
	protected void addEntidad(SQLQuery query) {
	}
	
	
	
}
