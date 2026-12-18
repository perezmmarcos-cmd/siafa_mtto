package finanmadrid.forms.procesos.factura;


import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

public class FacturaForm extends ValidatorForm implements ValueObject{
	/**
	 * 
	 */
	private static final long serialVersionUID = -4496218750358594711L;
	private Long 		tipo;
	private Long        clase;	
	private Long  		modulo;
	private String 		op;
	private Long 		accion;
	private String 		selected;
	private String 		search;	
	private String      fechaIni;		
	private String      fechaFin;
	private String      fechaIniCobros;	
	private String      fechaFinCobros;
	private Long        envioFactura;
	private Long        start;
	private Long        count;
	
	private int         tipoInforme;
	private Long 		tipoFacturacion;
	private Long		idPeriodoFacturacion;
	private String      clienteEnviadas;
	private String      contratoEnviadas;
	
	
	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}
	/**
	 * @return the idPeriodoFacturacion
	 */
	public Long getIdPeriodoFacturacion() {
		return idPeriodoFacturacion;
	}
	
	public Long getStart() {
		return start;
	}
	public void setStart(Long start) {
		this.start = start;
	}
	/**
	 * @param idPeriodoFacturacion the idPeriodoFacturacion to set
	 */
	public void setIdPeriodoFacturacion(Long idPeriodoFacturacion) {
		this.idPeriodoFacturacion = idPeriodoFacturacion;
	}
	public Long getEnvioFactura() {
		return envioFactura;
	}
	public void setEnvioFactura(Long envioFactura) {
		this.envioFactura = envioFactura;
	}
	/**
	 * 
	 * @return
	 */
	public String getOp() {
		return op;
	}
	/**
	 * 
	 * @param op
	 */
	public void setOp(String op) {
		this.op = op;
	}
	public Long getClase() {
		return clase;
	}
	public void setClase(Long clase) {
		this.clase = clase;
	}
	public Long getTipo() {
		return tipo;
	}
	public void setTipo(Long tipo) {
		this.tipo = tipo;
	}
	public Long getModulo() {
		return modulo;
	}
	public void setModulo(Long modulo) {
		this.modulo = modulo;
	}
	public Long getAccion() {
		return accion;
	}
	public void setAccion(Long accion) {
		this.accion = accion;
	}
	public String getSelected() {
		return selected;
	}
	public void setSelected(String selected) {
		this.selected = selected;
	}
	public String getSearch() {
		return search;
	}
	public void setSearch(String search) {
		this.search = search;
	}
	public String getFechaIni() {
		return fechaIni;
	}
	public void setFechaIni(String fechaIni) {
		this.fechaIni = fechaIni;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public String getFechaIniCobros() {
		return fechaIniCobros;
	}
	public void setFechaIniCobros(String fechaIniCobros) {
		this.fechaIniCobros = fechaIniCobros;
	}
	public String getFechaFinCobros() {
		return fechaFinCobros;
	}
	public void setFechaFinCobros(String fechaFinCobros) {
		this.fechaFinCobros = fechaFinCobros;
	}
	/**
	 * @return the tipoInforme
	 */
	public int getTipoInforme() {
		return tipoInforme;
	}
	/**
	 * @param tipoInforme the tipoInforme to set
	 */
	public void setTipoInforme(int tipoInforme) {
		this.tipoInforme = tipoInforme;
	}
	/**
	 * @return the tipoFacturacion
	 */
	public Long getTipoFacturacion() {
		return tipoFacturacion;
	}
	/**
	 * @param tipoFacturacion the tipoFacturacion to set
	 */
	public void setTipoFacturacion(Long tipoFacturacion) {
		this.tipoFacturacion = tipoFacturacion;
	}
	/**
	 * @return the clienteEnviadas
	 */
	public String getClienteEnviadas() {
		return clienteEnviadas;
	}
	/**
	 * @param clienteEnviadas the clienteEnviadas to set
	 */
	public void setClienteEnviadas(String clienteEnviadas) {
		this.clienteEnviadas = clienteEnviadas;
	}
	/**
	 * @return the contratoEnviadas
	 */
	public String getContratoEnviadas() {
		return contratoEnviadas;
	}
	/**
	 * @param contratoEnviadas the contratoEnviadas to set
	 */
	public void setContratoEnviadas(String contratoEnviadas) {
		this.contratoEnviadas = contratoEnviadas;
	}
}
