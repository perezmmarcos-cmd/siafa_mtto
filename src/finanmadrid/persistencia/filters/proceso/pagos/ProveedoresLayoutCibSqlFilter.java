package finanmadrid.persistencia.filters.proceso.pagos;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;

/**
 * Regresa los contratos activados a partir de la fecha que se pasa como parametro.
 * 
 * 
 * @author mpm 
 * @version 1.0 31/10/2017
 * 
 * 
 */
public class ProveedoresLayoutCibSqlFilter extends SqlFilter {

	Date ini; 
	Date fin;
	String cveBanco;
	String accesorios;
	private String localizadorIndividual;
	
	public ProveedoresLayoutCibSqlFilter(Date fini, Date ffin, String cveBanco, String accesorios, String localizadorIndividual) {
		super();
		this.ini = fini;
		this.fin = ffin;
		this.cveBanco = cveBanco;
		this.accesorios= accesorios;
		this.localizadorIndividual  = localizadorIndividual;
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select pr.num_cuenta,");
		stringSqlQuery.append("        pr.nombre proveedor, ");
		stringSqlQuery.append("        mc.monto monto, ");
		stringSqlQuery.append("        o.numero_contrato, ");
		stringSqlQuery.append("        pr.id_proveedor, ");
		stringSqlQuery.append("        pr.id_banco, ");
		stringSqlQuery.append("        o.poliza, ");
		stringSqlQuery.append("        oac.id_accesorio_financiado, ");
		stringSqlQuery.append("        o.fecha_firma, ");
		stringSqlQuery.append("        o.fecha_activacion, ");
		stringSqlQuery.append("        vcot.importe_prestamo monto_financiado, ");
		stringSqlQuery.append("        vcot.plazo, ");
		stringSqlQuery.append("        g.fid_persona, ");
		stringSqlQuery.append("        g.mid_persona, ");
		stringSqlQuery.append("        CASE oac.id_opcion_accesorio ");
		stringSqlQuery.append("          WHEN 2 THEN ");
		stringSqlQuery.append("           'Seguro Vida' ");
		stringSqlQuery.append("          WHEN 3 THEN ");
		stringSqlQuery.append("           'Seguro Auto' ");
		stringSqlQuery.append("          ELSE ");
		stringSqlQuery.append("           case ");
		stringSqlQuery.append("             when cb.cve_banco is not null then ");
		stringSqlQuery.append("              case ");
		stringSqlQuery.append("                when cb.cve_banco = '012' then ");
		stringSqlQuery.append("                 'Banco' ");
		stringSqlQuery.append("                else ");
		stringSqlQuery.append("                 'Interbancario' ");
		stringSqlQuery.append("              end ");
		stringSqlQuery.append("           end ");
		stringSqlQuery.append("        END Destino,"
							+ "        o.Id_Oper,  ");
		stringSqlQuery.append("        pr.prov_rfc ");		
		//System.out.println(stringSqlQuery.toString());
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
		query.addEntity(VwLayoutPagosProv.class);
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   FROM vw_pagos_prov_sin_enviar se ");
		stringSqlQuery.append("  inner join cat_proveedores pr ");
		stringSqlQuery.append("     on se.id_proveedor = pr.id_proveedor ");
		stringSqlQuery.append("   left outer join cat_bancos cb ");
		stringSqlQuery.append("     on pr.id_banco = cb.id_banco ");
		stringSqlQuery.append("  inner join residencia_movtos_cotizacion mc ");
		stringSqlQuery.append("     on mc.id_cotizacion = se.id_cotizacion ");
		stringSqlQuery.append("    and mc.id_opcion_accesorio = se.id_opcion_accesorio ");
		stringSqlQuery.append("  inner join (select po.id_pros_oper, ");
		stringSqlQuery.append("                     pV.id_accesorio id_vehiculo, ");
		stringSqlQuery.append("                     pc.id_accesorio id_cotizacion ");
		stringSqlQuery.append("                from prospecto_operaciones po ");
		stringSqlQuery.append("               inner join (select * ");
		stringSqlQuery.append("                            from prospecto ");
		stringSqlQuery.append("                           where tipo_Accesorio = 14 ");
		stringSqlQuery.append("                             and status_Activo = 'S') pV ");
		stringSqlQuery.append("                  on po.id_pros_oper = pV.id_Pros_oper ");
		stringSqlQuery.append("                left join (select * ");
		stringSqlQuery.append("                            from prospecto ");
		stringSqlQuery.append("                           where tipo_Accesorio = 8 ");
		stringSqlQuery.append("                             and status_Activo = 'S') pC ");
		stringSqlQuery.append("                  on pV.id_accesorio = pC.id_persona ");
		stringSqlQuery.append("                 and pc.id_pros_oper = po.id_pros_oper "
							+ "                 where po.cve_status IN (7,8,19,20,23,25) ) vc ");
		stringSqlQuery.append("     on se.id_cotizacion = vc.id_cotizacion ");
		stringSqlQuery.append("  inner join operaciones o ");
		stringSqlQuery.append("     on vc.id_pros_oper = o.id_pros_oper ");
		
		CatParametrosExtDAO dato = new CatParametrosExtDAO();
		CatParametros catParametros= dato.findParam(SiafaConstantes.CANDADO_REESTUCTURAS_PROVEEDOR);
		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append("  left join fmatf_t_rel_reestructurados ree on o.id_pros_oper = ree.id_pros_oper ");
		}
		
