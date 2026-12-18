package finanmadrid.persistencia.filters.cobranza;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlVisitadores;
import finanmadrid.util.singleton.SingleCatParametros;

public class VisitadoresSqlFilter extends SqlFilter {

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlVisitadores.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("		select c.* " );
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("		from cobradores c  " +
				 			  "		inner join REL_USUARIO_PERFILES rup on c.id_usuario = rup.id_usuario  " +
//				 			  "		where rup.cve_perfil = "+ SingleCatParametros.getInstance().getPerfilVisitador().toString() );
							  "		where rup.cve_perfil = "+ ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_VISITADOR) );

		
	}

}
