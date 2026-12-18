/**
 * 
 */
package finanmadrid.persistencia.filters.operaciones;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosClienteForma;

/**
 * @author AMARROQUIN
 *
 */
public class DatosClienteFormaSqlFilter extends SqlFilter {

	private Long idOper;
	private String numeroContrato;
	private String nombre;
	private String paterno;
	private String materno;
	
	
	public DatosClienteFormaSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	public DatosClienteFormaSqlFilter(String numeroContrato) {
		super();
		this.numeroContrato = numeroContrato;
	}

	public DatosClienteFormaSqlFilter(String numeroContrato, String nombre) {
		super();
		this.numeroContrato = numeroContrato;
		this.nombre = nombre;
	}



	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	    stringSqlQuery.append("select op.id_oper ");
	    stringSqlQuery.append(", op.numero_contrato ");
	    stringSqlQuery.append(", to_char(op.fecha_firma,'dd/MM/YYYY') fechA_firma ");
	    stringSqlQuery.append(", vmf.monto monto_financiado ");
	    stringSqlQuery.append(", vcp.nombre ||' '|| vcp.paterno ||' '||vcp.materno nombre");
	    stringSqlQuery.append(", vcp.rfc ");
	    stringSqlQuery.append(", doms.domicilio domicilio ");
	    stringSqlQuery.append(", pr.correo ");
	    stringSqlQuery.append(",cotiza.plazo ");
	    stringSqlQuery.append(",to_char(am.fecha_fin +1 ,'dd/MM/YYYY')  fecha_pago ");
		

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	    stringSqlQuery.append("from operaciones op ");
	     stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
	     stringSqlQuery.append("left join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper ");
	     stringSqlQuery.append("left join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.id_pros_oper ");
	       stringSqlQuery.append("left join (    ");
	       stringSqlQuery.append("  select vpd.id_pros_oper ");
	       stringSqlQuery.append("   ,cac.descripcion domicilio"); 
	       stringSqlQuery.append("  from VW_PROSPECTOS_DOMICILIO vpd "); 
	       stringSqlQuery.append("  left join domicilios do on vpd.id_domicilio = do.id_domicilio ");
	       stringSqlQuery.append("  left join cat_estados  cae on do.cve_estado = cae.cve_estado  ");
	       stringSqlQuery.append("  left join cat_ciudades cac on do.cve_ciudad = cac.cve_ciudad  ");
	       stringSqlQuery.append("  left join cp c on c.id_cp = fmatf_f_es_numerico(do.colonia) ");
	       stringSqlQuery.append(") doms on op.id_pros_oper = doms.id_pros_oper ");
	       stringSqlQuery.append("left join (    ");
	       stringSqlQuery.append("  select pros.id_pros_oper, pros.id_prospecto, pros.tp, pros.correo  "); 
	       stringSqlQuery.append("  from ( "); 
	       stringSqlQuery.append("      select p1.id_pros_oper, pf.id_pros_fisico id_prospecto, 1 tp, pf.correo  "); 
	       stringSqlQuery.append("      from prospectos_fisicos pf "); 
	       stringSqlQuery.append("      inner join prospecto p1 on p1.id_accesorio = pf.id_pros_fisico and p1.id_rol = 1 and p1.tipo_accesorio = 4 "); 
	       stringSqlQuery.append("      union all "); 
	       stringSqlQuery.append("      select p2.id_pros_oper, pm.id_pros_moral id_prospecto,  2 tp, pm.correo   "); 
	       stringSqlQuery.append("      from prospectos_morales pm "); 
	       stringSqlQuery.append("      inner join prospecto p2 on p2.id_accesorio = pm.id_pros_moral and p2.id_rol = 1 and p2.tipo_accesorio = 9 ");
	       stringSqlQuery.append("  ) pros "); 
	       stringSqlQuery.append(") pr on op.id_pros_oper = pr.id_pros_oper "); 
	       stringSqlQuery.append("left join ( "); 
	       stringSqlQuery.append("select vw.id_pros_oper, co.plazo "); 
	       stringSqlQuery.append("from vw_pros_vehiculo_cotizacion vw "); 
	       stringSqlQuery.append("inner join cotizaciones co on co.id_cotizacion =vw.id_cotizacion "); 
	       stringSqlQuery.append(") cotiza on po.id_pros_oper = cotiza.id_pros_oper "); 
	       stringSqlQuery.append("left join amortizaciones am on op.id_oper = am.id_oper and am.numero_recibo =1 "); 

	     
	     
	     

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		
		if (idOper != null) {
			stringSqlQuery.append(aux + "op.id_oper = :idOper ");
			aux = "and ";
		}
		
		if (StringUtils.isNotBlank(numeroContrato)) {
			stringSqlQuery.append(aux + "op.numero_contrato like :numeroContrato ");
			aux = "and ";
		}
	
		if (StringUtils.isNotBlank(nombre)) {
			stringSqlQuery.append(aux + "vcp.nombre like :nombre ");
			aux = "and ";
		}
		
		if (StringUtils.isNotBlank(paterno)) {
			stringSqlQuery.append(aux + "vcp.paterno like :paterno ");
			aux = "and ";
		}
		
		if (StringUtils.isNotBlank(materno)) {
			stringSqlQuery.append(aux + "vcp.materno like :materno ");
		}

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idOper != null) {
			query.setParameter("idOper", idOper);
		}
		
		if (StringUtils.isNotBlank(numeroContrato)) {
			query.setParameter("numeroContrato", "%"+numeroContrato+"%");
		}
		
		if (StringUtils.isNotBlank(nombre)) {
			query.setParameter("nombre", "%"+nombre+"%");
		}
		
		if (StringUtils.isNotBlank(paterno)) {
			query.setParameter("paterno", "%"+paterno+"%");
		}
		
		if (StringUtils.isNotBlank(materno)) {
			query.setParameter("materno", "%"+materno+"%");
		} 
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosClienteForma.class);

	}

}

