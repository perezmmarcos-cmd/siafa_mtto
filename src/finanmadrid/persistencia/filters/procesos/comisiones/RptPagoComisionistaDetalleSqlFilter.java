package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptPagoComisionDetallado;

public class RptPagoComisionistaDetalleSqlFilter extends SqlFilter {
	private String FechaInicio;
	private String CboHoraIni;
	private String CboMinIni;
	private String FechaFin;
	private String HoraFin;
	private String MinFin;	
	
	public RptPagoComisionistaDetalleSqlFilter(String fechaInicio,
			String cboHoraIni, String cboMinIni, String fechaFin, String horaFin,
			String minFin) {
		super();
		FechaInicio = fechaInicio;
		CboHoraIni = cboHoraIni;
		CboMinIni = cboMinIni;
		FechaFin = fechaFin;
		HoraFin = horaFin;
		MinFin = minFin;
	}
	

	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("   o.id_oper ");
		stringSqlQuery.append(" , pago.id_pago_comision ");
		stringSqlQuery.append(" , to_char(pago.fecha_pago,'dd/mm/yyyy')                        fecha_pago ");
		stringSqlQuery.append(" , to_char(pago.fecha_pago,'HH24:MI:SS')                        hora_pago ");
		stringSqlQuery.append(" , cat.com_rfc                                                  rfc  ");
		stringSqlQuery.append(" , cat.nombre||' '||cat.paterno||' '||cat.materno               Nombre_Comisionista ");
		
		stringSqlQuery.append(" , max(nvl(vw.desc_tpo_comisionista,tipoc.descripcion)) tipo_comisionista ");
		
		stringSqlQuery.append(" , case when ban.cve_banco = 143 then 'Cibanco' else 'Interbancario' end  destino ");
		stringSqlQuery.append(" , case when pago.aux = 2 then (pago.importe_pago * -1) else  pago.importe_pago end comision_asignada ");

		stringSqlQuery.append(" , sum( case when ac.naturaleza = 'D' then (ac.importe * -1) else ac.importe end )comision_pagada ");

//		stringSqlQuery.append(" , case when pago.aux = 2 then (ac.importe * -1) else   ac.importe end  comision_pagada ");
		stringSqlQuery.append(" , cat.num_cuenta ");
	}
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from VW_pago_comisiones v   ");
		stringSqlQuery.append(" inner join PAGO_COMISIONES pago on v.id_pago_comision = pago.id_pago_comision  ");
		stringSqlQuery.append(" inner join Rel_Comisionista_Operaciones rela on pago.id_comisionista = rela.id_comisionista  and pago.id_oper = rela.id_oper  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto cli on v.id_pros_oper = cli.ID_PROS_OPER   ");
		stringSqlQuery.append(" inner join operaciones o on v.id_pros_oper = o.id_pros_oper   ");
		stringSqlQuery.append(" inner join cat_comisionistas cat on pago.id_comisionista = cat.id_comisionista   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipo_comisionista tipoc on cat.id_tipo_comisionista = tipoc.id_tipo_comisionista ");
		stringSqlQuery.append(" inner join cat_bancos ban on cat.id_banco = ban.id_banco  ");
		stringSqlQuery.append(" inner join asientos_contables ac on o.id_oper = ac.id_oper and ac.referencia = pago.id_pago_comision ");
		stringSqlQuery.append(" inner join contabilidad con on con.id_contabilidad = ac.id_contabilidad ");
		
		stringSqlQuery.append(" left join vw_bit_comisionistas vw  on cat.id_comisionista = vw.id_comisionista and trunc(vw.fec_mod) <= trunc(con.fecha_contable) and o.id_oper = vw.id_oper ");
		stringSqlQuery.append(" and vw.id_bit_comisionista in( select max(bi.id_bitacora_comisionista ) from fmatf_t_bitacora_comisionistas bi where cat.id_comisionista = bi.id_comisionista and trunc(bi.fecha) <=trunc(con.fecha_contable))  ");
		
		stringSqlQuery.append(" where ac.id_transaccion = 500 and ac.id_cuenta in (11020007, 11020008)     ");
		stringSqlQuery.append(" and   pago.fecha_pago > to_date('"+FechaInicio+" "+CboHoraIni+":"+CboMinIni+"','DD/MM/YYYY HH24:MI')    ");
		stringSqlQuery.append(" and   pago.fecha_pago < to_date('"+FechaFin+" "+HoraFin+":"+MinFin+"','DD/MM/YYYY HH24:MI') ");
		stringSqlQuery.append(" group by o.numero_contrato, pago.fecha_pago,o.fecha_activacion, cat.nombre||' '||cat.paterno||' '||cat.materno, cat.com_rfc,  ");
		stringSqlQuery.append(" cli.nombre||' '||cli.paterno||' '||cli.materno, ban.cve_banco, ac.importe,o.id_oper,tipoc.descripcion,pago.importe_pago ");
		stringSqlQuery.append(" , cat.num_cuenta,pago.aux, pago.id_pago_comision ");
	}
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	protected void addOptionalParameters(Query query) {
	}
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptPagoComisionDetallado.class);
	}


	public String getFechaInicio() {
		return FechaInicio;
	}


	public void setFechaInicio(String fechaInicio) {
		FechaInicio = fechaInicio;
	}


	public String getCboHoraIni() {
		return CboHoraIni;
	}


	public void setCboHoraIni(String cboHoraIni) {
		CboHoraIni = cboHoraIni;
	}


	public String getCboMinIni() {
		return CboMinIni;
	}


	public void setCboMinIni(String cboMinIni) {
		CboMinIni = cboMinIni;
	}


	public String getFechaFin() {
		return FechaFin;
	}


	public void setFechaFin(String fechaFin) {
		FechaFin = fechaFin;
	}


	public String getHoraFin() {
		return HoraFin;
	}


	public void setHoraFin(String horaFin) {
		HoraFin = horaFin;
	}


	public String getMinFin() {
		return MinFin;
	}


	public void setMinFin(String minFin) {
		MinFin = minFin;
	}
	
	
}
