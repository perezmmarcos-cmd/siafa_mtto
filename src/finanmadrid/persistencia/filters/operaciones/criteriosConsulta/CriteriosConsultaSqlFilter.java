package finanmadrid.persistencia.filters.operaciones.criteriosConsulta;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.PersonaBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;


public class CriteriosConsultaSqlFilter extends SqlFilter  {
	
	
	
	private PersonaBean persona;
	private String contrato;
	private Long cveEstatus;
	private Long tipoPlan;
	private Date fechaIniacial;
	private Date fechaFinal;
	private Rol rol;
	private String idNivel1;
	private Long perfil;
	private Long nivel;
	
	public CriteriosConsultaSqlFilter (PersonaBean persona, Rol rol, String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1,Long perfil,Long nivel) {
		this.persona = persona;
		this.rol = rol;
		this.contrato = contrato;
		this.cveEstatus = cveEstatus;
		this.fechaIniacial = fechaIniacial;
		this.fechaFinal = fechaFinal;
		this.tipoPlan = tipoPlan;
		this.idNivel1 = idNivel1;
		this.perfil = perfil;
		this.nivel = nivel;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.id_pros_oper ");
		stringSqlQuery.append(", op.numero_contrato ");
		stringSqlQuery.append(", s.tipo_solicitante TIPO_PERSONA ");
		stringSqlQuery.append(",s.nombre ");
		stringSqlQuery.append("|| decode(s.tipo_persona, 2,'',' ' || s.paterno) "); 
		stringSqlQuery.append("|| decode(s.tipo_persona, 2,'',' ' || s.materno) nombre_cliente ");
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", op.fecha_activacion ");
		stringSqlQuery.append(", s.rfc ");
		stringSqlQuery.append(", case when po.cve_status not in (24,16) then am.insoluto_inicial else 0 end IMPORTE_FINANCIADO ");
		stringSqlQuery.append(", case when po.cve_status not in (24,16) then am.insoluto else 0 end SALDO_INSOLUTO ");
		stringSqlQuery.append(", case when po.cve_status not in (24,16) then am.saldo_impagado else 0 end IMPORTE_IMPAGADO ");
		stringSqlQuery.append(", s.id_persona ");
		
		stringSqlQuery.append(", (select dpn.nombre||' '|| dpn.paterno ||' '|| dpn.materno from datos_per_niveles dpn ");
		stringSqlQuery.append("    where dpn.id_nivel_1 = datpern.id_nivel_1 ");
		stringSqlQuery.append("    and dpn.id_nivel_2 = datpern.id_nivel_2 ");
		stringSqlQuery.append("    and dpn.id_nivel_3 is null) ASESOR ");
		
		
		stringSqlQuery.append(", (select cnuno.descripcion from cat_nivel_1 cnuno ");
		stringSqlQuery.append("  	where cnuno.id_nivel_1 = datpern.id_nivel_1 ");
		stringSqlQuery.append("     and cnuno.id_compania = 1 and cnuno.id_pais= 1 ) OFICINA "); 
                
                
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
			stringSqlQuery.append("select p.id_pros_oper ");
			stringSqlQuery.append(",p.id_persona ");
			stringSqlQuery.append(",p.tipo_persona ");
			stringSqlQuery.append(",p.id_rol ");
			stringSqlQuery.append(",decode(p.tipo_persona, 1, f.rfc, m.rfc) rfc ");
			stringSqlQuery.append(",decode(p.tipo_persona, 2, m.razon_social,f.nombre) nombre ");
			stringSqlQuery.append(",decode(p.tipo_persona, 2,'',f.paterno) paterno "); 
			stringSqlQuery.append(",decode(p.tipo_persona, 2,'',f.materno) materno ");
				
				stringSqlQuery.append(",decode(p.id_rol,1,'TITULAR',decode(p.id_rol, 2, 'AVAL', 'DESCONOCIDO')) tipo_solicitante ");
				stringSqlQuery.append(",p.id_accesorio ");
				
