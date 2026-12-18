package finanmadrid.persistencia.filters.contabilidad;
import org.apache.struts.util.MessageResources;

import finanmadrid.persistencia.filters.SqlFilterProperties;

public class SelectLayoutContableSql extends SqlFilterProperties {

	public SelectLayoutContableSql(Class<?> entity, MessageResources sqlProperty, String message) 
	{
		super(entity, sqlProperty, message);
	}
		
	//private VwLayoutContables vwLayoutContables;
	//private String [] range;
/*
	@Override
	protected void addOptionalParameters(Query query) {}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) 
	{
		boolean existeRestriccion=false;
		stringSqlQuery.append("select distinct cn.id_contable, cn.id_cuenta, substr(pc.periodo, 1, 4)||'0'||substr(pc.periodo, -2) periodo, ");
			stringSqlQuery.append("to_char(co.fecha_contable, 'rrrrMMDD') Fecha, cn.importe, cn.naturaleza, 'TES' tipo_asiento, ");
			stringSqlQuery.append("o.id_oper||nvl(to_char(cn.numero_recibo), '') referencia, case cn.reverso when 2 then 'REV. '||t.descripcion else t.descripcion end descripcion, ");
			stringSqlQuery.append("to_char(to_number(o.numero_contrato)) numero_contrato, nvl(n1.centro_costos, '999999999') centro_costos, nvl(un.ID_USUARIO,'00000') Agente, ");
			stringSqlQuery.append("trim(nvl(pr.prov_rfc, 'RFC')) Proveedores, co.fecha_contable, co.fecha_contable fecha_creacion, pc.id_periodo, nvl(c.id_banco, 0) id_banco, ");
			stringSqlQuery.append("t.id_transaccion, case when cn.id_contabilidad in( ");
				stringSqlQuery.append("select ac1.id_contabilidad ");
				stringSqlQuery.append("from asientos_contables ac1 ");
				stringSqlQuery.append("where ac1.id_transaccion in(403, 422)) then 12 else t.id_proceso end id_proceso, c.id_tipo_cobro, o.numero_contrato num_cto_completo, ");
			stringSqlQuery.append("null conciliado, 0 aud_usuario ");
		stringSqlQuery.append("from asientos_contables cn ");
		stringSqlQuery.append("inner join contabilidad co on cn.id_contabilidad = co.id_contabilidad ");
		stringSqlQuery.append("inner join cat_periodos_contables pc on co.id_periodo = pc.id_periodo ");
		stringSqlQuery.append("left outer join det_cobros dc on cn.referencia = dc.id_det_cobro ");
		stringSqlQuery.append("left outer join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("inner join cat_transacciones t on cn.id_transaccion = t.id_transaccion ");
		stringSqlQuery.append("inner join cat_procesos p on t.id_proceso = p.id_proceso ");
		stringSqlQuery.append("inner join operaciones o on cn.id_oper = o.id_oper ");
		stringSqlQuery.append("inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join datos_per_niveles dpn on po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join cat_nivel_1 n1 on dpn.id_nivel_1 = n1.id_nivel_1 ");
		stringSqlQuery.append("left outer join REL_USUARIO_NIVEL un on un.ID_DATOS_PER_NIVEL=dpn.ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append("left outer join vw_pros_vehiculo_cotizacion pvc on o.id_pros_oper = pvc.id_pros_oper ");
		stringSqlQuery.append("left outer join rel_pago_proveedor rpp on pvc.id_cotizacion = rpp.id_cotizacion and rpp.id_opcion_accesorio = 1 ");
		stringSqlQuery.append("left outer join cat_proveedores pr on rpp.id_proveedor = pr.id_proveedor ");
	
		stringSqlQuery.append("where ");
		if (vwLayoutContables.getNumCtoCompleto()!= null) 
		{
			existeRestriccion=true;
			stringSqlQuery.append(" o.numero_contrato like '%"+vwLayoutContables.getNumCtoCompleto()+"%'");
		
		}			
		if (vwLayoutContables.getIdProceso() != null) 
		{
			if(existeRestriccion)
			{
				stringSqlQuery.append(" and ");
			}else{
				existeRestriccion=true;
			}
				stringSqlQuery.append(" t.id_proceso ="+vwLayoutContables.getIdProceso());
		}
		if(range != null)
		{
			if(existeRestriccion)
			{
				stringSqlQuery.append(" and ");
			}else{
				existeRestriccion=true;
			}
			if (range[0] != null) 
			{
				stringSqlQuery.append(" co.fecha_contable>= to_date('"+range[0]+"','dd/MM/rrrr') ");
				
			}
			if (range[1] != null) 
			{
				if (range[0] != null)
				{
					stringSqlQuery.append(" and ");
				}
				stringSqlQuery.append(" co.fecha_contable<= to_date('"+range[1]+"','dd/MM/rrrr') ");
				
			}			
		}
		
		if (vwLayoutContables.getIdBanco() != null) 
		{
			if(existeRestriccion)
			{
				stringSqlQuery.append(" and ");
			}else{
				existeRestriccion=true;
			}
			stringSqlQuery.append(" c.id_banco= "+vwLayoutContables.getIdBanco());
			
		}
		if (vwLayoutContables.getIdTransaccion() != null) 
		{
			if(existeRestriccion)
			{
				stringSqlQuery.append(" and ");
			}else{
				existeRestriccion=true;
			}
			stringSqlQuery.append(" t.id_transaccion= "+vwLayoutContables.getIdTransaccion());			
		}
		
		if(vwLayoutContables.getIdTipoCobro()!=null)
		{
			if(existeRestriccion)
			{
				stringSqlQuery.append(" and ");
			}else{
				existeRestriccion=true;
			}
			stringSqlQuery.append(" c.id_tipo_cobro= "+vwLayoutContables.getIdTipoCobro());										
		}
	}*/
}
