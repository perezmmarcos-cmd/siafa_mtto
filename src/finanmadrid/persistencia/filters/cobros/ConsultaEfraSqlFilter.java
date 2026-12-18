package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValor;

public class ConsultaEfraSqlFilter extends SqlFilter {
	
	private String estatus;

	public ConsultaEfraSqlFilter(String estatus) {
		super();
		this.estatus = estatus;
	}

	public ConsultaEfraSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		// 1.- PEOR MOP ACTUAL  CUENTAS ABIERTAS
		
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,DATO_INVA_2.mop  mop_actual     ");
//		stringSqlQuery.append("	,rownum identificador    ");
//		stringSqlQuery.append("	,null tipo_credito    ");
//		stringSqlQuery.append("	,vw.id_persona   ");
//		stringSqlQuery.append("	,null otorgante   ");
//		stringSqlQuery.append("	,null udi  ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	left join fmatf_t_rel_reestructurados ree on vw.id_pros_oper = ree.id_pros_oper   ");
//		//stringSqlQuery.append("	left join operaciones o on vw.id_pros_oper = o.id_pros_oper      ");
//		//stringSqlQuery.append("	inner join ASIGNA_SOL_PRESCRIPTOR pres on vw.id_pros_oper = pres.id_pros_oper      ");
//		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on vw.id_pros_oper = vww.id_pros_oper ");
//		stringSqlQuery.append("	inner join prospecto_operaciones pro on vw.id_pros_oper = pro.id_pros_oper ");
//		stringSqlQuery.append("	left join(    ");
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,vw.id_credito    ");
//		stringSqlQuery.append("	,vw.valor mop    ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'B'    ");
//		stringSqlQuery.append("	)DATO_INVA_2 on vw.id_pros_oper = DATO_INVA_2.id_pros_oper and vw.id_credito = DATO_INVA_2.id_credito    ");
//		stringSqlQuery.append("	where  vw.cve_dato_buro = 'H' and vw.valor is null   ");
//		stringSqlQuery.append("	and vw.id_rol = 1   ");
//		//stringSqlQuery.append("	and o.fecha_activacion >= to_date ('01/01/2023','dd/mm/yyyy')    ");
//		//stringSqlQuery.append("	and o.fecha_activacion <  to_date ('30/09/2023','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and pro.fecha_entrada >= to_date ('01/01/2017','dd/mm/yyyy')    ");
//		stringSqlQuery.append("	and pro.fecha_entrada <  to_date ('31/03/2025','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and ree.id_reestructura is null    ");
//		//stringSqlQuery.append("	and substr (o.numero_contrato,0,3) <> '004'     ");
//		stringSqlQuery.append("	and vww.tp = 1    ");
//		//stringSqlQuery.append("	and pro.cve_status not in (24,16)   ");
//		stringSqlQuery.append("	and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)   ");
//		stringSqlQuery.append("	order by vw.id_pros_oper desc    ");
		
		
		// 2.- TIPO DE CUENTA DEL PEOR MOP ACTUAL
		
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,vw.valor  mop_actual     ");
//		stringSqlQuery.append("	,rownum identificador    ");
//		stringSqlQuery.append("	,DATO_INVA_2.tipo_credito    ");
//		stringSqlQuery.append("	,vw.id_persona    ");
//		stringSqlQuery.append("	,null otorgante   ");
//		stringSqlQuery.append("	,null udi  ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	left join fmatf_t_rel_reestructurados ree on vw.id_pros_oper = ree.id_pros_oper   ");
//		//stringSqlQuery.append("	left join operaciones o on vw.id_pros_oper = o.id_pros_oper      ");
//		//stringSqlQuery.append("	inner join ASIGNA_SOL_PRESCRIPTOR pres on vw.id_pros_oper = pres.id_pros_oper      ");
//		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on vw.id_pros_oper = vww.id_pros_oper ");
//		stringSqlQuery.append("	inner join prospecto_operaciones pro on vw.id_pros_oper = pro.id_pros_oper ");
//		stringSqlQuery.append("	inner join(    ");
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,vw.id_credito    ");
//		stringSqlQuery.append("	,vw.valor tipo_credito    ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'W'    ");
//		stringSqlQuery.append("	)DATO_INVA_2 on vw.id_pros_oper = DATO_INVA_2.id_pros_oper and vw.id_credito = DATO_INVA_2.id_credito    ");
//		stringSqlQuery.append("	where vw.cve_dato_buro = 'B' and vw.valor is not null     ");
//		stringSqlQuery.append("	and vw.id_rol = 1   ");
//		//stringSqlQuery.append("	and o.fecha_activacion >= to_date ('01/01/2023','dd/mm/yyyy')    ");
//		//stringSqlQuery.append("	and o.fecha_activacion <  to_date ('30/09/2023','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and pro.fecha_entrada >= to_date ('01/01/2017','dd/mm/yyyy')    ");
//		stringSqlQuery.append("	and pro.fecha_entrada <  to_date ('31/03/2025','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and ree.id_reestructura is null    ");
//		//stringSqlQuery.append("	and substr (o.numero_contrato,0,3) <> '004'     ");
//		stringSqlQuery.append("	and vww.tp = 1    ");
//		//stringSqlQuery.append("	and pro.cve_status not in (24,16)   ");
//		stringSqlQuery.append("	and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)   ");
//		stringSqlQuery.append("	order by vw.valor desc   ");
		
