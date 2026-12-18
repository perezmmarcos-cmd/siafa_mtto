package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptPagoAsimilados;

public class RptAsimiladosSqlFilter extends SqlFilter {
	private String FechaInicio;
	private String CboHoraIni;
	private String CboMinIni;
	private String FechaFin;
	private String HoraFin;
	private String MinFin;	
	
	private Long idComisionista;
	
	public RptAsimiladosSqlFilter(String fechaInicio, String cboHoraIni,
			String cboMinIni, String fechaFin, String horaFin, String minFin) {
		super();
		FechaInicio = fechaInicio;
		CboHoraIni = cboHoraIni;
		CboMinIni = cboMinIni;
		FechaFin = fechaFin;
		HoraFin = horaFin;
		MinFin = minFin;
	}
	
	public RptAsimiladosSqlFilter(Long idComisionista){
		this.idComisionista = idComisionista; 
	}

	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("     select  "); 
		stringSqlQuery.append("     rownum identificador ");
		stringSqlQuery.append("    ,id_oper ");  
		stringSqlQuery.append("    ,num_empleado ");  
		stringSqlQuery.append("    ,Nombre_empleado ");  
		stringSqlQuery.append("    ,rfc ");   
		stringSqlQuery.append("    ,curp ");
		stringSqlQuery.append("    ,email ");  
		stringSqlQuery.append("    ,Importe_Gravado ");
		stringSqlQuery.append("    ,cantidad_de_descuento ");  
		stringSqlQuery.append("    ,Cantidad_a_Pagar "); 
		
		stringSqlQuery.append("    ,cp "); 
		
