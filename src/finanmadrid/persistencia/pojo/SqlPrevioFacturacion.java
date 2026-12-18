package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlPrevioFacturacion implements Serializable {

	/*
	 *  Long      Long        String          Long          Date                 Long            Long        String   Double Double String  String
	 * ROWNUM, ID_FACTURA, TIPO_FACTURA, FOLIO_FACTURA, FECHA_EXIGIBILIDAD, NUMERO_CONTRATO, NUMERO_RECIBO, CONCEPTO, IMPORTE, IVA, NOMBRE, STATUS
	 */
	
	private SqlPrevioFacturacionId id;
	//private Long idFactura;
	private String tipoFactura;
	private Long folioFactura;
	private String fechaExigibilidad;
	//private Long numeroContrato;
	//private Long numeroRecibo;
	//private String concepto;
	private Double importe;
	private Double iva;
	private String nombre;
	private String status;
	
	public SqlPrevioFacturacion(){
		super();
	}
	
	public SqlPrevioFacturacion (SqlPrevioFacturacionId id, String tipoFactura, Long folioFactura, String fechaExigibilidad, Double importe, Double iva, 
			String nombre, String status){
		super();
		this.id = id;
		//this.idFactura = idFactura;
		this.tipoFactura = tipoFactura;
		this.folioFactura = folioFactura;
		this.fechaExigibilidad = fechaExigibilidad;
		//this.numeroContrato = numeroContrato;
		//this.numeroRecibo = numeroRecibo;
		//this.concepto = concepto;
		this.importe = importe;
		this.iva = iva;
		this.nombre = nombre;
		this.status = status;		
	}
	
	public SqlPrevioFacturacionId getId() {
		return id;
	}
	public void setId(SqlPrevioFacturacionId id) {
		this.id = id;
	}
	/*public Long getIdFactura() {
		return idFactura;
	}
	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}*/
	public String getTipoFactura() {
		return tipoFactura;
	}
	public void setTipoFactura(String tipoFactura) {
		this.tipoFactura = tipoFactura;
	}
	public Long getFolioFactura() {
		return folioFactura;
	}
	public void setFolioFactura(Long folioFactura) {
		this.folioFactura = folioFactura;
	}
	public String getFechaExigibilidad() {
		return fechaExigibilidad;
	}
	public void setFechaExigibilidad(String fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}
	/*public Long getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	public String getConcepto() {
		return concepto;
	}
	public void setConcepto(String concepto) {
		this.concepto = concepto;
	}*/
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
}
