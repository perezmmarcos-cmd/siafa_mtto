package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.contabilidad.SqlPagoSaldosAfavor;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;

public class PagoSaldosAfavorFilter extends SqlFilter {
	private String contrato;
	private String nombre;
	private String paterno;
	private String materno;
	private Long   propietario;
	private Long   periodo;
	private String fechaInicio;
	private String fechaFin;
	private Long   bancos;
	
	private String multiBancos;
	
	public PagoSaldosAfavorFilter() {

	}

	public PagoSaldosAfavorFilter(String contrato, String nombre,
			String paterno, String materno, Long propietario, Long periodo,
			String fechaInicio, String fechaFin, Long bancos, String multiBancos) {
		super();
		this.contrato = contrato;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.propietario = propietario;
		this.periodo = periodo;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.bancos = bancos;
		this.multiBancos = multiBancos;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("   select  ");
		stringSqlQuery.append("   o.id_oper  ");
		stringSqlQuery.append(" , sum(case when ac.naturaleza = 'C' then ac.importe else - ac.importe end) importe   ");
		stringSqlQuery.append(" , yy.cuenta    num_cuenta  ");
		stringSqlQuery.append(" , cb.cve_banco cve_banco  ");
		stringSqlQuery.append(" , yy.nombre    nombre ");
		stringSqlQuery.append(" , yy.paterno   paterno ");
		stringSqlQuery.append(" , yy.materno   materno ");
		stringSqlQuery.append(" , yy.id_banco ");
		stringSqlQuery.append(" , fav.id_det_cobro ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from asientos_contables ac  ");
		stringSqlQuery.append(" inner join operaciones o on ac.id_oper = o.id_oper ");
		
		stringSqlQuery.append(" and ac.id_transaccion = 232 ");
		stringSqlQuery.append(" and ac.id_cuenta = 24020208 ");
		stringSqlQuery.append(" and ac.naturaleza = 'C' ");
		
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario prop on o.id_propietario = prop.id_propietario  ");
		stringSqlQuery.append(" inner join contabilidad con on con.id_contabilidad = ac.id_contabilidad  ");
		stringSqlQuery.append(" inner join fmatf_t_saldos_devoluciones yy on o.id_oper = yy.id_oper ");
		stringSqlQuery.append(" inner join fmatf_t_saldos_a_favor fav on o.id_oper = fav.id_oper ");
		
		stringSqlQuery.append(" inner join cat_bancos cb on yy.id_banco = cb.id_banco  ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String sql = "where "; 

		if(contrato != null && !"".equals(contrato)){
			stringSqlQuery.append(sql+ " o.numero_contrato like '%"+contrato.trim()+"%' ");
			sql = "and ";
		}
		if(propietario != null && !"".equals(propietario) ){
			stringSqlQuery.append(sql+ " prop.id_propietario = "+propietario+" ");
			sql = "and ";
		}
		if(periodo != null && !"".equals(periodo)){
			stringSqlQuery.append(sql+ " yy.id_periodo = "+periodo+" ");
			sql = "and ";
		}
		if(fechaInicio != null && fechaFin!=null && !"".equals(fechaInicio) && !"".equals(fechaFin)){
			stringSqlQuery.append(sql+ " yy.fecha_liquidacion between to_date('"+fechaInicio+"','dd/mm/yyyy hh24:mi') and to_date('"+fechaFin+"','dd/mm/yyyy hh24:mi') ");
			sql = "and ";
		}
		
		if(nombre != null && !"".equals(nombre)){
			stringSqlQuery.append(sql+ " yy.nombre like '%"+nombre.trim()+"%' ");
			sql = "and ";
		}
		if(paterno != null && !"".equals(paterno) ){
			stringSqlQuery.append(sql+ " yy.paterno like '%"+paterno.trim()+"%' ");
			sql = "and ";
		}
		if(materno != null && !"".equals(materno) ){
			stringSqlQuery.append(sql+ " yy.materno like '%"+materno.trim()+"%' ");
			sql = "and ";
		}
		
		
		if (SiafaConstantes.BANCOMER.equals(multiBancos)){
			stringSqlQuery.append("and cb.id_banco = 3 ");
		
		} else if(SiafaConstantes.INTERBANCARIO.equals(multiBancos)) {
				stringSqlQuery.append("and cb.id_banco <> 3  ");
		}
		
		stringSqlQuery.append(" group by o.id_oper ");
		stringSqlQuery.append(" , yy.cuenta ");
		stringSqlQuery.append(" , cb.cve_banco ");
		stringSqlQuery.append(" , yy.nombre ");
		stringSqlQuery.append(" , yy.paterno ");
		stringSqlQuery.append(" , yy.materno, yy.id_banco, fav.id_det_cobro ");
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPagoSaldosAfavor.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Long getPropietario() {
		return propietario;
	}

	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	
	public Long getBancos() {
		return bancos;
	}

	public void setBancos(Long bancos) {
		this.bancos = bancos;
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
	
	

}
