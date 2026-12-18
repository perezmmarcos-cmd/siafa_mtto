package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.beans.cobranza.RptCobrableSaldable;
import finanmadrid.beans.cobranza.RptDataCobrable;
import finanmadrid.beans.cobranza.RptDataCobrableId;
import finanmadrid.beans.cobranza.RptPenaCobrable;

public class VwStatCobranzaData implements Serializable, RptCobrableSaldable, RptPenaCobrable, RptDataCobrable, RptDataCobrableId
{
	private static final long serialVersionUID = 1L;
	private VwStatCobranzaId id;
	private DetalleCartera detalleCartera; 
	private EmpresasCartera empresasCartera; //id_empresa_cartera,
	private Cobradores cobradores;
	private Double saldo; //IMPORTE_DEUDA
	private Double cobroAmortizacion;
	private Double cobroInteres; 
	private Double cobroIva;
	private Double pena;
	private Double penaIva;
	private Double cobroPena;
	private Double cobroIvaPena;
	private Double saldoPena;
	private Date ultimoPago;//FECHA_ULT_PAGO,
	private Domicilios domicilios;
	private Vehiculos vehiculos;
	private Telefonos telefono1;
	private Telefonos telefono2;
	
	public VwStatCobranzaData() {
		super();
	}


	public VwStatCobranzaId getId() {
		return id;
	}

	public void setId(VwStatCobranzaId id) {
		this.id = id;
	}

	public VwStatCobranzaData(VwStatCobranzaId id, EmpresasCartera empresasCartera,
			Double saldo, Double cobroAmortizacion, Double cobroInteres,
			Double cobroIva, Double pena, Double penaIva, Double cobroPena,
			Double cobroIvaPena, Double saldoPena, Date ultimoPago) {
		super();
		this.id = id;
		this.empresasCartera = empresasCartera;
		this.saldo = saldo;
		this.cobroAmortizacion = cobroAmortizacion;
		this.cobroInteres = cobroInteres;
		this.cobroIva = cobroIva;
		this.pena = pena;
		this.penaIva = penaIva;
		this.cobroPena = cobroPena;
		this.cobroIvaPena = cobroIvaPena;
		this.saldoPena = saldoPena;
		this.ultimoPago = ultimoPago;
	}


	public VwStatCobranzaData(VwStatCobranzaId id, EmpresasCartera empresasCartera,
			Double saldo, Double cobroAmortizacion, Double cobroInteres,
			Double cobroIva, Date ultimoPago) {
		super();
		this.id = id;
		this.empresasCartera = empresasCartera;
		this.saldo = saldo;
		this.cobroAmortizacion = cobroAmortizacion;
		this.cobroInteres = cobroInteres;
		this.cobroIva = cobroIva;
		this.ultimoPago = ultimoPago;
	}


	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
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

	public Date getUltimoPago() {
		return ultimoPago;
	}

	public void setUltimoPago(Date ultimoPago) {
		this.ultimoPago = ultimoPago;
	}


	public Double getPena() {
		return pena;
	}


	public void setPena(Double pena) {
		this.pena = pena;
	}


	public Double getPenaIva() {
		return penaIva;
	}


	public void setPenaIva(Double penaIva) {
		this.penaIva = penaIva;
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


	public Double getSaldoPena() {
		return saldoPena;
	}


	public void setSaldoPena(Double saldoPena) {
		this.saldoPena = saldoPena;
	}


	public DetalleCartera getDetalleCartera() {
		return detalleCartera;
	}


	public void setDetalleCartera(DetalleCartera detalleCartera) {
		this.detalleCartera = detalleCartera;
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


	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}


	public Cobradores getCobradores() {
		return cobradores;
	}
}
