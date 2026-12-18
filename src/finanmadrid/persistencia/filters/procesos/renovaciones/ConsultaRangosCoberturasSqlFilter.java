package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaRangosNivelada;

public class ConsultaRangosCoberturasSqlFilter extends SqlFilter {
	public enum ModeProcessRangosCoberturas{CONTRATO_COBERTURAS, CANDIDATOS_RENOVAR_VIDA,CANDIDATOS_RENOVAR_RETROACTIVO_VIDA, CANDIDATOS_RENOVAR_AUTO,CANDIDATOS_RENOVAR_RETROACTIVO_AUTO};
	private ModeProcessRangosCoberturas process;
	
	private String   numeroContrato;
	private Long     diasControlRenovacionLimiteInferior;
	private Long     diasControlRenovacionLimiteSuperior;
	

	public ConsultaRangosCoberturasSqlFilter(ModeProcessRangosCoberturas process, String numeroContrato) {
		super();
		this.process = process;
		this.numeroContrato = numeroContrato;
	}


	public ConsultaRangosCoberturasSqlFilter(ModeProcessRangosCoberturas process,
			Long diasControlRenovacionLimiteInferior, Long diasControlRenovacionLimiteSuperior) {
		super();
		this.process = process;
		this.diasControlRenovacionLimiteInferior = diasControlRenovacionLimiteInferior;
		this.diasControlRenovacionLimiteSuperior = diasControlRenovacionLimiteSuperior;
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		switch(process)
		{
		case CONTRATO_COBERTURAS:
			query.addEntity(SqlConsultaRangosNivelada.class);
		break;
		case CANDIDATOS_RENOVAR_VIDA:
			query.addEntity(SqlConsultaRangosNivelada.class);
		break;	
		case CANDIDATOS_RENOVAR_RETROACTIVO_VIDA:
			query.addEntity(SqlConsultaRangosNivelada.class);
		break;	
		case CANDIDATOS_RENOVAR_AUTO:
			query.addEntity(SqlConsultaRangosNivelada.class);
		break;	
		case CANDIDATOS_RENOVAR_RETROACTIVO_AUTO:
			query.addEntity(SqlConsultaRangosNivelada.class);
		break;	
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" rownum indicador   ");
		stringSqlQuery.append(" ,trunc((ran.fecha_fin_rango_arranque+1) - sysdate) control_renovacion  ");
		stringSqlQuery.append(" ,ran.recibo_inicial  ");
		stringSqlQuery.append(" ,ran.recibo_final  ");
		stringSqlQuery.append(" ,ran.fecha_inicial_rango_arranque  ");
		stringSqlQuery.append(" ,ran.fecha_inicial_rango_termino  ");
		stringSqlQuery.append(" ,ran.fecha_fin_rango_arranque  ");
		stringSqlQuery.append(" ,ran.fecha_fin_rango_termino  ");
		
		//stringSqlQuery.append(" ,(ran.fecha_fin_rango_arranque+1)  fecha_exigible_rango_arranque ");
		//stringSqlQuery.append(" ,(ran.fecha_fin_rango_termino+1) fecha_exigible_rango_termino ");
		
		stringSqlQuery.append(" ,case when ran.recibo_inicial = 1 then ran.fecha_fin_rango_arranque+1 else add_months(ran.fecha_inicial_rango_arranque,1) end fecha_exigible_rango_arranque ");
		stringSqlQuery.append(" ,add_months(ran.fecha_inicial_rango_termino,1) fecha_exigible_rango_termino ");
		
		
		stringSqlQuery.append(" ,ran.monto_auto  ");
		stringSqlQuery.append(" ,ran.monto_vida  ");
		stringSqlQuery.append(" ,ran.seguro_vida_activo  ");
		stringSqlQuery.append(" ,ran.seguro_auto_activo  ");
		stringSqlQuery.append(" ,o.numero_contrato  ");
		stringSqlQuery.append(" ,nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre_cliente  ");
		stringSqlQuery.append(" ,ran.id_oper  ");
		stringSqlQuery.append(" ,ran.id_nivelada_rangos  ");
		stringSqlQuery.append(" ,o.id_pros_oper  ");
		stringSqlQuery.append(" ,case when mensu.modo_automatico_auto = 'S' then 'AUTOMATICO' else 'MANUAL' end modo_renovacion_automatico_auto ");
		stringSqlQuery.append(" ,case when mensu.modo_automatico_vida = 'S' then 'AUTOMATICO' else 'MANUAL' end modo_renovacion_automatico_vida ");
		stringSqlQuery.append(" ,ran.poliza_extra_vida  ");
		stringSqlQuery.append(" ,ran.poliza_extra_auto  ");
		
		switch(process)
		{
		case CONTRATO_COBERTURAS:
			stringSqlQuery.append(" ,null id_tipo_seguro ");
			break;
			
		case CANDIDATOS_RENOVAR_VIDA:
			stringSqlQuery.append(" ,"+TipoSeguro.VIDA.getId()+" id_tipo_seguro ");
			break;	
			
		case CANDIDATOS_RENOVAR_RETROACTIVO_VIDA:
			stringSqlQuery.append(" ,"+TipoSeguro.VIDA.getId()+" id_tipo_seguro ");
			break;		
			
		case CANDIDATOS_RENOVAR_AUTO:
			stringSqlQuery.append(" ,"+TipoSeguro.AUTO.getId()+" id_tipo_seguro ");
			break;	
			
		case CANDIDATOS_RENOVAR_RETROACTIVO_AUTO:
			stringSqlQuery.append(" ,"+TipoSeguro.AUTO.getId()+" id_tipo_seguro ");
			break;	
		}
		
		stringSqlQuery.append(" from fmatf_t_nivelada_rangos_coberturas ran  ");
		stringSqlQuery.append(" inner join operaciones o on ran.id_oper = o.id_oper  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append(" inner join fmatf_t_mensualidad_nivelada mensu on o.id_pros_oper = mensu.id_pros_oper  ");
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" contado.id_forma_liquidacion ");
		stringSqlQuery.append(" ,o.id_pros_oper ");
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" vw.id_pros_oper ");
		stringSqlQuery.append(" ,resi.id_forma_liquidacion ");
		stringSqlQuery.append(" from vw_pros_vehiculo_cotizacion vw ");
		stringSqlQuery.append(" inner join RESIDENCIA_MOVTOS_COTIZACION resi on vw.id_cotizacion = resi.id_cotizacion ");
		stringSqlQuery.append(" inner join fmatf_t_mensualidad_nivelada nive on vw.id_pros_oper = nive.id_pros_oper ");
		stringSqlQuery.append(" where resi.id_opcion_accesorio = 3 ");
		stringSqlQuery.append(" )contado on o.id_pros_oper = contado.id_pros_oper ");
		stringSqlQuery.append(" )contado_final on ran.id_pros_oper = contado_final.id_pros_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" min(ran.id_nivelada_rangos) id_nivelada_rangos ");
		stringSqlQuery.append(" ,ran.id_pros_oper ");
		stringSqlQuery.append(" from fmatf_t_nivelada_rangos_coberturas ran  ");
		stringSqlQuery.append(" group by ran.id_pros_oper ");
		stringSqlQuery.append(" )rango_menor on o.id_pros_oper = rango_menor.id_pros_oper ");
		
		stringSqlQuery.append(" where pro.id_tipo_poliza = 3  ");
		
		switch(process)
		{
		case CONTRATO_COBERTURAS:
			stringSqlQuery.append(" and o.numero_contrato like '%"+getNumeroContrato()+"%'  ");
			//stringSqlQuery.append(" and ran.recibo_inicial != 1  ");
			stringSqlQuery.append(" order by ran.fecha_fin_rango_arranque asc ");
			break;
			
		case CANDIDATOS_RENOVAR_VIDA:
			stringSqlQuery.append(" and trunc((ran.fecha_fin_rango_arranque+1) - sysdate) >= "+getDiasControlRenovacionLimiteInferior()+" and  trunc((ran.fecha_fin_rango_arranque+1) - sysdate) <= "+getDiasControlRenovacionLimiteSuperior()+"  ");
			stringSqlQuery.append(" and ran.seguro_vida_activo = 'N'  ");
			stringSqlQuery.append(" and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)  ");
			stringSqlQuery.append(" and vw.tp = 1  ");
			stringSqlQuery.append(" and ran.recibo_inicial != 1  ");
			break;	
			
		case CANDIDATOS_RENOVAR_RETROACTIVO_VIDA:
			stringSqlQuery.append(" and trunc((ran.fecha_fin_rango_arranque+1) - sysdate) <= "+getDiasControlRenovacionLimiteInferior()+" and  trunc((ran.fecha_fin_rango_arranque+1) - sysdate) >= "+getDiasControlRenovacionLimiteSuperior()+" ");
			stringSqlQuery.append(" and ran.seguro_vida_activo = 'N' ");
			stringSqlQuery.append(" and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)  ");
			stringSqlQuery.append(" and vw.tp = 1  ");
			stringSqlQuery.append(" and ran.recibo_inicial != 1  ");
			break;		
			
		case CANDIDATOS_RENOVAR_AUTO:
			stringSqlQuery.append(" and trunc((ran.fecha_fin_rango_arranque+1) - sysdate) >= "+getDiasControlRenovacionLimiteInferior()+" and  trunc((ran.fecha_fin_rango_arranque+1) - sysdate) <= "+getDiasControlRenovacionLimiteSuperior()+"  ");
			stringSqlQuery.append(" and ran.seguro_auto_activo = 'N' ");
			stringSqlQuery.append(" and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)  ");
			stringSqlQuery.append(" and not(contado_final.id_forma_liquidacion = 2 and rango_menor.id_nivelada_rangos = ran.id_nivelada_rangos) ");
			stringSqlQuery.append(" and ran.recibo_inicial != 1  ");
			break;	
			
		case CANDIDATOS_RENOVAR_RETROACTIVO_AUTO:
			stringSqlQuery.append(" and trunc((ran.fecha_fin_rango_arranque+1) - sysdate) <= "+getDiasControlRenovacionLimiteInferior()+" and  trunc((ran.fecha_fin_rango_arranque+1) - sysdate) >= "+getDiasControlRenovacionLimiteSuperior()+" ");
			stringSqlQuery.append(" and ran.seguro_auto_activo = 'N' ");
			stringSqlQuery.append(" and pro.cve_status in (7,8,9,18,19,20,21,23,24,25,58)  ");
			stringSqlQuery.append(" and not(contado_final.id_forma_liquidacion = 2 and rango_menor.id_nivelada_rangos = ran.id_nivelada_rangos) ");
			stringSqlQuery.append(" and ran.recibo_inicial != 1  ");
			break;	
		}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


	}
	
	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public ModeProcessRangosCoberturas getProcess() {
		return process;
	}

	public void setProcess(ModeProcessRangosCoberturas process) {
		this.process = process;
	}


	public Long getDiasControlRenovacionLimiteInferior() {
		return diasControlRenovacionLimiteInferior;
	}


	public void setDiasControlRenovacionLimiteInferior(Long diasControlRenovacionLimiteInferior) {
		this.diasControlRenovacionLimiteInferior = diasControlRenovacionLimiteInferior;
	}


	public Long getDiasControlRenovacionLimiteSuperior() {
		return diasControlRenovacionLimiteSuperior;
	}


	public void setDiasControlRenovacionLimiteSuperior(Long diasControlRenovacionLimiteSuperior) {
		this.diasControlRenovacionLimiteSuperior = diasControlRenovacionLimiteSuperior;
	}


	
}
