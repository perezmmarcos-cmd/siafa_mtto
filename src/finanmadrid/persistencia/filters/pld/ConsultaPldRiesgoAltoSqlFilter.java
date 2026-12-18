package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaPldRiesgoAlto;

public class ConsultaPldRiesgoAltoSqlFilter  extends SqlFilter{

	private Long tipoReporte;

	public ConsultaPldRiesgoAltoSqlFilter() {
	}

	public ConsultaPldRiesgoAltoSqlFilter(Long tipoReporte) {
		super();
		this.tipoReporte = tipoReporte;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaPldRiesgoAlto.class);
		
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
		
		if(SiafaConstantes.UNO_LONG.equals(tipoReporte)) {
			stringSqlQuery.append(" select "
					
					+ "  to_char(aa.fecha,'dd/mm/yyyy') fecha"
					+ ", aa.usuario"
					+ ", aa.dictamen"
					+ ", aa.id_pros_oper"
					+ ", op.numero_contrato"
					+ ", vw.nombre||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre"
					+ ", null estatus"
					+ ", null nivel_riesgo ");
			
			stringSqlQuery.append(" from fmatf_t_pld aa ");
			stringSqlQuery.append(" inner join vw_clientes_prospecto vw on aa.id_pros_oper = vw.id_pros_oper ");
			stringSqlQuery.append(" left join operaciones op on aa.id_pros_oper =op.id_pros_oper ");
			stringSqlQuery.append(" where aa.id_clasificacion = 2 ");
		}else if(SiafaConstantes.DOS_LONG.equals(tipoReporte)){
			
			stringSqlQuery.append("	select  ");
			
			stringSqlQuery.append("	 to_char(o.fecha_activacion,'dd/mm/yyyy') fecha ");
			stringSqlQuery.append("	,nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre ");
			stringSqlQuery.append("	,cat.descripcion                             estatus ");
			stringSqlQuery.append("	,dd.descripcion                              nivel_riesgo ");
			stringSqlQuery.append("	,o.numero_contrato ");
			stringSqlQuery.append("	,o.id_pros_oper ");
			stringSqlQuery.append("	,null usuario ");
			stringSqlQuery.append("	,null dictamen ");
			
			stringSqlQuery.append("	from fmatf_t_pld rr ");
			stringSqlQuery.append("	inner join prospecto_operaciones pro on rr.id_pros_oper = pro.id_pros_oper ");
			stringSqlQuery.append("	inner join cat_status_operacion cat on pro.cve_status = cat.cve_status ");
			stringSqlQuery.append("	inner join operaciones o on rr.id_pros_oper = o.id_pros_oper ");
			stringSqlQuery.append("	inner join fmatf_t_cat_clasificacion_ries dd on rr.id_clasificacion = dd.id_clasificacion ");
			stringSqlQuery.append("	inner join vw_clientes_prospecto vw on rr.id_pros_oper = vw.id_pros_oper ");
			stringSqlQuery.append("	where pro.cve_status in (7,8,19,20,23,25) ");
			stringSqlQuery.append("	and rr.id_clasificacion in (4,1) ");
			stringSqlQuery.append("	and rr.id_tipo_per_pld = 1 ");
			stringSqlQuery.append("	order by rr.id_pros_oper asc ");
			
		}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}

}
