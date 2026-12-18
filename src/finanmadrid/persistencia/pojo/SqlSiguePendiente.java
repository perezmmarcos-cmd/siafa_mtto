package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.beans.cobranza.Cobrable;

@SuppressWarnings("serial")
public class SqlSiguePendiente implements Serializable, Personable, Cobrable
{
	private Long idOper;
	private Operaciones operaciones;
	private Cartera cartera;
	private Date fechaGestion;
	private EmpresasCartera empresasCartera;
	private Cobradores cobradores;
	private String rfc; 
	private String nombre;
	private String paterno; 
	private String materno;
	private String activa;
	
	/**
	 * 
	 */
	public SqlSiguePendiente() {
		super();
	}
	/**
	 * 
	 * @param idOper
	 * @param operaciones
	 * @param cartera
	 * @param fechaGestion
	 * @param empresasCartera
	 * @param cobradores
	 * @param rfc
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param activa
	 */
	public SqlSiguePendiente(Long idOper, Operaciones operaciones,
			Cartera cartera, Date fechaGestion,
			EmpresasCartera empresasCartera, Cobradores cobradores, String rfc,
			String nombre, String paterno, String materno,String activa) {
		super();
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.cartera = cartera;
		this.fechaGestion = fechaGestion;
		this.empresasCartera = empresasCartera;
		this.cobradores = cobradores;
		this.rfc = rfc;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.activa=activa;
	}
	/**
	 * 
	 * @return
	 */
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Operaciones getOperaciones() {
		return operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}
	public Cartera getCartera() {
		return cartera;
	}
	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}
	public Date getFechaGestion() {
		return fechaGestion;
	}
	public void setFechaGestion(Date fechaGestion) {
		this.fechaGestion = fechaGestion;
	}
	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}
	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}
	public Cobradores getCobradores() {
		return cobradores;
	}
	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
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
	public String getActiva() {
		return activa;
	}
	public void setActiva(String activa) {
		this.activa = activa;
	}
}
