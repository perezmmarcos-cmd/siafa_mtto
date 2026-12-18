package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlDatosOperacionCotizacion implements Serializable {

	private Long   idProsOper;
	private Long   plazoInicial;
	private Double valorVehiculo;
	private Double mensualidadInicial;
	private Long   iva;
	private Long   idCotizacion;
	private Double tasa;

	private String numCuenta;
	private String banco;
	private String nombreTarifa;
	private String proveedor;
	private String prescriptor;
	private String domiciliado;
	
	public SqlDatosOperacionCotizacion(Long idProsOper, Long plazoInicial,
			Double valorVehiculo, Double mensualidadInicial, Long iva,
			Long idCotizacion, Double tasa, String numCuenta, String banco,
			String nombreTarifa, String proveedor, String prescriptor,
			String domiciliado) {
		super();
		this.idProsOper = idProsOper;
		this.plazoInicial = plazoInicial;
		this.valorVehiculo = valorVehiculo;
		this.mensualidadInicial = mensualidadInicial;
		this.iva = iva;
		this.idCotizacion = idCotizacion;
		this.tasa = tasa;
		this.numCuenta = numCuenta;
		this.banco = banco;
		this.nombreTarifa = nombreTarifa;
		this.proveedor = proveedor;
		this.prescriptor = prescriptor;
		this.domiciliado = domiciliado;
	}

	public SqlDatosOperacionCotizacion(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public SqlDatosOperacionCotizacion() {
	
	}
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getPlazoInicial() {
		return plazoInicial;
	}
	public void setPlazoInicial(Long plazoInicial) {
		this.plazoInicial = plazoInicial;
	}
	public Long getIva() {
		return iva;
	}
	public void setIva(Long iva) {
		this.iva = iva;
	}
	public Long getIdCotizacion() {
		return idCotizacion;
	}
	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}
	public String getNumCuenta() {
		return numCuenta;
	}
	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}
	public String getBanco() {
		return banco;
	}
	public void setBanco(String banco) {
		this.banco = banco;
	}
	public String getNombreTarifa() {
		return nombreTarifa;
	}
	public void setNombreTarifa(String nombreTarifa) {
		this.nombreTarifa = nombreTarifa;
	}
	public String getProveedor() {
		return proveedor;
	}
	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}
	public String getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}

	public Double getValorVehiculo() {
		return valorVehiculo;
	}

	public void setValorVehiculo(Double valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}

	public Double getMensualidadInicial() {
		return mensualidadInicial;
	}

	public void setMensualidadInicial(Double mensualidadInicial) {
		this.mensualidadInicial = mensualidadInicial;
	}

	public Double getTasa() {
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public String getDomiciliado() {
		return domiciliado;
	}

	public void setDomiciliado(String domiciliado) {
		this.domiciliado = domiciliado;
	}
	
	
}
