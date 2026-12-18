package finanmadrid.persistencia.filters.cartera;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptNuevosSeminuevos;

/**
 *
 *  
 * @author amarroqu
 *
 */

public class RptNuevosSeminuevosSqlFilter extends SqlFilter {
	
	private Propietario propietario;
	private Long periodo;
	private RptUniverso universo;

	public RptNuevosSeminuevosSqlFilter(Propietario propietario, Long idPeriodo, RptUniverso universo) {
		super();
		this.propietario = propietario;
		this.periodo = idPeriodo;
		this.universo = universo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select to_number(op.numero_contrato) contrato ");
		stringSqlQuery.append(", trunc(op.fecha_activacion) fecha_activacion ");
		stringSqlQuery.append(", ctc.descripcion cartera ");
		stringSqlQuery.append(", case when v.usado = 'S' then 'SEMINUEVO' else 'NUEVO' end modelo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("inner join fmatf_t_cat_tipos_cartera ctc on op.id_tipo_cartera = ctc.id_tipo_cartera ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("inner join vehiculos v on vpvc.id_vehiculo = v.id_vehiculo ");
		if (RptUniverso.ALTAS.equals(universo)) {
			stringSqlQuery.append("left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		}

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where op.id_propietario in (:propietario) ");
		
		if (RptUniverso.ALTAS.equals(universo)) {
			switch(propietario){
			case FINANMADRID:
				stringSqlQuery.append("and trunc(op.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes			
				break;
			case CIBANCO:
			case MULTIVA:
				stringSqlQuery.append("and (trunc(op.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");//Altas del mes
				stringSqlQuery.append("or trunc(cp.fecha_venta) between vfpc.Fecha_inicio and vfpc.Fecha_fin) ");//Altas del mes
//				break;
			}
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
//		query.setParameter("periodo", periodo);		
		query.setParameterList("propietario", propietario.getClavesCatalogo());
		
		if (RptUniverso.ALTAS.equals(universo) && periodo != null) {
			query.setParameter("periodo", periodo);
		} 
		
		if (RptUniverso.CARTERA_VIVA.equals(universo)) {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		} else {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_COMPLETA_2);
		}
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by op.fecha_activacion");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(RptNuevosSeminuevos.class);
	}


}
