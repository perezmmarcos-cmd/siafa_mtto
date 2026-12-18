package finanmadrid.persistencia.filters.reportes;


import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;

public class ReporteScreening3SqlFilter extends SqlFilter{

	private String fechaIni = null;
	private String fechaFin = null;
	private Long idEstatus = null;
	private Long tipoRelacion = null;
	
	public ReporteScreening3SqlFilter(){
		super();
	}
	
	public ReporteScreening3SqlFilter(String fechaIni, String fechaFin, Long idEstatus, Long tipoRelacion){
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
		
		stringSqlQuery.append(" select ");
		stringSqlQuery.append("  nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre   ");
		stringSqlQuery.append(" ,vw.rfc ");
		stringSqlQuery.append(" ,FECHA.fecha_nacimiento ");
		stringSqlQuery.append(" ,CURP.curp ");
		stringSqlQuery.append(" ,case when vw.tp = 1 then vw.id_persona||'F' else vw.id_persona||'M' end numero_cliente  ");
		stringSqlQuery.append(" ,vw.ID_PROS_OPER solicitud ");
		stringSqlQuery.append(" ,to_char(to_date(pro.fecha_entrada),'dd/mm/yyyy') fecha_ingreso ");
		stringSqlQuery.append(" ,o.numero_contrato contrato ");
		stringSqlQuery.append(" ,o.fecha_firma fecha_contrato ");
		stringSqlQuery.append(" ,'AVAL' tipo_relacion ");
		stringSqlQuery.append(" ,cats.descripcion ");
		stringSqlQuery.append(" ,CASE WHEN o.id_propietario = 1 then 'FINANMADRID' ELSE ");
		stringSqlQuery.append("  CASE WHEN o.id_propietario = 80 then 'MULTIVA' ELSE 'CI BANCO' END END propietario ");
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" left join operaciones o on pro.id_pros_oper = o.id_pros_oper and pro.cve_status in(58,19,18,21,9,20,10,25,8,7,24,4,16,28,11,27,30,5,26) ");
		stringSqlQuery.append(" inner join cat_status_operacion cats on pro.cve_status = cats.cve_status ");
		stringSqlQuery.append(" inner join vw_avales_prospecto vw on pro.id_pros_oper = vw.ID_PROS_OPER ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append("    select  ");
		stringSqlQuery.append("    pp.id_pros_oper ");
		stringSqlQuery.append("   ,pf.curp  ");
		stringSqlQuery.append("   from prospecto pp ");
		stringSqlQuery.append("   inner join prospectos_fisicos pf on pp.id_accesorio = pf.id_pros_fisico  ");
		stringSqlQuery.append("   where pp.id_rol = 2 and pp.status_activo = 'S' and pp.tipo_accesorio in(4,9) ");
		stringSqlQuery.append(" )CURP on o.id_pros_oper = CURP.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append("    select  ");
		stringSqlQuery.append("    pp.id_pros_oper ");
		stringSqlQuery.append("   ,fi.fecha_nacimiento  ");
		stringSqlQuery.append("   from prospecto pp ");
		stringSqlQuery.append("   inner join fisicas fi on pp.id_persona = fi.id_persona  ");
		stringSqlQuery.append("   where pp.id_rol = 2 and pp.status_activo = 'S' and pp.tipo_accesorio in(4,9) ");
		stringSqlQuery.append(" )FECHA on o.id_pros_oper = FECHA.id_pros_oper ");
		stringSqlQuery.append(" where pro.fecha_entrada between to_date(:fechaIni,'dd/mm/yyyy') and  to_date(:fechaFin,'dd/mm/yyyy')  ");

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
