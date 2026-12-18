/**
 * 
 */
package finanmadrid.persistencia.filters.catalogos.tarifas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.EstatusTarifa;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

/**
 * @author AMARROQUIN
 * @Since 20170926
 *
 */
public class TarifasCotizacionSqlFilter extends SqlFilter {

	
	private Long[] idUsuarios;
	private Long idTipoPersona;
	private Long idTipoAuto; 
	private Long antiguedad;
	private Long idClienteEmpleado;
	private Long cveRamo;
	private Long cveUsoVehiculo;
	
	public TarifasCotizacionSqlFilter(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final Long idEmpleado, final Long cveRamo, final Long cveUsoVehiculo,  Long...  idUsuarios) {
		super();
		this.idTipoPersona = tipoPersona;
		this.idTipoAuto  = tipoAuto;		
		this.antiguedad = antiguedad;
		this.idClienteEmpleado = idEmpleado;
		this.idUsuarios = idUsuarios;
		this.cveRamo = cveRamo;
		this.cveUsoVehiculo = cveUsoVehiculo;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select v.CVE_TARIFA, v.NOMBRE, v.FECHA_INICIO_VIGENCIA, v.FECHA_FIN_VIGENCIA, v.ANTIGUEDAD, v.ID_TIPO_AUTO_TARIFA, v.DESC_TIPO_AUTO_TARIFA, v.ID_TIPO_PERSONA_TARIFA, v.DESC_TIPO_PERSONA_TARIFA, v.ID_VARIANTE, v.DESC_VARIANTE, v.ID_CLIENTE_EMPLEADO, v.DESC_CLIENTE_EMPLEADO, v.ID_ESTATUS_TARIFA, v.DESC_ESTATUS_TARIFA, v.TASA_BASE, v.NUM_COTIZACIONES, tur.cve_ramo, tur.cve_uso_vehiculo ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cat_tarifas t ");
		stringSqlQuery.append("left join vw_tarifas v on t.cve_tarifa = v.cve_tarifa ");
		stringSqlQuery.append("left join rel_tarifa_usuario rtu on t.cve_tarifa = rtu.cve_tarifa ");
		stringSqlQuery.append("left join rel_tarifa_canal rtc on t.cve_tarifa = rtc.cve_tarifa ");
		stringSqlQuery.append("left join datos_per_niveles dpn on rtc.cve_canal = fmatf_f_es_numerico(dpn.canal) ");
		stringSqlQuery.append("left join rel_usuario_nivel run on dpn.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append("left join Fmatf_t_Rel_Tarifa_Uso_Ramo tur on t.cve_tarifa = tur.cve_tarifa ");
		

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where t.id_estatus_tarifa = :estatusTarifa ");
		stringSqlQuery.append("and t.ID_CLIENTE_EMPLEADO = :idClienteEmpleado ");
		
		if (idTipoAuto != null) {
			stringSqlQuery.append("and (t.ID_TIPO_AUTO_TARIFA = :idTipoAuto OR t.ID_TIPO_AUTO_TARIFA =3) ");
			if (idTipoAuto == 2L && antiguedad != null) { 
				stringSqlQuery.append("and t.ANTIGUEDAD <= :antiguedad ");
			} 
		}
		
		if (idTipoPersona != null) {
			stringSqlQuery.append("and t.ID_TIPO_PERSONA_TARIFA = :idTipoPersona ");
		}
		
		if (idUsuarios != null && idUsuarios.length > 0) {
			stringSqlQuery.append("and (rtu.id_usuario in (:idUsuarios) or run.id_usuario in (:idUsuarios)) ");
		}
		
		if (cveRamo != null) {
			stringSqlQuery.append("and tur.cve_ramo = :cveRamo ");
		}
		
		if (cveUsoVehiculo != null) {
			stringSqlQuery.append("and tur.cve_uso_vehiculo = :cveUsoVehiculo ");
		}

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
	
	
	
		
	query.setParameter("estatusTarifa", EstatusTarifa.AUTORIZADA.getId());System.out.println("estatusTar:"+EstatusTarifa.AUTORIZADA.getId());
		
		if (idTipoAuto != null) {
			query.setParameter("idTipoAuto", idTipoAuto);	
			if (idTipoAuto == 2L && antiguedad != null) {
				query.setParameter("antiguedad", antiguedad);System.out.println("antguedad:"+antiguedad);
			}
		}
		
		if (idTipoPersona != null) {
			query.setParameter("idTipoPersona", idTipoPersona);System.out.println("tipoPersona:"+idTipoPersona);
		}
		
		if (idClienteEmpleado != null) {
			query.setParameter("idClienteEmpleado", idClienteEmpleado);System.out.println("idClienteEmp:"+idClienteEmpleado);
		} else {
			query.setParameter("idClienteEmpleado", 1L);System.out.println("idClienteEmp:"+1);
		}
		
		if (idUsuarios != null && idUsuarios.length > 0) {
			query.setParameterList("idUsuarios", idUsuarios);System.out.println("idusuario:"+idUsuarios);
		}

		if(cveRamo != null && cveUsoVehiculo != null){
			query.setParameter("cveRamo", cveRamo);System.out.println("cveRamo:"+ cveRamo);
			query.setParameter("cveUsoVehiculo", cveUsoVehiculo);System.out.println("cveUsoVehiculo:"+cveUsoVehiculo);
		}
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by v.CVE_TARIFA, v.NOMBRE, v.FECHA_INICIO_VIGENCIA, v.FECHA_FIN_VIGENCIA, v.ANTIGUEDAD, v.ID_TIPO_AUTO_TARIFA, v.DESC_TIPO_AUTO_TARIFA, v.ID_TIPO_PERSONA_TARIFA, v.DESC_TIPO_PERSONA_TARIFA, v.ID_VARIANTE, v.DESC_VARIANTE, v.ID_CLIENTE_EMPLEADO, v.DESC_CLIENTE_EMPLEADO, v.ID_ESTATUS_TARIFA, v.DESC_ESTATUS_TARIFA, v.TASA_BASE, v.NUM_COTIZACIONES, tur.cve_ramo, tur.cve_uso_vehiculo ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwTarifas.class);

	}

}
