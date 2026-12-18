package finanmadrid.persistencia.filters.operadores;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;

import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.util.singleton.SingleCatParametros;

/**
 * 
 * @author amarroqu
 */
public class CatalogoOperadoresHqlFilter extends HqlFilter {

	private OperadorBean analistaBean;
	
	public CatalogoOperadoresHqlFilter(final OperadorBean analistaBean) {
		this.analistaBean = analistaBean;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.beans.autorizaciones.OperadorBean( ");
		stringHqlQuery.append("dpn.idDatosPerNivel, ");
		stringHqlQuery.append("dpn.nombre, ");
		stringHqlQuery.append("dpn.paterno, ");
		stringHqlQuery.append("dpn.materno, ");
		stringHqlQuery.append("cu.usuario, ");
		stringHqlQuery.append("laa.monto, ");
		stringHqlQuery.append("laa.montoPersonasMorales, ");
		stringHqlQuery.append("cn1.descripcion, ");
		stringHqlQuery.append("cp.cvePerfil, ");
		stringHqlQuery.append("cp.nombre ");
		stringHqlQuery.append(") ");
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from DatosPerNiveles as dpn ");
		stringHqlQuery.append("left join dpn.relOperadorOficinaAuxiliars as rooa ");
		stringHqlQuery.append("left join rooa.catNivel1 as cn1 ");
		stringHqlQuery.append("left join dpn.relUsuarioNivels as run ");
		stringHqlQuery.append("left join run.catUsuarios as cu ");
		stringHqlQuery.append("left join cu.relUsuarioPerfileses as rup ");
		stringHqlQuery.append("left join rup.id.catPerfiles as cp ");		
		stringHqlQuery.append("left join dpn.limiteAutorizadoAnalistas as laa ");		
		stringHqlQuery.append("where cu.catStatusUsuario.cveStatusUsuario = 1 ");
//		stringHqlQuery.append("and  (cp.cvePerfil in ("+SingleCatParametros.getInstance().getPerfilDirectorGeneral().toString() +","+
//														SingleCatParametros.getInstance().getPerfilGerenteCredito().toString()  +","+
//														SingleCatParametros.getInstance().getPerfilDirectorCredito().toString()  +","+
//														SingleCatParametros.getInstance().getPerfilDirectorComercial().toString() + " ) ");
//		stringHqlQuery.append("or (laa.idDatosPerNivel is not null and cp.cvePerfil in ("+
//														SingleCatParametros.getInstance().getPerfilCoordComercial().toString() +","+
//														SingleCatParametros.getInstance().getPerfilAnalista().toString() +","+
//														SingleCatParametros.getInstance().getPerfilMesaControl().toString() + "))) ");

		stringHqlQuery.append("and  (cp.cvePerfil in ("+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_DIRECTOR_GENERAL) +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_SUPERVISOR_CREDITO) +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_GERENTE_CREDITO)  +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_DIRECTOR_CREDITO)  +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_DIRECTOR_COMERCIAL) + " ) ");
		stringHqlQuery.append("or (laa.idDatosPerNivel is not null and cp.cvePerfil in ("+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_COORD_COMERCIAL) +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_ANALISTA_CREDITO) +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_MESA_CONTROL) + "))) ");

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (analistaBean != null){
			if (StringUtils.isNotEmpty(analistaBean.getUsuario())){
				stringHqlQuery.append("and lower(cu.usuario) like lower(:usuarioParam) ");
			}
			if (StringUtils.isNotEmpty(analistaBean.getNombre())){				
				stringHqlQuery.append("and lower(dpn.nombre) like lower(:nombreParam) ");
			}
			if (StringUtils.isNotEmpty(analistaBean.getPaterno())){
				stringHqlQuery.append("and lower(dpn.paterno) like lower(:paternoParam) ");
			}
			if (StringUtils.isNotEmpty(analistaBean.getMaterno())){
				stringHqlQuery.append("and lower(dpn.materno) like lower(:maternoParam) ");
			}
			if (analistaBean.getIdOficina() != null){
				if (AutorizacionesConstantes.OFICINA_CENTRAL.equals(analistaBean.getIdOficina())){
					stringHqlQuery.append("and (cn1.id.idNivel1 is null  or cn1.id.idNivel1 = :idOficina) ");
				} else {
					stringHqlQuery.append("and cn1.id.idNivel1 = :idOficina ");	
				}
			}
			if (analistaBean.getCvePerfil() != null){
				stringHqlQuery.append("and cp.cvePerfil = :cvePerfil ");
				
			}
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (analistaBean != null){
			 if (StringUtils.isNotEmpty(analistaBean.getNombre())){
				 query.setParameter("nombreParam","%" + analistaBean.getNombre() + "%");
			 }
			 if (StringUtils.isNotEmpty(analistaBean.getPaterno())){
				 query.setParameter("paternoParam","%" + analistaBean.getPaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(analistaBean.getMaterno())){
				 query.setParameter("maternoParam","%" +  analistaBean.getMaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(analistaBean.getUsuario())){
				 query.setParameter("usuarioParam","%" +  analistaBean.getUsuario() + "%");
			 }
			 if (analistaBean.getIdOficina() != null){
				 query.setParameter("idOficina",analistaBean.getIdOficina());				
			}
			if (analistaBean.getCvePerfil() != null){
				query.setParameter("cvePerfil",analistaBean.getCvePerfil());				
			}
		 }
	}
	
	
	
}
