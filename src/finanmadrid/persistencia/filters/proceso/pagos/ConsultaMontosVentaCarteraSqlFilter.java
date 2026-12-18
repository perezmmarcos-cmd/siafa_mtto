package finanmadrid.persistencia.filters.proceso.pagos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaVentaCarteraMontos;

public class ConsultaMontosVentaCarteraSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long idTipoCartera;

	public ConsultaMontosVentaCarteraSqlFilter(Long idPeriodo,Long idTipoCartera) {
		super();
		this.idPeriodo = idPeriodo;
		this.idTipoCartera = idTipoCartera;
	}

	public ConsultaMontosVentaCarteraSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {


		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" ROW_NUMBER() OVER (  ");
		stringSqlQuery.append(" ORDER BY u1.campo, u1.ID_PERIODO  ");
		stringSqlQuery.append(" ) AS IDENTIFICADOR,  ");
		stringSqlQuery.append(" u1.ID_PERIODO,  ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" u1.campo  AS ABONO,  ");
		stringSqlQuery.append(" u1.valor  AS ABONO_VALOR,  ");
		stringSqlQuery.append(" u2.campo  AS CARGO,  ");
		stringSqlQuery.append(" u2.valor  AS CARGO_VALOR  ");
		stringSqlQuery.append(" FROM  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" id_periodo,  ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" campo,  ");
		stringSqlQuery.append(" valor  ");
		stringSqlQuery.append(" FROM  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" dd.ID_PERIODO,  ");
		stringSqlQuery.append("   ");
		
		
		if(TipoCartera.CONSUMO.getId().equals(idTipoCartera)) {
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 1 THEN  ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA  ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE + dd.CAPITAL_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE + dd.CAPITAL_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D3,  ");
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 1 THEN  ");
			stringSqlQuery.append(" dd.INTERES_VIGENTE_NO_EXIGIBLE + dd.INTERES_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE + dd.INTERES_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D4,  ");
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 2 THEN  ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA  ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE + dd.CAPITAL_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE + dd.CAPITAL_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D5,  ");
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 2 THEN  ");
			stringSqlQuery.append(" dd.INTERES_VIGENTE_NO_EXIGIBLE + dd.INTERES_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE + dd.INTERES_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D6,  ");
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 3 THEN  ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA  ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE + dd.CAPITAL_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE + dd.CAPITAL_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D7,  ");
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 3 THEN  ");
			stringSqlQuery.append(" dd.INTERES_VIGENTE_NO_EXIGIBLE + dd.INTERES_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE + dd.INTERES_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D8,  ");
						
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 1 THEN  ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE + dd.IVA_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D9,  ");
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 2 THEN  ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE + dd.IVA_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D10,  ");
			
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 3 THEN  ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE + dd.IVA_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D11,  ");
			
			
			stringSqlQuery.append(" 0.0  AS D12,  ");
			stringSqlQuery.append(" 0.0  AS D13,  ");
			stringSqlQuery.append(" 0.0  AS D14,  ");
			stringSqlQuery.append(" 0.0  AS D15,  ");
			stringSqlQuery.append(" 0.0  AS D16,  ");
			stringSqlQuery.append(" SUM( CASE WHEN dd.id_sub_estatus = 1 THEN dd.MONTO_RESERVA ELSE 0 END ) AS D17,  ");
			stringSqlQuery.append(" SUM( CASE WHEN dd.id_sub_estatus = 2 THEN dd.MONTO_RESERVA ELSE 0 END ) AS D18,  ");
			stringSqlQuery.append(" SUM( CASE WHEN dd.id_sub_estatus = 3 THEN dd.MONTO_RESERVA ELSE 0 END ) AS D19,  ");
			stringSqlQuery.append(" 0.0  AS D20,  ");
			stringSqlQuery.append(" SUM(dd.COMISION_APERTURA + dd.COMISION_X_COBRAR)              AS D21,  ");
			stringSqlQuery.append(" SUM(dd.IVA_COMISION_APERTURA + dd.IVA_COMISION_X_COBRAR)      AS D22,  ");
			stringSqlQuery.append(" 0.0  AS D23  ");
			
		}else if (TipoCartera.COMERCIAL.getId().equals(idTipoCartera)) {
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 1 THEN  ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA    ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE + dd.CAPITAL_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE + dd.CAPITAL_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D3,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 1 THEN  ");
			stringSqlQuery.append(" dd.INTERES_VIGENTE_NO_EXIGIBLE + dd.INTERES_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE + dd.INTERES_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D4,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 2 THEN  ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA    ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE + dd.CAPITAL_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE + dd.CAPITAL_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D5,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 2 THEN  ");
			stringSqlQuery.append(" dd.INTERES_VIGENTE_NO_EXIGIBLE + dd.INTERES_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE + dd.INTERES_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D6,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 3 THEN  ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA    ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE + dd.CAPITAL_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE + dd.CAPITAL_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D7,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 3 THEN  ");
			stringSqlQuery.append(" dd.INTERES_VIGENTE_NO_EXIGIBLE + dd.INTERES_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE + dd.INTERES_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D8,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 1 THEN  ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE + dd.IVA_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D9,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 2 THEN  ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE + dd.IVA_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D10,    ");
			
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" CASE WHEN dd.id_sub_estatus = 3 THEN  ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE + dd.IVA_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" ELSE 0 END  ");
			stringSqlQuery.append(" ) AS D11,    ");
			
			stringSqlQuery.append(" 0.0  AS D12,    ");
			stringSqlQuery.append(" 0.0  AS D13,    ");
			stringSqlQuery.append(" 0.0  AS D14,    ");
			stringSqlQuery.append(" 0.0  AS D15,    ");
			
			stringSqlQuery.append(" SUM( CASE WHEN dd.id_sub_estatus = 1 THEN dd.MONTO_RESERVA ELSE 0 END ) AS D16,  ");
			stringSqlQuery.append(" SUM( CASE WHEN dd.id_sub_estatus = 2 THEN dd.MONTO_RESERVA ELSE 0 END ) AS D17,  ");
			stringSqlQuery.append(" SUM( CASE WHEN dd.id_sub_estatus = 3 THEN dd.MONTO_RESERVA ELSE 0 END ) AS D18,  ");
			
			stringSqlQuery.append(" 0.0  AS D19,    ");
			stringSqlQuery.append(" 0.0  AS D20,    ");
			stringSqlQuery.append(" SUM(dd.COMISION_APERTURA + dd.COMISION_X_COBRAR)              AS D21,    ");
			stringSqlQuery.append(" SUM(dd.IVA_COMISION_APERTURA + dd.IVA_COMISION_X_COBRAR)      AS D22,    ");
			stringSqlQuery.append(" 0.0  AS D23   ");
		}
		
		
		stringSqlQuery.append(" FROM fmatf_t_historico_mensual_reporte dd  ");
		stringSqlQuery.append(" INNER JOIN operaciones o  ");
		stringSqlQuery.append(" ON dd.id_oper = o.id_oper  ");
		
		stringSqlQuery.append(" WHERE o.id_tipo_cartera  = "+idTipoCartera+"  ");
		stringSqlQuery.append(" AND dd.id_periodo      = "+idPeriodo+" AND dd.VENTA_CARTERA_ESTATUS = 'S' ");
		stringSqlQuery.append(" GROUP BY dd.ID_PERIODO  ");
		stringSqlQuery.append(" ) t1  ");
		stringSqlQuery.append(" UNPIVOT (  ");
		stringSqlQuery.append(" valor  ");
		stringSqlQuery.append(" FOR campo IN (  ");
		stringSqlQuery.append(" D3,  D4,  D5,  D6,  D7,  D8,  D9,  ");
		stringSqlQuery.append(" D10, D11, D12, D13, D14, D15, D16,  ");
		stringSqlQuery.append(" D17, D18, D19, D20, D21, D22, D23  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" ) u1  ");
		stringSqlQuery.append(" INNER JOIN  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" id_periodo,  ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" campo,  ");
		stringSqlQuery.append(" valor  ");
		stringSqlQuery.append(" FROM  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" dd.ID_PERIODO,  ");
		stringSqlQuery.append("   ");
		
		
		if(TipoCartera.CONSUMO.getId().equals(idTipoCartera)) {
			stringSqlQuery.append(" 0.0                                                   AS D3,  ");
			stringSqlQuery.append(" 0.0                                                   AS D4,  ");
			stringSqlQuery.append(" 0.0                                                   AS D5,  ");
			stringSqlQuery.append(" 0.0                                                   AS D6,  ");
			stringSqlQuery.append(" 0.0                                                   AS D7,  ");
			stringSqlQuery.append(" 0.0                                                   AS D8,  ");
			stringSqlQuery.append(" 0.0                                                   AS D9,  ");
			stringSqlQuery.append(" 0.0                                                   AS D10,  ");
			stringSqlQuery.append(" 0.0                                                   AS D11,  ");
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE   + dd.IVA_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" )                                                   AS D12,  ");
			stringSqlQuery.append(" SUM(dd.MONTO_RESERVA)                                AS D13,  ");
			stringSqlQuery.append(" SUM(dd.MONTO_RESERVA)                                AS D14,  ");
			stringSqlQuery.append(" 0.0                                                   AS D15,  ");
			stringSqlQuery.append(" 0.0                                                   AS D16,  ");
			stringSqlQuery.append(" 0.0                                                   AS D17,  ");
			stringSqlQuery.append(" 0.0                                                   AS D18,  ");
			stringSqlQuery.append(" 0.0                                                   AS D19,  ");
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA  ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR  ");
			stringSqlQuery.append(" )                                                   AS D20,  ");
			stringSqlQuery.append(" 0.0                                                   AS D21,  ");
			stringSqlQuery.append(" 0.0                                                   AS D22,  ");
			stringSqlQuery.append(" SUM(  ");
			stringSqlQuery.append(" (dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA  ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE   + dd.CAPITAL_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE   + dd.CAPITAL_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.INTERES_VIGENTE_NO_EXIGIBLE   + dd.INTERES_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE   + dd.INTERES_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE  ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR            + dd.IVA_COMISION_X_COBRAR)  ");
			stringSqlQuery.append(" - (dd.MONTO_RESERVA)  ");
			stringSqlQuery.append(" )                                                   AS D23  ");
		}else if (TipoCartera.COMERCIAL.getId().equals(idTipoCartera)) {
			stringSqlQuery.append(" 0.0                                                   AS D3,    ");
			stringSqlQuery.append(" 0.0                                                   AS D4,    ");
			stringSqlQuery.append(" 0.0                                                   AS D5,    ");
			stringSqlQuery.append(" 0.0                                                   AS D6,    ");
			stringSqlQuery.append(" 0.0                                                   AS D7,    ");
			stringSqlQuery.append(" 0.0                                                   AS D8,    ");
			stringSqlQuery.append(" 0.0                                                   AS D9,    ");
			stringSqlQuery.append(" 0.0                                                   AS D10,    ");
			stringSqlQuery.append(" 0.0                                                   AS D11,    ");
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" dd.IVA_VIGENTE_NO_EXIGIBLE   + dd.IVA_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.IVA_VENCIDO_NO_EXIGIBLE  + dd.IVA_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_IVA_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" )                                                     AS D12,    ");
			stringSqlQuery.append(" SUM(dd.MONTO_RESERVA)                                 AS D13,    ");
			stringSqlQuery.append(" 0.0    												  AS D14,    ");
			stringSqlQuery.append(" 0.0                                                   AS D15,    ");
			stringSqlQuery.append(" 0.0                                                   AS D16,    ");
			stringSqlQuery.append(" 0.0                                                   AS D17,    ");
			stringSqlQuery.append(" 0.0                                                   AS D18,    ");
			stringSqlQuery.append(" SUM(dd.MONTO_RESERVA)                                 AS D19,    ");
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA    ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR   + dd.IVA_COMISION_X_COBRAR    ");
			stringSqlQuery.append(" )                                                   AS D20,    ");
			stringSqlQuery.append(" 0.0                                                   AS D21,    ");
			stringSqlQuery.append(" 0.0                                                   AS D22,    ");
			stringSqlQuery.append(" SUM(    ");
			stringSqlQuery.append(" (dd.COMISION_APERTURA    + dd.IVA_COMISION_APERTURA    ");
			stringSqlQuery.append(" + dd.CAPITAL_VIGENTE_NO_EXIGIBLE   + dd.CAPITAL_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.CAPITAL_VENCIDO_NO_EXIGIBLE   + dd.CAPITAL_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.INTERES_VIGENTE_NO_EXIGIBLE   + dd.INTERES_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.INTERES_VENCIDO_NO_EXIGIBLE   + dd.INTERES_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VIGENTE_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_NO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_INTERES_DIFERIDO_VENCIDO_EXIGIBLE    ");
			stringSqlQuery.append(" + dd.COMISION_X_COBRAR            + dd.IVA_COMISION_X_COBRAR)    ");
			stringSqlQuery.append(" - (dd.MONTO_RESERVA)    ");
			stringSqlQuery.append(" )                                                   AS D23  ");
			
		}
				
		
		
		stringSqlQuery.append(" FROM fmatf_t_historico_mensual_reporte dd  ");
		stringSqlQuery.append(" INNER JOIN operaciones o  ");
		stringSqlQuery.append(" ON dd.id_oper = o.id_oper  ");
		
		stringSqlQuery.append(" WHERE o.id_tipo_cartera  = "+idTipoCartera+"  ");
		stringSqlQuery.append(" AND dd.id_periodo      = "+idPeriodo+"  AND dd.VENTA_CARTERA_ESTATUS = 'S'  ");
		stringSqlQuery.append(" GROUP BY dd.ID_PERIODO  ");
		stringSqlQuery.append(" ) t2  ");
		stringSqlQuery.append(" UNPIVOT (  ");
		stringSqlQuery.append(" valor  ");
		stringSqlQuery.append(" FOR campo IN (  ");
		stringSqlQuery.append(" D3,  D4,  D5,  D6,  D7,  D8,  D9,  ");
		stringSqlQuery.append(" D10, D11, D12, D13, D14, D15, D16,  ");
		stringSqlQuery.append(" D17, D18, D19, D20, D21, D22, D23  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" ) u2  ");
		stringSqlQuery.append(" ON u1.ID_PERIODO     = u2.ID_PERIODO  ");
		
		stringSqlQuery.append(" AND u1.campo         = u2.campo  ");
		
		stringSqlQuery.append(" ORDER BY  ");
		stringSqlQuery.append(" CASE u2.campo  ");
		stringSqlQuery.append(" WHEN 'D3'  THEN 1  ");
		stringSqlQuery.append(" WHEN 'D4'  THEN 2  ");
		stringSqlQuery.append(" WHEN 'D5'  THEN 3  ");
		stringSqlQuery.append(" WHEN 'D6'  THEN 4  ");
		stringSqlQuery.append(" WHEN 'D7'  THEN 5  ");
		stringSqlQuery.append(" WHEN 'D8'  THEN 6  ");
		stringSqlQuery.append(" WHEN 'D9'  THEN 7  ");
		stringSqlQuery.append(" WHEN 'D10' THEN 8  ");
		stringSqlQuery.append(" WHEN 'D11' THEN 9  ");
		stringSqlQuery.append(" WHEN 'D12' THEN 10  ");
		stringSqlQuery.append(" WHEN 'D13' THEN 11  ");
		stringSqlQuery.append(" WHEN 'D14' THEN 12  ");
		stringSqlQuery.append(" WHEN 'D15' THEN 13  ");
		stringSqlQuery.append(" WHEN 'D16' THEN 14  ");
		stringSqlQuery.append(" WHEN 'D17' THEN 15  ");
		stringSqlQuery.append(" WHEN 'D18' THEN 16  ");
		stringSqlQuery.append(" WHEN 'D19' THEN 17  ");
		stringSqlQuery.append(" WHEN 'D20' THEN 18  ");
		stringSqlQuery.append(" WHEN 'D21' THEN 19  ");
		stringSqlQuery.append(" WHEN 'D22' THEN 20  ");
		stringSqlQuery.append(" WHEN 'D23' THEN 21  ");
		stringSqlQuery.append(" ELSE 99  ");
		stringSqlQuery.append(" END,  ");
		stringSqlQuery.append(" u1.ID_PERIODO  ");
		stringSqlQuery.append("  ");
				
		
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
		query.addEntity(SqlConsultaVentaCarteraMontos.class);		
	}

}
