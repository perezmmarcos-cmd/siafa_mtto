package finanmadrid.persistencia.filters.autorizaciones.scoring;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class MontoAPagarRealSqlFilter extends SqlFilter{

	private Long idProsOper;
	private Long idPersona;
	private Long idRol;
	private Long idCredito;
	
	public MontoAPagarRealSqlFilter(Long idProsOper,Long idPersona, Long idRol, Long idCredito){
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.idRol = idRol;
		this.idCredito = idCredito;
	}
		
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
        stringSqlQuery.append(" 	  select sum(nvl(a.pago,0) * nvl(cif.valor,1) *  nvl(cfp.factor,1)) pago_mes  	 ");

	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

        stringSqlQuery.append(" 	    from (  	 ");
        stringSqlQuery.append(" 	          select v.id_pros_oper, v.id_rol, v.id_persona, v.id_credito  	 ");
        stringSqlQuery.append(" 	          , max(case when v.cve_dato_buro = 'K' then v.valor end) indicador_financiero  	 ");
        stringSqlQuery.append(" 	          , sum(case when v.cve_dato_buro = 'J' then nvl(fmatf_f_es_numerico(replace(v.valor,'+','')),0) end) pago  	 ");
        stringSqlQuery.append(" 	          , max(case when v.cve_dato_buro = 'M' then v.valor end) frecuencia_pago  	 ");
        stringSqlQuery.append(" 	          from valor_dato_buro v  	 ");
		stringSqlQuery.append("      		  where v.id_pros_oper = :idProsOper ");
		stringSqlQuery.append("               and v.id_persona = :idPersona  ");
		stringSqlQuery.append("               and v.id_rol = :idRol  ");
        stringSqlQuery.append(" 	          and v.id_credito = :idCredito	 ");
        stringSqlQuery.append(" 	          group by v.id_pros_oper, v.id_rol, v.id_persona, v.id_credito  	 ");
        stringSqlQuery.append(" 	          /*having  max(case when v.cve_dato_buro = 'H' then v.valor end) is null  se comenta para obtener todas las ctas*/	 ");
        stringSqlQuery.append(" 	    ) a  	 ");
        stringSqlQuery.append(" 	    left join ( 	 ");
        stringSqlQuery.append(" 	         select ifi.clave_buro, mcv.valor 	 ");
        stringSqlQuery.append(" 	         from fmatf_t_mercado_cambi_val mcv 	 ");
        stringSqlQuery.append(" 	         inner join fmatf_t_indicadores_financi ifi on mcv.id_indicador = ifi.id_indicador  	 ");
        stringSqlQuery.append("              where  trunc(mcv.fecha_cotizacion) = trunc(:fechaCotizacion) ");
        stringSqlQuery.append(" 	    ) cif on INSTR(a.indicador_financiero,cif.clave_buro) > 0 	 ");
        stringSqlQuery.append(" 	     left join FMATF_T_CAT_FRECUENCIA_PAGOS cfp on a.frecuencia_pago = cfp.clave   	 ");

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
        
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
		query.setParameter("idPersona", idPersona);
		query.setParameter("idRol", idRol);
		query.setParameter("fechaCotizacion", new Date());
		query.setParameter("idCredito", idCredito);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {				
		stringSqlQuery.append(" 	     group by  a.id_pros_oper, a.id_rol, a.id_persona ,A.id_credito	 ");  
	}

	@Override
	protected void addEntidad(SQLQuery query) {}
}
