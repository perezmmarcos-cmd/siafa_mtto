package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.beans.cobranza.RptCobrable;
import finanmadrid.beans.cobranza.RptDataCobrable;

public class SqlCobranzaResume implements Serializable, RptCobrable, RptDataCobrable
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
	/**
	 * 
	 * @param idOper
	 * @param vwClientesProspecto
	 * @param detalleCartera
	 * @param empresasCartera
	 * @param cobradores
	 * @param cobroAmortizacion
	 * @param cobroInteres
	 * @param cobroIva
	 * @param cobroPena
	 * @param cobroIvaPena
	 * @param ultimoPago
	 */
	public SqlCobranzaResume(Long idOper,
			VwClientesProspecto vwClientesProspecto,
			DetalleCartera detalleCartera, EmpresasCartera empresasCartera,
			Cobradores cobradores, Double cobroAmortizacion,
			Double cobroInteres, Double cobroIva, Double cobroPena,
			Double cobroIvaPena, Date ultimoPago) {
		super();
		this.idOper = idOper;
		this.vwClientesProspecto = vwClientesProspecto;
		this.detalleCartera = detalleCartera;
		this.empresasCartera = empresasCartera;
		this.cobradores = cobradores;
		this.cobroAmortizacion = cobroAmortizacion;
		this.cobroInteres = cobroInteres;
		this.cobroIva = cobroIva;
		this.cobroPena = cobroPena;
		this.cobroIvaPena = cobroIvaPena;
		this.ultimoPago = ultimoPago;
	}
	/**
	 * 
	 */
	public SqlCobranzaResume() {
		super();
	}
}
