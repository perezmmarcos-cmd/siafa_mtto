package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.pld.ConsultaPldBean;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteEfectivos;

public class ReporteEfectivosSqlFilter  extends SqlFilter{

	private String nombre;
	private String paterno;
	private String materno;
	private String contrato;
	private String fechaInicial;
	private String fechaFinal;
	private Long banco;
	private Double importe;
	
	
	

	public ReporteEfectivosSqlFilter() {
	}

	public ReporteEfectivosSqlFilter(String nombre, String paterno,
			String materno, String contrato, String fechaInicial,
			String fechaFinal, Long banco, Double importe) {
		super();
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.contrato = contrato;
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.banco = banco;
		this.importe = importe;
	}





	public ReporteEfectivosSqlFilter(ConsultaPldBean consultaPldBean) {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteEfectivos.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
 		if(!"".equals(nombre)){
  			query.setParameter("nombre", nombre);
  		}
  		if(!"".equals(paterno)){
  			query.setParameter("paterno", paterno);
  		}
 		if(!"".equals(materno)){
  			query.setParameter("materno", materno);
  		}
  		if(!"".equals(contrato)){
  			query.setParameter("contrato", contrato);
  		}
		if(!"".equals(fechaInicial) && !"".equals(fechaFinal)){
  			query.setParameter("fechaInicial", fechaInicial);
  			query.setParameter("fechaFinal", fechaFinal);

  		}
		if(banco != null){
  			query.setParameter("banco", banco);
  		}
  		if(importe != null){
  			query.setParameter("importe", importe);
  		}
 		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		if (!"".equals(nombre)) {
			stringSqlQuery.append(" and aa.nombre =:nombre ");
		}
		if ( !"".equals(paterno) ) {
			stringSqlQuery.append(" and aa.paterno =:paterno ");
		}
		if ( !"".equals(materno) ) {
			stringSqlQuery.append(" and aa.materno =:materno ");
		}
		if ( !"".equals(contrato)) {
			stringSqlQuery.append(" and o.numero_contrato =:contrato ");
		}
		if (!"".equals(fechaInicial) && !"".equals(fechaFinal)) {
			stringSqlQuery.append(" and co.FECHA_COBRO between to_date(:fechaInicial,'dd/mm/yyyy') and to_date(:fechaFinal,'dd/mm/yyyy') ");
		}
		
		if (banco != null ) {
			stringSqlQuery.append(" and co.id_banco =:banco ");
		}
		if (importe != null ) {
			stringSqlQuery.append(" and det.imp_cobro >=:importe ");
		}
		
		stringSqlQuery.append(" order by det.id_det_cobro desc ");

		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("  aa.id_pros_oper ");
		stringSqlQuery.append(" ,aa.nombre ");
		stringSqlQuery.append(" ,aa.paterno ");
		stringSqlQuery.append(" ,aa.materno ");
		stringSqlQuery.append(" ,o.numero_contrato ");
		stringSqlQuery.append(" ,det.id_det_cobro ");
		stringSqlQuery.append(" ,det.referencia ");
		stringSqlQuery.append(" ,det.imp_cobro ");
		stringSqlQuery.append(" ,det.fecha_aplicacion ");
		stringSqlQuery.append(" ,det.imp_cobro_efectivo ");
		stringSqlQuery.append(" ,pago.descripcion tipo_pago ");
		stringSqlQuery.append(" ,aplica.descripcion tipo_aplicacion ");
		stringSqlQuery.append(" ,ban.descripcion banco ");
		stringSqlQuery.append(" ,co.FECHA_COBRO ");
		stringSqlQuery.append(" ,prop.DESCRIPCION propietario ");
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from vw_clientes_prospecto aa ");
		stringSqlQuery.append(" inner join operaciones o on aa.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_PROPIETARIO prop on o.ID_PROPIETARIO = prop.ID_PROPIETARIO ");
		stringSqlQuery.append(" inner join det_cobros det on o.REFERENCIA_UNICA = det.REFERENCIA ");
		stringSqlQuery.append(" inner join CAT_TIPO_APLICACION_COBRO aplica on det.ID_TIPO_APLICACION_COBRO = aplica.ID_TIPO_APLICACION_COBRO ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_TIPO_PAGO pago on det.id_tipo_pago = pago.id_tipo_pago ");
		stringSqlQuery.append(" inner join cobros co on det.id_cobro = co.id_cobro ");
		stringSqlQuery.append(" inner join cat_bancos ban on co.ID_BANCO = ban.ID_BANCO ");
		stringSqlQuery.append(" where det.fecha_aplicacion is not null  ");
		stringSqlQuery.append(" and det.id_tipo_pago in(1,5,12)  ");
		stringSqlQuery.append(" and det.id_tipo_aplicacion_cobro not in (13)  ");
		
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public Long getBanco() {
		return banco;
	}

	public void setBanco(Long banco) {
		this.banco = banco;
	}

	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}
	
	
	
	

}
