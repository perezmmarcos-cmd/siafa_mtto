package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlPolizaSeguro;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class PolizaSeguroAutoOriginacionSqlFilter extends SqlFilter {
	
	private Long idOper;
	
	public PolizaSeguroAutoOriginacionSqlFilter(Long idOper) {
		this.idOper = idOper;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("select op.id_oper "); 
		stringSqlQuery.append(", op.poliza poliza "); 
		stringSqlQuery.append(", 'AUTO' tipo_seguro "); 
		stringSqlQuery.append(", case when op.fecha_vencimiento_poliza > trunc(sysdate) then 'ACTIVO' else 'VENCIDO' end estatus "); 
		stringSqlQuery.append(", op.fecha_vencimiento_poliza fecha_fin_vigencia "); 
		stringSqlQuery.append(", op.fecha_activacion fecha_inicio_vigencia "); 
		stringSqlQuery.append(", decode(vpaf.otros_gastos,0,'INTERNO','EXTERNO') origen "); 
		stringSqlQuery.append(", ctb.descripcion broker "); 
		stringSqlQuery.append(", nvl(ca.descripcion,'MAPFRE') aseguradora "); 
		stringSqlQuery.append(", tf.descripcion tipo_financiamiento "); 
		stringSqlQuery.append(", decode(vpaf.seguro_auto,0,decode(vpaf.otros_gastos,0,decode(po.seguro_gratis,'SEGURO_GRATIS','GRATIS','CONTADO'),'FINANCIADO'),'FINANCIADO') forma_liquidacion ");
		stringSqlQuery.append(", nvl(i.monto,0) importe ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op "); 
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper  "); 
		stringSqlQuery.append("left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion "); 
		stringSqlQuery.append("left join Fmatf_T_Cat_Tipo_Broker ctb on po.id_tipo_broker = ctb.id_tipo_broker "); 
		stringSqlQuery.append("left join FMATF_T_TIPO_FINANCIAMIENTO tf on po.ID_TIPO_FINANCIAMIENTO = tf.ID_TIPO_FINANCIAMIENTO "); 
		stringSqlQuery.append("left join vw_pros_accesorios_financiados vpaf on op.id_pros_oper = vpaf.id_pros_oper  "); 
		stringSqlQuery.append("left join FMATF_T_CAT_ASEGURADORAS ca on op.id_aseguradora = ca.id_aseguradora ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("		select vc.id_pros_oper, sum(rmc.monto) monto  "); 
		stringSqlQuery.append("		from vw_pros_vehiculo_cotizacion vc "); 
		stringSqlQuery.append("		left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion "); 
		stringSqlQuery.append("		where rmc.id_opcion_accesorio in (3,8) "); 
		stringSqlQuery.append("		group by vc.id_pros_oper ");
		stringSqlQuery.append(") i on op.id_pros_oper = i.id_pros_oper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		if (idOper !=  null) {
			stringSqlQuery.append(aux + " op.id_oper = :idOper ");
			aux = "and ";
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper !=  null) {
			query.setParameter("idOper", idOper);	
		}		
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPolizaSeguro.class);
		
	}
	
}
