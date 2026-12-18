package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacionCotizacion;

public class DatosOperacionCotizacionSqlFilter  extends SqlFilter{
		private Long idProsOper;
		
	public DatosOperacionCotizacionSqlFilter(Long idProsOper) {
			super();
			this.idProsOper = idProsOper;
		}

	public DatosOperacionCotizacionSqlFilter() {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosOperacionCotizacion.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.id_pros_oper ");
		stringSqlQuery.append(" ,co.plazo       as plazo_inicial ");
		stringSqlQuery.append(" ,co.valor_vehiculo ");
		stringSqlQuery.append(" ,co.mensualidad as mensualidad_inicial ");
		stringSqlQuery.append(" ,co.num_cuenta ");
		stringSqlQuery.append(" ,catb.descripcion  banco ");
		stringSqlQuery.append(" ,cati.valor        iva ");
		stringSqlQuery.append(" ,co.cve_tipo_cuenta ");
		stringSqlQuery.append(" ,co.id_cotizacion ");
		stringSqlQuery.append(" ,ta.tasa_base      tasa ");
		stringSqlQuery.append(" ,cata.nombre       nombre_tarifa ");
		stringSqlQuery.append(" ,co.num_cuenta     cuenta ");
		stringSqlQuery.append(" ,catp.nombre       proveedor ");
		stringSqlQuery.append(" ,nvl(dat.nombre,'')||' '||nvl(dat.paterno,'')||' '||nvl(dat.materno,'') prescriptor ");
		stringSqlQuery.append(" ,co.domiciliado ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");	
		stringSqlQuery.append(" inner join datos_per_niveles     dat on pro.id_datos_per_nivel = dat.id_datos_per_nivel  ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones co        on vw.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append(" inner join rel_pago_proveedor relp on vw.id_cotizacion = relp.id_cotizacion and relp.id_opcion_accesorio = 1 ");
		stringSqlQuery.append(" inner join cat_proveedores catp   on relp.id_proveedor = catp.id_proveedor ");
		stringSqlQuery.append(" left join  cat_bancos catb        on co.id_banco = catb.id_banco ");
		stringSqlQuery.append(" inner join cat_iva cati           on co.cve_iva = cati.cve_iva ");
		stringSqlQuery.append(" left join  cat_tipos_cuenta catc  on co.cve_tipo_cuenta = catc.cve_tipo_cuenta ");
		stringSqlQuery.append(" inner join condiciones_tarifa ta  on co.id_condicion = ta.id_condicion ");
		stringSqlQuery.append(" inner join cat_tarifas cata       on ta.cve_tarifa = cata.cve_tarifa ");
		stringSqlQuery.append(" where o.id_pros_oper = "+getIdProsOper()+" ");
		
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
}