		stringSqlQuery.append("    from ( ");
		
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.id_oper ");
		stringSqlQuery.append(" , cat.consecutivo_asimilado num_empleado ");
		stringSqlQuery.append(" , cat.nombre||' '||cat.paterno||' '||cat.materno Nombre_empleado ");
		stringSqlQuery.append(" , cat.com_rfc rfc  ");
		stringSqlQuery.append(" , cat.curp ");
		stringSqlQuery.append(" , cat.email ");
		stringSqlQuery.append(" , pago.importe_pago Importe_Gravado ");
		stringSqlQuery.append(" , PIVOTE.Cantidad_de_Descuento cantidad_de_descuento ");
		stringSqlQuery.append(" , ac.importe        Cantidad_a_Pagar ");
		stringSqlQuery.append(" , cp ");
}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from VW_pago_comisiones v   ");
		stringSqlQuery.append(" inner join PAGO_COMISIONES pago on v.id_pago_comision = pago.id_pago_comision  ");
		stringSqlQuery.append(" inner join Rel_Comisionista_Operaciones rela on pago.id_comisionista = rela.id_comisionista and pago.id_oper = rela.id_oper and pago.aux = 1 ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto cli on v.id_pros_oper = cli.ID_PROS_OPER     ");
		stringSqlQuery.append(" inner join operaciones o on v.id_pros_oper = o.id_pros_oper     ");
		stringSqlQuery.append(" inner join cat_comisionistas cat on pago.id_comisionista = cat.id_comisionista and cat.id_tipo_comisionista in( 3,10)  ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipo_comisionista tipoc on cat.id_tipo_comisionista = tipoc.id_tipo_comisionista ");
		stringSqlQuery.append(" inner join cat_bancos ban on cat.id_banco = ban.id_banco  ");
		stringSqlQuery.append(" inner join asientos_contables ac on o.id_oper = ac.id_oper and ac.referencia = pago.id_pago_comision ");
		stringSqlQuery.append(" inner join contabilidad con on con.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append(" inner join( ");
		 
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.id_oper ");
		stringSqlQuery.append(" , cat.consecutivo_asimilado num_empleado ");
		stringSqlQuery.append(" , cat.nombre||' '||cat.paterno||' '||cat.materno Nombre_empleado ");
		stringSqlQuery.append(" , cat.com_rfc rfc  ");
		stringSqlQuery.append(" , cat.curp ");
		stringSqlQuery.append(" , cat.email ");
		stringSqlQuery.append(" , pago.importe_pago Importe_Gravado ");
		stringSqlQuery.append(" , ac.importe        Cantidad_de_Descuento ");
		stringSqlQuery.append(" , cat.id_comisionista ");

		stringSqlQuery.append(" , dom.cp ");
		
		stringSqlQuery.append(" from VW_pago_comisiones v   ");
		stringSqlQuery.append(" inner join PAGO_COMISIONES pago on v.id_pago_comision = pago.id_pago_comision  ");
		stringSqlQuery.append(" inner join Rel_Comisionista_Operaciones rela on pago.id_comisionista = rela.id_comisionista and pago.id_oper = rela.id_oper and pago.aux = 1 ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto cli on v.id_pros_oper = cli.ID_PROS_OPER     ");
		stringSqlQuery.append(" inner join operaciones o on v.id_pros_oper = o.id_pros_oper     ");
		stringSqlQuery.append(" inner join cat_comisionistas cat on pago.id_comisionista = cat.id_comisionista and cat.id_tipo_comisionista in( 3,10)   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipo_comisionista tipoc on cat.id_tipo_comisionista = tipoc.id_tipo_comisionista ");
		stringSqlQuery.append(" inner join cat_bancos ban on cat.id_banco = ban.id_banco  ");
		stringSqlQuery.append(" inner join asientos_contables ac on o.id_oper = ac.id_oper and ac.referencia = pago.id_pago_comision ");
		stringSqlQuery.append(" inner join contabilidad con on con.id_contabilidad = ac.id_contabilidad ");
		
		stringSqlQuery.append(" left join rel_comisionista_domicilios rcd on cat.id_comisionista = rcd.id_comisionista  ");
		stringSqlQuery.append(" left join domicilios dom on rcd.id_domicilio = dom.id_domicilio ");
		
		stringSqlQuery.append(" where ac.id_transaccion = 500 and ac.id_cuenta in (24010900)     ");
		
		
		
		if(idComisionista==null){
			stringSqlQuery.append(" and   pago.fecha_pago > to_date('"+FechaInicio+" "+CboHoraIni+":"+CboMinIni+"','DD/MM/YYYY HH24:MI')    ");
			stringSqlQuery.append(" and   pago.fecha_pago < to_date('"+FechaFin+" "+HoraFin+":"+MinFin+"','DD/MM/YYYY HH24:MI') ");
		}else{
			stringSqlQuery.append(" and   to_date(pago.fecha_pago,'DD/MM/YY') >= to_date(sysdate,'DD/MM/YY')    ");
			stringSqlQuery.append(" and   to_date(pago.fecha_pago,'DD/MM/YY') <= to_date(sysdate,'DD/MM/YY') ");
			stringSqlQuery.append(" and   cat.id_comisionista =  "+idComisionista+"  ");
		}
		
		stringSqlQuery.append(" )PIVOTE on o.id_oper = PIVOTE.id_oper and cat.id_comisionista = PIVOTE.id_comisionista ");
		stringSqlQuery.append(" where ac.id_transaccion = 500 and ac.id_cuenta in (11020007,11020008)     ");

		
		
		
		if(idComisionista==null){
			stringSqlQuery.append(" and   pago.fecha_pago > to_date('"+FechaInicio+" "+CboHoraIni+":"+CboMinIni+"','DD/MM/YYYY HH24:MI')    ");
			stringSqlQuery.append(" and   pago.fecha_pago < to_date('"+FechaFin+" "+HoraFin+":"+MinFin+"','DD/MM/YYYY HH24:MI') ");
		}else{
			stringSqlQuery.append(" and   to_date(pago.fecha_pago,'DD/MM/YY') >= to_date(sysdate,'DD/MM/YY')    ");
			stringSqlQuery.append(" and   to_date(pago.fecha_pago,'DD/MM/YY') <= to_date(sysdate,'DD/MM/YY') ");
			stringSqlQuery.append(" and   cat.id_comisionista = "+idComisionista+"  ");
		}
		
		stringSqlQuery.append(" ) ");

		
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	protected void addOptionalParameters(Query query) {
	}
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptPagoAsimilados.class);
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
