package finanmadrid.persistencia.filters.operaciones.criteriosConsulta;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.PersonaBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlUsuarioCriteriosConsulta;


public class CriteriosConsulta2SqlFilter extends SqlFilter  {
	
	
	
	private PersonaBean persona;
	private String contrato;
	private Long cveEstatus;
	private Long tipoPlan;
	private Date fechaIniacial;
	private Date fechaFinal;
	private Rol rol;
	private String idNivel1;
	private Long perfil;
	private Long idUsuario;
	
	public CriteriosConsulta2SqlFilter (PersonaBean persona, Rol rol, String contrato, Long cveEstatus , Long tipoPlan,Date fechaIniacial, Date fechaFinal, String idNivel1,Long perfil,Long idUsuario) {
		this.persona = persona;
		this.rol = rol;
		this.contrato = contrato;
		this.cveEstatus = cveEstatus;
		this.fechaIniacial = fechaIniacial;
		this.fechaFinal = fechaFinal;
		this.tipoPlan = tipoPlan;
		this.idNivel1 = idNivel1;
		this.perfil = perfil;
		this.idUsuario = idUsuario;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.id_pros_oper ");
		stringSqlQuery.append(", op.numero_contrato ");
		stringSqlQuery.append(", s.tipo_solicitante TIPO_PERSONA ");
		stringSqlQuery.append(", s.nombre || decode(s.tipo_persona, 2,'',' ' || s.paterno) || decode(s.tipo_persona, 2,'',' ' || s.materno) nombre_cliente ");
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", op.fecha_activacion ");
		stringSqlQuery.append(", s.rfc ");
		stringSqlQuery.append(", case when po.cve_status not in (24,16) then am.insoluto_inicial else 0 end IMPORTE_FINANCIADO ");
		stringSqlQuery.append(", case when po.cve_status not in (24,16) then am.insoluto else 0 end SALDO_INSOLUTO ");
		stringSqlQuery.append(", case when po.cve_status not in (24,16) then am.saldo_impagado else 0 end IMPORTE_IMPAGADO ");
		stringSqlQuery.append(", s.id_persona ");
		
		stringSqlQuery.append(", ase.nombre||' '|| ase.paterno ||' '|| ase.materno ASESOR ");
		stringSqlQuery.append(", ofi.nombre||' '|| ofi.paterno ||' '|| ofi.materno OFICINA ");

		stringSqlQuery.append(", VENDEDOR.vendedor ");
		stringSqlQuery.append(", to_char(COVID_DEUDA.deuda_interes_covid + COVID_DEUDA.deuda_iva_covid,'$9,999,999.99') deuda_covid  ");
		stringSqlQuery.append(", VENDEDOR.sucursal_ci ");
		stringSqlQuery.append(", VENDEDOR.regional_ci ");
		
		stringSqlQuery.append(", case when ree.id_pros_oper is not null then 'REESTRUCTURADO' else '' end reestructurado ");
		
