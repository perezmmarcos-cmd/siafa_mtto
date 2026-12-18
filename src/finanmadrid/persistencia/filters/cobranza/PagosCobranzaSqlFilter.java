package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlGestionesAutomaticas;

/**
 * 
 * @author amarroqu
 *
 */
public class PagosCobranzaSqlFilter  extends SqlFilter {

	private Long idOper;
	
	public PagosCobranzaSqlFilter(Long idOper) {
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select dtc.id_det_cobro id ");
		stringSqlQuery.append(", o.id_oper ");
		stringSqlQuery.append(", c.usuario ");
		stringSqlQuery.append(", dtc.fecha_aplicacion fecha_gestion ");
		stringSqlQuery.append(", ctac.descripcion accion ");
		stringSqlQuery.append(", TO_CHAR(dtc.imp_cobro,'$999,999.99') respuesta ");
		stringSqlQuery.append(", case when dtc.fecha_aplicacion is null then 'Pendiente' else ");
		stringSqlQuery.append("case when dtc.id_tipo_aplicacion_cobro = 13 then 'Reverso' else ");
		stringSqlQuery.append("case when nvl(ec.vencido,0) = 0 then 'Pago corriente' else 'Pago parcial' end end end seguimiento "); 
		stringSqlQuery.append(",null observacion ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_historico_cartera hc ");
		stringSqlQuery.append("inner join detalle_Cartera dc on hc.activa ='S' and dc.id_cobranza = hc.id_cobranza "); 
		stringSqlQuery.append("inner join operaciones o on o.id_oper = dc.id_oper ");
		stringSqlQuery.append("inner join det_cobros dtc on dtc.referencia = o.referencia_unica and trunc(dtc.fecha_Aplicacion) >= trunc(hc.fecha_Entrada) "); 
		stringSqlQuery.append("left outer join cat_tipo_aplicacion_cobro ctac on dtc.id_tipo_aplicacion_cobro = ctac.id_tipo_aplicacion_cobro ");
		stringSqlQuery.append("inner join CAT_USUARIOS c on  c.ID_USUARIO = dtc.AUD_USUARIO "); 
		stringSqlQuery.append("left join( ");
			stringSqlQuery.append("select ec.id_det_Cobro, sum(nvl(ec.saldo_cap_vencido,0)) vencido "); 
			stringSqlQuery.append("from Fmatf_T_Estado_Cuenta ec "); 
			stringSqlQuery.append("group by ec.id_det_Cobro ");
		stringSqlQuery.append(")ec on ec.id_det_cobro = dtc.id_det_cobro ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where o.id_oper = :idOper ");
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlGestionesAutomaticas.class);
		
	}

	

}