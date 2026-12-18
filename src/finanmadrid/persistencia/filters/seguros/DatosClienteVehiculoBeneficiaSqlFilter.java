package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosClienteVehiculoBeneficia;

public class DatosClienteVehiculoBeneficiaSqlFilter  extends SqlFilter{
	private Long idProsOper; 
	
	public DatosClienteVehiculoBeneficiaSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosClienteVehiculoBeneficia.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.ID_PROS_OPER  ");
		stringSqlQuery.append(" ,op.numero_contrato  ");
		stringSqlQuery.append(" ,vw.nombre||' '||vw.paterno||' '||vw.materno as nombre  ");
		stringSqlQuery.append(" ,vw.rfc as RFC ");
		stringSqlQuery.append(" ,vw.tp as tipo_persona ");
		stringSqlQuery.append(" ,TO_CHAR(op.fecha_firma, 'yyyymmdd') fecha_inicio ");
		stringSqlQuery.append(" ,TO_CHAR(max(amor.fecha_fin) + 1, 'yyyymmdd') fecha_fin ");
		stringSqlQuery.append(" ,c.plazo ");
		stringSqlQuery.append(" ,c.valor_vehiculo ");
		stringSqlQuery.append(" ,c.enganche ");
		stringSqlQuery.append(" ,c.mensualidad ");
		stringSqlQuery.append(" ,nvl(ve.serie,' ') serie ");
		stringSqlQuery.append(" ,nvl(ve.num_motor,' ') motor ");
		stringSqlQuery.append(" ,ve.anio ");
		stringSqlQuery.append(" ,cam.descripcion as marca ");
		stringSqlQuery.append(" ,camo.descripcion as modelo ");
		stringSqlQuery.append(" ,cati.descripcion as tipo_vehiculo ");
		stringSqlQuery.append(" ,mov.monto monto_beneficia ");
		stringSqlQuery.append(" from vw_clientes_prospecto vw ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion enlace on vw.ID_PROS_OPER = enlace.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion hh on enlace.id_pros_oper = hh.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on hh.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" inner join vehiculos ve on enlace.id_vehiculo = ve.id_vehiculo ");
		stringSqlQuery.append(" inner join cat_modelos camo on ve.cve_modelo =camo.cve_modelo and ve.cve_marca = camo.cve_marca and ve.cve_ramo = camo.cve_ramo and ve.anio = camo.anio ");
		stringSqlQuery.append(" inner join cat_marcas cam on ve.cve_marca = cam.cve_marca ");
		stringSqlQuery.append(" inner join cat_tipo_vehiculo cati on ve.cve_tipo_vehiculo = cati.cve_tipo_vehiculo ");
		stringSqlQuery.append(" inner join operaciones op on op.id_pros_oper = vw.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join amortizaciones amor on amor.id_oper = op.id_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append("		select rmc.monto, vvc.id_pros_oper "); 
		stringSqlQuery.append("     from Residencia_Movtos_Cotizacion rmc ");
		stringSqlQuery.append("		inner join vw_pros_vehiculo_cotizacion vvc on vvc.id_cotizacion = rmc.id_cotizacion ");
		stringSqlQuery.append(" 	where rmc.id_opcion_accesorio = 9 ");
		stringSqlQuery.append(" ) mov on mov.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append(" where vw.ID_PROS_OPER = "+getIdProsOper() +" "); 
		stringSqlQuery.append(" group by vw.ID_PROS_OPER ,op.numero_contrato ,vw.nombre||' '||vw.paterno||' '||vw.materno ,vw.rfc ,vw.tp ,op.fecha_firma ,c.plazo "); 
		stringSqlQuery.append(" ,c.valor_vehiculo ,c.enganche ,c.mensualidad ,ve.serie ,ve.num_motor ,ve.anio ,cam.descripcion ,camo.descripcion ,cati.descripcion ,mov.monto "); 
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	public Long getIdProsOper() {
		return idProsOper;
	}


	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	
}
