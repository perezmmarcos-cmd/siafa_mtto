package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReportePagoComisionistas;

public class ReportePagoComisionistasSqlFilter  extends SqlFilter{
	private String fechaI;
	private String fechaF;
	private String nombreComi;
	private String paternoComi;
	private String maternoComi;
	private String rfcComi;
	
	public ReportePagoComisionistasSqlFilter(String fechaI, String fechaF, String nombreComi,String paternoComi,String maternoComi,String rfcComi) {
		this.fechaI = fechaI;
		this.fechaF = fechaF;
		this.nombreComi = nombreComi;
		this.paternoComi = paternoComi;
		this.maternoComi = maternoComi;
		this.rfcComi = rfcComi;
	}

	
	public ReportePagoComisionistasSqlFilter(String nombreComi,String paternoComi,String maternoComi, String rfcComi  ) {
		this.nombreComi = nombreComi;
		this.paternoComi = paternoComi;
		this.maternoComi = maternoComi;
		this.rfcComi = rfcComi;
	}
		
	public ReportePagoComisionistasSqlFilter(String fechaI, String fechaF) {
		this.fechaI = fechaI;
		this.fechaF = fechaF;
	}
	

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReportePagoComisionistas.class);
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
	
	stringSqlQuery.append("	select o.id_pros_oper, pago.id_comisionista, cli.nombre||' '||cli.paterno||' '||cli.materno nombre_Cliente, o.numero_contrato, o.fecha_activacion,cat.tipo_persona, ");
	stringSqlQuery.append("	cat.nombre||' '||cat.paterno||' '||cat.materno Nombre_Comisionista, ban.cve_banco, ROUND(nvl(pago.importe_pago,0.0),2) importe_pago, to_char(pago.fecha_pago,'dd/mm/yyyy') FECHA_PAGO, o.id_oper, pago.id_pago_comision, cat.com_rfc rfc ");
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from VW_pago_comisiones v "); 
		stringSqlQuery.append("	inner join PAGO_COMISIONES pago on v.id_pago_comision = pago.id_pago_comision and pago.aux=1  ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto cli on v.id_pros_oper = cli.ID_PROS_OPER "); 	
		stringSqlQuery.append("	inner join operaciones o on v.id_pros_oper = o.id_pros_oper "); 	
		stringSqlQuery.append("	inner join cat_comisionistas cat on pago.id_comisionista = cat.id_comisionista "); 	
		stringSqlQuery.append("	inner join cat_bancos ban on cat.id_banco = ban.id_banco ");
		
		
			boolean vacio=false;
			if (fechaI == "" && fechaF == "" && nombreComi == "" && paternoComi == "" && maternoComi == "" && rfcComi == "" ) {
					vacio=true;
			}	
			int cont = 0;
			if (!vacio) {
				stringSqlQuery.append(" where  ");
				cont++;
			}
			if(fechaI != "")
			{	
					if(fechaI != null && cont==1){
						
						stringSqlQuery.append(" pago.fecha_pago > to_date('"+fechaI+"','DD/MM/YYYY HH24:MI')  ");
						cont++;
					}
					else if(fechaI != null && cont==2){
						stringSqlQuery.append(" and pago.fecha_pago > to_date('"+fechaI+"','DD/MM/YYYY HH24:MI')  ");
					}
			}
			
			if(fechaF != "")
			{	
					if(fechaF != null && cont==1){
						
						stringSqlQuery.append(" pago.fecha_pago < to_date('"+fechaF+"','DD/MM/YYYY HH24:MI')  ");
						cont++;
					}
					else if(fechaF != null && cont==2){
						stringSqlQuery.append(" and pago.fecha_pago < to_date('"+fechaF+"','DD/MM/YYYY HH24:MI')  ");
					}
			}
			if(nombreComi != "" && cont==1){
				stringSqlQuery.append(" cat.nombre like '%"+nombreComi+"%' ");
				cont++;
			}
			else if(nombreComi != "" && cont==2){
				stringSqlQuery.append(" and cat.nombre like '%"+nombreComi+"%' ");
			}
			if(paternoComi != ""  && cont==1){
				stringSqlQuery.append(" cat.paterno like '%"+paternoComi+"%' ");
				cont++;
			}
			else if(paternoComi != "" && cont==2){
				stringSqlQuery.append(" and cat.paterno like '%"+paternoComi+"%' ");
			}
			if(maternoComi != "" && cont==1){
				stringSqlQuery.append(" cat.materno like '%"+maternoComi+"%' ");
				cont++;
			}
			else if(maternoComi != "" && cont==2){
				stringSqlQuery.append(" and cat.materno like '%"+maternoComi+"%' ");
			}
			if(rfcComi != "" && cont==1){
				stringSqlQuery.append(" cat.com_rfc like '%"+rfcComi+"%' ");
				cont++;
			}
			else if(rfcComi != "" && cont==2){
				stringSqlQuery.append(" and cat.com_rfc like '%"+rfcComi+"%' ");
			}
			
	}


	public String getFechaI() {
		return fechaI;
	}
	public void setFechaI(String fechaI) {
		this.fechaI = fechaI;
	}
	public String getFechaF() {
		return fechaF;
	}
	public void setFechaF(String fechaF) {
		this.fechaF = fechaF;
	}
	public String getNombreComi() {
		return nombreComi;
	}
	public void setNombreComi(String nombreComi) {
		this.nombreComi = nombreComi;
	}
	public String getPaternoComi() {
		return paternoComi;
	}
	public void setPaternoComi(String paternoComi) {
		this.paternoComi = paternoComi;
	}
	public String getMaternoComi() {
		return maternoComi;
	}
	public void setMaternoComi(String maternoComi) {
		this.maternoComi = maternoComi;
	}
	public String getRfcComi() {
		return rfcComi;
	}
	public void setRfcComi(String rfcComi) {
		this.rfcComi = rfcComi;
	}
	
}
