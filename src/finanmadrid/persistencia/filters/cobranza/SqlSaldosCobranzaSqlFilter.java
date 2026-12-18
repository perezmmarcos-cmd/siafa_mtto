package finanmadrid.persistencia.filters.cobranza;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRepartoCobranza;
import finanmadrid.persistencia.pojo.SqlSaldosCobranza;

public class SqlSaldosCobranzaSqlFilter extends SqlFilter {
 
 private String contratosInvalidos;
 
 public SqlSaldosCobranzaSqlFilter() {
  super();
 }

// public SqlSaldosCobranzaSqlFilter(String contratosInvalidos) {
//  super();
//  this.contratosInvalidos = contratosInvalidos;
// }

 @Override
 protected void addProjection(StringBuilder stringSqlQuery) {
	  stringSqlQuery.append("  select ID_OPER,  ");
	  stringSqlQuery.append("  CONTRATO,   ");
	  stringSqlQuery.append("  ESTATUS,   ");
	  stringSqlQuery.append("  NOMBRE_CLIENTE,  ");
	  stringSqlQuery.append("  CAPITAL_VENCIDO,   ");
	  stringSqlQuery.append("  INTERES_VENCIDO,   ");
	  stringSqlQuery.append("  IVA_VENCIDO,   ");
	  stringSqlQuery.append("  CARGOS,   ");
	  stringSqlQuery.append("  INTERES_MORATORIO,  ");
	  stringSqlQuery.append("  IVA_MORATORIO,  ");
	  stringSqlQuery.append("  TOTAL,  ");
	  stringSqlQuery.append("  DIAS_VENCIDO,  ");
	  stringSqlQuery.append("  IGUAL_30_DIAS,   ");
	  stringSqlQuery.append("  IGUAL_60_DIAS,   ");
	  stringSqlQuery.append("  IGUAL_90_DIAS,   ");
	  stringSqlQuery.append("  IGUAL_120_DIAS,   ");
	  stringSqlQuery.append("  IGUAL_150_DIAS,    ");
	  stringSqlQuery.append("  IGUAL_180_DIAS,   ");
	  stringSqlQuery.append("  IGUAL_210_DIAS,    ");
	  stringSqlQuery.append("  IGUAL_240_DIAS,  ");
	  stringSqlQuery.append("  MAYOR_240_DIAS,    ");
	  stringSqlQuery.append("  SALDO_INSOLUTO,   ");
	  stringSqlQuery.append("  INTERES_PERIODO,   ");
	  stringSqlQuery.append("  IVA_PERIODO,    ");
	  stringSqlQuery.append("  FECHA_ULTIMO_PAGO,  ");
	  stringSqlQuery.append("  MONTO_PAGADO,        ");
	  stringSqlQuery.append("  MENSUALIDAD,  ");
	  stringSqlQuery.append("  TOTAL_INTERES_COVID,  ");
	  stringSqlQuery.append("  TOTAL_IVA_COVID,  ");
	  stringSqlQuery.append("  TOTAL_COVID,  ");
	  stringSqlQuery.append("  PAGO_MENSUAL_INTERES_COVID,  ");
	  stringSqlQuery.append("  PAGO_MENSUAL_IVA_COVID,  ");
	  stringSqlQuery.append("  TOTAL_MENSUAL_COVID,  ");
	  stringSqlQuery.append("  SUMA_PROX_PAGO_MAS_COVID         ");
	  stringSqlQuery.append("  ,DIFER_INT_PEND         ");
	  stringSqlQuery.append("  ,DIFER_IVA_PEND         ");
	  stringSqlQuery.append("  from VW_SALDOS_COBRA  ");
    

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
  query.addEntity(SqlSaldosCobranza.class);
 }

}