		stringSqlQuery.append(", case when EPRC.etapa_actual is not null then EPRC.etapa_actual else '' end etapa_actual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		
		stringSqlQuery.append(" left join fmatf_t_rel_reestructurados ree on op.id_pros_oper = ree.id_pros_oper  ");
		
		
		
		stringSqlQuery.append("	left join( ");
		
		stringSqlQuery.append(" WITH operacion AS (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" o.id_oper,  ");
		stringSqlQuery.append(" CASE WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.etapa  ELSE FALLIDO.etapa_actual_fallido  ");
		stringSqlQuery.append(" END AS etapa_actual,  ");
		stringSqlQuery.append(" CASE WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.id_etapa ELSE FALLIDO.id_etapa_fallido END AS id_etapa_actual  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" oo.id_oper,  ");
		stringSqlQuery.append(" r.id_periodo,  ");
		stringSqlQuery.append(" r.etapa,  ");
		stringSqlQuery.append(" r.id_etapa  ");
		stringSqlQuery.append(" FROM operaciones oo  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		
		
		
		
//		stringSqlQuery.append(" SELECT  ");
//		stringSqlQuery.append(" consu.id_oper,  ");
//		stringSqlQuery.append(" consu.id_periodo,  ");
//		stringSqlQuery.append(" subes.descripcion AS etapa,  ");
//		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa  ");
//		stringSqlQuery.append(" FROM FMATF_T_EPRC_CONSUMO consu  ");
//		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes ON consu.etapa_actual = subes.id_sub_estatus  ");
//		stringSqlQuery.append(" INNER JOIN (  ");
//		stringSqlQuery.append(" SELECT consu.id_oper, MAX(consu.id_periodo) AS id_periodo  ");
//		stringSqlQuery.append(" FROM FMATF_T_EPRC_CONSUMO consu  ");
//		stringSqlQuery.append(" GROUP BY consu.id_oper  ");
//		stringSqlQuery.append(" ) MAX_EPRC  ");
//		stringSqlQuery.append(" ON consu.id_oper = MAX_EPRC.id_oper  ");
//		stringSqlQuery.append(" AND MAX_EPRC.id_periodo = consu.id_periodo  ");
		
		stringSqlQuery.append(" SELECT id_oper, id_periodo, etapa, id_etapa  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT u.*,  ");
		stringSqlQuery.append(" ROW_NUMBER() OVER (  ");
		stringSqlQuery.append(" PARTITION BY u.id_oper  ");
		stringSqlQuery.append(" ORDER BY u.id_periodo DESC, u.pref ASC  ");
		stringSqlQuery.append(" ) rn  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT c.id_oper,  ");
		stringSqlQuery.append(" c.id_periodo,  ");
		stringSqlQuery.append(" s.descripcion AS etapa,  ");
		stringSqlQuery.append(" s.id_sub_estatus AS id_etapa,  ");
		stringSqlQuery.append(" 1 AS pref  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT c1.id_oper, c1.id_periodo, c1.etapa_actual  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CONSUMO c1  ");
		stringSqlQuery.append(" JOIN (  ");
		stringSqlQuery.append(" SELECT id_oper, MAX(id_periodo) AS id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CONSUMO  ");
		stringSqlQuery.append(" GROUP BY id_oper  ");
		stringSqlQuery.append(" ) m ON m.id_oper = c1.id_oper AND m.id_periodo = c1.id_periodo  ");
		stringSqlQuery.append(" ) c  ");
		stringSqlQuery.append(" JOIN fmatf_cat_sub_estatus s ON s.id_sub_estatus = c.etapa_actual  ");
		stringSqlQuery.append(" UNION ALL  ");
		stringSqlQuery.append(" SELECT b.id_oper,  ");
		stringSqlQuery.append(" b.id_periodo,  ");
		stringSqlQuery.append(" s.descripcion AS etapa,  ");
		stringSqlQuery.append(" s.id_sub_estatus AS id_etapa,  ");
		stringSqlQuery.append(" 0 AS pref  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT b1.id_oper, b1.id_periodo, b1.etapa_actual  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_BANCOPPEL_CONSUMO b1  ");
		stringSqlQuery.append(" JOIN (  ");
		stringSqlQuery.append(" SELECT id_oper, MAX(id_periodo) AS id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_BANCOPPEL_CONSUMO  ");
		stringSqlQuery.append(" GROUP BY id_oper  ");
		stringSqlQuery.append(" ) m ON m.id_oper = b1.id_oper AND m.id_periodo = b1.id_periodo  ");
		stringSqlQuery.append(" ) b  ");
		stringSqlQuery.append(" JOIN fmatf_cat_sub_estatus s ON s.id_sub_estatus = b.etapa_actual  ");
		stringSqlQuery.append(" ) u  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" WHERE rn = 1  ");
		
		stringSqlQuery.append(" ) r ON oo.id_oper = r.id_oper  ");
		stringSqlQuery.append(" ) EPRC ON o.id_oper = EPRC.id_oper  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT banco.id_oper, MAX(banco.id_periodo) AS max_id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_CONSUMO banco  ");
		stringSqlQuery.append(" GROUP BY banco.id_oper  ");
		stringSqlQuery.append(" ) venta_cartera ON o.id_oper = venta_cartera.id_oper  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" ff.id_oper,  ");
		stringSqlQuery.append(" subes.descripcion AS etapa_actual_fallido,  ");
		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa_fallido  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_fallidos_sub_estatus ff ON o.id_oper = ff.id_oper  ");
		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes  ON ff.id_sub_estatus_actual = subes.id_sub_estatus  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT ff.id_oper, MAX(ff.id_fallidos_sub_estatus) AS id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" FROM fmatf_t_fallidos_sub_estatus ff  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 1  ");
		stringSqlQuery.append(" GROUP BY ff.id_oper  ");
		stringSqlQuery.append(" ) MAXI ON o.id_oper = MAXI.id_oper AND ff.id_fallidos_sub_estatus = MAXI.id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 1 AND o.id_propietario = 1  ");
		stringSqlQuery.append(" ) FALLIDO ON o.id_oper = FALLIDO.id_oper  ");
		stringSqlQuery.append(" WHERE (FALLIDO.etapa_actual_fallido IS NOT NULL OR EPRC.etapa IS NOT NULL) AND venta_cartera.id_oper IS NULL  ");
		stringSqlQuery.append(" UNION  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" o.id_oper,  ");
		stringSqlQuery.append(" CASE WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.etapa ELSE FALLIDO.etapa_actual_fallido  END AS etapa_actual,  ");
		stringSqlQuery.append(" CASE WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.id_etapa ELSE FALLIDO.id_etapa_fallido END AS id_etapa_actual  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" oo.id_oper,  ");
		stringSqlQuery.append(" r.id_periodo,  ");
		stringSqlQuery.append(" r.etapa,  ");
		stringSqlQuery.append(" r.id_etapa  ");
		stringSqlQuery.append(" FROM operaciones oo  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" comer.id_oper,  ");
		stringSqlQuery.append(" comer.id_periodo,  ");
		stringSqlQuery.append(" subes.descripcion AS etapa,  ");
		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_COMERCIAL comer  ");
		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes ON comer.etapa_actual = subes.id_sub_estatus  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT comer.id_oper, MAX(comer.id_periodo) AS id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_COMERCIAL comer  ");
		stringSqlQuery.append(" GROUP BY comer.id_oper  ");
		stringSqlQuery.append(" ) MAX_EPRC  ");
		stringSqlQuery.append(" ON comer.id_oper = MAX_EPRC.id_oper AND MAX_EPRC.id_periodo = comer.id_periodo  ");
		stringSqlQuery.append(" ) r ON oo.id_oper = r.id_oper  ");
		stringSqlQuery.append(" ) EPRC ON o.id_oper = EPRC.id_oper  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT banco.id_oper, MAX(banco.id_periodo) AS max_id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_COMERCIAL banco  ");
		stringSqlQuery.append(" GROUP BY banco.id_oper  ");
		stringSqlQuery.append(" ) venta_cartera ON o.id_oper = venta_cartera.id_oper  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" ff.id_oper,  ");
		stringSqlQuery.append(" subes.descripcion AS etapa_actual_fallido,  ");
		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa_fallido  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_fallidos_sub_estatus ff ON o.id_oper = ff.id_oper  ");
		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes ON ff.id_sub_estatus_actual = subes.id_sub_estatus  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT ff.id_oper, MAX(ff.id_fallidos_sub_estatus) AS id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" FROM fmatf_t_fallidos_sub_estatus ff  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 2  ");
		stringSqlQuery.append(" GROUP BY ff.id_oper  ");
		stringSqlQuery.append(" ) MAXI  ");
		stringSqlQuery.append(" ON o.id_oper = MAXI.id_oper  AND ff.id_fallidos_sub_estatus = MAXI.id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 2 AND o.id_propietario = 1  ");
		stringSqlQuery.append(" ) FALLIDO ON o.id_oper = FALLIDO.id_oper  ");
		stringSqlQuery.append(" WHERE (FALLIDO.etapa_actual_fallido IS NOT NULL OR EPRC.etapa IS NOT NULL)  AND venta_cartera.id_oper IS NULL  ");
		stringSqlQuery.append(" UNION  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" o.id_oper,  ");
		stringSqlQuery.append(" CASE WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.etapa ELSE FALLIDO.etapa_actual_fallido END AS etapa_actual,  ");
		stringSqlQuery.append(" CASE  WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.id_etapa ELSE FALLIDO.id_etapa_fallido END AS id_etapa_actual  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" oo.id_oper,  ");
		stringSqlQuery.append(" r.id_periodo,  ");
		stringSqlQuery.append(" r.etapa,  ");
		stringSqlQuery.append(" r.id_etapa  ");
		stringSqlQuery.append(" FROM operaciones oo  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		
//		stringSqlQuery.append(" SELECT  ");
//		stringSqlQuery.append(" consu.id_oper,  ");
//		stringSqlQuery.append(" consu.id_periodo,  ");
//		stringSqlQuery.append(" subes.descripcion AS etapa,  ");
//		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa  ");
//		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_CONSUMO consu  ");
//		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes ON consu.etapa_actual = subes.id_sub_estatus  ");
//		stringSqlQuery.append(" INNER JOIN (  ");
//		stringSqlQuery.append(" SELECT consu.id_oper, MAX(consu.id_periodo) AS id_periodo  ");
//		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_CONSUMO consu  ");
//		stringSqlQuery.append(" GROUP BY consu.id_oper  ");
//		stringSqlQuery.append(" ) MAX_EPRC  ");
//		stringSqlQuery.append(" ON consu.id_oper = MAX_EPRC.id_oper AND MAX_EPRC.id_periodo = consu.id_periodo  ");
		
		stringSqlQuery.append(" SELECT id_oper, id_periodo, etapa, id_etapa  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT u.*,  ");
		stringSqlQuery.append(" ROW_NUMBER() OVER (  ");
		stringSqlQuery.append(" PARTITION BY u.id_oper  ");
		stringSqlQuery.append(" ORDER BY u.id_periodo DESC, u.pref ASC    ");
		stringSqlQuery.append(" ) rn  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT c.id_oper,  ");
		stringSqlQuery.append(" c.id_periodo,  ");
		stringSqlQuery.append(" s.descripcion AS etapa,  ");
		stringSqlQuery.append(" s.id_sub_estatus AS id_etapa,  ");
		stringSqlQuery.append(" 1 AS pref  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT c1.id_oper, c1.id_periodo, c1.etapa_actual  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_CONSUMO c1  ");
		stringSqlQuery.append(" JOIN (  ");
		stringSqlQuery.append(" SELECT id_oper, MAX(id_periodo) AS id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_CONSUMO  ");
		stringSqlQuery.append(" GROUP BY id_oper  ");
		stringSqlQuery.append(" ) m ON m.id_oper = c1.id_oper AND m.id_periodo = c1.id_periodo  ");
		stringSqlQuery.append(" ) c  ");
		stringSqlQuery.append(" JOIN fmatf_cat_sub_estatus s ON s.id_sub_estatus = c.etapa_actual  ");
		stringSqlQuery.append(" UNION ALL  ");
		stringSqlQuery.append(" SELECT b.id_oper,  ");
		stringSqlQuery.append(" b.id_periodo,  ");
		stringSqlQuery.append(" s.descripcion AS etapa,  ");
		stringSqlQuery.append(" s.id_sub_estatus AS id_etapa,  ");
		stringSqlQuery.append(" 0 AS pref  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT b1.id_oper, b1.id_periodo, b1.etapa_actual  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_BANCOPPEL_CI_CONSUMO b1  ");
		stringSqlQuery.append(" JOIN (  ");
		stringSqlQuery.append(" SELECT id_oper, MAX(id_periodo) AS id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_BANCOPPEL_CI_CONSUMO  ");
		stringSqlQuery.append(" GROUP BY id_oper  ");
		stringSqlQuery.append(" ) m ON m.id_oper = b1.id_oper AND m.id_periodo = b1.id_periodo  ");
		stringSqlQuery.append(" ) b  ");
		stringSqlQuery.append(" JOIN fmatf_cat_sub_estatus s ON s.id_sub_estatus = b.etapa_actual  ");
		stringSqlQuery.append(" ) u  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" WHERE rn = 1 ");
		
		
		stringSqlQuery.append(" ) r ON oo.id_oper = r.id_oper  ");
		stringSqlQuery.append(" ) EPRC ON o.id_oper = EPRC.id_oper  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" ff.id_oper,  ");
		stringSqlQuery.append(" subes.descripcion AS etapa_actual_fallido,  ");
		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa_fallido  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_fallidos_sub_estatus ff ON o.id_oper = ff.id_oper  ");
		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes ON ff.id_sub_estatus_actual = subes.id_sub_estatus  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT ff.id_oper, MAX(ff.id_fallidos_sub_estatus) AS id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" FROM fmatf_t_fallidos_sub_estatus ff  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 1  ");
		stringSqlQuery.append(" GROUP BY ff.id_oper  ");
		stringSqlQuery.append(" ) MAXI ON o.id_oper = MAXI.id_oper  AND ff.id_fallidos_sub_estatus = MAXI.id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 1 AND o.id_propietario <> 1  ");
		stringSqlQuery.append(" ) FALLIDO ON o.id_oper = FALLIDO.id_oper  ");
		stringSqlQuery.append(" WHERE (FALLIDO.etapa_actual_fallido IS NOT NULL OR EPRC.etapa IS NOT NULL)  ");
		stringSqlQuery.append(" UNION  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" o.id_oper,  ");
		stringSqlQuery.append(" CASE  WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.etapa ELSE FALLIDO.etapa_actual_fallido  END AS etapa_actual,  ");
		stringSqlQuery.append(" CASE WHEN FALLIDO.id_etapa_fallido IS NULL THEN EPRC.id_etapa ELSE FALLIDO.id_etapa_fallido  END AS id_etapa_actual  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" oo.id_oper,  ");
		stringSqlQuery.append(" r.id_periodo,  ");
		stringSqlQuery.append(" r.etapa,  ");
		stringSqlQuery.append(" r.id_etapa  ");
		stringSqlQuery.append(" FROM operaciones oo  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" comer.id_oper,  ");
		stringSqlQuery.append(" comer.id_periodo,  ");
		stringSqlQuery.append(" subes.descripcion AS etapa,  ");
		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_COMERCIAL comer  ");
		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes ON comer.etapa_actual = subes.id_sub_estatus  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT comer.id_oper, MAX(comer.id_periodo) AS id_periodo  ");
		stringSqlQuery.append(" FROM FMATF_T_EPRC_CIBCO_COMERCIAL comer  ");
		stringSqlQuery.append(" GROUP BY comer.id_oper  ");
		stringSqlQuery.append(" ) MAX_EPRC ON comer.id_oper = MAX_EPRC.id_oper AND MAX_EPRC.id_periodo = comer.id_periodo  ");
		stringSqlQuery.append(" ) r ON oo.id_oper = r.id_oper  ");
		stringSqlQuery.append(" ) EPRC ON o.id_oper = EPRC.id_oper  ");
		stringSqlQuery.append(" LEFT JOIN (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" ff.id_oper,  ");
		stringSqlQuery.append(" subes.descripcion AS etapa_actual_fallido,  ");
		stringSqlQuery.append(" subes.id_sub_estatus AS id_etapa_fallido  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN fmatf_t_fallidos_sub_estatus ff ON o.id_oper = ff.id_oper  ");
		stringSqlQuery.append(" INNER JOIN fmatf_cat_sub_estatus subes ON ff.id_sub_estatus_actual = subes.id_sub_estatus  ");
		stringSqlQuery.append(" INNER JOIN (  ");
		stringSqlQuery.append(" SELECT ff.id_oper, MAX(ff.id_fallidos_sub_estatus) AS id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" FROM fmatf_t_fallidos_sub_estatus ff  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 2  ");
		stringSqlQuery.append(" GROUP BY ff.id_oper  ");
		stringSqlQuery.append(" ) MAXI  ");
		stringSqlQuery.append(" ON o.id_oper = MAXI.id_oper AND ff.id_fallidos_sub_estatus = MAXI.id_fallidos_sub_estatus  ");
		stringSqlQuery.append(" WHERE ff.id_tipo_cartera = 2  AND o.id_propietario <> 1  ");
		stringSqlQuery.append(" ) FALLIDO ON o.id_oper = FALLIDO.id_oper  ");
		stringSqlQuery.append(" WHERE (FALLIDO.etapa_actual_fallido IS NOT NULL OR EPRC.etapa IS NOT NULL)  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" id_oper,  ");
		stringSqlQuery.append(" MAX(etapa_actual) KEEP (DENSE_RANK LAST ORDER BY id_etapa_actual) AS etapa_actual  ");
		stringSqlQuery.append(" FROM operacion  ");
		//stringSqlQuery.append(" WHERE id_oper = 40123  ");
		stringSqlQuery.append(" GROUP BY id_oper  ");

		
		stringSqlQuery.append("	)EPRC on op.id_oper = EPRC.id_oper ");
		
		stringSqlQuery.append("  left join( ");
		stringSqlQuery.append(" 	       select  ");
		stringSqlQuery.append("  	         o.id_oper ");
		stringSqlQuery.append("  	       , nvl(co.original_comision_interes,0.0) - nvl(PAGO.comision_pagada,0) deuda_interes_covid ");
		stringSqlQuery.append(" 	       , nvl(co.original_comision_iva,0.0) - nvl(PAGO.iva_comision_pagada,0) deuda_iva_covid ");
		stringSqlQuery.append(" 	       from vw_pros_vehiculo_cotizacion vw ");
		stringSqlQuery.append(" 	       inner join operaciones o on vw.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append("   	       inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append("  	       left join( ");
		stringSqlQuery.append(" 	           select     ");
		stringSqlQuery.append(" 	             bb.id_oper    ");
		stringSqlQuery.append("  	           , nvl(sum(bb.comision),0) comision_pagada ");
		stringSqlQuery.append("  	           , nvl(sum(bb.iva_comision),0)  iva_comision_pagada  ");
		stringSqlQuery.append("  	           from fmatf_t_saldo_comision_interes bb     ");
		stringSqlQuery.append(" 	           group by bb.id_oper ");
		stringSqlQuery.append(" 	       )PAGO on o.id_oper = PAGO.id_oper ");
		stringSqlQuery.append("  )COVID_DEUDA on op.id_oper = COVID_DEUDA.id_oper ");
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" po.id_pros_oper  ");
		stringSqlQuery.append(" ,c.ejecutivo_ci  vendedor ");
		stringSqlQuery.append(" ,c.sucursal_ci ");
		stringSqlQuery.append(" ,c.regional_ci ");
		stringSqlQuery.append(" from prospecto_operaciones po ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on po.ID_PROS_OPER = vpvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel  ");
		stringSqlQuery.append(" left join datos_per_niveles ofi ON ofi.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ofi.ID_NIVEL_2 is null  ");
		stringSqlQuery.append(" where ofi.id_nivel_1 in(140)   ");
		stringSqlQuery.append(" )VENDEDOR on op.id_pros_oper = VENDEDOR.id_pros_oper  ");
		
		
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status not in (16,5) ");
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
		stringSqlQuery.append("left join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("left join ( ");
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
		stringSqlQuery.append(") s on op.id_pros_oper = s.id_pros_oper ");
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("SELECT a.id_oper ");
			stringSqlQuery.append(",max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial ");
			stringSqlQuery.append(",sum(case when trunc(last_day(sysdate)) <= a.fecha_fin then NVL(a.amortizacion, 0) + NVL(a.extra, 0) -  NVL(cobros_a.capital,0)   else 0 end) insoluto "); 
			stringSqlQuery.append(",sum(case when trunc(last_day(sysdate)) > a.fecha_fin ");   
					  stringSqlQuery.append("then NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0) - NVL(cobros_a.importe, 0) else 0 end ");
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
		stringSqlQuery.append(" left join datos_per_niveles dpn ON po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left join datos_per_niveles ofi ON ofi.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ofi.ID_NIVEL_2 is null ");
		stringSqlQuery.append(" left join datos_per_niveles ase ON ase.ID_NIVEL_1 = dpn.ID_NIVEL_1 and ase.ID_NIVEL_2 = dpn.ID_NIVEL_2 and ase.ID_NIVEL_3 is null ");
		stringSqlQuery.append(" left join rel_usuario_nivel run on ase.id_datos_per_nivel = run.id_datos_per_nivel ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String sqlInstruction = "where ";
		
		if(new Long(112L).equals(perfil)||new Long(135L).equals(perfil)) {
			stringSqlQuery.append(" where cn_1.visible = 'S'     ");
			//stringSqlQuery.append(" where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,5,6,9,10,99,102,103,105,107,108,109,7,8,111,11,138)");
			stringSqlQuery.append(" and ase.ID_NIVEL_4 is null and run.id_usuario = :idUsuario ");
			sqlInstruction = "and ";
		}
		
		if (cveEstatus != null){
			stringSqlQuery.append(sqlInstruction + " po.cve_status = :cveEstatus ");
			sqlInstruction = "and ";
		}
		
		if (!idNivel1.equals("")) {
			stringSqlQuery.append(sqlInstruction + " dpn.id_nivel_1 = :idNivel1 ");
			sqlInstruction = "and ";
		}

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
			stringSqlQuery.append(sqlInstruction + " (trunc(op.fecha_activacion) >= trunc(:fechaIniacial) and trunc(op.fecha_activacion) <= trunc(:fechaFinal)) ");
		}
		
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if(new Long(112L).equals(perfil)||new Long(135L).equals(perfil)) {
			query.setParameter("idUsuario", idUsuario);
		}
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
