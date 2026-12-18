package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class GetFacturasEmitidasHistorico extends SqlFilter{

	private String tiposFacturas = "3,4,7,8";
	private String contrato;
	private String fechaIni;
	private String fechaFin;
	private String fechaIniCobro;
	private String fechaFinCobro;
	private Long tipoFactura;
	private Long envioFactura;
	private Long index;
	private boolean individual;
	private boolean count;
	private Object clase;

	/**
	 * 
	 * @return
	 */
	public Object getClase() {
		return clase;
	}

	public void setClase(Object clase) {
		this.clase = clase;
	}

	public boolean isCount() {
		return count;
	}

	public void setCount(boolean count) {
		this.count = count;
	}

	private String fechaEmision = "";

	public GetFacturasEmitidasHistorico(String contrato, String fechaIni,
			String fechaFin, String fechaIniCobro, String fechaFinCobro,
			Long tipoFactura, Long envioFactura, Long index, boolean individual) {
		super();

		this.contrato = contrato;
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		this.fechaIniCobro = fechaIniCobro;
		this.fechaFinCobro = fechaFinCobro;
		this.tipoFactura = tipoFactura;
		this.envioFactura = envioFactura;
		this.index = index;
		this.individual = individual;

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		if (clase != null) {
			query.addEntity(clase.getClass());
		}

	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (individual) {
			/* FILTRO DE FECHAS DE EMISION  */
			stringSqlQuery.append(" where fac.fecha_emision is not null ");
			if (fechaIni != null && !fechaIni.equals("") && fechaFin != null
					&& !fechaFin.equals("")) {
				stringSqlQuery
						.append(" and  fac.fecha_emision between to_date('"
								+ fechaIni + "','dd/mm/yyyy') and to_date('"
								+ fechaFin + "','dd/mm/yyyy') ");
			} else if (fechaIni != null && !fechaIni.equals("")) {
				stringSqlQuery.append(" and  fac.fecha_emision >= to_date('"
						+ fechaIni + "','dd/mm/yyyy') ");
			} else if (fechaFin != null && !fechaFin.equals("")) {
				stringSqlQuery.append(" and  fac.fecha_emision <= to_date('"
						+ fechaFin + "','dd/mm/yyyy') ");
			}
			/* ************************ */
			/* FILTRO DE TIPO DE FACTURA  */
			if (tipoFactura == 0) {
				stringSqlQuery.append(" and fac.id_tipo_factura in("
						+ tiposFacturas + ")  ");
			} else {
				stringSqlQuery.append(" and fac.id_tipo_factura= "
						+ tipoFactura + " ");
			}
			/* ************************ */
			/* FILTRO DE ENVIO DE FACTURA */
			if (envioFactura == 0) {
			} else if (envioFactura == 1) {
				stringSqlQuery.append(" and fac.fecha_entrega is not null ");
			} else if (envioFactura == 2) {
				stringSqlQuery.append(" and fac.fecha_entrega is  null ");
			}
			/* ************************ */
			if (index == null) {
			} else {
				stringSqlQuery.append(" order by fac.id_factura ");
			}
			stringSqlQuery.append(" ) ");
			/* AGRUPAMIENTO MACA 10/04/2013*/
			stringSqlQuery.append(" group by ID_FACTURA, FECHA_FACTURA, FECHA_ENTREGA, FECHA_EMISION, ID_OPER, NUMERO_CONTRATO, CORREO, NOMBRE, TIPO_PERSONA, PAGADA ");
			/* ************************ */
			/* FILTRO DE FECHAS DE COBROS */
			if (fechaIniCobro != null && !fechaIniCobro.equals("")
					|| fechaFinCobro != null && !fechaFinCobro.equals("")) {
				if (fechaIniCobro != null && !fechaIniCobro.equals("")
						&& fechaFinCobro != null && !fechaFinCobro.equals("")) {
					stringSqlQuery
							.append("  where   fechaCobro between to_date('"
									+ fechaIniCobro
									+ "','dd/mm/yyyy') and to_date('"
									+ fechaFinCobro + "','dd/mm/yyyy') ");
				} else if (fechaIniCobro != null && !fechaIniCobro.equals("")) {
					stringSqlQuery.append("  where   fechaCobro >= to_date('"
							+ fechaIniCobro + "','dd/mm/yyyy') ");
				} else if (fechaFinCobro != null && !fechaFinCobro.equals("")) {
					stringSqlQuery.append("  where  fechaCobro <= to_date('"
							+ fechaFinCobro + "','dd/mm/yyyy') ");
				}
			}
			/* ************************ */
		} 
		else {
			// MASIVAS
			/* FILTRO DE TIPO DE FACTURA  */
			stringSqlQuery.append(" where fac.id_tipo_factura=" + tipoFactura
					+ " and  fac.fecha_emision is not null ");
			
			/* ************************ */
			/* FILTRO DE FECHAS DE EMISION  */
			if (fechaIni != null && !fechaIni.equals("") && fechaFin != null
					&& !fechaFin.equals("")) {

				stringSqlQuery
						.append(" and  fac.fecha_emision between to_date('"
								+ fechaIni + "','dd/mm/yyyy') and to_date('"
								+ fechaFin + "','dd/mm/yyyy') ");
			} else if (fechaIni != null && !fechaIni.equals("")) {
				stringSqlQuery.append(" and  fac.fecha_emision >= to_date('"
						+ fechaIni + "','dd/mm/yyyy') ");
			} else if (fechaFin != null && !fechaFin.equals("")) {
				stringSqlQuery.append(" and  fac.fecha_emision <= to_date('"
						+ fechaFin + "','dd/mm/yyyy') ");
			}
			/* FILTRO DE ENVIO DE FACTURA */
			if (envioFactura == 0) {
			} else if (envioFactura == 1) {
				stringSqlQuery.append(" and fac.fecha_entrega is not null ");
			} else if (envioFactura == 2) {
				stringSqlQuery.append(" and fac.fecha_entrega is  null ");
			}
			/* ************************ */
			/* FILTRO DE FECHAS DE COBROS */
			/* NO APLICA DEBIDO A QUE ES EL CONJUNTO DE MUCHOS PAGOS */ 
			/* ************************ */

		}// FIN DE MASIVAS
		if (count) {
			stringSqlQuery.append(")");
		}
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if (count) {
			stringSqlQuery.append(" select count(*)  from( ");
		}
		if (individual) {
			stringSqlQuery.append(" select ID_FACTURA, FECHA_FACTURA, FECHA_ENTREGA, FECHA_EMISION, ID_OPER, NUMERO_CONTRATO, CORREO, NOMBRE, TIPO_PERSONA, PAGADA, max(FECHACOBRO) FECHACOBRO from( ");
			stringSqlQuery.append("select distinct fac.id_factura id_factura, to_char(fac.fecha_factura, 'DD/MM/rrrr') fecha_factura, to_char(fac.fecha_entrega, 'DD/MM/rrrr') fecha_entrega,");
			stringSqlQuery.append(" to_char(fac.fecha_emision, 'DD/MM/rrrr') fecha_emision, oper.id_oper,  oper.numero_contrato, nvl(pf.correo, pm.correo) correo,");
			stringSqlQuery.append(" trim(ig.nombre || ' ' || nvl(ig.paterno,'') || ' ' || nvl(ig.materno,'')) nombre, ig.tp tipo_Persona, ta.pagado pagada, to_char(ta.fecha_liquidacion,'DD/MM/rrrr') fechaCobro  ");
		} else {// masiva
			stringSqlQuery.append("		select fac.id_factura id_factura, fac.fecha_factura, fac.fecha_entrega,fac.fecha_emision,0 id_oper , ");
			stringSqlQuery.append(" null numero_contrato, null correo ,'Publico en general' nombre, null tipo_Persona, ");
			stringSqlQuery.append("  'Sí' pagada, null fechaCobro ");
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		if (individual) {
			stringSqlQuery.append(" from fmatf_t_facturas_hist fac \n");
			stringSqlQuery.append(" inner join fmatf_t_det_factura_hist detfac \n");
			stringSqlQuery.append(" on detfac.id_factura = fac.id_factura \n");
			if (tipoFactura == 0) {
				stringSqlQuery.append(" and fac.id_tipo_factura in("
						+ tiposFacturas + ")  ");
			} else {
				stringSqlQuery.append(" and fac.id_tipo_factura= "
						+ tipoFactura + " ");
			}
			if (envioFactura == 0) {
			} else if (envioFactura == 1) {
				stringSqlQuery.append(" and fac.fecha_entrega is not null ");
			} else if (envioFactura == 2) {
				stringSqlQuery.append(" and fac.fecha_entrega is  null ");
			}

			stringSqlQuery.append(" inner join operaciones oper \n");
			stringSqlQuery.append(" on oper.id_oper = detfac.id_oper \n");
			if (contrato != null && !contrato.equals("")) {
				stringSqlQuery.append(" and  oper.numero_contrato like '%"
						+ contrato + "%' \n");
			}

			stringSqlQuery.append(" inner join (  \n");
			stringSqlQuery.append(" select gt.fid_persona, gt.mid_persona, po.id_pros_oper, gt.nombre, gt.paterno, gt.materno, gt.rfc, pfid, pmid, \n");
			stringSqlQuery.append("    case when gt.fid_persona is null then 2 else 1 end tp  \n");
			stringSqlQuery.append("  from prospecto_operaciones po \n");
			stringSqlQuery.append("  inner join ( \n");
			stringSqlQuery.append("  select id_rol, id_pros_oper,  case when tipo_persona = 1 then id_accesorio else null end pfid, \n");
			stringSqlQuery.append("  case when tipo_persona = 2 then id_accesorio else null end pmid,  \n");
			stringSqlQuery.append("  case when tipo_persona = 1 then id_persona else 0 end fid_persona, \n");
			stringSqlQuery.append("      case when tipo_persona = 2 then id_persona else 0 end mid_persona \n");
			stringSqlQuery.append("     from prospecto \n");
			stringSqlQuery.append("    where tipo_accesorio in (4,9) and status_activo ='S' and id_rol in (1) \n");
			stringSqlQuery.append("   )g \n");
			stringSqlQuery.append("   on g.id_pros_oper = po.id_pros_oper \n");
			stringSqlQuery.append("  inner join (  \n");
			stringSqlQuery.append("  select id_persona fid_persona, 0 mid_persona, rfc, nombre, paterno, materno \n");
			stringSqlQuery.append("   from fisicas f  \n");
			stringSqlQuery.append("  union \n");
			stringSqlQuery.append("   select 0, id_persona mid_persona, rfc, razon_social, null, null from morales m \n");
			stringSqlQuery.append("    ) gt \n");
			stringSqlQuery.append(" on g.fid_persona = gt.fid_persona and g.mid_persona = gt.mid_persona \n");
			stringSqlQuery.append(" ) ig \n");
			stringSqlQuery.append(" on oper.id_pros_oper=ig.id_pros_oper \n");
			stringSqlQuery.append(" left join prospectos_fisicos pf on pf.id_pros_fisico = ig.pfid \n");
			stringSqlQuery.append("left join Prospectos_Morales pm on pm.id_pros_moral = ig.pmid \n");
			stringSqlQuery.append(" left join ( \n");
			stringSqlQuery.append(" select a.id_oper, a.numero_recibo, ca.id_det_cobro, \n");
			stringSqlQuery.append(" case when a.amortizacion + a.extra + a.interes + a.iva <= pago_amortizacion then 'Sí' else 'No' end pagado, \n");
			stringSqlQuery.append(" ca.fecha_liquidacion \n");
			stringSqlQuery.append(" from amortizaciones a \n");
			stringSqlQuery.append(" left join ( \n");
			stringSqlQuery.append(" select ca.id_oper, ca.numero_recibo, sum(ca.amortizacion) + sum(ca.interes) + sum(ca.iva) pago_amortizacion, \n");
			stringSqlQuery.append("      max(dc.id_det_cobro) id_det_cobro, max(c.fecha_cobro) fecha_liquidacion \n");
			stringSqlQuery.append("    from cobros_amortizacion ca ");
			stringSqlQuery.append("    inner join det_cobros dc \n");
			stringSqlQuery.append("     on dc.id_det_cobro = ca.id_det_cobro \n");
			stringSqlQuery.append("    inner join cobros c \n");
			stringSqlQuery.append("      on dc.id_cobro = c.id_cobro \n");
			stringSqlQuery.append("     where (ca.id_oper, ca.numero_recibo) in ( \n");
			stringSqlQuery.append("            select df1.id_oper, df1.numero_recibo \n");
			stringSqlQuery.append("              from fmatf_t_facturas_hist f1 \n");
			stringSqlQuery.append("              inner join fmatf_t_det_factura_hist df1 \n");
			stringSqlQuery.append("              on f1.id_factura = df1.id_factura \n");

			if (fechaIni != null && !fechaIni.equals("") && fechaFin != null
					&& !fechaFin.equals("")) {
				fechaEmision = " where  f1.fecha_emision between to_date('"
						+ fechaIni + "','dd/mm/yyyy') and to_date('" + fechaFin
						+ "','dd/mm/yyyy') ";
				stringSqlQuery.append(fechaEmision);
			} else if (fechaIni != null && !fechaIni.equals("")) {
				fechaEmision = " where   f1.fecha_emision >= to_date('"
						+ fechaIni + "','dd/mm/yyyy') ";
				stringSqlQuery.append(fechaEmision);
			} else if (fechaFin != null && !fechaFin.equals("")) {
				fechaEmision = " where   f1.fecha_emision <= to_date('"
						+ fechaFin + "','dd/mm/yyyy') ";
				stringSqlQuery.append(fechaEmision);
			}
			stringSqlQuery
					.append("      group by df1.id_oper, df1.numero_recibo \n");
			stringSqlQuery.append(") \n");
			if (fechaIniCobro != null && !fechaIniCobro.equals("")
					|| fechaFinCobro != null && !fechaFinCobro.equals("")) {

				if (fechaIniCobro != null && !fechaIniCobro.equals("")
						&& fechaFinCobro != null && !fechaFinCobro.equals("")) {
					stringSqlQuery
							.append(" having  max(c.fecha_cobro) between to_date('"
									+ fechaIniCobro
									+ "','dd/mm/yyyy') and to_date('"
									+ fechaFinCobro + "','dd/mm/yyyy') ");
				} else if (fechaIniCobro != null && !fechaIniCobro.equals("")) {
					stringSqlQuery
							.append(" having  max(c.fecha_cobro) >= to_date('"
									+ fechaIniCobro + "','dd/mm/yyyy') ");
				} else if (fechaFinCobro != null && !fechaFinCobro.equals("")) {
					stringSqlQuery
							.append(" having  max(c.fecha_cobro) <= to_date('"
									+ fechaFinCobro + "','dd/mm/yyyy') ");
				}
			}
			stringSqlQuery.append("    group by ca.id_oper, ca.numero_recibo \n");
			stringSqlQuery.append("    )ca \n");
			stringSqlQuery.append("  on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo \n");
			stringSqlQuery.append("	where (a.id_oper, a.numero_recibo) in ( \n");
			stringSqlQuery.append("	select df1.id_oper, df1.numero_recibo \n");
			stringSqlQuery.append(" 	from fmatf_t_facturas_hist f1 \n");
			stringSqlQuery.append("	inner join fmatf_t_det_factura_hist df1 \n ");
			stringSqlQuery.append("	on f1.id_factura = df1.id_factura \n");
			stringSqlQuery.append(fechaEmision);
			stringSqlQuery.append("    group by df1.id_oper, df1.numero_recibo \n");
			stringSqlQuery.append("     ) \n");
			stringSqlQuery.append("  ) ta \n");
			stringSqlQuery.append(" on detfac.id_oper = ta.id_oper  and detfac.numero_recibo = ta.numero_recibo \n");

		} else {
			stringSqlQuery.append(" from Fmatf_t_Facturas_hist fac ");

		}
	}
	
}