		stringSqlQuery.append("  inner join cat_opciones_accesorios oac ");
		stringSqlQuery.append("     on se.id_opcion_accesorio = oac.id_opcion_accesorio ");
		stringSqlQuery.append("  inner join vw_cotizaciones vcot ");
		stringSqlQuery.append("     on se.id_cotizacion = vcot.id_cotizacion ");
		stringSqlQuery.append("  inner join (select id_pros_oper, ");
		stringSqlQuery.append("                     case ");
		stringSqlQuery.append("                       when tipo_persona = 1 then ");
		stringSqlQuery.append("                        id_persona ");
		stringSqlQuery.append("                       else ");
		stringSqlQuery.append("                        null ");
		stringSqlQuery.append("                     end fid_persona, ");
		stringSqlQuery.append("                     case ");
		stringSqlQuery.append("                       when tipo_persona = 2 then ");
		stringSqlQuery.append("                        id_persona ");
		stringSqlQuery.append("                       else ");
		stringSqlQuery.append("                        null ");
		stringSqlQuery.append("                     end mid_persona ");
		stringSqlQuery.append("                from prospecto ");
		stringSqlQuery.append("               where tipo_accesorio in (4, 9) ");
		stringSqlQuery.append("                 and status_activo = 'S' ");
		stringSqlQuery.append("                 and id_rol = 1) g ");
		stringSqlQuery.append("     on g.id_pros_oper = o.id_pros_oper ");

		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append("  where ree.id_pros_oper is null and ");
		}else{
			stringSqlQuery.append("  where ");
		}
		
		if(this.ini!=null){
			stringSqlQuery.append(" o.fecha_activacion >= ");
			stringSqlQuery.append("        to_date('" + Parser.shDateTime(ini) +"', 'dd/mm/rrrr hh24:mi') ");
			
		}
		if(this.fin !=null){
			if(ini!=null)
				stringSqlQuery.append("    and  ");
			
			stringSqlQuery.append("    o.fecha_activacion <= ");
			stringSqlQuery.append("        to_date('" + Parser.shDateTime(fin) +"', 'dd/mm/rrrr hh24:mi') ");	
		}
		stringSqlQuery.append("    and o.fecha_activacion is not null ");
		
//		if(this.cveBanco.equals(DataHard.BANCOMER_CLAVE)){
//			stringSqlQuery.append("    and cb.cve_banco = '012' ");
//		}else
//			stringSqlQuery.append("    and cb.cve_banco != '012' ");
		
		stringSqlQuery.append("    and o.fecha_activacion is not null ");
		if(!"".equals(this.accesorios)){
			stringSqlQuery.append("    and oac.id_accesorio_financiado in ("+this.accesorios+") ");
		}else{
			
			if("ACTIVO".equals(localizadorIndividual)) {
				stringSqlQuery.append("    and oac.id_accesorio_financiado in (1, 6, 7 ");
			}else {
				stringSqlQuery.append("    and oac.id_accesorio_financiado in (1, 5, 6, 7 ");
			}
			
			stringSqlQuery.append(" ) ");
		}
		
		stringSqlQuery.append("  order by o.id_oper, pr.num_cuenta ");

	
		System.out.println(stringSqlQuery.toString());
	}

}