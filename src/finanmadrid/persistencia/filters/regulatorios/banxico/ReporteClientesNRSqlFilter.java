package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.ClientesBIBM;

/***
 * @author MCHAVEZ
 * @since 22/04/2024
 **/
public class ReporteClientesNRSqlFilter extends SqlFilter {
	
	private Long 	periodo;
	private int 	propietario;
	private String 	fechaAnt;
	private String 	fechaAct;
	
	
	public ReporteClientesNRSqlFilter(Long periodo, int propietario , String fechaAnt, String fechaAct){
		this.periodo = periodo;
		this.propietario = propietario;
		this.fechaAnt = fechaAnt;
		this.fechaAct = fechaAct;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" pr.id_persona||'F' folio, ");
		stringSqlQuery.append(" max(ba.num_control_bc) folio_buro, ");
		stringSqlQuery.append(" null folio_circulo, ");
		stringSqlQuery.append(" 1 personalidad,  ");
		stringSqlQuery.append(" REPLACE(UPPER(f.nombre),'.','') nombre, ");
		stringSqlQuery.append(" rtrim(nvl(rtrim(UPPER(f.paterno), ' '),'') || ' ' || nvl(rtrim(UPPER(f.materno), ' '),''),' ') apellido, ");
		stringSqlQuery.append(" CASE WHEN pf.cve_nacionalidad = 1 THEN 1 ELSE 2 END nacionalidad, ");
		stringSqlQuery.append(" TO_CHAR(f.fecha_nacimiento,'YYYY/MM/DD') fecha_nacimiento, ");
		stringSqlQuery.append(" 32 sector_economico, ");
		stringSqlQuery.append(" f.rfc rfc, ");
		stringSqlQuery.append(" ltrim(pf.curp,' ') curp, ");
		stringSqlQuery.append(" CASE WHEN pf.sexo = 'M' then 1 ELSE 2 END genero, ");
		stringSqlQuery.append(" CASE WHEN pf.cve_edo_civil in (1,2) THEN 1 ELSE 2 END estado_civil, ");
		stringSqlQuery.append(" 4 sector_laboral, ");
		stringSqlQuery.append(" CASE WHEN ef.ingreso_bruto >= ef.ingreso_fijo THEN replace(ef.ingreso_bruto + ef.otro_ingreso + ef.ingreso_bien_raiz,',','.') ");
		stringSqlQuery.append(" ELSE replace(ef.ingreso_fijo + ef.otro_ingreso + ef.ingreso_bien_raiz,',','.') END ingreso, ");
		stringSqlQuery.append(" cp.cp cp, ");
		stringSqlQuery.append(" 484 pais, ");
		stringSqlQuery.append(" ce.cve_estado estado, ");
		stringSqlQuery.append(" CASE WHEN cc.municipio_cnbv is null THEN TO_NUMBER(TO_CHAR(SUBSTR(cc.cve_ciudad,3,3))) ELSE TO_NUMBER(cc.municipio_cnbv) END delegacion, ");
		stringSqlQuery.append(" CASE WHEN cc.localidad_cnbv is null THEN '484'||TO_CHAR(cc.cve_ciudad)||'0001' ELSE cc.localidad_cnbv END localidad, ");
		stringSqlQuery.append(" 43711 actividad_economica, ");
		stringSqlQuery.append(" 0 numero_empleados  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op "); 
		stringSqlQuery.append(" inner join fmatf_t_eprc_consumo ep on ep.id_oper = op.id_oper ");
		stringSqlQuery.append(" inner join prospecto pr on pr.id_pros_oper = op.id_pros_oper and pr.tipo_accesorio = 4 and pr.id_rol = 1 and pr.status_activo = 'S' ");
		stringSqlQuery.append(" inner join prospectos_fisicos pf on pf.id_pros_fisico = pr.id_accesorio ");
		stringSqlQuery.append(" inner join fisicas f on pr.tipo_persona = 1 and f.id_persona = pr.id_persona ");
		stringSqlQuery.append(" left outer join CAT_PROFESIONES cpr on cpr.cve_profesion = pf.cve_profesion ");
		stringSqlQuery.append(" inner join prospecto pef on op.id_pros_oper = pef.id_pros_oper and pef.tipo_accesorio = 6 and pef.id_rol = 1 and pef.status_activo = 'S'  ");
		stringSqlQuery.append(" inner join inf_economica_fisica ef on ef.id_ief = pef.id_accesorio ");
		stringSqlQuery.append(" inner join prospecto pd on op.id_pros_oper = pd.id_pros_oper and pd.tipo_accesorio = 1 and pd.id_rol = 1 and pd.status_activo = 'S'  ");
		stringSqlQuery.append(" inner join domicilios d on pd.Id_Accesorio = d.id_domicilio ");
		stringSqlQuery.append(" left outer join cp on fmatf_f_es_numerico(d.colonia) = cp.id_cp ");
		stringSqlQuery.append(" inner join cat_tipos_calle ctc on d.cve_tipo_calle = ctc.cve_tipo_calle ");
		stringSqlQuery.append(" inner join cat_estados ce on d.cve_estado = ce.cve_estado ");
		stringSqlQuery.append(" inner join cat_ciudades cc on d.cve_ciudad = cc.cve_ciudad ");
		stringSqlQuery.append(" left join prospecto pb on op.id_pros_oper = pb.id_pros_oper and pb.tipo_accesorio = 11 and pb.id_rol = 1 and pb.status_activo = 'S' ");
		stringSqlQuery.append(" left join buros_autenticados ba on ba.id_autenticacion = pb.id_accesorio ");
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where op.fecha_activacion between TO_DATE(:fechaAnt,'dd/mm/yyyy') and TO_DATE(:fechaAct,'dd/mm/yyyy') ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaAnt", fechaAnt);
		query.setParameter("fechaAct", fechaAct);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by ");
		stringSqlQuery.append(" pr.id_persona||'F',  ");
		stringSqlQuery.append(" REPLACE(UPPER(f.nombre),'.',''), ");
		stringSqlQuery.append(" rtrim(nvl(rtrim(UPPER(f.paterno), ' '),'') || ' ' || nvl(rtrim(UPPER(f.materno), ' '),''),' '), ");
		stringSqlQuery.append(" CASE WHEN pf.cve_nacionalidad = 1 THEN 1 ELSE 2 END, ");
		stringSqlQuery.append(" TO_CHAR(f.fecha_nacimiento,'YYYY/MM/DD'), ");
		stringSqlQuery.append(" f.rfc, ltrim(pf.curp,' '),  ");
		stringSqlQuery.append(" CASE WHEN pf.sexo = 'M' then 1 ELSE 2 END, ");
		stringSqlQuery.append(" CASE WHEN pf.cve_edo_civil in (1,2) THEN 1 ELSE 2 END,  ");
		stringSqlQuery.append(" CASE WHEN ef.ingreso_bruto >= ef.ingreso_fijo THEN replace(ef.ingreso_bruto + ef.otro_ingreso + ef.ingreso_bien_raiz,',','.') ");
		stringSqlQuery.append(" ELSE replace(ef.ingreso_fijo + ef.otro_ingreso + ef.ingreso_bien_raiz,',','.') END, ");
		stringSqlQuery.append(" cp.cp, ");
		stringSqlQuery.append(" ce.cve_estado,  ");
		stringSqlQuery.append(" CASE WHEN cc.municipio_cnbv is null THEN TO_NUMBER(TO_CHAR(SUBSTR(cc.cve_ciudad,3,3))) ELSE TO_NUMBER(cc.municipio_cnbv) END,  ");
		stringSqlQuery.append(" CASE WHEN cc.localidad_cnbv is null THEN '484'||TO_CHAR(cc.cve_ciudad)||'0001' ELSE cc.localidad_cnbv END ");
		 
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ClientesBIBM.class);
	}


	
}
