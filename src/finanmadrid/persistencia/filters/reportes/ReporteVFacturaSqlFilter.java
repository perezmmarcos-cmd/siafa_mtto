package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 * 
 * 
 * @version 20141204 - Se agregan los campos localizador, garantia_extendida y accesorios
 * @author amarroquino
 * 
 **/
import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteVFactura;

public class ReporteVFacturaSqlFilter extends SqlFilter {
	
	private Long idOper;
	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
	private Long tipoCartera;
	private Long estatusCartera;
	
	
	
	public ReporteVFacturaSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}


	public ReporteVFacturaSqlFilter(Long[] idPropietariosArray, Long[] carterasCIBanco, Long tipoCartera, Long estatusCartera) {
		super();
		
		this.idPropietariosArray = idPropietariosArray;
		this.carterasCIBanco = carterasCIBanco;
		
		this.tipoCartera = tipoCartera;
		this.estatusCartera = estatusCartera;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.numero_contrato ");
		stringSqlQuery.append(", op.fecha_activacion ");		
		stringSqlQuery.append(", CASE WHEN TRIM(fis.rfc) IS NOT NULL THEN NVL(fis.nombre, '')||' '||NVL(fis.paterno, '')||' '||NVL(fis.materno, '') ELSE NVL(mor.razon_social, 0) END  Nombre_cliente              ");
		stringSqlQuery.append(", cso.descripcion Estatus ");
		stringSqlQuery.append(", p.descripcion Propietario ");
		stringSqlQuery.append(", tc.descripcion Cartera ");
		stringSqlQuery.append(", m.valor_vehiculo Valor_Fact_Vehiculo ");
		stringSqlQuery.append(", m.Localizador ");
		stringSqlQuery.append(", m.Garantia_Extendida ");
		stringSqlQuery.append(", m.Accesorios ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("left join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("left join fmatf_t_cat_propietario p on op.id_propietario = p.id_propietario ");
		stringSqlQuery.append("left join fmatf_t_cat_tipos_cartera tc on op.id_tipo_cartera = tc.id_tipo_cartera ");
		stringSqlQuery.append("left join fisicas fis   ON  TRIM(po.rfc) =  TRIM(fis.rfc) ");
		stringSqlQuery.append("left join morales mor ON TRIM(po.rfc) =  TRIM(mor.rfc) ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("      select po.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) seguro_especial ");
		stringSqlQuery.append("      from prospecto_operaciones po ");
		stringSqlQuery.append("      left join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper ");
		stringSqlQuery.append("      left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("      left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion ");
		stringSqlQuery.append("      group by po.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo ");
		stringSqlQuery.append(") m on op.id_pros_oper = m.id_pros_oper ");
		
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			stringSqlQuery.append(aux +" op.id_propietario in (:idPropietario) ");
			aux = "and ";
		}
		
		if (tipoCartera != null) {
			stringSqlQuery.append(aux +" op.id_tipo_cartera  = :tipoCartera ");
			aux = "and ";
		}
		if (estatusCartera != null) {
			stringSqlQuery.append(aux +" po.cve_status in (:carteraViva) ");
			aux = "and ";
		}
		
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
		
		
		if (estatusCartera != null) {
			EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(estatusCartera);
			query.setParameterList("carteraViva", estatusOperacionGrupo.getGroup());
		}
		
		if (tipoCartera != null) {
			query.setParameter("tipoCartera", tipoCartera);	
		}
		
		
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


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" ORDER BY op.fecha_activacion ");  
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteVFactura.class);
	}

}



