package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionCedidaProvision;

/**
 * Regresa todas las operaciones que van a provisionar la comision cedida
 * 
 * 
 * @author amarroqu
 *
 */
public class ComisionCedidaProvisionSqlFilter extends SqlFilter {
	

	private Long[] idOperArray;
	
	
	public ComisionCedidaProvisionSqlFilter(Long... idOperArray) {
		super();
		this.idOperArray = idOperArray;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.id_estatus_cartera ");
		stringSqlQuery.append(", op.id_tipo_cartera ");
		stringSqlQuery.append(", am.numero_recibo ");
		stringSqlQuery.append(", case when nvl(am.total_insoluto,0) <= 0 then 1 else (nvl(am.ultimo_insoluto,0)/nvl(am.total_insoluto,0)) end * (imp.pendiente_abona + imp.pendiente_siafa)  provision_periodo ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("left outer join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join ( ");
		stringSqlQuery.append("		select ac.id_oper ");  
		stringSqlQuery.append("		, max(nvl(sid.c_24020500,0)) pendiente_abona ");
		stringSqlQuery.append("		, sum(nvl(case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end,0)) pendiente_siafa ");   
		stringSqlQuery.append("		from asientos_contables ac "); 
		stringSqlQuery.append("		left outer join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");  
		stringSqlQuery.append("		left outer join saldos_iniciales_diciembre sid on ac.id_oper = sid.id_oper "); 
		stringSqlQuery.append("		where ac.id_cuenta = 24020500 "); 
		stringSqlQuery.append("		group by ac.id_oper "); 
		stringSqlQuery.append("		having abs(sum(nvl(case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end,0)) +  max(nvl(sid.c_24020500,0))) >= 0.01 "); 
		stringSqlQuery.append(") imp on  op.id_oper = imp.id_oper "); 
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("         select  p.id_oper   ");
		stringSqlQuery.append("        , min(p.numero_recibo) numero_recibo  ");
		stringSqlQuery.append("        , min(case when Trunc(P.Fecha_Fin) = Trunc(Fpc.Fecha_Fin) then nvl(p.capital_mes,0) else null end) ultimo_insoluto  ");
		stringSqlQuery.append("        , sum(nvl(p.capital_mes,0)) total_insoluto  ");		
		stringSqlQuery.append("        From (   ");
		stringSqlQuery.append("              Select A.Id_Oper, Last_Day(A.Fecha_Fin) Fecha_Fin   ");
		stringSqlQuery.append("              , max(a.numero_recibo) numero_recibo ");
		stringSqlQuery.append("              , sum(nvl(a.capital,0)) capital_mes ");
		stringSqlQuery.append("              From Fmatf_T_Amortizaciones_Detalle A               ");
		stringSqlQuery.append("              Where a.Id_Accesorio = 1 ");
		stringSqlQuery.append("              Group By A.Id_Oper, Last_Day(A.Fecha_Fin) ");
		stringSqlQuery.append("        ) P   ");
		stringSqlQuery.append("        Left Join Vw_Fecha_Periodo_Conta Fpc On Fpc.Abierto = 'S'   ");
		stringSqlQuery.append("        Where p.Fecha_Fin >= Trunc(Fpc.Fecha_Fin) ");
		stringSqlQuery.append("        Group By P.Id_Oper ");
		stringSqlQuery.append(") am on op.id_oper = am.id_oper ");
		stringSqlQuery.append("where po.cve_status in (18,21,8,9,7,19,20,23,25,58) ");
		stringSqlQuery.append("and abs(imp.pendiente_abona + imp.pendiente_siafa) >= 0.01 ");
	
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (idOperArray != null && idOperArray.length > 0) {
			stringSqlQuery.append("and op.id_oper not in (:idOperArray) ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idOperArray != null && idOperArray.length > 0){
			query.setParameterList("idOperArray", idOperArray);	
		}
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComisionCedidaProvision.class);
	}


}
