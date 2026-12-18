package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.consulta.ConsultaTasaActualBean;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ConsultaTasaActualSqlFilter extends SqlFilter{

	
	private Long idOper;
	private ArchivosExcelHoja conceptoCat;
	
	public ConsultaTasaActualSqlFilter() {
		super();
	}
	
	public ConsultaTasaActualSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public ConsultaTasaActualSqlFilter(ArchivosExcelHoja conceptoCat) {
		this.conceptoCat = conceptoCat;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	SELECT o.id_oper ");
		stringSqlQuery.append(" , o.numero_contrato ");
		stringSqlQuery.append("	, ts.tasa_anual*100 tasa_anual ");
		stringSqlQuery.append("	, null cat ");
		stringSqlQuery.append("	, null iva");
		stringSqlQuery.append("	, so.descripcion ");
		
		stringSqlQuery.append("	, null nombre_cliente ");
		stringSqlQuery.append("	, null fecha_activacion ");
		stringSqlQuery.append("	, null tipo_persona ");
		stringSqlQuery.append("	, null importe_financiado ");
		stringSqlQuery.append("	, null tipo_cartera ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper  ");
		
		if(conceptoCat != null){
			switch (conceptoCat) {
			case TASA_PONDERADA_CONSUMO:
				stringSqlQuery.append("	and o.id_tipo_cartera = 1  ");
				break;
			case TASA_PONDERADA_COMERCIAL:
				stringSqlQuery.append("	and o.id_tipo_cartera = 2   ");
				break;
			default:
				break;
				
			}
		}
		
		stringSqlQuery.append("	inner JOIN vw_tasas_operaciones ts ON  po.id_pros_oper = ts.id_pros_oper ");
		stringSqlQuery.append("	inner join cat_status_operacion so ON so.cve_status = po.cve_status ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (idOper != null) {
			stringSqlQuery.append(" where o.id_oper = :idOper ");
		} else {
			stringSqlQuery.append(" where o.id_propietario = :propietario and po.cve_status in (7) ");	
		}
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper != null) {
			query.setParameter("idOper", idOper);
				
		} else {
			query.setParameter("propietario", Propietario.FINANMADRID.getId());
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ConsultaTasaActualBean.class);
		
	}
}
