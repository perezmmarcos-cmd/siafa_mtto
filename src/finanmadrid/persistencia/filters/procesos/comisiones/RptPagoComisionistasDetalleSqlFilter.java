package finanmadrid.persistencia.filters.procesos.comisiones;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptPagoComisiones;
import finanmadrid.persistencia.pojo.SqlRptPagoComisionistasDetalle;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptPagoComisionistasDetalleSqlFilter  extends SqlFilter{
	
	public enum RptPagoComisionistasTipo {
		X_CONTRATO(1L),X_COMISIONISTA(2L);
		
		private final Long id;

		private RptPagoComisionistasTipo(Long id) {
			this.id = id;
		}
		
		public static RptPagoComisionistasTipo getById(Long id) {
			RptPagoComisionistasTipo pagoCom = null;
			
			for (RptPagoComisionistasTipo pago: RptPagoComisionistasTipo.values()) {
				if (pago.getId().equals(id)){
					pagoCom = pago;
				}
			}
			return pagoCom;
		}

		public Long getId() {
			return id;
		}
	}
	
	private RptPagoComisionistasTipo pagoComisionistas = RptPagoComisionistasTipo.X_CONTRATO;
	private Date fechaInicio;
	private Date fechaFin;
	private Long periodo;
	private String contrato;
	private Propietario propietario;
	private Long tipoCartera;
	

	public RptPagoComisionistasDetalleSqlFilter(RptPagoComisionistasTipo pagoComisionistas, Date fechaInicio, Date fechaFin, Long periodo, String contrato, Propietario propietario, Long tipoCartera) {
		super();
		this.pagoComisionistas = pagoComisionistas;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.periodo = periodo;
		this.contrato = contrato;
		this.propietario = propietario;
		this.tipoCartera = tipoCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select to_number(op.numero_contrato) contrato ");
		
		stringSqlQuery.append(", case when m.tasa_iva is null or m.tasa_iva = 0 then 'SI' else 'NO' end excento_iva ");
		stringSqlQuery.append(", nvl(m.tasa_iva,0) tasa_iva ");
		stringSqlQuery.append(", ctc.descripcion tipo_cartera ");
		
		stringSqlQuery.append(", m.financiado_auto ");
		stringSqlQuery.append(", m.Localizador ");
		stringSqlQuery.append(", m.mtto_financiado ");
		stringSqlQuery.append(", am.interes ");
		stringSqlQuery.append(", m.plazo ");
		stringSqlQuery.append(", m.tasa ");
		stringSqlQuery.append(", m.tasa_apertura ");
		stringSqlQuery.append(", m.comision_prescriptor ");
//		stringSqlQuery.append(", (m.financiado_auto + m.Garantia_Extendida + m.Localizador + m.Accesorios) * (m.comision_prescriptor/100) comision_inicial ");
		stringSqlQuery.append(", nvl(vwcc.monto, op.comision_cedida) comision_inicial ");
		
		if (RptPagoComisionistasTipo.X_CONTRATO.equals(pagoComisionistas)) {
			
			stringSqlQuery.append(", null id_comisionista ");
			stringSqlQuery.append(", null rfc ");
			stringSqlQuery.append(", null paterno ");
			stringSqlQuery.append(", null materno ");
			stringSqlQuery.append(", null nombre ");
			stringSqlQuery.append(", null tipo_persona ");
			stringSqlQuery.append(", null fecha_pago ");
			
			stringSqlQuery.append(", null TIPO_COMISIONISTA ");
			stringSqlQuery.append(", null CURP ");
			stringSqlQuery.append(", null CP ");
			
			stringSqlQuery.append(", sum(isr_asimilado) isr_asimilado ");
			stringSqlQuery.append(", sum(isr_Simplificado) isr_simplificado ");
			
		} else if (RptPagoComisionistasTipo.X_COMISIONISTA.equals(pagoComisionistas)) {
			
			stringSqlQuery.append(", c.fecha_contable fecha_pago");
			stringSqlQuery.append(", max(c.referencia) referencia ");
			stringSqlQuery.append(", max(pgs.com_rfc) rfc ");
			stringSqlQuery.append(", max(case when pgs.tipo_persona = 1 then 'PF' else 'PM' end) tipo_persona ");
			
			stringSqlQuery.append(", max(pgs.paterno) paterno ");
			stringSqlQuery.append(", max(pgs.materno) materno ");
			stringSqlQuery.append(", max(pgs.nombre)||' '|| max(pgs.paterno)||' '|| max(pgs.materno) nombre ");
			stringSqlQuery.append(", sum(isr_asimilado) isr_asimilado ");
			stringSqlQuery.append(", sum(isr_Simplificado) isr_simplificado ");	
		
			stringSqlQuery.append(", max(nvl(vw.desc_tpo_comisionista,comisionista_act.descripcion)) TIPO_COMISIONISTA ");
			
			stringSqlQuery.append(", max(nvl(vw.curp, comisionista_act.curp)) CURP ");
			stringSqlQuery.append(", max(nvl(vw.cp, comisionista_act.cp)) CP ");
		}
		
		
		
		stringSqlQuery.append(", sum(c.importe_percibido) importe_percibido ");
		stringSqlQuery.append(", sum(c.iva_acreditable) iva_acreditable ");
		stringSqlQuery.append(", sum(c.iva_retenido) iva_retenido ");
		stringSqlQuery.append(", sum(c.isr_retenido) isr_retenido ");
		
		stringSqlQuery.append(", sum(c.importe_total) importe_total ");
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from (  ");
		stringSqlQuery.append("      select ac.id_oper, ac.referencia, co.id_periodo, co.fecha_contable  ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (24020300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) importe_percibido  ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (14050000) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) iva_acreditable  ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (24010201) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) iva_retenido  ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (24010202) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) isr_retenido  ");
		
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (24010900) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) isr_asimilado  ");
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (24010203) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) isr_Simplificado  ");
		
		stringSqlQuery.append("      , sum(nvl(case when ac.id_cuenta in (11020007) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) importe_total  ");
		stringSqlQuery.append("      from asientos_contables ac  ");
		stringSqlQuery.append("      inner join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");
		stringSqlQuery.append("      where ac.id_transaccion = 500  ");
		stringSqlQuery.append("      group by ac.id_oper, ac.referencia, co.id_periodo, co.fecha_contable  ");
		stringSqlQuery.append(") c  ");
		stringSqlQuery.append("inner join operaciones op on c.id_oper = op.id_oper ");
		stringSqlQuery.append("inner join fmatf_t_cat_tipos_cartera ctc on op.id_tipo_cartera = ctc.id_tipo_cartera ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("    select rco.id_oper,cc.id_comisionista  ");
		stringSqlQuery.append("    , pc.id_pago_comision  ");
		stringSqlQuery.append("    , cc.com_rfc  ");
		stringSqlQuery.append("    , cc.paterno  ");
		stringSqlQuery.append("    , cc.materno  ");
		stringSqlQuery.append("    , cc.nombre   ");
		stringSqlQuery.append("    , cc.tipo_persona  ");
		stringSqlQuery.append("    , pc.fecha_pago  ");
		stringSqlQuery.append("        from pago_comisiones pc  ");
		stringSqlQuery.append("         inner join rel_comisionista_operaciones rco on pc.id_comisionista = rco.id_comisionista and pc.id_oper = rco.id_oper and rco.activo = 'S'  ");
		stringSqlQuery.append("         inner join cat_comisionistas cc on pc.id_comisionista = cc.id_comisionista  ");
		stringSqlQuery.append("         where pc.aux = 1  ");
		stringSqlQuery.append(") pgs on c.id_oper = pgs.id_oper and c.referencia = pgs.id_pago_comision ");
		stringSqlQuery.append("left join (  ");
		stringSqlQuery.append("      select po.id_pros_oper, ct.tasa_base tasa, c.plazo, ct.Comision_Apertura tasa_apertura, ct.comision_prescriptor ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto  ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios ");
		stringSqlQuery.append("        , sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) Otros_Gastos ");
		stringSqlQuery.append("        , sum( nvl(rmc.monto, 0)) mtto_financiado ");
		stringSqlQuery.append("    	   , max(ci.valor) tasa_iva ");
		stringSqlQuery.append("      from prospecto_operaciones po  ");
		stringSqlQuery.append("      inner join vw_pros_vehiculo_cotizacion vc on po.id_pros_oper = vc.id_pros_oper  ");
		stringSqlQuery.append("      inner join cotizaciones c on vc.id_cotizacion = c.id_cotizacion  ");
		stringSqlQuery.append("      inner join cat_iva ci on c.cve_iva = ci.cve_iva "); 
		stringSqlQuery.append("      inner join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion  ");
		stringSqlQuery.append("      left join condiciones_tarifa ct on c.id_condicion = ct.id_condicion ");
		stringSqlQuery.append("      group by po.id_pros_oper, ct.tasa_base, c.plazo, ct.comision_apertura, ct.comision_prescriptor  ");
		stringSqlQuery.append(") m on op.id_pros_oper = m.id_pros_oper      ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("     select a.id_oper, sum(nvl(a.interes,0)) interes ");
		stringSqlQuery.append("     from amortizaciones a  ");
		stringSqlQuery.append("     group by a.id_oper ");
		stringSqlQuery.append(") am on op.id_oper = am.id_oper  ");
		
		stringSqlQuery.append("  left join VW_BIT_COMISIONISTAS vw on pgs.id_comisionista = vw.id_comisionista and trunc(vw.fec_mod) <=trunc(c.fecha_contable)  ");
		stringSqlQuery.append("  and op.id_oper= vw.id_oper   and vw.id_bit_comisionista   ");
		stringSqlQuery.append("  in( select max(bi.id_bitacora_comisionista ) from fmatf_t_bitacora_comisionistas bi where pgs.id_comisionista = bi.id_comisionista and trunc(bi.fecha) <=trunc(c.fecha_contable)) ");

		//		stringSqlQuery.append("left join ( ");
//		stringSqlQuery.append("   select max(bit.id_bitacora_comisionista), rco.id_oper, comi.id_comisionista, comi.nombre, Trunc(bit.fecha )fec_mod,bit.cp, ctc.descripcion, comi.curp ");
//		stringSqlQuery.append("   from CAT_COMISIONISTAS comi ");
//		stringSqlQuery.append("   inner join fmatf_t_bitacora_comisionistas bit on comi.id_comisionista = bit.id_comisionista ");
//		stringSqlQuery.append("   inner join rel_comisionista_operaciones rco on comi.id_comisionista = rco.id_comisionista and rco.activo = 'S' ");
//		stringSqlQuery.append("   inner join fmatf_t_cat_tipo_comisionista ctc on bit.id_tipo_comisionista = ctc.id_tipo_comisionista ");
//		stringSqlQuery.append("   group by bit.id_bitacora_comisionista, rco.id_oper, comi.id_comisionista, comi.nombre, Trunc(bit.fecha),bit.cp, ctc.descripcion, comi.curp ");
//		stringSqlQuery.append(")extras on op.id_oper = extras.id_oper and pgs.id_comisionista= extras.id_comisionista  and extras.fec_mod <= c.fecha_contable  ");

		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("   select comisi.id_comisionista, ctc.descripcion, comisi.curp, dom.cp ");
		stringSqlQuery.append("   from   CAT_COMISIONISTAS comisi ");
		stringSqlQuery.append("   inner join fmatf_t_cat_tipo_comisionista ctc on comisi.id_tipo_comisionista = ctc.id_tipo_comisionista ");
		stringSqlQuery.append("   left join rel_comisionista_domicilios rcd on comisi.id_comisionista= rcd.id_comisionista   ");
		stringSqlQuery.append("   left join domicilios dom on rcd.id_domicilio = dom.id_domicilio ");
		stringSqlQuery.append(")comisionista_act on pgs.id_comisionista=comisionista_act.id_comisionista  ");

		
		stringSqlQuery.append("   left join vw_comision_cedida_inicial     vwcc on  vwcc.id_pros_oper = op.id_pros_oper ");
		
		if (periodo != null){
			stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo  ");
		}
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String temp = "where ";
		
		if (fechaInicio != null && fechaFin != null){
			stringSqlQuery.append(temp + " trunc(c.fecha_contable) between :fechaInicio and :fechaFin ");
			temp = "and ";
		}
		if (periodo != null) {
			stringSqlQuery.append(temp + " c.id_periodo = :periodo ");
			temp = "and ";
		}
		if (!Str.esVacio(contrato)) {
			stringSqlQuery.append(temp + " op.numero_contrato like :contrato ");
			temp = "and ";
		}
		if (propietario != null) {
			stringSqlQuery.append(temp + " op.id_propietario in (:propietario) ");
			temp = "and ";
		}
		if (tipoCartera != null) {
			stringSqlQuery.append(temp + " op.id_tipo_cartera in (:tipoCartera) ");
			temp = "and ";
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (fechaInicio != null && fechaFin != null){
			query.setParameter("fechaInicio", fechaInicio);
			query.setParameter("fechaFin", fechaFin);
		}
		if (periodo != null) {
			query.setParameter("periodo", periodo);
		}
		if (!Str.esVacio(contrato)) {
			query.setParameter("contrato","%" +contrato+"%");
		}
		if (propietario != null) {
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
		if (tipoCartera != null) {
			query.setParameter("tipoCartera", tipoCartera);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by to_number(op.numero_contrato) ");
		stringSqlQuery.append(", case when m.tasa_iva is null or m.tasa_iva = 0 then 'SI' else 'NO' end ");
		
		if (RptPagoComisionistasTipo.X_COMISIONISTA.equals(pagoComisionistas)) {
			stringSqlQuery.append(", nvl(vw.desc_tpo_comisionista,comisionista_act.descripcion) ");
			stringSqlQuery.append(", nvl(vw.curp, comisionista_act.curp) ");
			stringSqlQuery.append(", nvl(vw.cp, comisionista_act.cp) ");
		}
		
		stringSqlQuery.append(", nvl(m.tasa_iva,0) ");
		stringSqlQuery.append(", ctc.descripcion ");
		stringSqlQuery.append(", m.financiado_auto ");
		stringSqlQuery.append(", m.Localizador ");
		stringSqlQuery.append(", m.mtto_financiado ");
		stringSqlQuery.append(", am.interes ");
		stringSqlQuery.append(", m.plazo ");
		stringSqlQuery.append(", m.tasa ");
		stringSqlQuery.append(", m.tasa_apertura ");
		stringSqlQuery.append(", m.comision_prescriptor ");
		stringSqlQuery.append(", nvl(vwcc.monto, op.comision_cedida)  ");
		
//		stringSqlQuery.append(", (m.financiado_auto + m.Garantia_Extendida + m.Localizador + m.Accesorios) * (m.comision_prescriptor/100) ");
		
		if (RptPagoComisionistasTipo.X_COMISIONISTA.equals(pagoComisionistas)) {
			stringSqlQuery.append(", c.fecha_contable ");
		}
		
		stringSqlQuery.append("order by to_number(op.numero_contrato) ");	
		
		if (RptPagoComisionistasTipo.X_COMISIONISTA.equals(pagoComisionistas)) {
			stringSqlQuery.append(", c.fecha_contable ");	
		}
		
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		if (RptPagoComisionistasTipo.X_CONTRATO.equals(pagoComisionistas)) {
			query.addEntity(SqlRptPagoComisiones.class);	
		} else if (RptPagoComisionistasTipo.X_COMISIONISTA.equals(pagoComisionistas)) {
			query.addEntity(SqlRptPagoComisionistasDetalle.class);
		}
		
	}

}

