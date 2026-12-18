package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.Date;
/**
 * 
 * @author flagunas
 *
 */
public class SolicitudesAnteriores implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long id;
	private String estatusSolicitud;
	private String cliente;
	private String tipoCliente;
	private Date fecha;
	private Double importeOperacion;
	private Long importeImpagados;
	private Long numeroImpagados;
	private Double saldoInsoluto;
	private Long numeroIncidencias;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getEstatusSolicitud() {
		return estatusSolicitud;
	}
	public void setEstatusSolicitud(String estatusSolicitud) {
		this.estatusSolicitud = estatusSolicitud;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getTipoCliente() {
		return tipoCliente;
	}
	public void setTipoCliente(String tipoCliente) {
		this.tipoCliente = tipoCliente;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Double getImporteOperacion() {
		return importeOperacion;
	}
	public void setImporteOperacion(Double importeOperacion) {
		this.importeOperacion = importeOperacion;
	}
	public Long getImporteImpagados() {
		return importeImpagados;
	}
	public void setImporteImpagados(Long importeImpagados) {
		this.importeImpagados = importeImpagados;
	}
	public Long getNumeroImpagados() {
		return numeroImpagados;
	}
	public void setNumeroImpagados(Long numeroImpagados) {
		this.numeroImpagados = numeroImpagados;
	}
	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}
	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	public Long getNumeroIncidencias() {
		return numeroIncidencias;
	}
	public void setNumeroIncidencias(Long numeroIncidencias) {
		this.numeroIncidencias = numeroIncidencias;
	}
	
}
