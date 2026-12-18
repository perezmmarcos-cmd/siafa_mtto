package finanmadrid.dominio.contabilidad;

import java.util.Date;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.CatTiposReferencia;
import finanmadrid.persistencia.pojo.Contabilidad;

public class GeneraBean implements ValueObject {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7810154846854959003L;

	private String idTransaccion = null;
	
	private String tipoMovimiento = null;
	
	private String contrato = null;
	
	private String condicion = null;
	
	private String periodo  =  null;
	
	private String idProceso = null;
	
	private Long referencia = null;
	
	private Date fecha = null;

	private Contabilidad conta = null;
	
	private CatTiposReferencia catReferencia = null;
	
	public GeneraBean(){
		super();
	}
	
	public GeneraBean(String tipoTransaccion, String tipoMovimiento, String contrato, String condicion, String periodo, String idProceso){
		this.tipoMovimiento=tipoMovimiento;
		this.condicion=condicion;
		this.contrato=contrato;
		this.idTransaccion=tipoTransaccion;
		this.periodo = periodo;
		this.idProceso=idProceso;
	
	}
	

	/**
	 * @return the idTransaccion
	 */
	public String getIdTransaccion() {
		return idTransaccion;
	}

	/**
	 * @param idTransaccion the idTransaccion to set
	 */
	public void setIdTransaccion(String idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	/**
	 * @return the tipoMovimiento
	 */
	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	/**
	 * @param tipoMovimiento the tipoMovimiento to set
	 */
	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}

	/**
	 * @return the contrato
	 */
	public String getContrato() {
		return contrato;
	}

	/**
	 * @param contrato the contrato to set
	 */
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	/**
	 * @return the condicion
	 */
	public String getCondicion() {
		return condicion;
	}

	/**
	 * @param condicion the condicion to set
	 */
	public void setCondicion(String condicion) {
		this.condicion = condicion;
	}

	/**
	 * @return the periodo
	 */
	public String getPeriodo() {
		return periodo;
	}

	/**
	 * @param periodo the periodo to set
	 */
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	/**
	 * @return the idProceso
	 */
	public String getIdProceso() {
		return idProceso;
	}

	/**
	 * @param idProceso the idProceso to set
	 */
	public void setIdProceso(String idProceso) {
		this.idProceso = idProceso;
	}

	/**
	 * @return the fecha
	 */
	public Date getFecha() {
		return fecha;
	}

	/**
	 * @param fecha the fecha to set
	 */
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	/**
	 * @return the referencia
	 */
	public Long getReferencia() {
		return referencia;
	}

	/**
	 * @param referencia the referencia to set
	 */
	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}

	public Contabilidad getConta() {
		return conta;
	}

	public void setConta(Contabilidad conta) {
		this.conta = conta;
	}

	public CatTiposReferencia getCatReferencia() {
		return catReferencia;
	}

	public void setCatReferencia(CatTiposReferencia catReferencia) {
		this.catReferencia = catReferencia;
	}

	
}
