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
public class PolizaSeguroUltimaSqlFilter extends SqlFilter {
	
	private Long idOper;
//	private Long idTipoSeguro;
	
	public PolizaSeguroUltimaSqlFilter(Long idOper) {
		this.idOper = idOper;
	}
	
//	public PolizaSeguroUltimaSqlFilter(Long idOper, Long idTipoSeguro) {
//		super();
//		this.idOper = idOper;
//		this.idTipoSeguro = idTipoSeguro;
//	}



	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("select op.id_oper "); 
		stringSqlQuery.append(", nvl(s.poliza, op.poliza) poliza "); 
		stringSqlQuery.append(", nvl(s.tipo_poliza, 'AUTO') tipo_seguro "); 
		stringSqlQuery.append(", nvl(s.estatus, case when op.fecha_vencimiento_poliza > trunc(sysdate) then 'ACTIVO' else 'VENCIDO' end) estatus "); 
		stringSqlQuery.append(", nvl(s.fecha_fin_vigencia, op.fecha_vencimiento_poliza) fecha_fin_vigencia "); 
		stringSqlQuery.append(", nvl(s.fecha_inicio_vigencia, op.fecha_activacion) fecha_inicio_vigencia "); 
		stringSqlQuery.append(", nvl(s.origen, decode(vpaf.otros_gastos,0,'INTERNO','EXTERNO')) origen "); 
		stringSqlQuery.append(", nvl(s.broker, ctb.descripcion) broker "); 
		stringSqlQuery.append(", nvl(nvl(s.aseguradora, ca.descripcion),'MAPFRE') aseguradora "); 
		stringSqlQuery.append(", nvl(s.tipo_financiamiento, tf.descripcion) tipo_financiamiento "); 
		stringSqlQuery.append(", nvl(s.forma_liquidacion, decode(vpaf.seguro_auto,0,decode(vpaf.otros_gastos,0,decode(po.seguro_gratis,'SEGURO_GRATIS','GRATIS','CONTADO'),'FINANCIADO'),'FINANCIADO')) forma_liquidacion "); 
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op "); 
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper  "); 
		stringSqlQuery.append("left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion "); 
		stringSqlQuery.append("left join Fmatf_T_Cat_Tipo_Broker ctb on po.id_tipo_broker = ctb.id_tipo_broker "); 
		stringSqlQuery.append("left join FMATF_T_TIPO_FINANCIAMIENTO tf on po.ID_TIPO_FINANCIAMIENTO = tf.ID_TIPO_FINANCIAMIENTO "); 
		stringSqlQuery.append("left join  vw_pros_accesorios_financiados vpaf on op.id_pros_oper = vpaf.id_pros_oper  "); 
		stringSqlQuery.append("left join FMATF_T_CAT_ASEGURADORAS ca on op.id_aseguradora = ca.id_aseguradora ");
		stringSqlQuery.append("left join ( "); 
		stringSqlQuery.append("        select seg.id_oper         "); 
		stringSqlQuery.append("        , min(seg.poliza) keep (dense_rank last order by seg.fecha_fin_vigencia) poliza "); 
		stringSqlQuery.append("        , min(seg.tipo_poliza) keep (dense_rank last order by seg.fecha_fin_vigencia) tipo_poliza "); 
		stringSqlQuery.append("        , min(seg.estatus) keep (dense_rank last order by seg.fecha_fin_vigencia) estatus "); 
		stringSqlQuery.append("        , min(seg.fecha_inicio_vigencia) keep (dense_rank last order by seg.fecha_fin_vigencia) fecha_inicio_vigencia "); 
		stringSqlQuery.append("        , min(seg.fecha_fin_vigencia) keep (dense_rank last order by seg.fecha_fin_vigencia) fecha_fin_vigencia "); 
		stringSqlQuery.append("        , min(seg.origen) keep (dense_rank last order by seg.fecha_fin_vigencia) origen "); 
		stringSqlQuery.append("        , min(seg.broker) keep (dense_rank last order by seg.fecha_fin_vigencia) broker "); 
		stringSqlQuery.append("        , min(seg.aseguradora) keep (dense_rank last order by seg.fecha_fin_vigencia) aseguradora "); 
		stringSqlQuery.append("        , min(seg.tipo_financiamiento) keep (dense_rank last order by seg.fecha_fin_vigencia) tipo_financiamiento "); 
		stringSqlQuery.append("        , min(seg.forma_liquidacion) keep (dense_rank last order by seg.fecha_fin_vigencia) forma_liquidacion "); 
		stringSqlQuery.append("        from ( "); 
		stringSqlQuery.append("                select ps.id_oper "); 
		stringSqlQuery.append("                 , ps.poliza poliza "); 
		stringSqlQuery.append("                 , cts.descripcion tipo_poliza "); 
		stringSqlQuery.append("                 , cep.descripcion estatus "); 
		stringSqlQuery.append("                 , cs.fecha_inicio_vigencia "); 
		stringSqlQuery.append("                 , cs.fecha_fin_vigencia  "); 
		stringSqlQuery.append("                 , cos.descripcion origen "); 
		stringSqlQuery.append("                 , ctb.descripcion broker "); 
		stringSqlQuery.append("                 , ca.descripcion aseguradora "); 
		stringSqlQuery.append("                 , tf.descripcion tipo_financiamiento "); 
		stringSqlQuery.append("                 , cfl.descripcion forma_liquidacion "); 
		stringSqlQuery.append("                from fmatf_t_poliza_seguros ps "); 
		stringSqlQuery.append("                left join FMATF_T_CAT_ESTATUS_POLIZA cep on ps.id_estatus_poliza = cep.id_estatus_poliza "); 
		stringSqlQuery.append("                left join fmatf_t_cotizacion_seguro cs on ps.id_cotizacion_seguro = cs.id_cotizacion_seguro "); 
		stringSqlQuery.append("                left join FMATF_T_CAT_TIPO_SEGURO cts on cs.ID_TIPO_SEGURO = cts.ID_TIPO_SEGURO "); 
		stringSqlQuery.append("                left join Fmatf_T_Cat_Origen_Seguro cos on cs.id_origen_seguro = cos.id_origen_seguro "); 
		stringSqlQuery.append("                left join Fmatf_T_Cat_Tipo_Broker ctb on cs.id_tipo_broker = ctb.id_tipo_broker "); 
		stringSqlQuery.append("                left join FMATF_T_CAT_ASEGURADORAS ca on cs.id_aseguradora = ca.id_aseguradora "); 
		stringSqlQuery.append("                left join FMATF_T_TIPO_FINANCIAMIENTO tf on cs.ID_TIPO_FINANCIAMIENTO = tf.ID_TIPO_FINANCIAMIENTO "); 
		stringSqlQuery.append("                left join CAT_FORMA_LIQUIDACION cfl on  cs.ID_FORMA_LIQUIDACION = cfl.ID_FORMA_LIQUIDACION ");
		stringSqlQuery.append("                where ps.id_Tipo_Seguro = 1 ");
		stringSqlQuery.append("                union all "); 
		stringSqlQuery.append("                select op.id_oper "); 
		stringSqlQuery.append("                , op.poliza "); 
		stringSqlQuery.append("                , 'AUTO' tipo "); 
		stringSqlQuery.append("                , case when sg.fecha_final_seguro <= trunc(sysdate) then 'ACTIVO' else 'VENCIDO' end estatus "); 
		stringSqlQuery.append("                , sg.fecha_inicio_seguro "); 
		stringSqlQuery.append("                , sg.fecha_final_seguro "); 
		stringSqlQuery.append("                , 'EXTERNO' origen "); 
		stringSqlQuery.append("                , 'SIN BROKER' "); 
		stringSqlQuery.append("                , ca.descripcion aseguradora "); 
		stringSqlQuery.append("                , 'ANUAL' tipo_financiamiento "); 
		stringSqlQuery.append("                , 'GRATIS 'forma_liquidacion         "); 
		stringSqlQuery.append("                from FMATF_T_SEGUROS_GRATIS sg "); 
		stringSqlQuery.append("                inner join operaciones op on sg.id_pros_oper = op.id_pros_oper "); 
		stringSqlQuery.append("                left join FMATF_T_CAT_ASEGURADORAS ca on op.id_aseguradora = ca.id_aseguradora "); 
		stringSqlQuery.append("                where sg.es_seguro_gratis = 1 "); 
		stringSqlQuery.append("        ) seg "); 
		stringSqlQuery.append("        group by seg.id_oper "); 
		stringSqlQuery.append(") s on op.id_oper = s.id_oper "); 
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		if (idOper !=  null) {
			stringSqlQuery.append(aux + " op.id_oper = :idOper ");
			aux = "and ";
		}
		
//		if (idTipoSeguro !=  null) {
//			stringSqlQuery.append(aux + " seg.id_Tipo_Seguro = :idTipoSeguro ");
//	
//		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper !=  null) {
			query.setParameter("idOper", idOper);	
		}
		
//		if (idTipoSeguro !=  null) {
//			query.setParameter("idTipoSeguro", idTipoSeguro);	
//		}
		
	}



	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
//		stringSqlQuery.append("group by seg.id_oper "); 
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPolizaSeguro.class);
		
	}
	
}
