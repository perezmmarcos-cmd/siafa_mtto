package finanmadrid.persistencia.filters.operadores;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class OperadoresConAtribucionesActivosHqlFilter extends HqlFilter {
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.comun.dominio.NombreValor( ");
		stringHqlQuery.append("dpn.idDatosPerNivel, ");
		stringHqlQuery.append("dpn.paterno, ");
		stringHqlQuery.append("dpn.materno, ");
		stringHqlQuery.append("dpn.nombre ");
//		stringHqlQuery.append("decode(dpn.paterno,null,' ',dpn.paterno) paterno, ");
//		stringHqlQuery.append("decode(dpn.materno,null,' ',dpn.materno) materno, ");
//		stringHqlQuery.append("decode(dpn.nombre,null,' ',dpn.nombre) nombre ");
		stringHqlQuery.append(") ");
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
//		stringHqlQuery.append("from LimiteAutorizadoAnalista as laa ");
//		stringHqlQuery.append("left join laa.datosPerNiveles as dpn ");
//		stringHqlQuery.append("left join dpn.relUsuarioNivels as run ");
//		stringHqlQuery.append("left join run.catUsuarios as cu ");
//		stringHqlQuery.append("left join cu.relUsuarioPerfileses as rup ");
//		stringHqlQuery.append("left join rup.id.catPerfiles as cp ");
		
		
		stringHqlQuery.append("from DatosPerNiveles as dpn ");
		stringHqlQuery.append("left join dpn.relOperadorOficinaAuxiliars as rooa ");
		stringHqlQuery.append("left join dpn.limiteAutorizadoAnalistas as laa ");
		stringHqlQuery.append("left join dpn.relUsuarioNivels as run ");
		stringHqlQuery.append("left join run.catUsuarios as cu ");
		stringHqlQuery.append("left join cu.relUsuarioPerfileses as rup ");
		stringHqlQuery.append("left join rup.id.catPerfiles as cp ");			
		stringHqlQuery.append("where cu.catStatusUsuario.cveStatusUsuario = 1 ");
//		stringHqlQuery.append("and (laa.idDatosPerNivel is not null or cp.cvePerfil in ("+SingleCatParametros.getInstance().getGrupoAdministrador()+")) ");
//		stringHqlQuery.append("and (rooa.idDatosPerNivel is not null or cp.cvePerfil in ("+SingleCatParametros.getInstance().getGrupoAdministrador()+")) ");
//		stringHqlQuery.append("and cp.cvePerfil in ("+SingleCatParametros.getInstance().getPerfilAnalista().toString()+","+SingleCatParametros.getInstance().getGrupoAdministrador()+") ");
		stringHqlQuery.append("and (laa.idDatosPerNivel is not null or cp.cvePerfil in ("+ParametrosSistema.obtenerValor(IndiceParametros.GRUPO_ADMIN)+")) ");
		stringHqlQuery.append("and (rooa.idDatosPerNivel is not null or cp.cvePerfil in ("+ParametrosSistema.obtenerValor(IndiceParametros.GRUPO_ADMIN)+")) ");
		stringHqlQuery.append("and cp.cvePerfil in ("+ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ANALISTA_CREDITO)+","+ParametrosSistema.obtenerValor(IndiceParametros.GRUPO_ADMIN)+") ");
		stringHqlQuery.append("order by dpn.paterno, dpn.materno, dpn.nombre ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	
}
