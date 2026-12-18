/**
 * 
 */
package finanmadrid.persistencia.filters.operaciones;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlOperacionCliente;

/**
 * @author AMARROQUIN
 *
 */
public class OperacionClienteSqlFilter extends SqlFilter {

	private Long idOper;
	private String numeroContrato;
	private String nombre;
	private String paterno;
	private String materno;
	
	
	public OperacionClienteSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	public OperacionClienteSqlFilter(String numeroContrato) {
		super();
		this.numeroContrato = numeroContrato;
	}

	public OperacionClienteSqlFilter(String numeroContrato, String nombre, String paterno, String materno) {
		super();
		this.numeroContrato = numeroContrato;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
	}



	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", op.numero_contrato ");
		stringSqlQuery.append(", op.referencia_unica referencia ");
		stringSqlQuery.append(", op.fecha_firma ");
		stringSqlQuery.append(", op.fecha_activacion ");
		stringSqlQuery.append(", po.cve_status ");
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", vmf.monto monto_financiado ");
		stringSqlQuery.append(", cp.descripcion propietario ");
		stringSqlQuery.append(", ctc.descripcion tipo_cartera ");
		stringSqlQuery.append(", null exento_iva ");
		
		stringSqlQuery.append(", vcp.id_persona id_cliente, vcp.tp tipo_persona ");
		stringSqlQuery.append(", vcp.nombre , vcp.paterno , vcp.materno ");
		stringSqlQuery.append(", vcp.rfc ");
		stringSqlQuery.append(", doms.domicilio domicilio ");
		stringSqlQuery.append(", tels.telefonos ");
		stringSqlQuery.append(", pr.correo ");
		stringSqlQuery.append(", case when EPRC.etapa_actual is not null then EPRC.etapa_actual else '' end etapa_actual ");
		stringSqlQuery.append(", NVL(stpb.referencia,NVL(ref_panel.cta_clabe, NVL(stp.referencia, 'SIN DATO'))) clabe_STP ");
		stringSqlQuery.append(", NVL(migra.ld_vinculado,'') contratoLD ");

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("from operaciones op ");
		 stringSqlQuery.append("left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		 stringSqlQuery.append("left join fmatf_t_cat_tipos_cartera ctc on op.id_tipo_cartera = ctc.id_tipo_cartera ");
		 stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		 stringSqlQuery.append("left join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		 stringSqlQuery.append("left join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper ");
		 stringSqlQuery.append("left join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.id_pros_oper ");
		 stringSqlQuery.append("left join FMATF_T_REFERENCIAS_PAGOS_STP stp on op.id_oper = stp.id_oper ");
		 stringSqlQuery.append("left join FMATF_T_REFERENCIAS_PAGOS_STP_Bncppl stpb on op.id_oper = stpb.id_oper ");
		 
		 stringSqlQuery.append(" left join FMATF_T_REFS_PAGOS_PANEL ref_panel on op.id_oper = ref_panel.id_oper "
				 
		 		+ "left join (select id_pros_oper, pan.ld_vinculado "
		 		+ "                      from fmatf_t_panel_control pan "
		 		+ "                    union\r\n"
		 		+ "                    select aut.id_pros_oper, aut.ld_vinculado "
		 		+ "                      from fmatf_t_ld_auto_control aut) migra "
		 		+ "            on op.ID_PROS_OPER = migra.id_pros_oper ");
		 
		 stringSqlQuery.append("left join (    ");
		 stringSqlQuery.append("	select p.id_pros_oper "); 
		 stringSqlQuery.append("	, LISTAGG(ctl.descripcion || ':' || decode(t.lada,null,'',' (' || trim(t.lada) || ')' )  || decode(t.telefono,null,'',' ' || t.telefono) ||  decode(t.extension,null,'',' Ext ' || t.extension) , '  ') WITHIN GROUP (ORDER BY p.id_pros_oper) telefonos "); 
		 stringSqlQuery.append("	from telefonos t "); 
		 stringSqlQuery.append("	inner join prospecto p on p.id_accesorio = t.id_telefono "); 
		 stringSqlQuery.append("	left join CAT_TIPO_TELEFONOS ctl on t.cve_tipo_telefono = ctl.cve_tipo_telefono "); 
		 stringSqlQuery.append("	where p.tipo_accesorio = 2 and p.id_rol in (1,6) "); 
		 stringSqlQuery.append("	group by p.id_pros_oper "); 	 
	     stringSqlQuery.append(") tels on op.id_pros_oper = tels.id_pros_oper ");
	     stringSqlQuery.append("left join (    ");
	     stringSqlQuery.append("	select vpd.id_pros_oper ");
	     stringSqlQuery.append("	, do.calle ");
	     stringSqlQuery.append("	|| decode(do.numero_ext,null,'', ' ' || do.numero_ext) "); 
	     stringSqlQuery.append("	|| decode(do.numero_int,null,'', ' Int. ' || do.numero_int) "); 
	     stringSqlQuery.append("	|| ', Col. ' || CASE WHEN c.asenta IS NOT NULL THEN c.asenta ELSE do.colonia END "); 
	     stringSqlQuery.append("	|| ', ' || cac.descripcion ");
	     stringSqlQuery.append("	|| ' ' || cae.descripcion "); 
	     stringSqlQuery.append("	|| ' ' || do.cp domicilio "); 
	     stringSqlQuery.append("	from VW_PROSPECTOS_DOMICILIO vpd "); 
	     stringSqlQuery.append("	left join domicilios do on vpd.id_domicilio = do.id_domicilio ");
	     stringSqlQuery.append("	left join cat_estados  cae on do.cve_estado = cae.cve_estado  ");
	     stringSqlQuery.append("	left join cat_ciudades cac on do.cve_ciudad = cac.cve_ciudad  ");
	     stringSqlQuery.append("	left join cp c on c.id_cp = fmatf_f_es_numerico(do.colonia) ");
	     stringSqlQuery.append(") doms on op.id_pros_oper = doms.id_pros_oper ");
	     stringSqlQuery.append("left join (    ");
	     stringSqlQuery.append("	select pros.id_pros_oper, pros.id_prospecto, pros.tp, pros.correo  "); 
	     stringSqlQuery.append("	from ( "); 
	     stringSqlQuery.append("	    select p1.id_pros_oper, pf.id_pros_fisico id_prospecto, 1 tp, pf.correo  "); 
	     stringSqlQuery.append("	    from prospectos_fisicos pf "); 
	     stringSqlQuery.append("	    inner join prospecto p1 on p1.id_accesorio = pf.id_pros_fisico and p1.id_rol = 1 and p1.tipo_accesorio = 4 "); 
	     stringSqlQuery.append("	    union all "); 
	     stringSqlQuery.append("	    select p2.id_pros_oper, pm.id_pros_moral id_prospecto,  2 tp, pm.correo   "); 
	     stringSqlQuery.append("	    from prospectos_morales pm "); 
	     stringSqlQuery.append("	    inner join prospecto p2 on p2.id_accesorio = pm.id_pros_moral and p2.id_rol = 1 and p2.tipo_accesorio = 9 ");
	     stringSqlQuery.append("	) pros "); 
	     stringSqlQuery.append(") pr on op.id_pros_oper = pr.id_pros_oper "); 
	     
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

	     
	     
	     

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		
		if (idOper != null) {
			stringSqlQuery.append(aux + "op.id_oper = :idOper ");
			aux = "and ";
		}
		
		if (StringUtils.isNotBlank(numeroContrato)) {
			stringSqlQuery.append(aux + "op.numero_contrato like :numeroContrato ");
			aux = "and ";
		}
	
		if (StringUtils.isNotBlank(nombre)) {
			stringSqlQuery.append(aux + "vcp.nombre like :nombre ");
			aux = "and ";
		}
		
		if (StringUtils.isNotBlank(paterno)) {
			stringSqlQuery.append(aux + "vcp.paterno like :paterno ");
			aux = "and ";
		}
		
		if (StringUtils.isNotBlank(materno)) {
			stringSqlQuery.append(aux + "vcp.materno like :materno ");
		}

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idOper != null) {
			query.setParameter("idOper", idOper);
		}
		
		if (StringUtils.isNotBlank(numeroContrato)) {
			query.setParameter("numeroContrato", "%"+numeroContrato+"%");
		}
		
		if (StringUtils.isNotBlank(nombre)) {
			query.setParameter("nombre", "%"+nombre+"%");
		}
		
		if (StringUtils.isNotBlank(paterno)) {
			query.setParameter("paterno", "%"+paterno+"%");
		}
		
		if (StringUtils.isNotBlank(materno)) {
			query.setParameter("materno", "%"+materno+"%");
		} 
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlOperacionCliente.class);

	}

}

