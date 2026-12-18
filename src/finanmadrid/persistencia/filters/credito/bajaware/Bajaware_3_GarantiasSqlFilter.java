package finanmadrid.persistencia.filters.credito.bajaware;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlBajaware_3_Garantias;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Bajaware_3_GarantiasSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	private RptUniverso universo;
	
	public Bajaware_3_GarantiasSqlFilter(Long periodo, Propietario propietario) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
	}

	public Bajaware_3_GarantiasSqlFilter(Long periodo, Propietario propietario, RptUniverso universo) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.universo = universo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 'FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,2,'M','F') || '.' || trim(to_char (veh.id_vehiculo,'000000')) IdGtia ");
		stringSqlQuery.append(", 'FM' || trim (to_char (vcp.id_persona,'0000000')) || decode(vcp.tp,2,'M.2270.',decode(fi.actividad_empresarial,1,'F.2270.','F.2120.')) || trim(to_char (oper.id_pros_oper,'000000')) IdLine             ");
		stringSqlQuery.append(", '209' Tgtia        ");
		stringSqlQuery.append(", nvl(cot.valor_vehiculo,0) + nvl(paf.Localizador,0) + nvl(paf.Accesorios,0) + nvl(paf.Garantia_Extendida,0)  ValGtia ");
		stringSqlQuery.append(", '0' MonGTia ");
		stringSqlQuery.append(", '1' TCVal ");
		stringSqlQuery.append(", to_char(case when veh.fecha_factura is not null then veh.fecha_factura else oper.fecha_activacion end,'dd/mm/yyyy') FchVal ");
		stringSqlQuery.append(", '1' GradPrel ");
		stringSqlQuery.append(", case when veh.usado = 'N' then 'Automovil Nuevo ' || ca_mo.descripcion else 'Automovil Usado '|| ca_mo.descripcion end Descrip ");
		stringSqlQuery.append(", rug.folio_electronico RUG ");
		stringSqlQuery.append(", ca_mo.anio AutoMod ");
		stringSqlQuery.append(", null AutoColor ");
		stringSqlQuery.append(", veh.serie AutoSerie ");
		stringSqlQuery.append(", veh.num_motor AutoNMotor ");
		stringSqlQuery.append(", veh.placas AutoCveVeh ");
		stringSqlQuery.append(", veh.num_factura AutoFactura ");
		stringSqlQuery.append(", ca_po.nombre ExpiFact ");
		stringSqlQuery.append(", 'TRUE' BienFinan ");
		stringSqlQuery.append(", 'TRUE' Var ");
		stringSqlQuery.append(", 'FALSE' Burs ");
		stringSqlQuery.append(", 'FALSE' Liquid  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from vw_clientes_prospecto vcp    ");
		stringSqlQuery.append("inner join operaciones oper on vcp.id_pros_oper = oper.id_pros_oper and oper.id_propietario in (:propietario) ");
		stringSqlQuery.append("inner join prospecto_operaciones pr_op on vcp.ID_PROS_OPER = pr_op.id_pros_oper and pr_op.cve_status in (:carteraViva) ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on oper.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("left outer join fisicas fi on vcp.id_persona = fi.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("left outer join vw_pros_accesorios_financiados paf on pr_op.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append("left outer join vw_pros_vehiculo_cotizacion ve_co on pr_op.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("left outer join vehiculos veh on ve_co.id_vehiculo = veh.id_vehiculo ");
		stringSqlQuery.append("left outer join cat_modelos ca_mo on ca_mo.cve_modelo = veh.cve_modelo and   ca_mo.anio = veh.anio and   ca_mo.cve_ramo = veh.cve_ramo and ca_mo.cve_marca = veh.cve_marca ");
		stringSqlQuery.append("left outer join cotizaciones cot on ve_co.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("left outer join fmatf_t_garantia_rugm rug on rug.id_oper = oper.id_oper ");
		stringSqlQuery.append("left outer join rel_pago_proveedor rpp on rpp.id_cotizacion = ve_co.id_cotizacion and rpp.id_opcion_accesorio = 1  ");
		stringSqlQuery.append("left outer join cat_proveedores ca_po on ca_po.id_proveedor = rpp.id_proveedor ");
		
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}	
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario){
			case FINANMADRID:
				stringSqlQuery.append("where trunc(oper.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes			
				break;
			case CIBANCO:
			case MULTIVA:
				stringSqlQuery.append("where (trunc(cp.fecha_venta) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes
				stringSqlQuery.append("or trunc(oper.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin) ");//Altas del mes
				break;
		}
		}
		
		stringSqlQuery.append("order by  IdGtia ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			query.setParameter("periodo", periodo);
		}
		
		if (RptUniverso.CARTERA_VIVA.equals(universo)) {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		} else {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_COMPLETA);
		}
		
		
		if (propietario != null){
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
	}

	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBajaware_3_Garantias.class);
	}
}
