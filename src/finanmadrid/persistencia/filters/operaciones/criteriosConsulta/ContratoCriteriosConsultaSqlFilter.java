package finanmadrid.persistencia.filters.operaciones.criteriosConsulta;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;


public class ContratoCriteriosConsultaSqlFilter extends SqlFilter  {
	private Long idOper;
	
	public ContratoCriteriosConsultaSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select   ");
		stringSqlQuery.append("op.id_oper   ");
		stringSqlQuery.append(",(  ");
		stringSqlQuery.append("select dpn.nombre||' '|| dpn.paterno ||' '|| dpn.materno   ");
		stringSqlQuery.append("from datos_per_niveles dpn       ");
		stringSqlQuery.append("where dpn.id_nivel_1 = datpern.id_nivel_1       ");
		stringSqlQuery.append("and dpn.id_nivel_2 = datpern.id_nivel_2       ");
		stringSqlQuery.append("and dpn.id_nivel_3 is null  ");
		stringSqlQuery.append(") ASESOR   ");
		stringSqlQuery.append(",   ");
		stringSqlQuery.append("(  ");
		stringSqlQuery.append("select cnuno.descripcion from cat_nivel_1 cnuno       ");
		stringSqlQuery.append("where cnuno.id_nivel_1 = datpern.id_nivel_1        ");
		stringSqlQuery.append("and cnuno.id_compania = 1 and cnuno.id_pais= 1   ");
		stringSqlQuery.append(") OFICINA   ");
		stringSqlQuery.append(", op.id_pros_oper   ");
		stringSqlQuery.append(", op.numero_contrato   ");
		stringSqlQuery.append(", s.nombre || decode(s.tipo_persona, 2,'',' ' || s.paterno) || decode(s.tipo_persona, 2,'',' ' || s.materno) nombre_cliente   ");
		stringSqlQuery.append(", s.id_persona   ");
		stringSqlQuery.append(",null estatus  ");
		stringSqlQuery.append(",null fecha_activacion  ");
		stringSqlQuery.append(",null IMPORTE_FINANCIADO  ");
		stringSqlQuery.append(",null SALDO_INSOLUTO  ");
		stringSqlQuery.append(",null IMPORTE_IMPAGADO  ");
		stringSqlQuery.append(",null rfc ");
		stringSqlQuery.append(",null materno  ");
		stringSqlQuery.append(",null tipo_solicitante  ");
		stringSqlQuery.append(",null id_accesorio  ");
		stringSqlQuery.append(",null tipo_persona  ");
		stringSqlQuery.append(",null vendedor  ");
		stringSqlQuery.append(",null deuda_covid  ");
		stringSqlQuery.append(",null sucursal_ci ");
		stringSqlQuery.append(",null regional_ci ");
		stringSqlQuery.append(",null reestructurado ");
		stringSqlQuery.append(",null etapa_actual ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from   ");
		stringSqlQuery.append("(   ");
		stringSqlQuery.append("select p.id_pros_oper ,p.id_persona ,p.tipo_persona ,p.id_rol ,decode(p.tipo_persona, 1, f.rfc, m.rfc) rfc   ");
		stringSqlQuery.append(",decode(p.tipo_persona, 2, m.razon_social,f.nombre) nombre   ");
		stringSqlQuery.append(",decode(p.tipo_persona, 2,'',f.paterno) paterno ,decode(p.tipo_persona, 2,'',f.materno) materno   ");
		stringSqlQuery.append(",decode(p.id_rol,1,'TITULAR',decode(p.id_rol, 2, 'AVAL', 'DESCONOCIDO')) tipo_solicitante   ");
		stringSqlQuery.append(",p.id_accesorio   ");
		stringSqlQuery.append("from prospecto p   ");
		stringSqlQuery.append("left outer join fisicas f on p.id_persona = f.id_persona   ");
		stringSqlQuery.append("left outer join morales m on p.id_persona = m.id_persona left outer join prospectos_fisicos pf on p.id_accesorio = pf.id_pros_fisico   ");
		stringSqlQuery.append("where p.id_rol in (1) and p.status_activo = 'S' and p.tipo_accesorio in (4, 9)   ");
		stringSqlQuery.append(") s   ");
		stringSqlQuery.append("inner join prospecto_operaciones po on s.id_pros_oper = po.id_pros_oper and po.cve_status not in(16,5)   ");
		stringSqlQuery.append("inner join cat_status_operacion cso on po.cve_status = cso.cve_status   ");
		stringSqlQuery.append("inner join operaciones op on s.id_pros_oper = op.id_pros_oper   ");
		///
		//stringSqlQuery.append("left join REL_COMISIONISTA_OPERACIONES rela on op.id_oper = rela.id_oper   ");
		//stringSqlQuery.append("left join cat_comisionistas comi on rela.id_comisionista = comi.id_comisionista   ");
		///
		stringSqlQuery.append("left join  datos_per_niveles datpern     on po.id_datos_per_nivel   = datpern.id_datos_per_nivel   ");
		stringSqlQuery.append("where op.id_oper = "+idOper+"    ");
		stringSqlQuery.append("order by op.fecha_activacion desc, op.numero_contrato desc, s.id_rol asc  ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlUsuarioCriteriosConsulta.class);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	
	
}
