package finanmadrid.persistencia.filters.proceso.liquidados;

import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptLiquidadosMes;

public class ReporteContratosLiquidadosFilter  extends SqlFilter{
	
	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
	private  String periodo;	
	
	public ReporteContratosLiquidadosFilter(Long[] idPropietariosArray, Long[] carterasCIBanco, String periodo) {
		super();
		this.idPropietariosArray = idPropietariosArray;
		this.carterasCIBanco = carterasCIBanco;
		this.periodo = periodo;
	}

	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select o.id_oper, o.id_pros_oper, o.numero_contrato, so.descripcion, al.saldo_amortizacion, dc.fecha_aplicacion fecha_liquidacion   "); 
		
	
	}

	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones o  "); 
		stringSqlQuery.append("inner join (  "); 
		stringSqlQuery.append("    select a.id_oper, a.amortizacion + a.extra - ca.cobro_amortizacion saldo_amortizacion, ca.id_det_cobro  "); 
		stringSqlQuery.append("    from amortizaciones a  "); 
		stringSqlQuery.append("    inner join (  "); 
		stringSqlQuery.append("        select id_oper, max(numero_Recibo) numero_Recibo  "); 
		stringSqlQuery.append("        from amortizaciones a  "); 
		stringSqlQuery.append("        group by id_oper  "); 
		stringSqlQuery.append("    )la on la.id_oper = a.id_oper and la.numero_recibo = a.numero_recibo  "); 
		stringSqlQuery.append("    left join (  "); 
		stringSqlQuery.append("        select id_oper, numero_recibo, sum(amortizacion) cobro_amortizacion, max(id_det_cobro) id_det_cobro  "); 
		stringSqlQuery.append("        from cobros_amortizacion ca  "); 
		stringSqlQuery.append("        group by id_oper, numero_recibo  "); 
		stringSqlQuery.append("    )ca on a.id_oper = ca.id_oper and a.numero_recibo = ca.numero_recibo  "); 
		stringSqlQuery.append(")al on al.id_oper = o.id_oper "); 
		stringSqlQuery.append("left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper  "); 
		stringSqlQuery.append("left join cat_status_operacion so on po.cve_Status = so.cve_Status   "); 
		stringSqlQuery.append("left join det_cobros dc on al.id_det_cobro = dc.id_det_cobro  "); 
		
	}
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where po.cve_Status IN(9,18)  "); 
		stringSqlQuery.append("and al.saldo_amortizacion <= 0.01 "); 
		
		if (StringUtils.isNotBlank(periodo)) {
			stringSqlQuery.append("and to_char(dc.fecha_aplicacion, 'rrrrmm') = :periodo ");	
		}
		 
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			stringSqlQuery.append("and o.id_propietario in (:idPropietario) ");
		}
		
	}
	
	protected void addOptionalParameters(Query query) {
		
		if (StringUtils.isNotBlank(periodo)) {
			query.setParameter("periodo", periodo);
		}
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			if(idPropietariosArray.length > 1){
				
				query.setParameterList("idPropietario", idPropietariosArray);
				
			}else{
				
				Long[] propietarios = new Long[0];	
				for (Long id: idPropietariosArray) {
					if(Propietario.CIBANCO.getId().equals(id)) {
						if (carterasCIBanco != null && carterasCIBanco.length > 0){
							propietarios = (Long[]) ArrayUtils.addAll(propietarios, carterasCIBanco);
						} else {
							propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.CIBANCO.getClavesCatalogo());
						}
					}
					/*else if (Propietario.TODOS.getId().equals(id)) {
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.TODOS.getClavesCatalogo());
					}*/
					else {
						propietarios = (Long[]) ArrayUtils.add(propietarios,id);
					}
				}
				query.setParameterList("idPropietario", propietarios);
				
			}
			
		}
	}
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	protected void addEntidad(SQLQuery query) {		
		query.addEntity(RptLiquidadosMes.class);
	}

}
