package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;

public class ConsultaFormatoPagoListaRechazosSqlFilter extends SqlFilter {

	private Long idProsOper;
	
	public ConsultaFormatoPagoListaRechazosSqlFilter(){
		super();
	}
	
	public ConsultaFormatoPagoListaRechazosSqlFilter(Long idProsOper){
		super();
		this.idProsOper = idProsOper;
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
		stringSqlQuery.append("	, null id_usuario");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from fmatf_t_bitacora_formatopago fp ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	where fp.id_rechazo is not null and fp.id_pros_oper = :idProsOper");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(idProsOper != null){
			query.setParameter("idProsOper",idProsOper);
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
