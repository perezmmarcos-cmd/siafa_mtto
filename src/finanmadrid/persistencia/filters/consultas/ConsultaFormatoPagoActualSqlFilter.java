package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;

public class ConsultaFormatoPagoActualSqlFilter extends SqlFilter {

	private Long idProsOper;
	private Long estatusFormatoPago;
	
	public ConsultaFormatoPagoActualSqlFilter(){
		super();
	}
	
	public ConsultaFormatoPagoActualSqlFilter(Long idProsOper, Long estatusFormatoPago){
		super();
		this.idProsOper = idProsOper;
		this.estatusFormatoPago = estatusFormatoPago;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTBitacoraFormatopago.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select fp.id_bitacora_formatopago");
		stringSqlQuery.append("	, fp.contrato");
		stringSqlQuery.append("	, fp.id_pros_oper");
		stringSqlQuery.append("	, fp.cliente");
		stringSqlQuery.append("	, fp.oficina");
		stringSqlQuery.append("	, fp.fecha_inicial");
		stringSqlQuery.append("	, fp.fecha_final");
		stringSqlQuery.append("	, fp.duracion");
		stringSqlQuery.append("	, fp.id_estatus_formatopago");
		stringSqlQuery.append("	, fp.area");
		stringSqlQuery.append("	, fp.id_rechazo");
		stringSqlQuery.append("	, fp.observacion");
		stringSqlQuery.append("	, usu.id_usuario");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from fmatf_t_bitacora_formatopago fp");
		stringSqlQuery.append("	left join cat_usuarios usu on fp.id_usuario = usu.id_usuario");
		stringSqlQuery.append("	where fp.id_pros_oper = :idProsOper and fp.id_estatus_formatopago = :estatusFormatoPago and fp.id_bitacora_formatopago = (");
		stringSqlQuery.append("	select max(fp.id_bitacora_formatopago)");
		stringSqlQuery.append("	from fmatf_t_bitacora_formatopago fp");
		stringSqlQuery.append("	where fp.id_pros_oper = :idProsOper and fp.id_estatus_formatopago = :estatusFormatoPago)");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(idProsOper != null){
			query.setParameter("idProsOper",idProsOper);
		}
		if(estatusFormatoPago != null){
			query.setParameter("estatusFormatoPago",estatusFormatoPago);
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

}