		// 3.- EXPERIENCIA EN AUTO 12 MESES CON MOP 1 O MOP 2 (SI/NO)
		
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,DATO_INVA_3.tipo_mop mop_actual ");
//		stringSqlQuery.append("	,rownum identificador ");
//		stringSqlQuery.append("	,null tipo_credito ");
//		stringSqlQuery.append("	,vw.id_persona ");
//		stringSqlQuery.append("	,null otorgante   ");
//		stringSqlQuery.append("	,null udi  ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	left join fmatf_t_rel_reestructurados ree on vw.id_pros_oper = ree.id_pros_oper   ");
//		//stringSqlQuery.append("	left join operaciones o on vw.id_pros_oper = o.id_pros_oper      ");
//		//stringSqlQuery.append("	inner join ASIGNA_SOL_PRESCRIPTOR pres on vw.id_pros_oper = pres.id_pros_oper      ");
//		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on vw.id_pros_oper = vww.id_pros_oper ");
//		stringSqlQuery.append("	inner join prospecto_operaciones pro on vw.id_pros_oper = pro.id_pros_oper ");
//		stringSqlQuery.append("	inner join(    ");
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,vw.id_credito    ");
//		stringSqlQuery.append("	,vw.valor tipo_credito    ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'W'   ");
//		stringSqlQuery.append("	and (vw.valor = 'ARRENDAMIENTO AUTOMOTRIZ' or vw.valor = 'COMPRA DE AUTOMOVIL' ) ");
//		stringSqlQuery.append("	)DATO_INVA_2 on vw.id_pros_oper = DATO_INVA_2.id_pros_oper and vw.id_credito = DATO_INVA_2.id_credito    ");
//		stringSqlQuery.append("	inner join(    ");
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,vw.id_credito    ");
//		stringSqlQuery.append("	,vw.valor tipo_mop    ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'B'    ");
//		stringSqlQuery.append("	)DATO_INVA_3 on vw.id_pros_oper = DATO_INVA_3.id_pros_oper and vw.id_credito = DATO_INVA_3.id_credito    ");
//		stringSqlQuery.append("	inner join prospecto pp on vw.id_pros_oper = pp.id_pros_oper ");
//		stringSqlQuery.append("	inner join BUROs_AUTENTICAdos bu on pp.id_accesorio = bu.ID_AUTENTICACION ");
//		stringSqlQuery.append("	where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio = 11 ");
//		stringSqlQuery.append("	and vw.cve_dato_buro = 'E' and vw.valor is not null     ");
//		stringSqlQuery.append("	and MONTHS_BETWEEN(bu.fecha_autenticacion,to_date(vw.valor,'dd/mm/yyyy')) >=12 ");
//		stringSqlQuery.append("	and vw.id_rol = 1   ");
//		//stringSqlQuery.append("	and o.fecha_activacion >= to_date ('01/01/2023','dd/mm/yyyy')    ");
//		//stringSqlQuery.append("	and o.fecha_activacion <  to_date ('30/09/2023','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and pro.fecha_entrada >= to_date ('01/01/2017','dd/mm/yyyy')    ");
//		stringSqlQuery.append("	and pro.fecha_entrada <  to_date ('31/03/2025','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and ree.id_reestructura is null    ");
//		//stringSqlQuery.append("	and substr (o.numero_contrato,0,3) <> '004'     ");
//		stringSqlQuery.append("	and vww.tp = 1    ");
//		//stringSqlQuery.append("	and pro.cve_status not in (24,16)   ");
//		stringSqlQuery.append("	and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)   ");
//		stringSqlQuery.append("	order by vw.id_pros_oper desc   ");

