package finanmadrid.persistencia.filters.proceso.liquidados;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.ext.pojo.SQLProximasLiquidaciones;
import finanmadrid.persistencia.filters.SqlFilter;

public class SQLProximaLiquidacionFilter extends SqlFilter{
	
		
	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
		

	public SQLProximaLiquidacionFilter(Long[] idPropietariosArray, Long[] carterasCIBanco) {
		super();
		this.idPropietariosArray = idPropietariosArray;
		this.carterasCIBanco = carterasCIBanco;
	}


	protected void addEntidad(SQLQuery query) {		
			query.addEntity(SQLProximasLiquidaciones.class);
	}

	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			stringSqlQuery.append(" and o.id_propietario in (:idPropietario) ");
		}	
		
	}
	
	protected void addOptionalParameters(Query query) {
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			
			Long[] propietarios = new Long[0];	
			for (Long id: idPropietariosArray) {
				if(Propietario.CIBANCO.getId().equals(id)) {
					if (carterasCIBanco != null && carterasCIBanco.length > 0){
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, carterasCIBanco);
					} else {
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.CIBANCO.getClavesCatalogo());
					}
				} else {
					propietarios = (Long[]) ArrayUtils.add(propietarios,id);
				}
			}
			query.setParameterList("idPropietario", propietarios);
		}
			
	}

	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	select o.id_oper id_oper, null plan, null Clave_Agente, gt.rfc, Nombre_Cliente, Apellidos_Cliente, dd.calle, dd.colonia, dd.Delegacion_Municipio_Asegurado, ");
		stringSqlQuery.append("	dd.Estado, tt.Telefono_Contacto, null Paquete_Emitido, Numero_Serie, o.poliza Clave_Tepeyac, Marca, Modelo, Clave_Mapfre, anio, to_date(o.fecha_activacion, 'dd/mm/rrrr') Fecha_Inicio_Credito, ");
		stringSqlQuery.append("	pad.fecha_liquida Fecha_Liquidacion, o.numero_contrato, pros.Nombre_Proveedor, pros.Contacto_Proveedor, dpn1.Nombre_Prescriptor, inc.incidencias, ");
		stringSqlQuery.append("	so.descripcion Estatus ");
	
	
	}

	/**
	 * 
	 * 
	 */
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join prospecto_operaciones po  on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("	inner join (select a.id_oper, max(a.fecha_fin) + 1 fecha_liquida ");
		stringSqlQuery.append("	from amortizaciones a ");
		stringSqlQuery.append("	inner join (select a.* ");
		stringSqlQuery.append("	from amortizaciones a ");
		stringSqlQuery.append("	inner join (select a.id_oper, max(a.numero_recibo) - 3 bound_recibo ");
		stringSqlQuery.append("	from amortizaciones a ");
		stringSqlQuery.append("	group by a.id_oper) ab on a.id_oper = ab.id_oper and a.numero_recibo = ab.bound_recibo ");
		stringSqlQuery.append("	inner join (select ca.id_oper, ca.numero_recibo, sum(ca.amortizacion) cobro_amortizacion, sum(ca.interes) cobro_interes, sum(ca.iva) cobro_iva ");
		stringSqlQuery.append("	from cobros_amortizacion ca ");
		stringSqlQuery.append("	group by ca.id_oper, ca.numero_recibo) ca on a.id_oper = ca.id_oper and a.numero_recibo = ca.numero_recibo ");
		stringSqlQuery.append("	and a.amortizacion + a.interes + a.iva - ca.cobro_amortizacion - ca.cobro_interes - ca.cobro_iva <= 0) ab ");
		stringSqlQuery.append("	on ab.id_oper = a.id_oper ");
		stringSqlQuery.append("	group by a.id_oper ");
		stringSqlQuery.append("	having max(a.fecha_fin) < add_months(sysdate, + 2) and max(a.fecha_fin) > add_months(sysdate, + 1)) pad on o.id_oper = pad.id_oper ");
		stringSqlQuery.append("	inner join (select dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno Nombre_Prescriptor, dpn.id_datos_per_nivel ");
		stringSqlQuery.append("	from datos_per_niveles dpn ");
		stringSqlQuery.append("	inner join cat_nivel_1 n1 on dpn.id_nivel_1 = n1.id_nivel_1 ");
		stringSqlQuery.append("	inner join cat_nivel_2 n2 on dpn.id_nivel_2 = n2.id_nivel_2 ");
		stringSqlQuery.append("	inner join cat_nivel_3 n3 on dpn.id_nivel_3 = n3.id_nivel_3 ");
		stringSqlQuery.append("	where dpn.id_nivel_4 is null ");
		stringSqlQuery.append("	and dpn.id_nivel_5 is null ");
		stringSqlQuery.append("	group by dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno, dpn.id_datos_per_nivel) dpn1 on po.id_datos_per_nivel = dpn1.id_datos_per_nivel ");
		stringSqlQuery.append("	inner join cat_status_operacion so on po.cve_Status = so.cve_Status ");
		stringSqlQuery.append("	inner join (select gt.fid_persona, gt.mid_persona, gt.rfc, gt.nombre Nombre_Cliente, gt.paterno || ' ' || gt.materno Apellidos_Cliente, g.id_pros_oper ");
		stringSqlQuery.append("	from (select id_rol, id_pros_oper, id_accesorio, case when tipo_persona = 1 then id_persona else 0 end fid_persona, ");
		stringSqlQuery.append("	case when tipo_persona = 2 then id_persona else 0 end mid_persona ");
		stringSqlQuery.append("	from prospecto  ");
		stringSqlQuery.append("	where tipo_accesorio in (4, 9) and status_activo = 'S' and id_rol in (1)) g ");
		stringSqlQuery.append("	inner join (select id_persona fid_persona, 0 mid_persona, rfc, nombre, paterno, materno ");
		stringSqlQuery.append("	from fisicas f ");
		stringSqlQuery.append("	union select 0, id_persona mid_persona, rfc, razon_social, null, null ");
		stringSqlQuery.append("	from morales m) gt on g.fid_persona = gt.fid_persona and g.mid_persona = gt.mid_persona) gt  ");
		stringSqlQuery.append("	on po.id_pros_oper = gt.id_pros_oper ");
		stringSqlQuery.append("	inner join (select pp.id_pros_oper, d.id_domicilio, d.calle, d.colonia, cc.descripcion  Delegacion_Municipio_Asegurado, ce.descripcion Estado  ");
		stringSqlQuery.append("	from prospecto pp ");
		stringSqlQuery.append("	left join domicilios d on pp.id_accesorio = d.id_domicilio ");
		stringSqlQuery.append("	left join cat_estados ce on d.cve_estado = ce.cve_estado ");
		stringSqlQuery.append("	left join cat_ciudades cc on d.cve_ciudad = cc.cve_ciudad ");
		stringSqlQuery.append("	where pp.tipo_accesorio = 1 and pp.status_activo = 'S' and pp.id_rol = 1) dd on po.id_pros_oper = dd.id_pros_oper ");
		stringSqlQuery.append("	inner join (select ppp.id_pros_oper, max(t.telefono) Telefono_Contacto ");
		stringSqlQuery.append("	from prospecto ppp  ");
		stringSqlQuery.append("	inner join telefonos t on ppp.id_accesorio = t.id_telefono and ppp.tipo_accesorio = 2 ");
		stringSqlQuery.append("	where t.cve_tipo_telefono = 1 ");
		stringSqlQuery.append("	group by ppp.id_pros_oper )tt on po.id_pros_oper = tt.id_pros_oper ");
		stringSqlQuery.append("	inner join (select p.id_pros_oper, v.id_vehiculo, v.serie Numero_Serie, v.anio anio, cm.descripcion  Modelo, cma.descripcion Marca, cm.cve_modelo Clave_Mapfre ");
		stringSqlQuery.append("	from prospecto p ");
		stringSqlQuery.append("	left join vehiculos v on p.id_accesorio = v.id_vehiculo ");
		stringSqlQuery.append("	left join cat_modelos cm on v.cve_modelo = cm.cve_modelo and v.cve_marca = cm.cve_marca and v.anio = cm.anio and v.cve_ramo = cm.cve_ramo ");
		stringSqlQuery.append("	left join cat_marcas cma on v.cve_marca = cma.cve_marca ");
		stringSqlQuery.append("	where p.tipo_accesorio = 14 ");
		stringSqlQuery.append("	and p.status_activo = 'S') vv on po.id_pros_oper = vv.id_pros_oper ");
		stringSqlQuery.append("	inner join (select pros.id_pros_oper, rpp.id_proveedor, cp.nombre Nombre_Proveedor, cp.contacto Contacto_Proveedor ");
		stringSqlQuery.append("	from vw_pros_vehiculo_cotizacion pros ");
		stringSqlQuery.append("	inner join rel_pago_proveedor rpp on pros.id_cotizacion = rpp.id_cotizacion ");
		stringSqlQuery.append("	inner join cat_proveedores cp on rpp.id_proveedor = cp.id_proveedor ");
		stringSqlQuery.append("	inner join residencia_movtos_cotizacion mct on rpp.id_opcion_accesorio = mct.id_opcion_accesorio and rpp.id_cotizacion = mct.id_cotizacion ");
		stringSqlQuery.append("	where rpp.id_opcion_accesorio = 1) pros on po.id_pros_oper = pros.id_pros_oper ");
		stringSqlQuery.append("	inner join (select a.id_oper, sum(case when a.amortizacion + a.extra + a.interes + a.iva - (nvl(cca.cobro_amortizacion_in,0) + ");
		stringSqlQuery.append("	nvl(cca.cobro_interes_in,0) + nvl(cca.cobro_iva_in,0) + nvl(cca.cobro_amortizacion_out,0) + nvl(cca.cobro_interes_out,0) + ");
		stringSqlQuery.append("	nvl(cca.cobro_iva_out, 0)) <= 0 then  ");
		stringSqlQuery.append("	case when nvl(cca.cobro_amortizacion_out,0) + nvl(cca.cobro_interes_out, 0) + nvl(cca.cobro_iva_out, 0) > 0 then 1 ");
		stringSqlQuery.append("	else 0 end ");
		stringSqlQuery.append("	else 0 end) incidencias ");
		stringSqlQuery.append("	from amortizaciones a ");
		stringSqlQuery.append("	left join (select ca.id_oper, ca.numero_recibo, max(dc.id_det_cobro) id_det_cobro, sum(case when c.fecha_cobro < a.fecha_fin + 6 then ca.amortizacion ");
		stringSqlQuery.append("	else 0 end) cobro_amortizacion_in, sum(case when c.fecha_cobro < a.fecha_fin + 6 then ca.interes ");
		stringSqlQuery.append("	else 0 end) cobro_interes_in, sum(case when c.fecha_cobro < a.fecha_fin + 6 then ca.iva ");
		stringSqlQuery.append("	else 0 end) cobro_iva_in, sum(case when c.fecha_cobro >= a.fecha_fin + 6 then ca.amortizacion ");
		stringSqlQuery.append("	else 0 end) cobro_amortizacion_out, sum(case when c.fecha_cobro >= a.fecha_fin + 6 then ca.interes ");
		stringSqlQuery.append("	else 0 end) cobro_interes_out, sum(case when c.fecha_cobro >= a.fecha_fin + 6 then ca.iva ");
		stringSqlQuery.append("	else 0 end) cobro_iva_out ");
		stringSqlQuery.append("	from cobros_amortizacion ca ");
		stringSqlQuery.append("	inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("	inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("	inner join cobros c on c.id_cobro = dc.id_cobro ");
		stringSqlQuery.append("	group by ca.id_oper, ca.numero_recibo) cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("	group by a.id_oper) inc on o.id_oper = inc.id_oper ");
		stringSqlQuery.append("	where (po.cve_status = 9 or (po.cve_status != 9 and po.cve_status not in (19, 8, 58, 21, 25))) ");
//		System.out.println("PROXIMO:"+ stringSqlQuery) ;
		
	}
}