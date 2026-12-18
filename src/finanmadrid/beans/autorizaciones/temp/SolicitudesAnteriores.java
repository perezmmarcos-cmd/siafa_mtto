package finanmadrid.beans.autorizaciones.temp;


public class SolicitudesAnteriores {
	private long id;
	private String statusSolicitud;
	private String cliente;
	private String tipo;
	private String fecha;
	private String importeOperacion;
	private String importeImpagados;
	private String incidencias;
	private long numeroImpagados;
	private String saldoInsoluto;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getStatusSolicitud() {
		return statusSolicitud;
	}
	public void setStatusSolicitud(String statusSolicitud) {
		this.statusSolicitud = statusSolicitud;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getImporteOperacion() {
		return importeOperacion;
	}
	public void setImporteOperacion(String importeOperacion) {
		this.importeOperacion = importeOperacion;
	}
	public String getImporteImpagados() {
		return importeImpagados;
	}
	public void setImporteImpagados(String importeImpagados) {
		this.importeImpagados = importeImpagados;
	}
	public long getNumeroImpagados() {
		return numeroImpagados;
	}
	public void setNumeroImpagados(long numeroImpagados) {
		this.numeroImpagados = numeroImpagados;
	}
	public String getSaldoInsoluto() {
		return saldoInsoluto;
	}
	public void setSaldoInsoluto(String saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	
	public String getIncidencias() {
		return incidencias;
	}
	public void setIncidencias(String incidencias) {
		this.incidencias = incidencias;
	}

}