			stringSqlQuery.append("from prospecto p ");
			stringSqlQuery.append("left outer join fisicas f on p.id_persona = f.id_persona ");
			stringSqlQuery.append("left outer join morales m on p.id_persona = m.id_persona ");
			stringSqlQuery.append("left outer join prospectos_fisicos pf on p.id_accesorio = pf.id_pros_fisico ");
			stringSqlQuery.append("where p.id_rol in (:rol) and p.status_activo = 'S' and p.tipo_accesorio in (4, 9) ");
		stringSqlQuery.append(") s ");
		stringSqlQuery.append("inner join prospecto_operaciones po on s.id_pros_oper = po.id_pros_oper and po.cve_status not in(16,5) ");
		
		if (cveEstatus != null){
			stringSqlQuery.append("and po.cve_status = :cveEstatus ");
		}
		if (!idNivel1.equals("")){
			stringSqlQuery.append("inner join datos_per_niveles dpn ");
			stringSqlQuery.append("    on po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
			stringSqlQuery.append("and dpn.id_nivel_1 = :idNivel1 ");
		}
			
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("inner join operaciones op on s.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("SELECT a.id_oper ");
			stringSqlQuery.append(",max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial ");
			stringSqlQuery.append(",sum(case when trunc(last_day(sysdate)) <= a.fecha_fin then NVL(a.amortizacion, 0) + NVL(a.extra, 0) -  NVL(cobros_a.capital,0)   else 0 end) insoluto "); 
			stringSqlQuery.append(",sum(case when trunc(last_day(sysdate)) > a.fecha_fin ");   
					  stringSqlQuery.append("then NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0) - NVL(cobros_a.importe, 0) ");
				      stringSqlQuery.append("else 0  ");
					  stringSqlQuery.append("end ");
			stringSqlQuery.append(") saldo_impagado ");

			stringSqlQuery.append("FROM amortizaciones a ");
			stringSqlQuery.append("LEFT OUTER JOIN ( ");
				stringSqlQuery.append("SELECT ca.id_oper ");
				stringSqlQuery.append(", ca.numero_recibo ");
				stringSqlQuery.append(", SUM(NVL(ca.amortizacion, 0) ) capital ");
				stringSqlQuery.append(", SUM(NVL(ca.amortizacion, 0) + NVL(ca.interes, 0) + NVL(ca.iva, 0)) importe ");
				stringSqlQuery.append("FROM cobros_amortizacion ca ");
				stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
				stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro ");
				stringSqlQuery.append("GROUP BY ca.id_oper, ca.numero_recibo ");
			stringSqlQuery.append(") cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
			stringSqlQuery.append("group by a.id_oper ");
		stringSqlQuery.append(") am on op.id_oper = am.id_oper ");
		
		if( tipoPlan != null) {
			stringSqlQuery.append("inner join ( ");
				stringSqlQuery.append("select pvc.id_pros_oper "); 
				stringSqlQuery.append(", case when vex.id_cotizacion is not null then 2 ");
				stringSqlQuery.append("when vc.id_cotizacion is not null and vex.id_cotizacion is null then 1 ");
				stringSqlQuery.append("when vex.id_cotizacion is null then 0 else 0 end ID_VARIANTE ");
				stringSqlQuery.append("from VW_pros_vehiculo_cotizacion pvc ");
				stringSqlQuery.append("left join ( ");
					stringSqlQuery.append("select distinct(ve.id_cotizacion) id_cotizacion ");
					stringSqlQuery.append("from VARIANTES_EXTRA ve ");
				stringSqlQuery.append(") vex on pvc.id_cotizacion = vex.id_cotizacion ");
				stringSqlQuery.append("left join VARIANTES_CONFIANZA vc on pvc.id_cotizacion = vc.id_cotizacion ");
			stringSqlQuery.append(") TIPO_PLAN on op.id_pros_oper = TIPO_PLAN.id_pros_oper AND TIPO_PLAN.ID_VARIANTE = :tipoPlan ");
		}
		
		stringSqlQuery.append(" left join datos_per_niveles datpern    ");
		stringSqlQuery.append(" on po.id_datos_per_nivel   = datpern.id_datos_per_nivel ");
		
		if(new Long(112L).equals(perfil)||new Long(135L).equals(perfil)){
			stringSqlQuery.append(" inner join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel    ");
			stringSqlQuery.append(" left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1   ");
			stringSqlQuery.append(" and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null    ");
			stringSqlQuery.append(" left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null    ");
			stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
			stringSqlQuery.append(" where cn_1.visible = 'S'     ");
			//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,11)");
			stringSqlQuery.append(" and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null and dpn2.id_datos_per_nivel = "+nivel+" ");
			 
		}

        
        
		
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(new Long(112L).equals(perfil)||new Long(135L).equals(perfil)){
			String sqlInstruction = "and ";
			if (persona != null) {
				if(Str.tieneValor(persona.getNombre())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.nombre) like upper(:nombre) ");
					sqlInstruction = "and ";
				}
				if(Str.tieneValor(persona.getPaterno())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.paterno) like upper(:paterno) ");
					sqlInstruction = "and ";
				}
				if(Str.tieneValor(persona.getMaterno())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.materno) like upper(:materno) ");
					sqlInstruction = "and ";
				}
				if(Str.tieneValor(persona.getRfc())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.rfc) like upper(:rfc) ");
					sqlInstruction = "and ";
				}
			}
			
