package finanmadrid.persistencia.filters.operadores;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class OperadoresPosiblesHqlFilter extends HqlFilter {
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select distinct(dpn) ");
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from DatosPerNiveles as dpn ");
		stringHqlQuery.append("left join dpn.relOperadorOficinaAuxiliars rooa ");
		stringHqlQuery.append("left join dpn.limiteAutorizadoAnalistas as laa ");
		stringHqlQuery.append("left join dpn.relUsuarioNivels as run ");
		stringHqlQuery.append("left join run.catUsuarios as cu ");
		stringHqlQuery.append("left join cu.relUsuarioPerfileses as rup ");
		stringHqlQuery.append("left join rup.id.catPerfiles as cp ");			
		stringHqlQuery.append("where dpn.catNivel3.id.idNivel3 is null ");
		stringHqlQuery.append("and dpn.catNivel4.id.idNivel4 is null ");
		stringHqlQuery.append("and dpn.catNivel5.id.idNivel5 is null ");
//		stringHqlQuery.append("and rooa.idDatosPerNivel is null ");
		stringHqlQuery.append("and laa.idDatosPerNivel is null ");
		stringHqlQuery.append("and cu.catStatusUsuario.cveStatusUsuario = 1 ");
//		stringHqlQuery.append("and cp.cvePerfil not in ("+
//				SingleCatParametros.getInstance().getPerfilDirectorCredito().toString()+ "," +
//				SingleCatParametros.getInstance().getPerfilDirectorGeneral().toString()+ 
//				") ");
		stringHqlQuery.append("and cp.cvePerfil in (102,103,104,113,114,110) ");
		stringHqlQuery.append("order by dpn.paterno, dpn.materno, dpn.nombre ");
//		System.out.println(stringHqlQuery);
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {}

	@Override
	protected void addOptionalParameters(Query query) {}

}
