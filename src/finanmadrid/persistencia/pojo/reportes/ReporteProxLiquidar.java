package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ReporteProxLiquidar implements Serializable {

	private Integer fila;
	private String contrato;
	private String fechaLiquidacion;
	private Double valorFactutra;
	private String cliente;
	private String unidad;
	private Double montoFinanciar;
	private Integer plazoActual;
	private Double enganche;
	private Double mensualidadActual;
	private String proveedor;
	private String telefonoCasa;
	private String telefonoOficina;
	private String tarifa;
	private Double comisionApertura;
	
	
	public ReporteProxLiquidar() {
		super();
		
		this.fila               =0;
		this.contrato			="";
		this.fechaLiquidacion	="";
		this.cliente			="";
		this.unidad				="";
		this.valorFactutra		= new Double(0);
		this.montoFinanciar		= new Double(0);
		this.plazoActual		=0;
		this.enganche			= new Double(0);
		this.mensualidadActual	= new Double(0);
		this.proveedor			="";
		this.telefonoCasa		="";
		this.telefonoOficina	="";
		this.tarifa				="";
		this.comisionApertura	= new Double(0);
		// TODO Auto-generated constructor stub
	}


	public Integer getFila() {
		return fila;
	}


	public void setFila(Integer fila) {
		this.fila = fila;
	}


	public String getContrato() {
		return contrato;
	}


	public void setContrato(String contrato) {
		this.contrato = contrato;
	}


	public String getFechaLiquidacion() {
		return fechaLiquidacion;
	}


	public void setFechaLiquidacion(String fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}


	public Double getValorFactutra() {
		return valorFactutra;
	}


	public void setValorFactutra(Double valorFactutra) {
		this.valorFactutra = valorFactutra;
	}


	public String getCliente() {
		return cliente;
	}


	public void setCliente(String cliente) {
		this.cliente = cliente;
	}


	public String getUnidad() {
		return unidad;
	}


	public void setUnidad(String unidad) {
		this.unidad = unidad;
	}


	public Double getMontoFinanciar() {
		return montoFinanciar;
	}


	public void setMontoFinanciar(Double montoFinanciar) {
		this.montoFinanciar = montoFinanciar;
	}


	public Integer getPlazoActual() {
		return plazoActual;
	}


	public void setPlazoActual(Integer plazoActual) {
		this.plazoActual = plazoActual;
	}


	public Double getEnganche() {
		return enganche;
	}


	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}


	public Double getMensualidadActual() {
		return mensualidadActual;
	}


	public void setMensualidadActual(Double mensualidadActual) {
		this.mensualidadActual = mensualidadActual;
	}


	public String getProveedor() {
		return proveedor;
	}


	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}


	public String getTelefonoCasa() {
		return telefonoCasa;
	}


	public void setTelefonoCasa(String telefonoCasa) {
		this.telefonoCasa = telefonoCasa;
	}


	public String getTelefonoOficina() {
		return telefonoOficina;
	}


	public void setTelefonoOficina(String telefonoOficina) {
		this.telefonoOficina = telefonoOficina;
	}


	public String getTarifa() {
		return tarifa;
	}


	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}


	public Double getComisionApertura() {
		return comisionApertura;
	}


	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}
	
	

}