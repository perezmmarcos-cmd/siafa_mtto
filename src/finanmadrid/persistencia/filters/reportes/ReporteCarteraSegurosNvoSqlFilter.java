package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCarteraSeguros;

public class ReporteCarteraSegurosNvoSqlFilter extends SqlFilter{

	private String fechaIni = null;
	private String fechaFin = null;
	
	public ReporteCarteraSegurosNvoSqlFilter(){
		super();
	}
	
	public ReporteCarteraSegurosNvoSqlFilter(String fechaIni, String fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
	}
	
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select op.numero_contrato CREDITO	");
		stringSqlQuery.append("	       ,cate.descripcion STATUS_CREDITO 	");
		stringSqlQuery.append("	       ,nvl(ASEGURA_auto.poliza,op.poliza) POLIZA_AUTO	");
		stringSqlQuery.append("	       ,to_char(nvl(ASEGURA_auto.fecha_inicio_vigencia,op.fecha_firma), 'DD/MM/YYYY') INIVIGPOL_MULTI	");
		stringSqlQuery.append("	       ,to_char(nvl(ASEGURA_auto.fecha_fin_vigencia,op.fecha_vencimiento_poliza), 'DD/MM/YYYY') FINVIGPOL_MULTI	");
		stringSqlQuery.append("	       ,to_char(am.fecha_fin, 'YYYY/MM/DD') FINCREDITO 	");
		stringSqlQuery.append("	       ,trunc(NVL(months_between(am.fecha_fin, am.fecha_inicio), 0), 0) PLAZO	");
		stringSqlQuery.append("	       ,case when clientes_prospecto.tp='M' then  null else clientes_prospecto.paterno end PATERNO	");
		stringSqlQuery.append("	       ,case when clientes_prospecto.tp='M' then  null else clientes_prospecto.materno end MATERNO	");
		stringSqlQuery.append("	       ,case when clientes_prospecto.tp='M' then  null else clientes_prospecto.nombre end  NOMBRE	");
		stringSqlQuery.append("	       ,case when clientes_prospecto.tp='M' then  REPRESENTA.representante_legal else null end  COMPLETO	");
		stringSqlQuery.append("	       ,case when clientes_prospecto.tp='M' then  null else clientes_prospecto.fecha_nacimiento end  FECHA_NACIM	");
		stringSqlQuery.append("	       ,trunc(months_between(op.fecha_firma, nvl(clientes_prospecto.fecha_nacimiento,op.fecha_firma)) / 12)  EDAD	");
		stringSqlQuery.append("	       ,'' GENERO	");
		stringSqlQuery.append("	       ,domicilio.calle DOMICILIO	");
		stringSqlQuery.append("	       ,domicilio.COLONIA	");
		stringSqlQuery.append("	       ,domicilio.POBLACION	");
		stringSqlQuery.append("	       ,domicilio.CP	");
		stringSqlQuery.append("	       ,domicilio.ESTADO	");
		stringSqlQuery.append("	       ,ve.cve_marca || ve.cve_modelo || trim(to_char(ve.cve_tipo_vehiculo, '00')) CVE_MAPFRE	");
		stringSqlQuery.append("	       ,cm.descripcion MARCA	");
		stringSqlQuery.append("	       ,ctv.descripcion TIPO	");
		stringSqlQuery.append("	       ,cmo.descripcion SUB_TIPO	");
		stringSqlQuery.append("	       ,null TRANSM	");
		stringSqlQuery.append("	       ,null PUERTAS	");
		stringSqlQuery.append("	       ,null OPCIONAL	");
		stringSqlQuery.append("	       ,null CILIND	");
		stringSqlQuery.append("	       ,cmo.descripcion AUTO	");
		stringSqlQuery.append("	       ,cmo.anio MODELO	");
		stringSqlQuery.append("	       ,ve.num_motor MOTOR	");
		stringSqlQuery.append("	       ,ve.serie SERIE 	");
		stringSqlQuery.append("	       ,asegura_auto.ASEGURADORA_AUTO_CERRO SEGURADORA	");
		stringSqlQuery.append("	       ,to_char(case	");
		stringSqlQuery.append("	                 when op.fecha_vencimiento_poliza is not null then	");
		stringSqlQuery.append("	                  op.fecha_vencimiento_poliza	");
		stringSqlQuery.append("	                 else (op.fecha_firma + (((co.plazo) / 12) * 365))	");
		stringSqlQuery.append("	                end,'YYYY/MM') TIPREG                	");
		stringSqlQuery.append("	       ,'' sin_tel	");
		stringSqlQuery.append("	       ,nvl(correos_fisicas.correo,nvl(correos_morales.correo,'')) email	");
		stringSqlQuery.append("	       ,telefon.casa CASA	");
		stringSqlQuery.append("	       ,telefon.oficina OFICINA	");
		stringSqlQuery.append("	       ,telefon.CELULAR CELULAR	");
		stringSqlQuery.append("	       ,null CASA2	");
		stringSqlQuery.append("	       ,telefon.NEXTEL NEXTEL	");
		stringSqlQuery.append("	       ,telefon.otros OTRO3	");
		stringSqlQuery.append("	       ,clientes_prospecto.tp Persona_Juridica	");
		stringSqlQuery.append("	       ,case when clientes_prospecto.tp='M' then  clientes_prospecto.nombre else null end Nombre_Empresa	");
		stringSqlQuery.append("	       ,AUTO_SEGURO.monto Prima_Seguro_Auto	");
		stringSqlQuery.append("	       ,case when nvl(auto_seguro.id_forma_liquidacion, 3) = 1 then 'SI' else  'NO' END SEG_AUTO_FIN	");
		stringSqlQuery.append("	      ,case when nvl(auto_seguro.id_opcion_accesorio,99) = 3 then 'Interno' else  'Externo' END ORIGEN_SEGURO_AUTO	");
		stringSqlQuery.append("	      ,VIDA_SEGURO.monto Prima_Seguro_Vida      	");
		stringSqlQuery.append("	      ,case when nvl(VIDA_SEGURO.id_forma_liquidacion, 3) = 1 then 'SI' else  'NO' END  SEG_VIDA_FINAN       	");
		stringSqlQuery.append("	      ,asegura_vida.poliza POLIZA_VIDA	");
		stringSqlQuery.append("	      ,to_char(op.fecha_firma, 'DD/MM/YYYY') INIVIG_VIDA	");
		stringSqlQuery.append("	      ,to_char((op.fecha_firma +((co.plazo/12)*365)), 'DD/MM/YYYY') FINVIG_VIDA      	");
		stringSqlQuery.append("	      ,paf.Auto Valor_factura_Vehiculo	");
		stringSqlQuery.append("	      ,paf.Auto + paf.Comision_Apertura + paf.Accesorios + paf.Localizador +	");
		stringSqlQuery.append("	       paf.Garantia_Extendida + paf.asistencia_integral +	");
		stringSqlQuery.append("	       PAF.GARANTIA_ESTETICA + paf.PLUS_KEY + paf.CERO_DEDUCIBLE + paf.llanta_rin + paf.asistencia_funeraria  Insoluto_sin_seguros	");
		stringSqlQuery.append("	       ,vpvc.id_cotizacion id_Cotizacion	");
		stringSqlQuery.append("	       ,asegura_auto.derecho_poliza derecho_poliza	");
		stringSqlQuery.append("	       ,asegura_auto.prima_neta prima_neta	");
		stringSqlQuery.append("	       ,asegura_auto.iva iva	");
		stringSqlQuery.append("	       ,asegura_auto.prima_total prima_total	");
		stringSqlQuery.append("	       ,asegura_auto.monto_anual monto_anual	");
		stringSqlQuery.append("	       ,to_char(AMORTIZA.fecha_fin, 'DD/MM/YYYY')  fecha_fin_real_contrato	");
		stringSqlQuery.append("	       ,ctb2.descripcion Broker	");
		stringSqlQuery.append("	       ,case when po.id_tipo_poliza = 3 then 'NIVELADA' else 'TRADICIONAL' end tipo_poliza  ");
		stringSqlQuery.append(" ,case when nivela.modo_automatico_vida = 'S' then 'AUTOMATICO' else 'MANUAL' end MODO_RENOVACION_VIDA ");	
		stringSqlQuery.append(" ,case when nivela.modo_automatico_auto = 'S' then 'AUTOMATICO' else 'MANUAL' end MODO_RENOVACION_AUTO ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones op	");
		stringSqlQuery.append("	     inner join prospecto_operaciones po on op.id_pros_oper= po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 23, 25)	");
		stringSqlQuery.append(" 	 left join fmatf_t_mensualidad_nivelada nivela on op.id_pros_oper = nivela.id_pros_oper  ");
		stringSqlQuery.append("	     inner join cat_status_operacion cate	");
		stringSqlQuery.append("	           on po.cve_status = cate.cve_status	");
		stringSqlQuery.append("	     left join (select amort.id_oper, max(amort.fecha_fin) + 1 fecha_fin	");
		stringSqlQuery.append("	               from amortizaciones amort	");
		stringSqlQuery.append("	              group by amort.id_oper) AMORTIZA on op.id_oper = AMORTIZA.id_oper	");
		stringSqlQuery.append("	              	");
		stringSqlQuery.append("	     inner join (select id_oper,	");
		stringSqlQuery.append("	                      trunc(max(CASE	");
		stringSqlQuery.append("	                                  WHEN NUMERO_RECIBO = 1 THEN	");
		stringSqlQuery.append("	                                   add_months(FECHA_FIN + 1, -1)	");
		stringSqlQuery.append("	                                END)) fecha_inicio,	");
		stringSqlQuery.append("	                      trunc(max(FECHA_FIN + 1)) fecha_fin	");
		stringSqlQuery.append("	                 from amortizaciones	");
		stringSqlQuery.append("	                group by id_oper) am  on op.id_oper = am.id_oper	");
		stringSqlQuery.append("	      left join (select vpd.id_pros_oper,	");
		stringSqlQuery.append("	                    do.calle ||	");
		stringSqlQuery.append("	                    decode(do.numero_ext, null, '', ' ' || do.numero_ext) ||	");
		stringSqlQuery.append("	                    decode(do.numero_int,null,'',' Int. ' || do.numero_int) Calle,	");
		stringSqlQuery.append("	                    CASE WHEN c.asenta IS NOT NULL THEN c.asenta	");
		stringSqlQuery.append("	                      ELSE do.colonia 	");
		stringSqlQuery.append("	                    END colonia,	");
		stringSqlQuery.append("	                    cac.descripcion Poblacion,	");
		stringSqlQuery.append("	                    cae.descripcion Estado,	");
		stringSqlQuery.append("	                    do.cp CP	");
		stringSqlQuery.append("	               from VW_PROSPECTOS_DOMICILIO vpd	");
		stringSqlQuery.append("	               left join domicilios do	");
		stringSqlQuery.append("	                 on vpd.id_domicilio = do.id_domicilio	");
		stringSqlQuery.append("	               left join cat_estados cae	");
		stringSqlQuery.append("	                 on do.cve_estado = cae.cve_estado	");
		stringSqlQuery.append("	               left join cat_ciudades cac	");
		stringSqlQuery.append("	                 on do.cve_ciudad = cac.cve_ciudad	");
		stringSqlQuery.append("	               left join cp c	");
		stringSqlQuery.append("	                 on c.id_cp = fmatf_f_es_numerico(do.colonia)) domicilio on op.id_pros_oper = domicilio.id_pros_oper	");
		stringSqlQuery.append("	      left join (	");
		stringSqlQuery.append("	            select f.id_persona, PO.ID_PROS_OPER, f.nombre,f.paterno,f.materno,f.rfc,f.fecha_nacimiento, 'F' tp	");
		stringSqlQuery.append("	            from prospecto_operaciones po	");
		stringSqlQuery.append("	             inner join FISICAS F on trim(PO.RFC) = trim(F.RFC)	");
		stringSqlQuery.append("	            union	");
		stringSqlQuery.append("	            select m.id_persona, PO.ID_PROS_OPER, m.razon_social,'','',m.rfc,null,  'M' tp 	");
		stringSqlQuery.append("	            from prospecto_operaciones po	");
		stringSqlQuery.append("	             inner join MORALES M on trim(PO.RFC) = trim(M.RFC)	");
		stringSqlQuery.append("	       )clientes_prospecto on  po.id_pros_oper = clientes_prospecto.id_pros_oper 	");
		stringSqlQuery.append("	      left join vw_pros_vehiculo_cotizacion vpvc on po.id_pros_oper=vpvc.id_pros_oper 	");
		stringSqlQuery.append("	      left join vehiculos ve on vpvc.id_vehiculo= ve.id_vehiculo	");
		stringSqlQuery.append("	      left join cotizaciones co on  co.id_cotizacion = vpvc.id_cotizacion	");
		stringSqlQuery.append("	      left join cat_marcas cm on ve.cve_marca = cm.cve_marca	");
		stringSqlQuery.append("	      left join cat_tipo_vehiculo ctv on ve.cve_tipo_vehiculo = ctv.cve_tipo_vehiculo	");
		stringSqlQuery.append("	      left join cat_modelos cmo on cmo.cve_modelo = ve.cve_modelo and cmo.anio = ve.anio	");
		stringSqlQuery.append("	           and cmo.cve_ramo = ve.cve_ramo and cmo.cve_marca = ve.cve_marca	");
		stringSqlQuery.append("	      left join (select max(pol.id_poliza_seguros) id_poliza, pol.id_oper	");
		stringSqlQuery.append("	               from fmatf_t_poliza_seguros pol	");
		stringSqlQuery.append("	              where pol.id_tipo_seguro = 1	");
		stringSqlQuery.append("	              group by pol.id_oper) poliza_auto on op.id_oper= poliza_auto.id_oper	");
		stringSqlQuery.append("	      left join (select ps.id_poliza_seguros,ps.poliza,cse.fecha_inicio_vigencia ,cse.fecha_fin_vigencia,	");
		stringSqlQuery.append("	                    cab.descripcion_broker ASEGURADORA_AUTO_CERRO,	");
		stringSqlQuery.append("	                    o.id_oper,	");
		stringSqlQuery.append("	                    ps.fecha_aplicacion    fecha_aplicacion,	");
		stringSqlQuery.append("	                    cse.derecho_poliza,	");
		stringSqlQuery.append("	                    cse.prima_neta,	");
		stringSqlQuery.append("	                    cse.iva,	");
		stringSqlQuery.append("	                    cse.prima_total,	");
		stringSqlQuery.append("	                    cse.monto_anual	");
		stringSqlQuery.append("	               from operaciones o	");
		stringSqlQuery.append("	              inner join prospecto_operaciones proo	");
		stringSqlQuery.append("	                 on o.id_pros_oper = proo.id_pros_oper	");
		stringSqlQuery.append("	              inner join vw_pros_vehiculo_cotizacion vwwz	");
		stringSqlQuery.append("	                 on proo.id_pros_oper = vwwz.id_pros_oper	");
		stringSqlQuery.append("	               left join residencia_movtos_cotizacion ree	");
		stringSqlQuery.append("	                 on vwwz.id_cotizacion = ree.id_cotizacion	");
		stringSqlQuery.append("	                and (ree.id_opcion_accesorio = 8 and	");
		stringSqlQuery.append("	                    ree.id_opcion_accesorio = 3)	");
		stringSqlQuery.append("	               left join fmatf_t_poliza_seguros ps	");
		stringSqlQuery.append("	                 on ps.id_oper = o.id_oper	");
		stringSqlQuery.append("	                and ps.id_tipo_seguro = 1	");
		stringSqlQuery.append("	               left join fmatf_t_cotizacion_seguro cse	");
		stringSqlQuery.append("	                 on cse.id_cotizacion_seguro = ps.id_cotizacion_seguro	");
		stringSqlQuery.append("	              inner join fmatf_t_cat_aseguradora_broker cab	");
		stringSqlQuery.append("	                 on cab.id_tipo_broker = cse.id_tipo_broker	");
		stringSqlQuery.append("	                and cab.id_aseguradora = cse.id_aseguradora) asegura_auto	");
		stringSqlQuery.append("	          on op.id_oper = asegura_auto.id_oper and poliza_auto.id_poliza = asegura_auto.id_poliza_seguros     	");
		stringSqlQuery.append("	      left join(	");
		stringSqlQuery.append("	        select vw.id_pros_oper,	");
		stringSqlQuery.append("	               min(case when te.cve_tipo_telefono =1 then te.lada||te.telefono||te.extension else null end) casa,	");
		stringSqlQuery.append("	               min(case when te.cve_tipo_telefono =2 then te.lada||te.telefono|| decode(te.extension,null, null, ', ext'||te.extension) else null end) oficina,	");
		stringSqlQuery.append("	               min(case when te.cve_tipo_telefono =3 then te.lada||te.telefono||te.extension else null end) celular,	");
		stringSqlQuery.append("	               min(case when te.cve_tipo_telefono =4 then te.lada||te.telefono||te.extension else null end) nextel, 	");
		stringSqlQuery.append("	               min(case when te.cve_tipo_telefono =5 then te.lada||te.telefono||te.extension else null end) otros 	");
		stringSqlQuery.append("	        from VW_PROSPECTOS_TELEFONO VW	");
		stringSqlQuery.append("	        inner join telefonos te on vw.id_telefono = te.id_telefono	");
		stringSqlQuery.append("	        group by vw.id_pros_oper	");
		stringSqlQuery.append("	      ) telefon on po.id_pros_oper = telefon.id_pros_oper	");
		stringSqlQuery.append("	      left join (select resia.monto, vwa.id_pros_oper,	");
		stringSqlQuery.append("	                    resia.id_forma_liquidacion,	");
		stringSqlQuery.append("	                    resia.id_opcion_accesorio	");
		stringSqlQuery.append("	               from vw_pros_vehiculo_cotizacion vwa	");
		stringSqlQuery.append("	              inner join residencia_movtos_cotizacion resia	");
		stringSqlQuery.append("	                 on vwa.id_cotizacion = resia.id_cotizacion	");
		stringSqlQuery.append("	              where resia.id_opcion_accesorio in (3, 8)	");
		stringSqlQuery.append("	                ) AUTO_SEGURO on op.id_pros_oper = AUTO_SEGURO.id_pros_oper	");
		stringSqlQuery.append("	     left join (select resia.monto, vwa.id_pros_oper,	");
		stringSqlQuery.append("	                       resia.id_forma_liquidacion,	");
		stringSqlQuery.append("	                    resia.id_opcion_accesorio	");
		stringSqlQuery.append("	               from vw_pros_vehiculo_cotizacion vwa	");
		stringSqlQuery.append("	              inner join residencia_movtos_cotizacion resia	");
		stringSqlQuery.append("	                 on vwa.id_cotizacion = resia.id_cotizacion	");
		stringSqlQuery.append("	              where resia.id_opcion_accesorio = 2	");
		stringSqlQuery.append("	                and resia.id_forma_liquidacion in (1, 2)	");
		stringSqlQuery.append("	                ) VIDA_SEGURO on op.id_pros_oper = VIDA_SEGURO.id_pros_oper	");
		stringSqlQuery.append("	      	");
		stringSqlQuery.append("	      left join (select max(pol.id_poliza_seguros) id_poliza, pol.id_oper	");
		stringSqlQuery.append("	               from fmatf_t_poliza_seguros pol	");
		stringSqlQuery.append("	              where pol.id_tipo_seguro = 2	");
		stringSqlQuery.append("	              group by pol.id_oper) poliza_vida on op.id_oper= poliza_vida.id_oper          	");
		stringSqlQuery.append("	      left join (select ps.id_poliza_seguros,ps.poliza, cse.fecha_inicio_vigencia ,cse.fecha_fin_vigencia,	");
		stringSqlQuery.append("	                    cab.descripcion_broker ASEGURADORA_AUTO_CERRO,	");
		stringSqlQuery.append("	                    o.id_oper,	");
		stringSqlQuery.append("	                    ps.fecha_aplicacion    fecha_aplicacion,	");
		stringSqlQuery.append("	                    cse.derecho_poliza,	");
		stringSqlQuery.append("	                    cse.prima_neta,	");
		stringSqlQuery.append("	                    cse.iva,	");
		stringSqlQuery.append("	                    cse.prima_total,	");
		stringSqlQuery.append("	                    cse.monto_anual	");
		stringSqlQuery.append("	               from operaciones o	");
		stringSqlQuery.append("	              inner join prospecto_operaciones proo	");
		stringSqlQuery.append("	                 on o.id_pros_oper = proo.id_pros_oper	");
		stringSqlQuery.append("	              inner join vw_pros_vehiculo_cotizacion vwwz	");
		stringSqlQuery.append("	                 on proo.id_pros_oper = vwwz.id_pros_oper	");
		stringSqlQuery.append("	               left join residencia_movtos_cotizacion ree	");
		stringSqlQuery.append("	                 on vwwz.id_cotizacion = ree.id_cotizacion	");
		stringSqlQuery.append("	                and (ree.id_opcion_accesorio =2)	");
		stringSqlQuery.append("	               left join fmatf_t_poliza_seguros ps	");
		stringSqlQuery.append("	                 on ps.id_oper = o.id_oper	");
		stringSqlQuery.append("	                and ps.id_tipo_seguro = 2	");
		stringSqlQuery.append("	               left join fmatf_t_cotizacion_seguro cse	");
		stringSqlQuery.append("	                 on cse.id_cotizacion_seguro = ps.id_cotizacion_seguro	");
		stringSqlQuery.append("	              inner join fmatf_t_cat_aseguradora_broker cab	");
		stringSqlQuery.append("	                 on cab.id_tipo_broker = cse.id_tipo_broker	");
		stringSqlQuery.append("	                and cab.id_aseguradora = cse.id_aseguradora) asegura_vida	");
		stringSqlQuery.append("	          on op.id_oper = asegura_vida.id_oper and poliza_vida.id_poliza = asegura_vida.id_poliza_seguros     	");
		stringSqlQuery.append("	         	");
		stringSqlQuery.append("	      LEFT JOIN (select ij.representante_legal,PRO.ID_PROS_OPER,pro.id_persona 	");
		stringSqlQuery.append("	                    from prospecto pro 	");
		stringSqlQuery.append("	                    inner join prospecto_operaciones po on pro.id_pros_oper = po.id_pros_oper	");
		stringSqlQuery.append("	                    INNER JOIN  inf_juridica ij ON PRO.ID_ACCESORIO=IJ.ID_INF_JURIDICA 	");
		stringSqlQuery.append("	                   where /*pro.id_pros_oper = pr.id_pros_oper	");
		stringSqlQuery.append("	                     and pro.id_persona = pr.id_persona                     and */	");
		stringSqlQuery.append("	                     pro.tipo_accesorio in (12)	");
		stringSqlQuery.append("	                     and pro.id_rol = 1	");
		stringSqlQuery.append("	                     and pro.status_activo = 'S'	");
		stringSqlQuery.append("	/*                     and po.id_pros_oper =211931 */	");
		stringSqlQuery.append("	           )REPRESENTA ON PO.Id_Pros_Oper = REPRESENTA.ID_PROS_OPER	");
		stringSqlQuery.append("	      left join vw_pros_accesorios_financiados paf on  po.id_pros_oper= paf.id_pros_oper       left join fmatf_t_cat_tipo_broker ctb2 on co.id_tipo_broker = ctb2.id_tipo_broker	");
		stringSqlQuery.append("	      left join (	");
		stringSqlQuery.append("	          select pf.correo, prospecto_fis.id_pros_oper 	");
		stringSqlQuery.append("	          from prospectos_fisicos pf 	");
		stringSqlQuery.append("	          inner join (	");
		stringSqlQuery.append("	          select max(pr.id_accesorio) id_accesorio,pr.id_pros_oper	");
		stringSqlQuery.append("	          from  prospecto pr /*on pr.id_accesorio = pf.id_pros_fisico*/	");
		stringSqlQuery.append("	             where  pr.tipo_accesorio in (4) /* proscpecto fisico*/	");
		stringSqlQuery.append("	             and pr.id_rol = 1	");
		stringSqlQuery.append("	             and pr.status_activo = 'S'	");
		stringSqlQuery.append("	              group by pr.id_pros_oper 	");
		stringSqlQuery.append("	             )prospecto_fis on pf.id_pros_fisico = prospecto_fis.id_accesorio	");
		stringSqlQuery.append("	     )correos_fisicas on po.id_pros_oper = correos_fisicas.id_pros_oper	");
		stringSqlQuery.append("	     left join (  	");
		stringSqlQuery.append("	        select pm.correo, prospecto_mor.id_pros_oper 	");
		stringSqlQuery.append("	        from prospectos_morales pm 	");
		stringSqlQuery.append("	        inner join (	");
		stringSqlQuery.append("	              select max(pr.id_accesorio) id_accesorio,pr.id_pros_oper	");
		stringSqlQuery.append("	              from  prospecto pr	");
		stringSqlQuery.append("	              where  pr.tipo_accesorio in (9)	");
		stringSqlQuery.append("	               and pr.id_rol = 1	");
		stringSqlQuery.append("	               and pr.status_activo = 'S'	");
		stringSqlQuery.append("	                group by pr.id_pros_oper 	");
		stringSqlQuery.append("	        )prospecto_mor on pm.id_pros_moral = prospecto_mor.id_accesorio	");
		stringSqlQuery.append("	    )correos_morales on po.id_pros_oper = correos_morales.id_pros_oper	");

		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

		if(fechaIni != null && fechaFin != null) {
			stringSqlQuery.append("  where op.fecha_activacion >=  to_date (:fechaIni,'dd/mm/yyyy') ");
			stringSqlQuery.append("  and op.fecha_activacion < to_date (:fechaFin,'dd/mm/yyyy')	 ");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if(fechaIni != null && fechaFin != null) {
			query.setParameter("fechaIni", fechaIni);
			query.setParameter("fechaFin", fechaFin);
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  order by CREDITO ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteCarteraSeguros.class);
		
	}
}
