package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosProspectoVehiculo;

public class DatosProspectoVehiculoSqlFilter  extends SqlFilter{
	
	private Long idProsOper; 
	
	public DatosProspectoVehiculoSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.ID_PROS_OPER  ");
		stringSqlQuery.append(" , vw.nombre||' '||vw.paterno||' '||vw.materno as nombre  ");
		stringSqlQuery.append(" , vw.rfc as RFC ");
		stringSqlQuery.append(" , vw.tp as tipo_persona ");
		stringSqlQuery.append(" , c.plazo ");
		stringSqlQuery.append(" , c.valor_vehiculo ");
		stringSqlQuery.append(" , c.enganche ");
		stringSqlQuery.append(" , c.mensualidad ");
		stringSqlQuery.append(" , ve.serie ");
		stringSqlQuery.append(" , ve.num_motor ");
		stringSqlQuery.append(" , ve.anio ");
		stringSqlQuery.append(" , cam.descripcion as marca ");
		stringSqlQuery.append(" , camo.descripcion as modelo ");
		stringSqlQuery.append(" , cati.descripcion as tipo_vehiculo ");
		stringSqlQuery.append(" , pres.nombre || decode(pres.paterno,null,'',' ' ||pres.paterno) || decode(pres.materno,null,'',' ' ||pres.materno) prescriptor ");
		stringSqlQuery.append(" , cp.nombre proveedor ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from vw_clientes_prospecto vw ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on vw.ID_PROS_OPER = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" left join vehiculos ve on vpvc.id_vehiculo = ve.id_vehiculo ");
		stringSqlQuery.append(" left join cat_modelos camo on ve.cve_modelo = camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio ");
		stringSqlQuery.append(" left join cat_marcas cam on ve.cve_marca = cam.cve_marca ");
		stringSqlQuery.append(" left join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo ");
		stringSqlQuery.append(" left join prospecto_operaciones po on vw.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" left join datos_per_niveles pres on po.id_datos_per_nivel = pres.id_datos_per_nivel ");
		stringSqlQuery.append(" left join vw_prospecto_proveedor vpp on vw.id_pros_oper = vpp.id_pros_oper and vpp.id_opcion_accesorio = 1 ");
		stringSqlQuery.append(" left join cat_proveedores cp on vpp.id_proveedor = cp.id_proveedor ");
		
		
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where vw.ID_PROS_OPER = :idProsOper ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosProspectoVehiculo.class);
		
	}
	
}