			if (Str.tieneValor(contrato)) {
				stringSqlQuery.append(sqlInstruction + "op.numero_contrato like :contrato ");
				sqlInstruction = "and ";
			}
			
			if (fechaIniacial != null && fechaFinal != null) {
				stringSqlQuery.append(sqlInstruction + "(trunc(op.fecha_activacion) >= trunc(:fechaIniacial) and trunc(op.fecha_activacion) <= trunc(:fechaFinal)) ");
			}
		}else{
			
			String sqlInstruction = "where ";
			if (persona != null) {
				if(Str.tieneValor(persona.getNombre())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.nombre) like upper(:nombre) ");
					sqlInstruction = "and ";
				}
				if(Str.tieneValor(persona.getPaterno())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.paterno) like upper(:paterno) ");
					sqlInstruction = "and ";
				}
				if(Str.tieneValor(persona.getMaterno())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.materno) like upper(:materno) ");
					sqlInstruction = "and ";
				}
				if(Str.tieneValor(persona.getRfc())) {
					stringSqlQuery.append(sqlInstruction + "upper(s.rfc) like upper(:rfc) ");
					sqlInstruction = "and ";
				}
			}
			
			if (Str.tieneValor(contrato)) {
				stringSqlQuery.append(sqlInstruction + "op.numero_contrato like :contrato ");
				sqlInstruction = "and ";
			}
			
			if (fechaIniacial != null && fechaFinal != null) {
				stringSqlQuery.append(sqlInstruction + "(trunc(op.fecha_activacion) >= trunc(:fechaIniacial) and trunc(op.fecha_activacion) <= trunc(:fechaFinal)) ");
			}
			
		}
		
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (persona != null){
			
			if(Str.tieneValor(persona.getNombre())) {
				query.setParameter("nombre", "%" + persona.getNombre().trim() + "%");
			}
			if(Str.tieneValor(persona.getPaterno())) {
				query.setParameter("paterno", "%" + persona.getPaterno().trim() + "%");
			}
			if(Str.tieneValor(persona.getMaterno())) {
				query.setParameter("materno", "%" + persona.getMaterno().trim() + "%");
			}
			if(Str.tieneValor(persona.getRfc())) {
				query.setParameter("rfc", "%" + persona.getRfc().trim() + "%");
			}
		}
		
		
		if(Rol.TITULAR.equals(rol)) {
			Long[] a = {1L};
			query.setParameterList("rol", a);
		}else if(Rol.AVAL.equals(rol)){
			Long[] a = {2L};
			query.setParameterList("rol", a);
		}else{
			Long[] a = {1L,2L};
			query.setParameterList("rol", a);
		}	

		
		if (Str.tieneValor(contrato)) {
			query.setParameter("contrato", "%" + contrato.trim() + "%");
		}
		
		if (cveEstatus != null){
			query.setParameter("cveEstatus", cveEstatus);
		}
		if(!idNivel1.equals("")){
			query.setParameter("idNivel1", idNivel1);
		}
		
		if( tipoPlan != null) {
			query.setParameter("tipoPlan", tipoPlan);
		}
		
		if (fechaIniacial != null && fechaFinal != null) {
			query.setParameter("fechaIniacial",fechaIniacial);
			query.setParameter("fechaFinal",fechaFinal);
		}
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlUsuarioCriteriosConsulta.class);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	
	
}
