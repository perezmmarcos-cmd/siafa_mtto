package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.beans.cobranza.RptCobrable;
import finanmadrid.beans.cobranza.RptDataCobrable;
import finanmadrid.beans.cobranza.RptPenaCobrable;

public class SqlCobranzaResumeData implements Serializable, RptPenaCobrable, RptDataCobrable, RptCobrable
{
	private static final long serialVersionUID = 1L;
	private Long idOper;
	private VwClientesProspecto vwClientesProspecto;
	private DetalleCartera detalleCartera; 
	private EmpresasCartera empresasCartera; //id_empresa_cartera,
	private Cobradores cobradores;
	private Double cobroAmortizacion;
	private Double cobroInteres; 
	private Double cobroIva;
	private Double cobroPena;
	private Double cobroIvaPena;
	private Date ultimoPago;//FECHA_ULT_PAGO,		
	private Domicilios domicilios;
	private Vehiculos vehiculos;
	private Telefonos telefono1;
	private Telefonos telefono2;
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public DetalleCartera getDetalleCartera() {
		return detalleCartera;
	}
	public void setDetalleCartera(DetalleCartera detalleCartera) {
		this.detalleCartera = detalleCartera;
	}
	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}
	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}
	public Cobradores getCobradores() {
		return cobradores;
	}
	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}
	public Double getCobroAmortizacion() {
		return cobroAmortizacion;
	}
	public void setCobroAmortizacion(Double cobroAmortizacion) {
		this.cobroAmortizacion = cobroAmortizacion;
	}
	public Double getCobroInteres() {
		return cobroInteres;
	}
	public void setCobroInteres(Double cobroInteres) {
		this.cobroInteres = cobroInteres;
	}
	public Double getCobroIva() {
		return cobroIva;
	}
	public void setCobroIva(Double cobroIva) {
		this.cobroIva = cobroIva;
	}
	public Double getCobroPena() {
		return cobroPena;
	}
	public void setCobroPena(Double cobroPena) {
		this.cobroPena = cobroPena;
	}
	public Double getCobroIvaPena() {
		return cobroIvaPena;
	}
	public void setCobroIvaPena(Double cobroIvaPena) {
		this.cobroIvaPena = cobroIvaPena;
	}
	public Date getUltimoPago() {
		return ultimoPago;
	}
	public void setUltimoPago(Date ultimoPago) {
		this.ultimoPago = ultimoPago;
	}
	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}
	/**
	 * 
	 * @param vwClientesProspecto
	 */
	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}
	
	public Domicilios getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(Domicilios domicilios) {
		this.domicilios = domicilios;
	}
	public Vehiculos getVehiculos() {
		return vehiculos;
	}
	public void setVehiculos(Vehiculos vehiculos) {
		this.vehiculos = vehiculos;
	}
	public Telefonos getTelefono1() {
		return telefono1;
	}
	public void setTelefono1(Telefonos telefono1) {
		this.telefono1 = telefono1;
	}
	public Telefonos getTelefono2() {
		return telefono2;
	}
	public void setTelefono2(Telefonos telefono2) {
		this.telefono2 = telefono2;
	}
}
