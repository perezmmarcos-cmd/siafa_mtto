package finanmadrid.persistencia.filters.cobranza;

import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.ParamFilter;

public class AccionesCobranzaFilter extends ParamFilter 
{
	public enum AccsCobranza{ PENDIENTE, SEGUIMIENTO; }
	private String sparam;
	private Long idOper;
	private String 	contrato;
	private String    idEmpresa;
	private String    idCobrador;
	private String    idsCartera;
	private boolean administrador;
	private String    fechaInicio;
	private String    fechaFin;
	
	public AccionesCobranzaFilter(){
		
	}
	public AccionesCobranzaFilter(String contrato ,String  idEmpresa,String idCobrador,String idsCartera,String   fechaInicio,String  fechaFin,boolean administrador){
		this.contrato=contrato;
		this.idEmpresa=idEmpresa;
		this.idCobrador=idCobrador;
		this.idsCartera=idsCartera;
		this.fechaFin=fechaFin;
		this.fechaInicio=fechaInicio;
		this.administrador=administrador;
		
	}


	public AccsCobranza accCobranza;
	public Class<?> entity;
	@Override
	protected void addEntidad(SQLQuery query) { 
		query.addEntity(entity);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) { }

	@Override
	protected void addOptionalParameters(Query query) {
		if(idOper!=null&& idOper!=0)
			query.setParameter("idOper", idOper);
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
						String fecha="";
						switch(accCobranza){
							case PENDIENTE: 	
								fecha="FECHA_Gestion";
								break;
							case SEGUIMIENTO:
								fecha="fecha";
								stringSqlQuery.append(" order by fecha desc, kid_acccion_cobranza desc ");							
								break;
						}
						stringSqlQuery.append(") ");
						if(idOper==null||idOper==0){
							stringSqlQuery.append(" where id_cartera in("+idsCartera+") ");
							if(idEmpresa!=null){
								stringSqlQuery.append(" and id_empresa_cartera="+idEmpresa);
								if(idCobrador!=null){
									stringSqlQuery.append(" and id_cobrador="+idCobrador);
								}
							}											
						
							if(administrador){
											
						// si existe un rango selecciondo de fecha 
								if(fechaInicio!=null &&fechaFin!=null&&!fechaInicio.equals("")&&!fechaFin.equals("")){
									stringSqlQuery.append(" and "+fecha+" between to_Date('"+fechaInicio+"','dd/MM/rrrr') and  to_date('"+fechaFin+"','dd/MM/rrrr') ");
								}
						// si existe un rango selecciondo de fecha 
								if(fechaInicio!=null &&!fechaInicio.equals("")&&(fechaFin==null||fechaFin.equals(""))){
									stringSqlQuery.append(" and "+fecha+" >=to_Date('"+fechaInicio+"','dd/MM/rrrr')" );
								}
								if( (fechaInicio.equals("")||fechaInicio==null)&&(!fechaFin.equals("")&&fechaFin!=null)){
									stringSqlQuery.append(" and "+fecha+" =<to_Date('"+fechaInicio+"','dd/MM/rrrr') ");
								}
							}
							else{
								stringSqlQuery.append(" /*and activa = 'S'*/ ");
							}
							if(contrato!=null&&!contrato.equals("")){
								stringSqlQuery.append(" and contrato = "+contrato);
							}
						}
						else{
							stringSqlQuery.append(" /*where activa = 'S'*/ ");
						}
					
					
					
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select * from ( ");
		switch(accCobranza)
		{
			
			case PENDIENTE: 
				stringSqlQuery.append(SourceSqlParameters.sqlParameter.getMessage("siguePendiente"));
				
				break;
			case SEGUIMIENTO:
				stringSqlQuery.append(SourceSqlParameters.segCobranzaRDAO.getMessage("segAcciones", Parser.isCad(sparam) ? sparam : " "));
				break;
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) { }

	public AccsCobranza getAccCobranza() {
		return accCobranza;
	}

	public void setAccCobranza(AccsCobranza accCobranza) {
		this.accCobranza = accCobranza;
	}

	public String getSparam() {
		return sparam;
	}

	public void setSparam(String sparam) {
		this.sparam = sparam;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Class<?> getEntity() {
		return entity;
	}

	public void setEntity(Class<?> entity) {
		this.entity = entity;
	}
	
	public  void getParametrosSeguimiento(ParamFilter filter,boolean seguimientoRpt,String contrato ,String  idEmpresa,String idCobrador,String idsCartera,String   fechaInicio,String  fechaFin,boolean administrador){
		
		SqlBean param = new SqlBean();
		param.setName("relDetalleCartera.detalleCartera.cartera.idCartera");
		param.setCond(SqlConds.IN);
		param.setVo(idsCartera);
		filter.addOptional(param);
	
	
	if(idEmpresa!=null){
		param = new SqlBean();
		param.setName("empresasCartera.idEmpresaCartera");
		param.setCond(SqlConds.EQ);
		param.setVo(idEmpresa);
		filter.addOptional(param);
	}								
	 if(idCobrador!=null){
		 param = new SqlBean();
			param.setName("accionesCobranza.catUsuarios.idUsuario");
			param.setCond(SqlConds.EQ);
			param.setVo(idCobrador);
			filter.addOptional(param);			
	 }
	
	if(administrador){
		
		if(fechaInicio!=null&&!fechaInicio.equals(""))
		{
			param = new SqlBean();
			param.setName("fecha");
			param.setCond(SqlConds.GEQ);
			param.setVo(fechaInicio);
			filter.addOptional(param);
		}
		if(fechaFin!=null&&!fechaFin.equals(""))
		{
			param = new SqlBean();
			param.setName("fecha");
			param.setCond(SqlConds.LEQ);
			param.setVo(fechaFin);
			filter.addOptional(param);
		}
		
	}
	else{
		param = new SqlBean();
		param.setName("activa");
		param.setCond(SqlConds.EQ);
		param.setVo('S');
		filter.addOptional(param);
	}	
	if(contrato!=null&&!contrato.equals("")){
		 param = new SqlBean();
			param.setName("id.operaciones.numeroContrato");
			param.setCond(SqlConds.EQ);
			param.setVo(contrato);
			filter.addOptional(param);	
		
	}

}

public  void getParametrosPendiente(ParamFilter filter,boolean seguimientoRpt,String contrato ,String  idEmpresa,String idCobrador,String idsCartera,String   fechaInicio,String  fechaFin,boolean administrador){
		
		SqlBean param = new SqlBean();
		param.setName("cartera.idCartera");
		param.setCond(SqlConds.IN);
		param.setVo(idsCartera);
		filter.addOptional(param);
	
	
	if(idEmpresa!=null){
		param = new SqlBean();
		param.setName("empresasCartera.idEmpresaCartera");
		param.setCond(SqlConds.EQ);
		param.setVo(idEmpresa);
		filter.addOptional(param);
	}								
	 if(idCobrador!=null){
		 param = new SqlBean();
			param.setName("cobradores.catUsuarios.idUsuario");
			param.setCond(SqlConds.EQ);
			param.setVo(idCobrador);
			filter.addOptional(param);			
	 }
	
	if(administrador){
		
		if(fechaInicio!=null&&!fechaInicio.equals(""))
		{
			param = new SqlBean();
			param.setName("fechaGestion");
			param.setCond(SqlConds.GEQ);
			param.setVo(fechaInicio);
			filter.addOptional(param);
		}
		if(fechaFin!=null&&!fechaFin.equals(""))
		{
			param = new SqlBean();
			param.setName("fechaGestion");
			param.setCond(SqlConds.LEQ);
			param.setVo(fechaFin);
			filter.addOptional(param);
		}
		
	}
	else{
		param = new SqlBean();
		param.setName("activa");
		param.setCond(SqlConds.EQ);
		param.setVo('S');
		filter.addOptional(param);
	}	
	if(contrato!=null&&!contrato.equals("")){
		 param = new SqlBean();
			param.setName("operaciones.numeroContrato");
			param.setCond(SqlConds.EQ);
			param.setVo(contrato);
			filter.addOptional(param);	
		
	}

}
	
/*public  void getParametrosSeguimiento(ParamFilter filter,boolean seguimientoRpt,String contrato ,Long  idEmpresa,Long idCobrador,String idsCartera,String   fechaInicio,String  fechaFin,boolean administrador){
		
		SqlBean param = new SqlBean();
		param.setName("relDetalleCartera.detalleCartera.cartera.idCartera");
		param.setCond(SqlConds.IN);
		param.setVo(idsCartera);
		filter.addOptional(param);
	
	
	if(idEmpresa!=null){
		param = new SqlBean();
		param.setName("empresasCartera.idEmpresaCartera");
		param.setCond(SqlConds.EQ);
		param.setVo(idEmpresa);
		filter.addOptional(param);
	}								
	 if(idCobrador!=null){
		 param = new SqlBean();
			param.setName("accionesCobranza.catUsuarios.idUsuario");
			param.setCond(SqlConds.EQ);
			param.setVo(idCobrador);
			filter.addOptional(param);			
	 }
	
	if(administrador){
		
		if(fechaInicio!=null&&!fechaInicio.equals(""))
		{
			param = new SqlBean();
			param.setName("fecha");
			param.setCond(SqlConds.GEQ);
			param.setVo(fechaInicio);
			filter.addOptional(param);
		}
		if(fechaFin!=null&&!fechaFin.equals(""))
		{
			param = new SqlBean();
			param.setName("fecha");
			param.setCond(SqlConds.LEQ);
			param.setVo(fechaFin);
			filter.addOptional(param);
		}
		
	}
	else{
		param = new SqlBean();
		param.setName("activa");
		param.setCond(SqlConds.EQ);
		param.setVo('S');
		filter.addOptional(param);
	}	
	if(contrato!=null&&!contrato.equals("")){
		 param = new SqlBean();
			param.setName("id.operaciones.numeroContrato");
			param.setCond(SqlConds.EQ);
			param.setVo(contrato);
			filter.addOptional(param);	
		
	}

}

public  void getParametrosPendiente(ParamFilter filter,boolean seguimientoRpt,String contrato ,Long  idEmpresa,Long idCobrador,String idsCartera,String   fechaInicio,String  fechaFin,boolean administrador){
		
		SqlBean param = new SqlBean();
		param.setName("idCartera");
		param.setCond(SqlConds.IN);
		param.setVo(idsCartera);
		filter.addOptional(param);
	
	
	if(idEmpresa!=null){
		param = new SqlBean();
		param.setName("empresasCartera.idEmpresaCartera");
		param.setCond(SqlConds.EQ);
		param.setVo(idEmpresa);
		filter.addOptional(param);
	}								
	 if(idCobrador!=null){
		 param = new SqlBean();
			param.setName("cobradores.catUsuarios.idUsuario");
			param.setCond(SqlConds.EQ);
			param.setVo(idCobrador);
			filter.addOptional(param);			
	 }
	
	if(administrador){
		
		if(fechaInicio!=null&&!fechaInicio.equals(""))
		{
			param = new SqlBean();
			param.setName("fechaGestion");
			param.setCond(SqlConds.GEQ);
			param.setVo(fechaInicio);
			filter.addOptional(param);
		}
		if(fechaFin!=null&&!fechaFin.equals(""))
		{
			param = new SqlBean();
			param.setName("fechaGestion");
			param.setCond(SqlConds.LEQ);
			param.setVo(fechaFin);
			filter.addOptional(param);
		}
		
	}
	else{
		param = new SqlBean();
		param.setName("activa");
		param.setCond(SqlConds.EQ);
		param.setVo('S');
		filter.addOptional(param);
	}	
	if(contrato!=null&&!contrato.equals("")){
		 param = new SqlBean();
			param.setName("operaciones.numeroContrato");
			param.setCond(SqlConds.EQ);
			param.setVo(contrato);
			filter.addOptional(param);	
		
	}

}*/


			
			




}
