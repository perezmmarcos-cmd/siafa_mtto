package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCuentasContabilidad;

/**
 * 
 * @author amarroqu
 */
public class CuentasContablesSqlFilter extends SqlFilter {
	
	private Long idOper;
	
	public CuentasContablesSqlFilter(final Long idOper) {
		this.idOper = idOper;
	}
	
	
	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select o.id_oper ");
		stringSqlQuery.append(",o.numero_contrato ");
		stringSqlQuery.append(",so.descripcion estatus ");
		stringSqlQuery.append(",min(a.fecha_fin) + 1 fecha_ria ");
		stringSqlQuery.append(",max(TRUNC(months_between(sysdate,to_date(a.fecha_fin,'dd/mm/rrrr')))) meses_dif "); 

		stringSqlQuery.append(", nvl(si.c_13120200,0) + nvl(c.capital_no_exigible,0) cap_vig_no_ex ");
		stringSqlQuery.append(", nvl(si.c_13190800,0) + nvl(c.interes_no_exigible,0) int_vig_no_ex ");
		stringSqlQuery.append(", nvl(si.c_14030002,0) + nvl(c.iva_interes_no_exigible,0) iva_vig_no_ex ");
	      
		stringSqlQuery.append(", nvl(si.c_13120100,0) + nvl(c.capital_exigible,0) cap_vig_ex ");
		stringSqlQuery.append(", nvl(si.c_13190500,0) + nvl(c.interes_exigible,0) int_vig_ex ");
		stringSqlQuery.append(", nvl(si.c_14030100,0) + nvl(c.iva_interes_exigible,0) iva_vig_ex ");
	      
		stringSqlQuery.append(", nvl(si.c_13533200,0) + nvl(c.capital_vdo_no_exigible,0) cap_ven_no_ex ");
		stringSqlQuery.append(", nvl(si.c_13720200,0) + nvl(c.interes_vdo_no_exigible,0) int_ven_no_ex ");
		
		stringSqlQuery.append(", nvl(si.c_13530300,0) + nvl(c.capital_vdo_exigible,0) cap_ven_ex ");
		stringSqlQuery.append(", nvl(si.c_13720100,0) + nvl(c.interes_vdo_exigible,0) int_ven_ex ");  
		stringSqlQuery.append(", nvl(si.c_14030200,0) + nvl(c.iva_interes_vdo_exigible,0) iva_ven_ex ");
		
		//Cuentas Balance
		stringSqlQuery.append(", nvl(si.c_51500001,0) + nvl(c.balance_perdida,0) balance_perdida ");
		stringSqlQuery.append(", nvl(si.c_65000000,0) + nvl(c.balance_ganancia,0) balance_ganancia ");
		
		//Cuentas Perdida
		stringSqlQuery.append(", nvl(si.c_61030000,0) + nvl(c.capital_perdida,0) capital_perdida ");
		stringSqlQuery.append(", nvl(si.c_51400000,0) + nvl(c.interes_perdida,0) interes_perdida ");	      
		stringSqlQuery.append(", nvl(si.c_24030804,0) + nvl(c.iva_perdida,0) iva_perdida ");
		