		//4.- EXPERIENCIA EN HIPOTECA 12 MESES CON MOP 1 O MOP 2 (SI/NO)

//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,DATO_INVA_3.tipo_mop mop_actual ");
//		stringSqlQuery.append("	,rownum identificador ");
//		stringSqlQuery.append("	,null tipo_credito ");
//		stringSqlQuery.append("	,vw.id_persona ");
//		stringSqlQuery.append("	,null otorgante   ");
//		stringSqlQuery.append("	,null udi  ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	left join fmatf_t_rel_reestructurados ree on vw.id_pros_oper = ree.id_pros_oper   ");
//		//stringSqlQuery.append("	left join operaciones o on vw.id_pros_oper = o.id_pros_oper      ");
//		//stringSqlQuery.append("	inner join ASIGNA_SOL_PRESCRIPTOR pres on vw.id_pros_oper = pres.id_pros_oper      ");
//		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on vw.id_pros_oper = vww.id_pros_oper ");
//		stringSqlQuery.append("	inner join prospecto_operaciones pro on vw.id_pros_oper = pro.id_pros_oper ");
//		stringSqlQuery.append("	inner join(    ");
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,vw.id_credito    ");
//		stringSqlQuery.append("	,vw.valor tipo_credito    ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'W'   ");
//		stringSqlQuery.append("	and (vw.valor = 'BIENES RAICES' or vw.valor = 'MEJORAS A LA CASA' ) ");
//		stringSqlQuery.append("	)DATO_INVA_2 on vw.id_pros_oper = DATO_INVA_2.id_pros_oper and vw.id_credito = DATO_INVA_2.id_credito    ");
//		stringSqlQuery.append("	inner join(    ");
//		stringSqlQuery.append("	select       ");
//		stringSqlQuery.append("	vw.id_pros_oper      ");
//		stringSqlQuery.append("	,vw.id_credito    ");
//		stringSqlQuery.append("	,vw.valor tipo_mop    ");
//		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
//		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'B'    ");
//		stringSqlQuery.append("	)DATO_INVA_3 on vw.id_pros_oper = DATO_INVA_3.id_pros_oper and vw.id_credito = DATO_INVA_3.id_credito    ");
//		stringSqlQuery.append("	inner join prospecto pp on vw.id_pros_oper = pp.id_pros_oper ");
//		stringSqlQuery.append("	inner join BUROs_AUTENTICAdos bu on pp.id_accesorio = bu.ID_AUTENTICACION ");
//		stringSqlQuery.append("	where pp.id_rol = 1 and pp.status_activo = 'S' and pp.tipo_accesorio = 11 ");
//		stringSqlQuery.append("	and vw.cve_dato_buro = 'E' and vw.valor is not null     ");
//		stringSqlQuery.append("	and MONTHS_BETWEEN(bu.fecha_autenticacion,to_date(vw.valor,'dd/mm/yyyy')) >=12 ");
//		stringSqlQuery.append("	and vw.id_rol = 1   ");
//		//stringSqlQuery.append("	and o.fecha_activacion >= to_date ('01/01/2023','dd/mm/yyyy')    ");
//		//stringSqlQuery.append("	and o.fecha_activacion <  to_date ('30/09/2023','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and pro.fecha_entrada >= to_date ('01/01/2017','dd/mm/yyyy')    ");
//		stringSqlQuery.append("	and pro.fecha_entrada <  to_date ('31/03/2025','dd/mm/yyyy')   ");
//		stringSqlQuery.append("	and ree.id_reestructura is null    ");
//		//stringSqlQuery.append("	and substr (o.numero_contrato,0,3) <> '004'     ");
//		stringSqlQuery.append("	and vww.tp = 1    ");
//		//stringSqlQuery.append("	and pro.cve_status not in (24,16)   ");
//		stringSqlQuery.append("	and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)   ");
//		stringSqlQuery.append("	order by vw.id_pros_oper desc    ");
		
		
		//5.- CLIENTE REPETITIVO AUTO 12 MESES CON MOP 1 O MOP 2(SI/NO)
		
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	vw.id_pros_oper  ");
		stringSqlQuery.append("	,DATO_INVA_3.tipo_mop mop_actual  ");
		stringSqlQuery.append("	,rownum identificador  ");
		stringSqlQuery.append("	,null TIPO_CREDITO  ");
		stringSqlQuery.append("	,vw.id_persona  ");
		stringSqlQuery.append("	,null otorgante    ");
		stringSqlQuery.append("	,null udi   ");
		stringSqlQuery.append("	from vw_clientes_prospecto vw  ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on vw.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append("	left join operaciones o on vw.id_pros_oper = o.id_pros_oper       ");
		stringSqlQuery.append("	inner join prospecto pp on o.id_pros_oper = pp.id_pros_oper  ");
		stringSqlQuery.append("	inner join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	vww.id_persona,  ");
		stringSqlQuery.append("	count(CRUZAR.id_oper) conteo_total  ");
		stringSqlQuery.append("	from operaciones oo  ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on oo.id_pros_oper = vww.id_pros_oper  ");
		stringSqlQuery.append("	inner join (  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	a.id_oper  ");
		stringSqlQuery.append("	,count(a.numero_recibo) conteo   ");
		stringSqlQuery.append("	from amortizaciones a  ");
		stringSqlQuery.append("	where a.fecha_fin+1 <= sysdate  ");
		stringSqlQuery.append("	group by  a.id_oper  ");
		stringSqlQuery.append("	)CRUZAR on oo.id_oper = CRUZAR.id_oper  ");
		stringSqlQuery.append("	where CRUZAR.conteo >= 12  ");
		stringSqlQuery.append("	group by vww.id_persona     ");
		stringSqlQuery.append("	)amortiza on vw.id_persona = amortiza.id_persona  ");

		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	vww.id_persona  ");
		stringSqlQuery.append("	,count(vww.id_pros_oper)conteo_contratos ");
		stringSqlQuery.append("	from vw_clientes_prospecto vww ");
		stringSqlQuery.append("	inner join operaciones oo on vww.id_pros_oper = oo.id_pros_oper ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on oo.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("	where substr (oo.numero_contrato,0,3) <> '004'   ");
		stringSqlQuery.append("	and vww.tp = 1 ");
		stringSqlQuery.append("	and pro.cve_status not in (24,16)  ");
		stringSqlQuery.append("	group by vww.id_persona ");
		stringSqlQuery.append("	)num_contratos on vw.id_persona = num_contratos.id_persona ");

		stringSqlQuery.append("	inner join(     ");
		stringSqlQuery.append("	select        ");
		stringSqlQuery.append("	vw.id_pros_oper       ");
		stringSqlQuery.append("	,vw.id_credito     ");
		stringSqlQuery.append("	,vw.valor tipo_mop     ");
		stringSqlQuery.append("	from VALOR_DATO_BURO vw       ");
		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'B'     ");
		stringSqlQuery.append("	)DATO_INVA_3 on vw.id_pros_oper = DATO_INVA_3.id_pros_oper   ");

		stringSqlQuery.append("	inner join(     ");
		stringSqlQuery.append("	select        ");
		stringSqlQuery.append("	vw.id_pros_oper       ");
		stringSqlQuery.append("	,vw.id_credito     ");
		stringSqlQuery.append("	,vw.valor tipo_credito     ");
		stringSqlQuery.append("	from VALOR_DATO_BURO vw       ");
		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'W'    ");
		stringSqlQuery.append("	and vw.valor = 'COMPRA DE AUTOMOVIL'  ");
		stringSqlQuery.append("	)DATO_INVA_4 on vw.id_pros_oper = DATO_INVA_4.id_pros_oper and DATO_INVA_3.id_credito = DATO_INVA_4.id_credito   ");

		stringSqlQuery.append("	and amortiza.conteo_total >=1  ");
		stringSqlQuery.append("	and num_contratos.conteo_contratos  >= 2  ");
		stringSqlQuery.append("	and substr (o.numero_contrato,0,3) <> '004'      ");
		stringSqlQuery.append("	and vw.tp = 1     ");
		stringSqlQuery.append("	and pro.cve_status not in (24,16)    ");
		stringSqlQuery.append("	order by vw.id_pros_oper desc  ");

		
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
		query.addEntity(SqlConsultaValor.class);		
	}

	
	
	 /* 

	  select 
	  *
	 from puente_mops ee
	 
	 
	 create table puente_mops(
	     indicador        number(10)
	    ,id_pros_oper     number(10)
	    ,mops             varchar2(100)
	    ,calificador_mop  number(10)
	    ,tipo_credito     varchar2(100)
	    ,id_persona       number(10)
	);

	DROP TABLE puente_mops
	*/
	
	
}
