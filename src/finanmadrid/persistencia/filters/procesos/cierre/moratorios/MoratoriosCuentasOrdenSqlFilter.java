package finanmadrid.persistencia.filters.procesos.cierre.moratorios;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlMoratorioCuentasOrden;

public class MoratoriosCuentasOrdenSqlFilter extends SqlFilter {
	


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	    stringSqlQuery.append("        select op.id_oper,    ");
	    stringSqlQuery.append("	       impago_mora.numero_recibo, ");
	    stringSqlQuery.append("	       op.id_tipo_cartera, ");
	    stringSqlQuery.append("	       op.id_estatus_cartera, ");
	    stringSqlQuery.append("	     impago_mora.moracalculado - nvl(pena_pagadas.moratorio_cobrado, 0) as interes, ");
	    stringSqlQuery.append("	     impago_mora.iva_calculado -nvl(pena_pagadas.iva_cobrado, 0) as iva ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	    stringSqlQuery.append("		  from operaciones op ");
	    stringSqlQuery.append("		 left join amortizaciones am on op.id_oper = am.id_oper  ");
	    stringSqlQuery.append("		 inner join ( ");
	    stringSqlQuery.append("		       select MoraCalculado.Id_Oper, MoraCalculado.Numero_Recibo,sum(moracalculado.importe) moracalculado, sum(moracalculado.iva) iva_calculado ");
	    stringSqlQuery.append(" 		       from Fmatf_t_Impago_Mora_Calculado MoraCalculado group by MoraCalculado.Id_Oper, MoraCalculado.Numero_Recibo ");
	    stringSqlQuery.append("		 )impago_mora   on am.id_oper = impago_mora.Id_Oper and am.numero_recibo = impago_mora.Numero_Recibo ");
	    stringSqlQuery.append("		 left join (select id_oper,numero_recibo, sum(moratorios) as moratorio_cobrado, sum(iva_moratorios) as iva_cobrado");
	    stringSqlQuery.append("		 from vw_penalizaciones  group by id_oper,numero_recibo) pena_pagadas  on am.Id_Oper = pena_pagadas.id_oper and am.numero_recibo = pena_pagadas.numero_recibo ");
	    stringSqlQuery.append("		 where (impago_mora.moracalculado+impago_mora.iva_calculado) > (nvl(pena_pagadas.moratorio_cobrado, 0) + nvl(pena_pagadas.iva_cobrado, 0)) ");
	    
	    
	    stringSqlQuery.append("		 order by op.id_oper, am.numero_recibo  ");	    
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
		query.addEntity(SqlMoratorioCuentasOrden.class);
	}

}