		//Provision especifica
		stringSqlQuery.append(", nvl(si.c_62010000,0) + nvl(c.provision_especifica,0) prov_esp ");
		//Fondo provision especifica
		stringSqlQuery.append(", nvl(si.c_26010100,0) + nvl(c.fondo_provision_especifica,0) fond_prov_esp ");
		//Cuentas de orden
		stringSqlQuery.append(", nvl(si.c_78000305,0) + nvl(c.credito_incobrable_1,0) cerdito_incobrable_1 ");  
		stringSqlQuery.append(", nvl(si.c_78000306,0) + nvl(c.credito_incobrable_2,0) credito_incobrable_2 ");
	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from amortizaciones a ");
		stringSqlQuery.append("inner join operaciones o on a.id_oper = o.id_oper "); 
		stringSqlQuery.append("inner join prospecto p on p.id_pros_oper = o.id_pros_oper "); 
		stringSqlQuery.append("inner join prospecto_operaciones po on po.id_pros_oper = p.id_pros_oper "); 
		stringSqlQuery.append("inner join cat_status_operacion so on po.cve_status = so.cve_status ");
		stringSqlQuery.append("left join ( select sum(ca.amortizacion + ca.interes + ca.iva) cobro, ca.id_oper, ca.numero_recibo "); 
			stringSqlQuery.append("from cobros_amortizacion ca ");
			stringSqlQuery.append("group by ca.id_oper, ca.numero_Recibo )ca on a.id_oper = ca.id_oper and a.numero_recibo = ca.numero_recibo "); 
		stringSqlQuery.append("left join saldos_iniciales_diciembre si on o.id_oper = si.id_oper ");
		stringSqlQuery.append("left join (  " );
			stringSqlQuery.append("select ac.id_oper "); 
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13120200 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) capital_no_exigible ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13190800 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) interes_no_exigible ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 14030002 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) iva_interes_no_exigible ");    
			        
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13120100 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) capital_exigible ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13190500 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) interes_exigible ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 14030100 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) iva_interes_exigible ");    
			    
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13533200 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) capital_vdo_no_exigible ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13720200 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) interes_vdo_no_exigible ");
			
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13530300 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) capital_vdo_exigible ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 13720100 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) interes_vdo_exigible ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 14030200 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) iva_interes_vdo_exigible ");
			
			//Cuentas de balance
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 65000000 then case when ac.naturaleza = 'C' then ac.importe else 0 end else 0 end) balance_perdida ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 65000000 then case when ac.naturaleza = 'D' then ac.importe else 0 end else 0 end) balance_ganancia ");
			
			//Cuentas de perdida
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 61030000 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) capital_perdida ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 51400000 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) interes_perdida ");
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 24030804 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) iva_perdida ");

			//Provición especifica
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 62010000 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) provision_especifica ");
			
			//Fondo de provicion especifica
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 26010100 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) fondo_provision_especifica ");
			
			//Cuentas de orden
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 78000305 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) credito_incobrable_1 ");			
			stringSqlQuery.append(",sum(case when ac.id_cuenta = 78000306 then case when ac.naturaleza = 'D' then ac.importe else - ac.importe end else 0 end) credito_incobrable_2 ");
			
			stringSqlQuery.append("from asientos_contables ac ");
			stringSqlQuery.append("group by ac.id_oper) c on a.id_oper = c.id_oper ");
		}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where (nvl(a.amortizacion,0) + nvl(a.extra,0) + nvl(a.interes,0) + nvl(a.iva,0) - nvl(ca.cobro,0) > 0 and a.fecha_fin < sysdate) ");
		stringSqlQuery.append("and a.id_oper = :idOper ");
	}
	
	
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
	}
	
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by o.id_oper, o.numero_contrato, so.descripcion "); 
		stringSqlQuery.append(", nvl(si.c_13120200,0) + nvl(c.capital_no_exigible,0) ");  
		stringSqlQuery.append(", nvl(si.c_13190800,0) + nvl(c.interes_no_exigible,0) ");
		stringSqlQuery.append(", nvl(si.c_14030002,0) + nvl(c.iva_interes_no_exigible,0) ");       
		stringSqlQuery.append(", nvl(si.c_13120100,0) + nvl(c.capital_exigible,0) ");
		stringSqlQuery.append(", nvl(si.c_13190500,0) + nvl(c.interes_exigible,0) ");
		stringSqlQuery.append(", nvl(si.c_14030100,0) + nvl(c.iva_interes_exigible,0) ");       
		stringSqlQuery.append(", nvl(si.c_13533200,0) + nvl(c.capital_vdo_no_exigible,0) ");
		stringSqlQuery.append(", nvl(si.c_13720200,0) + nvl(c.interes_vdo_no_exigible,0) ");
		stringSqlQuery.append(", nvl(si.c_13530300,0) + nvl(c.capital_vdo_exigible,0) ");
		stringSqlQuery.append(", nvl(si.c_13720100,0) + nvl(c.interes_vdo_exigible,0) ");   
		stringSqlQuery.append(", nvl(si.c_14030200,0) + nvl(c.iva_interes_vdo_exigible,0) ");
		
		stringSqlQuery.append(", nvl(si.c_51500001,0) + nvl(c.balance_perdida,0) ");
		stringSqlQuery.append(", nvl(si.c_65000000,0) + nvl(c.balance_ganancia,0) ");
		
		stringSqlQuery.append(", nvl(si.c_61030000,0) + nvl(c.capital_perdida,0) ");
		stringSqlQuery.append(", nvl(si.c_51400000,0) + nvl(c.interes_perdida,0) ");	      
		stringSqlQuery.append(", nvl(si.c_24030804,0) + nvl(c.iva_perdida,0) ");		
		
		stringSqlQuery.append(", nvl(si.c_62010000,0) + nvl(c.provision_especifica,0) ");
		stringSqlQuery.append(", nvl(si.c_26010100,0) + nvl(c.fondo_provision_especifica,0) ");
		
		stringSqlQuery.append(", nvl(si.c_78000305,0) + nvl(c.credito_incobrable_1,0) ");  
		stringSqlQuery.append(", nvl(si.c_78000306,0) + nvl(c.credito_incobrable_2,0) ");
		
	}

	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCuentasContabilidad.class);
	}
	
}
