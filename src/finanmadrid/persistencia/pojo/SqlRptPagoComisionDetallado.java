package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlRptPagoComisionDetallado implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idOper;
	private Long idPagoComision;
	private String fechaPago;
	private String horaPago;
	private String rfc;
	private String nombreComisionista;
	private String tipoComisionista;
	private String destino;
	private Double comisionAsignada;
	private Double comisionPagada;
	private String numCuenta;
	
	public SqlRptPagoComisionDetallado() {

	}

	public SqlRptPagoComisionDetallado(Long idOper, Long idPagoComision,
			String fechaPago, String horaPago, String rfc,
			String nombreComisionista, String tipoComisionista, String destino,
			Double comisionAsignada, Double comisionPagada, String numCuenta) {
		super();
		this.idOper = idOper;
		this.idPagoComision = idPagoComision;
		this.fechaPago = fechaPago;
		this.horaPago = horaPago;
		this.rfc = rfc;
		this.nombreComisionista = nombreComisionista;
		this.tipoComisionista = tipoComisionista;
		this.destino = destino;
		this.comisionAsignada = comisionAsignada;
		this.comisionPagada = comisionPagada;
		this.numCuenta = numCuenta;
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

	public String getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}

	public String getHoraPago() {
		return horaPago;
	}

	public void setHoraPago(String horaPago) {
		this.horaPago = horaPago;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombreComisionista() {
		return nombreComisionista;
	}

	public void setNombreComisionista(String nombreComisionista) {
		this.nombreComisionista = nombreComisionista;
	}

	public String getTipoComisionista() {
		return tipoComisionista;
	}

	public void setTipoComisionista(String tipoComisionista) {
		this.tipoComisionista = tipoComisionista;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public Double getComisionAsignada() {
		return comisionAsignada;
	}

	public void setComisionAsignada(Double comisionAsignada) {
		this.comisionAsignada = comisionAsignada;
	}

	public Double getComisionPagada() {
		return comisionPagada;
	}

	public void setComisionPagada(Double comisionPagada) {
		this.comisionPagada = comisionPagada;
	}

	public String getNumCuenta() {
		return numCuenta;
	}

	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}
	
}
