package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlPoliza;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class PolizaXSolicitudSqlFilter extends SqlFilter {
	
	private Long idProsOper;
	private Long idTipoSeguro;
	
	public PolizaXSolicitudSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	public PolizaXSolicitudSqlFilter(Long idOper, Long idTipoSeguro) {
		this.idProsOper = idOper;
		this.idTipoSeguro = idTipoSeguro;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", cs.id_cotizacion_seguro ");
		stringSqlQuery.append(", cs.id_tipo_broker ");
		stringSqlQuery.append(", cs.id_tipo_seguro ");
		stringSqlQuery.append(", cs.id_aseguradora ");
		stringSqlQuery.append(", case when cs.id_tipo_seguro = 1 then op.poliza else rp.ref_poliza end poliza ");
		stringSqlQuery.append(", case when cs.id_tipo_seguro = 1 then po.url_emision_poliza_auto else po.url_emision_poliza_vida end url_emision ");
		stringSqlQuery.append(", op.fecha_firma fecha_inicio_vig ");
		stringSqlQuery.append(", case when cs.id_tipo_seguro = 1 then nvl(op.fecha_vencimiento_poliza,add_months(op.fecha_firma, c.plazo)) else add_months(op.fecha_firma, c.plazo) end fecha_fin_vig ");
		stringSqlQuery.append(", null fecha_aplicacion ");
		stringSqlQuery.append(", null folio_cancelacion_poliza ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vc on op.id_pros_oper = vc.id_pros_oper ");
		stringSqlQuery.append("inner join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("inner join prospecto p on op.id_pros_oper = p.id_pros_oper and p.tipo_accesorio in (25,26) and p.status_activo = 'S' ");
		//stringSqlQuery.append("inner join FMATF_T_REL_AFINAN_CSEGUROS afcs on c.id_cotizacion = afcs.id_cotizacion ");
		stringSqlQuery.append("inner join FMATF_T_COTIZACION_SEGURO cs on p.id_accesorio = cs.id_cotizacion_seguro ");
		stringSqlQuery.append("left join FMATF_T_REF_POLIZAS rp on vc.id_cotizacion = rp.id_cotizacion and rp.id_accesorio_financiado = 2 ");
			
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("where po.id_pros_oper = :idOper ");
		
		if(idTipoSeguro != null) {
			stringSqlQuery.append(" and  cs.id_tipo_seguro = :idTipoSeguro");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idProsOper);
		if(idTipoSeguro != null) {
			query.setParameter("idTipoSeguro", idTipoSeguro);
		}
	}



	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPoliza.class);
		
	}
	
}
