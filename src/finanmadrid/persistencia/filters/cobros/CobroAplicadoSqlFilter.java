	package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.cobros.SqlCobroAplicado;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CobroAplicadoSqlFilter extends SqlFilter {
	
	private Long idDetCobro;
	
	
	public CobroAplicadoSqlFilter(Long idDetCobro) {
		super();
		this.idDetCobro = idDetCobro;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("        Select Op.Id_Oper ");
		stringSqlQuery.append("        , c.fecha_cobro ");
		stringSqlQuery.append("        , dc.fecha_aplicacion ");
		stringSqlQuery.append("        , P.Id_Tipo_Penalizacion  ");
		stringSqlQuery.append("        , Dc.Id_Tipo_Aplicacion_Cobro ");
		stringSqlQuery.append("        , Dc.Id_Det_Cobro ");
		stringSqlQuery.append("        , Dc.Aud_Usuario Id_Usuario  ");
		stringSqlQuery.append("        , Null Reverso ");
		stringSqlQuery.append("        , Null Fecha_Valor ");
		
//		CatParametrosExtDAO dato = new CatParametrosExtDAO();
//		CatParametros catParametros= dato.findParam(SiafaConstantes.CANDADO_FILTER_COBROS_REVERSOS_COVID);

//		if("INACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append("        , Nvl(Ca.Numero_Recibo,P.Aux_1) Numero_Recibo  ");
			stringSqlQuery.append("        , Ca.Interes ");
			stringSqlQuery.append("        , Ca.Iva ");
//		}else if("ACTIVO".equals(catParametros.getValor().trim())){
//			stringSqlQuery.append("        , nvl( Nvl(Ca.Numero_Recibo,P.Aux_1),covid.recibo) Numero_Recibo  ");
//			stringSqlQuery.append("        , nvl(Ca.Interes,0) + nvl(covid.comision,0) Interes ");
//			stringSqlQuery.append("        , nvl(Ca.Iva,0) + nvl(covid.iva_comision,0) Iva ");
//		}
		
		stringSqlQuery.append("        , Dc.Imp_Cobro Importe_Total ");
		stringSqlQuery.append("        , Ca.Amortizacion ");
		stringSqlQuery.append("        , Cp.Importe Moratorio ");
		stringSqlQuery.append("        , Cp.Iva Iva_Mora ");
		stringSqlQuery.append("        , Am.Saldo_Cap_No_Vencido ");
		stringSqlQuery.append("        , am.Saldo_Cap_Vencido ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("        From Det_Cobros Dc  ");
		stringSqlQuery.append("        Inner Join Cobros C On C.Id_Cobro = Dc.Id_Cobro ");
		stringSqlQuery.append("        inner join operaciones op on dc.referencia = op.referencia_unica ");
		stringSqlQuery.append("        Left Join Cobros_Amortizacion Ca On Dc.Id_Det_Cobro = Ca.Id_Det_Cobro ");
		stringSqlQuery.append("        Left Join Cobros_Penalizacion Cp On Dc.Id_Det_Cobro = Cp.Id_Det_Cobro ");
		stringSqlQuery.append("        Left Join Penalizaciones P On Cp.Id_Penalizacion = P.Id_Penalizacion ");
		stringSqlQuery.append("        left outer join (  ");
		stringSqlQuery.append("              SELECT a.id_oper  ");
		stringSqlQuery.append("              ,Max(Case When A.Numero_Recibo = 1 Then A.Insoluto End) Insoluto_Inicial  ");
		stringSqlQuery.append("              ,Sum(Case When Trunc(Last_Day(Sysdate)) <= A.Fecha_Fin Then Nvl(A.Amortizacion, 0) + Nvl(A.Extra, 0) -  Nvl(Cobros_A.Capital,0)  else 0 End) Saldo_Cap_No_Vencido   ");
		stringSqlQuery.append("              ,sum(case when trunc(last_day(sysdate)) > a.fecha_fin  then NVL(a.amortizacion, 0) + NVL(a.extra, 0) - NVL(cobros_a.capital, 0)  else 0 end) saldo_cap_vencido     ");
		stringSqlQuery.append("              FROM amortizaciones a  ");
		stringSqlQuery.append("              LEFT OUTER JOIN ( ");
		stringSqlQuery.append("                SELECT ca.id_oper ");
		stringSqlQuery.append("                , ca.numero_recibo ");
		stringSqlQuery.append("                , SUM(NVL(ca.amortizacion, 0) ) capital ");
		stringSqlQuery.append("                FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("                GROUP BY ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("              ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append("              group by a.id_oper ");
		stringSqlQuery.append("        ) am on op.id_oper = am.id_oper ");
		
//		CatParametrosExtDAO dato = new CatParametrosExtDAO();
//		CatParametros catParametros= dato.findParam(SiafaConstantes.CANDADO_FILTER_COBROS_REVERSOS_COVID);
//
//		if("ACTIVO".equals(catParametros.getValor().trim())){
//			stringSqlQuery.append(" left join(  ");
//			stringSqlQuery.append(" select aa.id_oper, sum(aa.comision) comision, sum(aa.iva_comision) iva_comision, aa.id_det_cobro, aa.recibo  ");
//			stringSqlQuery.append(" from fmatf_t_saldo_comision_interes aa  ");
//			stringSqlQuery.append(" group by aa.id_oper, aa.recibo, aa.id_det_cobro  ");
//			stringSqlQuery.append(" )covid on op.id_oper = covid.id_oper and dc.Id_Det_Cobro = covid.id_det_cobro  ");
//		}
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" where dc.Id_Det_Cobro = :idDetCobro ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idDetCobro", idDetCobro);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCobroAplicado.class);

	}
	
}
