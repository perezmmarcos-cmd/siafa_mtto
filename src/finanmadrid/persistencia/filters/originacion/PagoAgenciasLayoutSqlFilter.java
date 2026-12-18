package finanmadrid.persistencia.filters.originacion;

import java.util.Arrays;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 * Regresa vehiculos y accesorios a pagar
 * 
 * 
 * @author AMARROQUIN
 * @since 20190327
 *
 */
public class PagoAgenciasLayoutSqlFilter extends SqlFilter {

	private String origen;
	private Long[] idProsOperArray;
	private String localizadorIndividual;
	
	public PagoAgenciasLayoutSqlFilter(String origen, Long... idProsOperArray) {
		super();
		this.origen = origen;
		this.idProsOperArray = idProsOperArray;
	}
	
	public PagoAgenciasLayoutSqlFilter(String origen, Long[] idProsOperArray, String localizadorIndividual) {
		super();
		this.origen = origen;
		this.idProsOperArray = idProsOperArray;
		this.localizadorIndividual = localizadorIndividual;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select o.Id_Oper "); 
		stringSqlQuery.append(", pr.num_cuenta "); 
		stringSqlQuery.append(", pr.nombre proveedor "); 
		stringSqlQuery.append(", mc.monto monto "); 
		stringSqlQuery.append(", o.numero_contrato "); 
		stringSqlQuery.append(", pr.id_proveedor "); 
		stringSqlQuery.append(", pr.id_banco "); 
		stringSqlQuery.append(", o.poliza "); 
		stringSqlQuery.append(", oac.id_accesorio_financiado "); 
		stringSqlQuery.append(", o.fecha_firma "); 
		stringSqlQuery.append(", o.fecha_activacion "); 
		stringSqlQuery.append(", vcot.importe_prestamo monto_financiado "); 
		stringSqlQuery.append(", c.plazo "); 
		stringSqlQuery.append(", case when vcp.TP = 1 THEN vcp.id_persona else null end fid_persona "); 
		stringSqlQuery.append(", case when vcp.TP = 2 THEN vcp.id_persona else null end mid_persona "); 
		stringSqlQuery.append(", case when cb.cve_banco is not null then case when cb.cve_banco = '012' then 'Banco' else 'Interbancario' end END Destino "); 
		stringSqlQuery.append(", pr.prov_rfc ");	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones o "); 
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vvc on o.id_pros_oper = vvc.id_pros_oper "); 
		stringSqlQuery.append("inner join rel_pago_proveedor rpp on rpp.id_cotizacion = vvc.id_cotizacion  "); 
		stringSqlQuery.append("left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("left join vw_clientes_prospecto vcp on o.id_pros_oper  = vcp.id_pros_oper "); 
		stringSqlQuery.append("left join cotizaciones c on c.id_cotizacion = vvc.id_cotizacion   "); 
		stringSqlQuery.append("left join cat_proveedores pr on rpp.id_proveedor = pr.id_proveedor  "); 
		stringSqlQuery.append("left join cat_bancos cb on pr.id_banco = cb.id_banco  "); 
		stringSqlQuery.append("left join residencia_movtos_cotizacion mc on mc.id_cotizacion = vvc.id_cotizacion and mc.id_opcion_accesorio = rpp.id_opcion_accesorio    "); 
		stringSqlQuery.append("left join cat_opciones_accesorios oac on rpp.id_opcion_accesorio = oac.id_opcion_accesorio  "); 
		stringSqlQuery.append("left join vw_cotizaciones vcot on vvc.id_cotizacion = vcot.id_cotizacion ");
		stringSqlQuery.append("where po.cve_status IN (11) "); 
		
		if("ACTIVO".equals(localizadorIndividual)) {
			stringSqlQuery.append("and oac.id_accesorio_financiado in (1, 6, 7 ) "); 
		}else {
			stringSqlQuery.append("and oac.id_accesorio_financiado in (1, 5, 6, 7 ) ");
		}
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if("BBVA".equals(origen)){
			stringSqlQuery.append(" and cb.cve_banco = '012' ");
		} else if("INTER".equals(origen)){
			stringSqlQuery.append(" and cb.cve_banco <> '012' ");
		}else {
			stringSqlQuery.append(" and cb.cve_banco <> '143' ");
		}
		
		if (idProsOperArray != null && idProsOperArray.length > 0) {
			stringSqlQuery.append(" and o.id_pros_oper in (:idProsOperArray) ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idProsOperArray != null && idProsOperArray.length > 0) {
			query.setParameterList("idProsOperArray", Arrays.asList(idProsOperArray));
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by o.id_oper, pr.num_cuenta ");
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwLayoutPagosProv.class);
	}

}