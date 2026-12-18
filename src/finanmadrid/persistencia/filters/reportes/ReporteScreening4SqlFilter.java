package finanmadrid.persistencia.filters.reportes;


import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;

public class ReporteScreening4SqlFilter extends SqlFilter{

	private String fechaIni = null;
	private String fechaFin = null;
	private Long idEstatus = null;
	private Long tipoRelacion = null;
	
	public ReporteScreening4SqlFilter(){
		super();
	}
	
	public ReporteScreening4SqlFilter(String fechaIni, String fechaFin, Long idEstatus, Long tipoRelacion){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		this.idEstatus = idEstatus;
		this.tipoRelacion = tipoRelacion;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteScreening.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("  select ");
		stringSqlQuery.append("  be.nombre||' '||be.paterno||' '||be.materno nombre ");
		stringSqlQuery.append(" ,be.rfc  ");
		stringSqlQuery.append(" ,be.fecha_nacimiento ");
		stringSqlQuery.append(" ,null curp ");
		stringSqlQuery.append(" ,null numero_cliente ");
		stringSqlQuery.append(" ,pp.id_pros_oper solicitud ");
		stringSqlQuery.append(" ,to_char(to_date(pro.fecha_entrada),'dd/mm/yyyy') fecha_ingreso ");
		stringSqlQuery.append(" ,o.numero_contrato contrato ");
		stringSqlQuery.append(" ,o.fecha_firma fecha_contrato ");
		stringSqlQuery.append(" ,'BENEFICIARIO' tipo_relacion ");
		stringSqlQuery.append(" ,cats.descripcion ");
		stringSqlQuery.append(" ,CASE WHEN o.id_propietario = 1 then 'FINANMADRID' ELSE ");
		stringSqlQuery.append("  CASE WHEN o.id_propietario = 80 then 'MULTIVA' ELSE 'CI BANCO' END END propietario ");
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" left join operaciones o on pro.id_pros_oper = o.id_pros_oper and pro.cve_status in(58,19,18,21,9,20,10,25,8,7,24,4,16,28,11,27,30,5,26) ");
		stringSqlQuery.append(" inner join cat_status_operacion cats on pro.cve_status = cats.cve_status ");
		stringSqlQuery.append(" inner join prospecto pp on o.id_pros_oper = pp.id_pros_oper ");
		stringSqlQuery.append(" inner join beneficiarios be on pp.id_accesorio = be.id_beneficiario ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio in(19) ");
		stringSqlQuery.append(" and pro.fecha_entrada between to_date(:fechaIni,'dd/mm/yyyy') and  to_date(:fechaFin,'dd/mm/yyyy')  ");	

 	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(fechaIni != null){
			query.setParameter("fechaIni", fechaIni);
		}
		if(fechaFin != null){
			query.setParameter("fechaFin", fechaFin);
		}
		if(idEstatus != null){
			query.setParameter("idEstatus", idEstatus);
		}

	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
