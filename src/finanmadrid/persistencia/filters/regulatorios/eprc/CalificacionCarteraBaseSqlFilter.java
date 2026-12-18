package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlCalificacionCarteraBase;

public class CalificacionCarteraBaseSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long idTipoCartera;


	public CalificacionCarteraBaseSqlFilter(Long periodo, Long idTipoCartera) {
		super();
		this.periodo = periodo;
		this.idTipoCartera = idTipoCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select trunc(ope.fecha_firma) fecha_registro   ");
		stringSqlQuery.append(" , add_months(add_months(a.FECHA_FIN+1,-1),cot.plazo) fecha_vencimiento  ");
		stringSqlQuery.append(" , to_number(ope.numero_contrato) numero_contrato  ");
		stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente  ");
		stringSqlQuery.append(" , nvl(sdo.capital,0) capital ");
		stringSqlQuery.append(" , nvl(sdo.interes,0) interes ");
		stringSqlQuery.append(" , null reserva ");
		stringSqlQuery.append(" , a.insoluto - vpaf.COMISION_APERTURA  importe_financiado  ");
		stringSqlQuery.append(" , af.tasa_anual  ");
		stringSqlQuery.append(" , af.mensualidad  ");
		stringSqlQuery.append(" , ie.actividad  ");
		stringSqlQuery.append(" , ie.clave_banxico  ");
		stringSqlQuery.append(" , cd.cve_ciudad  ");
		stringSqlQuery.append(" , cd.localidad  ");
		stringSqlQuery.append(" , d.cp codigo_postal  ");
		stringSqlQuery.append(" , cd.descripcion ciudad  ");
		stringSqlQuery.append(" , ce.descripcion estado  ");
		stringSqlQuery.append(" , ope.id_oper  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones ope  ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on ope.id_pros_oper = po.id_pros_oper and po.cve_status in (:estatusCartera) ");
		stringSqlQuery.append(" left join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append(" left join VW_CLIENTES_PROSPECTO vcp ON po.ID_PROS_OPER = vcp.ID_PROS_OPER  ");
		stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on po.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append(" left join VW_PROS_ACCESORIOS_FINANCIADOS vpaf ON po.id_pros_oper = vpaf.ID_PROS_OPER  ");
		stringSqlQuery.append(" left join amortizaciones a  on ope.id_oper = a.id_oper and a.NUMERO_RECIBO = 1  ");
		
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select ac.id_oper           ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
				stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0)) comision ");
				stringSqlQuery.append(" from contabilidad co ");
				stringSqlQuery.append(" inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad           ");
				stringSqlQuery.append(" where ac.id_cuenta in (14080200,14080201,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100)  ");
				stringSqlQuery.append(" and co.id_periodo <= :periodo ");
				stringSqlQuery.append(" group by ac.id_oper       ");
		stringSqlQuery.append(" ) sdo on ope.id_oper = sdo.id_oper ");
		
		stringSqlQuery.append(" left join fisicas f on vcp.id_persona = f.id_persona and vcp.tp = "+ TipoPersona.FISICA.getId());
		stringSqlQuery.append(" left outer join vw_pros_domicilio_persona vpdp on ope.id_pros_oper = vpdp.id_pros_oper and vcp.id_persona = vpdp.id_persona ");
		stringSqlQuery.append(" left outer join domicilios d on vpdp.id_domicilio = d.id_domicilio ");
		stringSqlQuery.append(" left outer join cat_estados ce on d.cve_estado = ce.cve_estado ");
		stringSqlQuery.append(" left outer join cat_ciudades cd on d.cve_ciudad = cd.cve_ciudad and d.cve_estado = cd.cve_estado ");
		stringSqlQuery.append(" left outer join cp cp on cp.id_cp = fmatf_f_es_numerico(d.colonia)   ");
		stringSqlQuery.append(" left JOIN ( ");
				stringSqlQuery.append(" SELECT pvc.id_pros_oper       ");
				stringSqlQuery.append(" , ts.tasa_anual ");
				stringSqlQuery.append(" , ct.mensualidad ");
				stringSqlQuery.append(" FROM vw_pros_vehiculo_cotizacion pvc ");
				stringSqlQuery.append(" inner join prospecto_operaciones po on pvc.id_pros_oper = po.id_pros_oper  ");
				stringSqlQuery.append(" inner JOIN vw_tasas_operaciones ts ON  pvc.id_pros_oper = ts.id_pros_oper ");
				stringSqlQuery.append(" INNER JOIN cotizaciones ct ON pvc.id_cotizacion = ct.id_cotizacion       ");
		stringSqlQuery.append(" ) af  ON  ope.id_pros_oper = af.id_pros_oper ");
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select vcp.ID_PROS_OPER ");
				stringSqlQuery.append(" , case when vcp.tp = "+ TipoPersona.MORAL.getId()+" then act.idactcnbv else act2.idactcnbv end actividad ");
				stringSqlQuery.append(" , case when vcp.tp = "+ TipoPersona.MORAL.getId()+" then act.clave_banxico else act2.clave_banxico end clave_banxico ");
				stringSqlQuery.append(" from vw_clientes_prospecto vcp ");
				stringSqlQuery.append(" left outer join ( ");
						stringSqlQuery.append(" select vcp.ID_PROS_OPER, vcp.id_persona, t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico, cnbv.idactcnbv  ");
						stringSqlQuery.append(" from vw_clientes_prospecto vcp ");
						stringSqlQuery.append(" left outer join prospecto p on vcp.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 15 and p.status_activo = 'S' and p.id_rol = 1 and p.tipo_persona = "+ TipoPersona.MORAL.getId());
						stringSqlQuery.append(" left outer join inf_economica_moral iem on p.id_accesorio = iem.id_iem ");
						stringSqlQuery.append(" left outer join cat_claves_banxico t on iem.cve_clave_banxico = t.cve_clave_banxico ");
						stringSqlQuery.append(" left outer join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
						stringSqlQuery.append(" left join (  ");
								stringSqlQuery.append(" select abc.cve_clave_banxico, max(abc.idactcnbv) idactcnbv "); 
								stringSqlQuery.append(" from FMATF_T_ACTECO_BANXICO_CNBV abc   ");
								stringSqlQuery.append(" group by abc.cve_clave_banxico  ");
						stringSqlQuery.append(" ) cnbv on t.cve_clave_banxico = cnbv.cve_clave_banxico "); 

				stringSqlQuery.append(" ) act on vcp.ID_PROS_OPER = act.id_pros_oper and  vcp.id_persona = act.id_persona  ");
				stringSqlQuery.append(" left outer join fisicas f on vcp.id_persona = f.id_persona  ");
				stringSqlQuery.append(" left outer join ( ");
						stringSqlQuery.append(" select t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico, cnbv.idactcnbv  ");
						stringSqlQuery.append(" from cat_claves_banxico t ");
						stringSqlQuery.append(" inner join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
						stringSqlQuery.append(" left join (  ");
								stringSqlQuery.append(" select abc.cve_clave_banxico, max(abc.idactcnbv) idactcnbv "); 
								stringSqlQuery.append(" from FMATF_T_ACTECO_BANXICO_CNBV abc   ");
								stringSqlQuery.append(" group by abc.cve_clave_banxico  ");
						stringSqlQuery.append(" ) cnbv on t.cve_clave_banxico = cnbv.cve_clave_banxico "); 
				stringSqlQuery.append(" ) act2 on f.cve_clave_banxico = act2.cve_clave_banxico  ");
		stringSqlQuery.append(" ) ie on vcp.ID_PROS_OPER = ie.ID_PROS_OPER ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" where ope.id_propietario = :propietario and ope.id_tipo_cartera = :tipoCartera ");		
		stringSqlQuery.append(" order by ope.fecha_activacion, ope.id_oper ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("propietario", Propietario.FINANMADRID.getId());
		query.setParameterList("estatusCartera", ConstantesContable.CARTERA_VIVA);
		query.setParameter("tipoCartera", idTipoCartera);
		query.setParameter("periodo", periodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCalificacionCarteraBase.class);
	}

}
