package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlGestionesCobranza implements Serializable{

	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private String numeroContrato;
	private String cliente;
	private String telefonos;
	private String prescriptor;
	private String fechaFirma;
	private String proveedor;
	private String vehiculo;
	private String domiciliado;
	private String referenciaUnica;
	private String totalFinanciar;
	private String insoluto;
	private Long plazo;
	private String fechaTerminoContrato;
	private Long numeroImpagados;
	private String saldosImpagados;
	private String fechaImpagado;
	private String fechaUltimoPago;
	private String pago;	
	private String propietarioDato;
	private String reverso;
	private Long idOper;
	private Long idPersona;
	private Long idCotizacion;
	private Double saldosImpagadosNumerico;
	
	public SqlGestionesCobranza() {

	}

	public SqlGestionesCobranza(Long idProsOper, String numeroContrato,
			String cliente, String telefonos, String prescriptor,
			String fechaFirma, String proveedor, String vehiculo,
			String domiciliado, String referenciaUnica, String totalFinanciar,
			String insoluto, Long plazo, String fechaTerminoContrato,
			Long numeroImpagados, String saldosImpagados, String fechaImpagado,
			String fechaUltimoPago, String pago, String propietarioDato,
			String reverso, Long idOper, Long idPersona, Long idCotizacion) {
		super();
		this.idProsOper = idProsOper;
		this.numeroContrato = numeroContrato;
		this.cliente = cliente;
		this.telefonos = telefonos;
		this.prescriptor = prescriptor;
		this.fechaFirma = fechaFirma;
		this.proveedor = proveedor;
		this.vehiculo = vehiculo;
		this.domiciliado = domiciliado;
		this.referenciaUnica = referenciaUnica;
		this.totalFinanciar = totalFinanciar;
		this.insoluto = insoluto;
		this.plazo = plazo;
		this.fechaTerminoContrato = fechaTerminoContrato;
		this.numeroImpagados = numeroImpagados;
		this.saldosImpagados = saldosImpagados;
		this.fechaImpagado = fechaImpagado;
		this.fechaUltimoPago = fechaUltimoPago;
		this.pago = pago;
		this.propietarioDato = propietarioDato;
		this.reverso = reverso;
		this.idOper = idOper;
		this.idPersona = idPersona;
		this.idCotizacion = idCotizacion;
	}
	
	public Double getSaldosImpagadosNumerico() {
		return saldosImpagadosNumerico;
	}

	public void setSaldosImpagadosNumerico(Double saldosImpagadosNumerico) {
		this.saldosImpagadosNumerico = saldosImpagadosNumerico;
	}

	public Long getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}





	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}



	public String getReverso() {
		return reverso;
	}

	public void setReverso(String reverso) {
		this.reverso = reverso;
	}


	public String getNumeroContrato() {
		return numeroContrato;
	}


	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}


	public String getCliente() {
		return cliente;
	}


	public void setCliente(String cliente) {
		this.cliente = cliente;
	}


	public String getTelefonos() {
		return telefonos;
	}


	public void setTelefonos(String telefonos) {
		this.telefonos = telefonos;
	}


	public String getPrescriptor() {
		return prescriptor;
	}


	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}


	public String getFechaFirma() {
		return fechaFirma;
	}


	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}


	public String getProveedor() {
		return proveedor;
	}


	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}


	public String getVehiculo() {
		return vehiculo;
	}


	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}


	public String getDomiciliado() {
		return domiciliado;
	}


	public void setDomiciliado(String domiciliado) {
		this.domiciliado = domiciliado;
	}


	public String getReferenciaUnica() {
		return referenciaUnica;
	}


	public void setReferenciaUnica(String referenciaUnica) {
		this.referenciaUnica = referenciaUnica;
	}


	public String getTotalFinanciar() {
		return totalFinanciar;
	}


	public void setTotalFinanciar(String totalFinanciar) {
		this.totalFinanciar = totalFinanciar;
	}


	public String getInsoluto() {
		return insoluto;
	}


	public void setInsoluto(String insoluto) {
		this.insoluto = insoluto;
	}


	public Long getPlazo() {
		return plazo;
	}


	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}


	public String getFechaTerminoContrato() {
		return fechaTerminoContrato;
	}


	public void setFechaTerminoContrato(String fechaTerminoContrato) {
		this.fechaTerminoContrato = fechaTerminoContrato;
	}


	public Long getNumeroImpagados() {
		return numeroImpagados;
	}


	public void setNumeroImpagados(Long numeroImpagados) {
		this.numeroImpagados = numeroImpagados;
	}


	public String getSaldosImpagados() {
		return saldosImpagados;
	}


	public void setSaldosImpagados(String saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}


	public String getFechaImpagado() {
		return fechaImpagado;
	}


	public void setFechaImpagado(String fechaImpagado) {
		this.fechaImpagado = fechaImpagado;
	}


	public String getFechaUltimoPago() {
		return fechaUltimoPago;
	}


	public void setFechaUltimoPago(String fechaUltimoPago) {
		this.fechaUltimoPago = fechaUltimoPago;
	}


	public String getPago() {
		return pago;
	}


	public void setPago(String pago) {
		this.pago = pago;
	}


	public String getPropietarioDato() {
		return propietarioDato;
	}


	public void setPropietarioDato(String propietarioDato) {
		this.propietarioDato = propietarioDato;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
}
