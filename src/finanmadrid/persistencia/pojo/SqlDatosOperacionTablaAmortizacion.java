package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlDatosOperacionTablaAmortizacion implements Serializable{

	private Long idOper;
	private Long numeroRecibo;   
	private Long idPenalizacion;
	private Long cobroAmortizacionIn;
	private Long cobroInteresIn;
	private Long cobroIvaIn;
	private Long cobroAmortizacionOut;
	private Long cobroInteresOut;
	private Long cobroIvaOut;
	private Long cobradoPenaIn;
	private Long cobradoIvaPenaIn;
	private Long cobroPenaOut;
	private Long cobroIvaPenaOut;
	private Long idDetCobro;
	
	public SqlDatosOperacionTablaAmortizacion(Long idOper, Long numeroRecibo,
			Long idPenalizacion, Long cobroAmortizacionIn, Long cobroInteresIn,
			Long cobroIvaIn, Long cobroAmortizacionOut, Long cobroInteresOut,
			Long cobroIvaOut, Long cobradoPenaIn, Long cobradoIvaPenaIn,
			Long cobroPenaOut, Long cobroIvaPenaOut, Long idDetCobro) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idPenalizacion = idPenalizacion;
		this.cobroAmortizacionIn = cobroAmortizacionIn;
		this.cobroInteresIn = cobroInteresIn;
		this.cobroIvaIn = cobroIvaIn;
		this.cobroAmortizacionOut = cobroAmortizacionOut;
		this.cobroInteresOut = cobroInteresOut;
		this.cobroIvaOut = cobroIvaOut;
		this.cobradoPenaIn = cobradoPenaIn;
		this.cobradoIvaPenaIn = cobradoIvaPenaIn;
		this.cobroPenaOut = cobroPenaOut;
		this.cobroIvaPenaOut = cobroIvaPenaOut;
		this.idDetCobro = idDetCobro;
	}
	
	public SqlDatosOperacionTablaAmortizacion(Long idOper) {
		super();
		this.idOper = idOper;
	}

	public SqlDatosOperacionTablaAmortizacion() {
	}
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	public Long getIdPenalizacion() {
		return idPenalizacion;
	}
	public void setIdPenalizacion(Long idPenalizacion) {
		this.idPenalizacion = idPenalizacion;
	}
	public Long getCobroAmortizacionIn() {
		return cobroAmortizacionIn;
	}
	public void setCobroAmortizacionIn(Long cobroAmortizacionIn) {
		this.cobroAmortizacionIn = cobroAmortizacionIn;
	}
	public Long getCobroInteresIn() {
		return cobroInteresIn;
	}
	public void setCobroInteresIn(Long cobroInteresIn) {
		this.cobroInteresIn = cobroInteresIn;
	}
	public Long getCobroIvaIn() {
		return cobroIvaIn;
	}
	public void setCobroIvaIn(Long cobroIvaIn) {
		this.cobroIvaIn = cobroIvaIn;
	}
	public Long getCobroAmortizacionOut() {
		return cobroAmortizacionOut;
	}
	public void setCobroAmortizacionOut(Long cobroAmortizacionOut) {
		this.cobroAmortizacionOut = cobroAmortizacionOut;
	}
	public Long getCobroInteresOut() {
		return cobroInteresOut;
	}
	public void setCobroInteresOut(Long cobroInteresOut) {
		this.cobroInteresOut = cobroInteresOut;
	}
	public Long getCobroIvaOut() {
		return cobroIvaOut;
	}
	public void setCobroIvaOut(Long cobroIvaOut) {
		this.cobroIvaOut = cobroIvaOut;
	}
	public Long getCobradoPenaIn() {
		return cobradoPenaIn;
	}
	public void setCobradoPenaIn(Long cobradoPenaIn) {
		this.cobradoPenaIn = cobradoPenaIn;
	}
	public Long getCobradoIvaPenaIn() {
		return cobradoIvaPenaIn;
	}
	public void setCobradoIvaPenaIn(Long cobradoIvaPenaIn) {
		this.cobradoIvaPenaIn = cobradoIvaPenaIn;
	}
	public Long getCobroPenaOut() {
		return cobroPenaOut;
	}
	public void setCobroPenaOut(Long cobroPenaOut) {
		this.cobroPenaOut = cobroPenaOut;
	}
	public Long getCobroIvaPenaOut() {
		return cobroIvaPenaOut;
	}
	public void setCobroIvaPenaOut(Long cobroIvaPenaOut) {
		this.cobroIvaPenaOut = cobroIvaPenaOut;
	}
	public Long getIdDetCobro() {
		return idDetCobro;
	}
	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}
	
}
