package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;


public class SqlRptPagoComision implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idOper;
	private Long idPagoComision;
	private String numeroContrato;
	private String fechaPago;
	private Date fechaActivacion;
	private String nombreComisionista;
	private String rfc;
	private String nombreCliente;
	private String  destino;
	private Double comisionPagada;
	
	public SqlRptPagoComision() {

	}

	public SqlRptPagoComision(Long idOper, Long idPagoComision,
			String numeroContrato, String fechaPago, Date fechaActivacion,
			String nombreComisionista, String rfc, String nombreCliente,
			String destino, Double comisionPagada) {
		super();
		this.idOper = idOper;
		this.idPagoComision = idPagoComision;
		this.numeroContrato = numeroContrato;
		this.fechaPago = fechaPago;
		this.fechaActivacion = fechaActivacion;
		this.nombreComisionista = nombreComisionista;
		this.rfc = rfc;
		this.nombreCliente = nombreCliente;
		this.destino = destino;
		this.comisionPagada = comisionPagada;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdPagoComision() {
		return idPagoComision;
	}

	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getNombreComisionista() {
		return nombreComisionista;
	}

	public void setNombreComisionista(String nombreComisionista) {
		this.nombreComisionista = nombreComisionista;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public Double getComisionPagada() {
		return comisionPagada;
	}

	public void setComisionPagada(Double comisionPagada) {
		this.comisionPagada = comisionPagada;
	}
	
	
}
