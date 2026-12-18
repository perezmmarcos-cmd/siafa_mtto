package finanmadrid.persistencia.filters.proceso.pagos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaVentaCarteraIndividual;

public class ConsultaVentaCarteraIndividualSqlFilter extends SqlFilter {
	
	private Long idSubEstatus;
	private Long idPeriodo;

	public ConsultaVentaCarteraIndividualSqlFilter(Long idSubEstatus, Long idPeriodo) {
		super();
		this.idSubEstatus = idSubEstatus;
		this.idPeriodo = idPeriodo;
	}

	public ConsultaVentaCarteraIndividualSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" dd.id_oper     ");
		stringSqlQuery.append(" ,dd.ID_PERIODO    ");
		stringSqlQuery.append(" ,dd.ID_SUB_ESTATUS    ");
		stringSqlQuery.append(" ,o.numero_contrato  ");
		stringSqlQuery.append(" ,nvl(vwp.nombre,'')||' '||nvl(vwp.paterno,'')||' '||nvl(vwp.materno,'') cliente  ");
		stringSqlQuery.append(" ,vwp.rfc  ");
		stringSqlQuery.append(" ,to_char(o.fecha_activacion,'dd/mm/yyyy') fecha_activacion  ");
		stringSqlQuery.append(" ,to_char(o.fecha_firma,'dd/mm/yyyy') fecha_firma  ");
		stringSqlQuery.append(" ,tipo.DESCRIPCION tipo_cartera  ");
		stringSqlQuery.append(" ,etapa.DESCRIPCION etapa  ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_NO_EXIGIBLE+dd.CAPITAL_VIGENTE_EXIGIBLE+dd.CAPITAL_VENCIDO_NO_EXIGIBLE+dd.CAPITAL_VENCIDO_EXIGIBLE)  CAPITAL   ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VIGENTE_NO_EXIGIBLE+dd.INTERES_VIGENTE_EXIGIBLE+dd.INTERES_VENCIDO_NO_EXIGIBLE+dd.INTERES_VENCIDO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE) INTERES    ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_NO_EXIGIBLE+dd.CAPITAL_VIGENTE_EXIGIBLE+dd.CAPITAL_VENCIDO_NO_EXIGIBLE+dd.CAPITAL_VENCIDO_EXIGIBLE+dd.INTERES_VIGENTE_NO_EXIGIBLE+dd.INTERES_VIGENTE_EXIGIBLE+dd.INTERES_VENCIDO_NO_EXIGIBLE+dd.INTERES_VENCIDO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE)  TOTAL_CARTERA  ");
		stringSqlQuery.append(" ,SUM(dd.MONTO_RESERVA) MONTO_RESERVA  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_X_COBRAR) COMISION_X_COBRAR    ");
		stringSqlQuery.append(" ,SUM(dd.IVA_COMISION_X_COBRAR) IVA_COMISION_X_COBRAR    ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VIGENTE_NO_EXIGIBLE+dd.IVA_VIGENTE_EXIGIBLE+dd.IVA_VENCIDO_NO_EXIGIBLE+dd.IVA_VENCIDO_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE)  IVA   ");
		stringSqlQuery.append(" ,to_char(AM.fecha_vencimiento,'dd/mm/yyyy') fecha_vencimiento ");
		stringSqlQuery.append(" ,AM2.total_recibos  ");
		stringSqlQuery.append(" ,con.TASA_BASE  ");
		stringSqlQuery.append(" ,dd.dias_atraso  ");
		stringSqlQuery.append(" ,prop.DESCRIPCION propietario  ");
		stringSqlQuery.append(" ,dd.venta_cartera_estatus  ");
		stringSqlQuery.append(" ,cate.descripcion estatus  ");
		
		stringSqlQuery.append(" ,SUM(dd.COMISION_APERTURA) COMISION_APERTURA    ");
		stringSqlQuery.append(" ,SUM(dd.IVA_COMISION_APERTURA) IVA_COMISION_APERTURA    ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_NO_EXIGIBLE) CAPITAL_VIGENTE_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_EXIGIBLE) CAPITAL_VIGENTE_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VENCIDO_NO_EXIGIBLE) CAPITAL_VENCIDO_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VENCIDO_EXIGIBLE) CAPITAL_VENCIDO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VIGENTE_NO_EXIGIBLE) INTERES_VIGENTE_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VIGENTE_EXIGIBLE) INTERES_VIGENTE_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VENCIDO_NO_EXIGIBLE) INTERES_VENCIDO_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VENCIDO_EXIGIBLE) INTERES_VENCIDO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VIGENTE_NO_EXIGIBLE) IVA_VIGENTE_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VIGENTE_EXIGIBLE) IVA_VIGENTE_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VENCIDO_NO_EXIGIBLE) IVA_VENCIDO_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VENCIDO_EXIGIBLE) IVA_VENCIDO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE) COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE) COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE) COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE) COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE) COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE) COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE) COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE) COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE    ");
		stringSqlQuery.append(" from fmatf_t_historico_mensual_reporte dd    ");
		stringSqlQuery.append(" left  join fmatf_cat_sub_estatus etapa on dd.id_sub_estatus = etapa.id_sub_estatus  ");
		stringSqlQuery.append(" inner join operaciones o on dd.id_oper = o.id_oper   ");
		
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper   ");
		stringSqlQuery.append(" inner join cat_status_operacion cate on pro.CVE_STATUS = cate.CVE_STATUS   ");
		
		stringSqlQuery.append(" inner join FMATF_T_CAT_PROPIETARIO prop on o.ID_PROPIETARIO = prop.ID_PROPIETARIO   ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_TIPOS_CARTERA tipo on o.ID_TIPO_CARTERA = tipo.ID_TIPO_CARTERA  ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vwp on o.id_pros_oper = vwp.id_pros_oper  ");
		stringSqlQuery.append(" inner join VW_PROS_VEHICULO_COTIZACION vww on o.id_pros_oper = vww.ID_PROS_OPER  ");
		stringSqlQuery.append(" inner join COTIZACIONES co on co.id_cotizacion = vww.id_cotizacion  ");
		stringSqlQuery.append(" inner join CONDICIONES_TARIFA con on co.ID_CONDICION = con.ID_CONDICION  ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select *  ");
		stringSqlQuery.append(" from (  ");
		stringSqlQuery.append(" select aa.id_oper, aa.numero_recibo, aa.fecha_fin + 1 as fecha_vencimiento,  ");
		stringSqlQuery.append(" ROW_NUMBER() OVER (PARTITION BY aa.id_oper ORDER BY aa.fecha_fin DESC) as rn  ");
		stringSqlQuery.append(" from amortizaciones aa  ");
		stringSqlQuery.append(" ) where rn = 1  ");
		stringSqlQuery.append(" ) AM on o.id_oper = AM.id_oper  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select aa.id_oper,count(*) total_recibos  ");
		stringSqlQuery.append(" from amortizaciones aa  ");
		stringSqlQuery.append(" group by aa.id_oper  ");
		stringSqlQuery.append(" )AM2 on  o.id_oper = AM2.id_oper  ");
		
		stringSqlQuery.append(" where dd.ID_PERIODO = "+idPeriodo+" ");
		
		stringSqlQuery.append(" group by  dd.id_oper, dd.ID_PERIODO    ");
		stringSqlQuery.append(" ,dd.ID_SUB_ESTATUS    ");
		stringSqlQuery.append(" ,o.numero_contrato  ");
		stringSqlQuery.append(" ,vwp.nombre,vwp.paterno,vwp.materno  ");
		stringSqlQuery.append(" ,vwp.rfc  ");
		stringSqlQuery.append(" ,o.fecha_activacion  ");
		stringSqlQuery.append(" ,o.fecha_firma  ");
		stringSqlQuery.append(" ,tipo.DESCRIPCION  ");
		stringSqlQuery.append(" ,etapa.DESCRIPCION  ");
		stringSqlQuery.append(" ,AM.fecha_vencimiento  ");
		stringSqlQuery.append(" ,AM2.total_recibos  ");
		stringSqlQuery.append(" ,con.TASA_BASE, dd.dias_atraso, prop.DESCRIPCION, dd.venta_cartera_estatus,cate.descripcion  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaVentaCarteraIndividual.class);		
	}

}
