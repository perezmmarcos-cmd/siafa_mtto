package finanmadrid.persistencia.filters.proceso.pagos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaVentaCartera;

public class ConsultaVentaCarteraSqlFilter extends SqlFilter {
	
	private Long idSubEstatus;
	private Long idPeriodo;
	private Long idTipoCartera;

	public ConsultaVentaCarteraSqlFilter(Long idSubEstatus, Long idPeriodo,Long idTipoCartera) {
		super();
		this.idSubEstatus = idSubEstatus;
		this.idPeriodo = idPeriodo;
		this.idTipoCartera = idTipoCartera;

	}

	public ConsultaVentaCarteraSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" rownum identificador,  ");
		stringSqlQuery.append(" CONT.*  ");
		stringSqlQuery.append(" from (  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append("  dd.ID_PERIODO  ");
		stringSqlQuery.append(" ,dd.ID_SUB_ESTATUS  ");
		
		
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_NO_EXIGIBLE+dd.CAPITAL_VIGENTE_EXIGIBLE+dd.CAPITAL_VENCIDO_NO_EXIGIBLE+dd.CAPITAL_VENCIDO_EXIGIBLE)  CAPITAL ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VIGENTE_NO_EXIGIBLE+dd.INTERES_VIGENTE_EXIGIBLE+dd.INTERES_VENCIDO_NO_EXIGIBLE+dd.INTERES_VENCIDO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE) INTERES  ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_NO_EXIGIBLE+dd.CAPITAL_VIGENTE_EXIGIBLE+dd.CAPITAL_VENCIDO_NO_EXIGIBLE+dd.CAPITAL_VENCIDO_EXIGIBLE+dd.INTERES_VIGENTE_NO_EXIGIBLE+dd.INTERES_VIGENTE_EXIGIBLE+dd.INTERES_VENCIDO_NO_EXIGIBLE+dd.INTERES_VENCIDO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE+dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE)  TOTAL_CARTERA ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VIGENTE_NO_EXIGIBLE+dd.IVA_VIGENTE_EXIGIBLE+dd.IVA_VENCIDO_NO_EXIGIBLE+dd.IVA_VENCIDO_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE+dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE)  IVA ");
		
		
		stringSqlQuery.append(" ,SUM(dd.COMISION_APERTURA) COMISION_APERTURA  ");
		stringSqlQuery.append(" ,SUM(dd.IVA_COMISION_APERTURA) IVA_COMISION_APERTURA  ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_NO_EXIGIBLE) CAPITAL_VIGENTE_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VIGENTE_EXIGIBLE) CAPITAL_VIGENTE_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VENCIDO_NO_EXIGIBLE) CAPITAL_VENCIDO_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.CAPITAL_VENCIDO_EXIGIBLE) CAPITAL_VENCIDO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VIGENTE_NO_EXIGIBLE) INTERES_VIGENTE_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VIGENTE_EXIGIBLE) INTERES_VIGENTE_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VENCIDO_NO_EXIGIBLE) INTERES_VENCIDO_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.INTERES_VENCIDO_EXIGIBLE) INTERES_VENCIDO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VIGENTE_NO_EXIGIBLE) IVA_VIGENTE_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VIGENTE_EXIGIBLE) IVA_VIGENTE_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VENCIDO_NO_EXIGIBLE) IVA_VENCIDO_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.IVA_VENCIDO_EXIGIBLE) IVA_VENCIDO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE) COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE) COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE) COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE) COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE) COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE) COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE) COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE) COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE  ");
		stringSqlQuery.append(" ,SUM(dd.COMISION_X_COBRAR) COMISION_X_COBRAR  ");
		stringSqlQuery.append(" ,SUM(dd.IVA_COMISION_X_COBRAR) IVA_COMISION_X_COBRAR  ");
		stringSqlQuery.append(" ,SUM(dd.MONTO_RESERVA) MONTO_RESERVA  ");
		stringSqlQuery.append(" from fmatf_t_historico_mensual_reporte dd  ");
		stringSqlQuery.append(" inner join operaciones o on dd.id_oper = o.id_oper  ");
		stringSqlQuery.append(" where dd.ID_PERIODO = "+idPeriodo+" and dd.VENTA_CARTERA_ESTATUS = 'S' and o.id_tipo_cartera = "+idTipoCartera+"  ");
		stringSqlQuery.append(" group by dd.ID_PERIODO ,dd.ID_SUB_ESTATUS ");
		stringSqlQuery.append(" )CONT  ");

		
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
		query.addEntity(SqlConsultaVentaCartera.class);		
	}

}
