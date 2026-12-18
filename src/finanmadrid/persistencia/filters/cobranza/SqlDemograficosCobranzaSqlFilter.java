package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDemograficosCobranza;

public class SqlDemograficosCobranzaSqlFilter extends SqlFilter {
 
 
 public SqlDemograficosCobranzaSqlFilter() {
  super();
 }

// public SqlSaldosCobranzaSqlFilter(String contratosInvalidos) {
//  super();
//  this.contratosInvalidos = contratosInvalidos;
// }

 @Override
 protected void addProjection(StringBuilder stringSqlQuery) {
	  stringSqlQuery.append("  SELECT ID_OPER,  ");
	  stringSqlQuery.append("  NUM_CREDITO,  ");
	  stringSqlQuery.append("  NOMBRE,  ");
	  stringSqlQuery.append("  RFC,  ");
	  stringSqlQuery.append("  CUENTA_PAGO,  ");
	  stringSqlQuery.append("  AVAL,  ");
	  stringSqlQuery.append("  TEL_AVAL_CASA,  ");
	  stringSqlQuery.append("  TEL_TIT_CASA,  ");
	  stringSqlQuery.append("  TEL_TIT_TRABAJO,  ");
	  stringSqlQuery.append("  TEL_TIT_CEL,  ");
	  stringSqlQuery.append("  E_MAIL,  ");
	  stringSqlQuery.append("  NOMBRE_REF_1,  ");
	  stringSqlQuery.append("  PARENTESCO_1,  ");
	  stringSqlQuery.append("  TEL_REF1_CASA,  ");
	  stringSqlQuery.append("  TEL_REF1_OFI,  ");
	  stringSqlQuery.append("  TEL_REF1_CEL,  ");
	  stringSqlQuery.append("  NOMBRE_REF_2,  ");
	  stringSqlQuery.append("  PARENTESCO_2,  ");
	  stringSqlQuery.append("  TEL_REF2_CASA,  ");
	  stringSqlQuery.append("  TEL_REF2_OFI,  ");
	  stringSqlQuery.append("  TEL_REF2_CEL,  ");
	  stringSqlQuery.append("  NOMBRE_REF_3,  ");
	  stringSqlQuery.append("  PARENTESCO_3,  ");
	  stringSqlQuery.append("  TEL_REF3_CASA,  ");
	  stringSqlQuery.append("  TEL_REF3_OFI,  ");
	  stringSqlQuery.append("  TEL_REF3_CEL,  ");
	  stringSqlQuery.append("  DIRECCION_CALLE,  ");
	  stringSqlQuery.append("  NUMERO_EXT,  ");
	  stringSqlQuery.append("  NUM_INTERIOR,  ");
	  stringSqlQuery.append("  COLONIA,  ");
	  stringSqlQuery.append("  DELEG_MUNICIPIO,  ");
	  stringSqlQuery.append("  CIUDAD,  ");
	  stringSqlQuery.append("  ESTADO,  ");
	  stringSqlQuery.append("  CODIGO_POSTAL  ");
	  stringSqlQuery.append("  FROM VW_DEMOGRAFICOS_COB  ");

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
  query.addEntity(SqlDemograficosCobranza.class);
 }

}
