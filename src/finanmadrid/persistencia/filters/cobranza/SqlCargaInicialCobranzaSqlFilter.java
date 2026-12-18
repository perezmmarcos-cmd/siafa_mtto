package finanmadrid.persistencia.filters.cobranza;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCargaInicialCobranza;
import finanmadrid.persistencia.pojo.SqlRepartoCobranza;
import finanmadrid.persistencia.pojo.SqlSaldosCobranza;

public class SqlCargaInicialCobranzaSqlFilter extends SqlFilter {
 
 private String contratosInvalidos;
 
 public SqlCargaInicialCobranzaSqlFilter() {
  super();
 }



 @Override
 protected void addProjection(StringBuilder stringSqlQuery) {
	  stringSqlQuery.append("  select ID_OPER,  ");
	     stringSqlQuery.append("   NUMERO_CREDITO ,    ");
	     stringSqlQuery.append("   NOMBRE ,    ");
	     stringSqlQuery.append("   RFC ,    ");
	     stringSqlQuery.append("   CUENTA_PAGO ,    ");
	     stringSqlQuery.append("   AVAL ,    ");
	     stringSqlQuery.append("   TEL_AVAL_CASA ,    ");
	     stringSqlQuery.append("   TEL_TIT_CASA ,    ");
	     stringSqlQuery.append("   TEL_TIT_TRABAJO ,    ");
	     stringSqlQuery.append("   TEL_TIT_CEL ,    ");
	     stringSqlQuery.append("   E_MAIL ,    ");
	     stringSqlQuery.append("   NOMBRE_REF_1 ,    ");
	     stringSqlQuery.append("   PARENTESCO_1 ,    ");
	     stringSqlQuery.append("   TEL_REF1_CASA ,    ");
	     stringSqlQuery.append("   TEL_REF1_OFI ,    ");
	     stringSqlQuery.append("   TEL_REF1_CEL ,    ");
	     stringSqlQuery.append("   NOMBRE_REF_2 ,    ");
	     stringSqlQuery.append("   PARENTESCO_2 ,    ");
	     stringSqlQuery.append("   TEL_REF2_CASA ,    ");
	     stringSqlQuery.append("   TEL_REF2_OFI ,    ");
	     stringSqlQuery.append("   TEL_REF2_CEL ,    ");
	     stringSqlQuery.append("   NOMBRE_REF_3 ,    ");
	     stringSqlQuery.append("   PARENTESCO_3 ,    ");
	     stringSqlQuery.append("   TEL_REF3_CASA ,    ");
	     stringSqlQuery.append("   TEL_REF3_OFI ,    ");
	     stringSqlQuery.append("   TEL_REF3_CEL ,    ");
	     stringSqlQuery.append("   DIRECCION_CALLE ,    ");
	     stringSqlQuery.append("   NUMERO_EXT ,    ");
	     stringSqlQuery.append("   NUM_INTERIOR ,    ");
	     stringSqlQuery.append("   COLONIA ,    ");
	     stringSqlQuery.append("   DELEG_MUNICIPIO ,    ");
	     stringSqlQuery.append("   CIUDAD ,    ");
	     stringSqlQuery.append("   ESTADO ,    ");
	     stringSqlQuery.append("   CODIGO_POSTAL ,    ");
	     stringSqlQuery.append("   SALDO_INICIAL ,    ");
	     stringSqlQuery.append("   TIPO_GARANTIA ,    ");
	     stringSqlQuery.append("   MARCA ,    ");
	     stringSqlQuery.append("   MODELO ,    ");
	     stringSqlQuery.append("   ANIO ,    ");
	     stringSqlQuery.append("   VALOR_GARANTIA ,    ");
	     stringSqlQuery.append("   PLAZO ,    ");
	     stringSqlQuery.append("   TASA ,    ");
	     stringSqlQuery.append("   FECHA_INICIO ,    ");
	     stringSqlQuery.append("   FECHA_FIN ,    ");
	     stringSqlQuery.append("   MENSUALIDAD ,    ");
	     stringSqlQuery.append("   AGENCIA ,    ");
	     stringSqlQuery.append("   SALDO_INSOLUTO ,    ");
	     stringSqlQuery.append("   INTERES_PERIODO ,    ");
	     stringSqlQuery.append("   IVA_PERIODO ,    ");
	     stringSqlQuery.append("   CAPITAL_VENCIDO ,    ");
	     stringSqlQuery.append("   INTERES_VENCIDO ,    ");
	     stringSqlQuery.append("   IVA_VENCIDO ,    ");
	     stringSqlQuery.append("   CARGOS ,    ");
	     stringSqlQuery.append("   INTERES_MORATORIO ,    ");
	     stringSqlQuery.append("   IVA_MORATORIO ,    ");
	     stringSqlQuery.append("   TOTAL_VENCIDO ,    ");
	     stringSqlQuery.append("   TOTAL_LIQUIDAR ,    ");
	     stringSqlQuery.append("   IGUAL_30_DIAS ,    ");
	     stringSqlQuery.append("   IGUAL_60_DIAS ,    ");
	     stringSqlQuery.append("   IGUAL_90_DIAS ,    ");
	     stringSqlQuery.append("   IGUAL_120_DIAS ,    ");
	     stringSqlQuery.append("   IGUAL_150_DIAS ,    ");
	     stringSqlQuery.append("   IGUAL_180_DIAS ,    ");
	     stringSqlQuery.append("   IGUAL_210_DIAS ,    ");
	     stringSqlQuery.append("   IGUAL_240_DIAS ,    ");
	     stringSqlQuery.append("   MAYOR_240_DIAS ,    ");
	     stringSqlQuery.append("   PAGO_REALIZADO ,    ");
	     stringSqlQuery.append("   MONTO_PAGADO ,    ");
	     stringSqlQuery.append("   FECHA_ULTIMO_PAGO ,    ");
	     stringSqlQuery.append("   MONTO_ULTIMO_PAGO ,    ");
	     stringSqlQuery.append("   ESTADO_ACTUAL_COBRANZA ,    ");
	     stringSqlQuery.append("   PRODUCTO ,    ");
	     stringSqlQuery.append("   CUENTA_CLABE ,    ");
	     stringSqlQuery.append("   DIAS_IMPAGO ,    ");
	     stringSqlQuery.append("   TOTAL_INTERES_COVID ,    ");
	     stringSqlQuery.append("   TOTAL_IVA_COVID ,    ");
	     stringSqlQuery.append("   TOTAL_COVID ,    ");
	     stringSqlQuery.append("   PAGO_MENSUAL_INTERES_COVID ,    ");
	     stringSqlQuery.append("   PAGO_MENSUAL_IVA_COVID ,    ");
	     stringSqlQuery.append("   TOTAL_MENSUAL_COVID ,    ");
	     stringSqlQuery.append("   ASSUMA_PROX_PAGO_MAS_COVID     ");
	     stringSqlQuery.append("   from VW_CARGA_INICIAL_COBRA     ");  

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
  query.addEntity(SqlCargaInicialCobranza.class);
 }

}
