package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author RDIAZ	Nov/2013
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

public class SqlReporte443 implements Serializable {

	private static final long serialVersionUID = 8526284249019392553L;
	
	private Long idOper;
	private Long idPropietario;
	
	private String claveFormulario;   
	private Integer	numeroSecuencia;	
	private String identificadorAcreditado;   
	private String rfc;   
	private String nombreAcreditado;   
	private String identificadorCredito;   	     
	private String identCreditoCnbv;   
	private Integer idenAgrupacion;   	   
	private Integer numDispoCredito;        
	private String fechaDispoCredito;   	   
	private Integer	califAcreditadoMi;   
	private Integer	califAcreditadoMiPc;   
	private Integer	califAcreditadoMiPe;	
	private String califEquivalenteCnbv;   
	private String califEquivalenteCnbvPc;   
	private Integer califPorOperacionCnbv;	
	private Integer	situacionCredito;   
	private Integer saldoPrincipalInicioCredito;  
	private Double tasaIntBrutaPer;	
	private Integer montoCredDispuesto;    
	private Integer montoPagExig;          
	private Integer montoEfecPagado;         
	private Integer montoInteresPagado;    
	private Integer montoComisDeven;	
	private Integer numDiasVdos;   
	private Integer saldoPrincipalFinalPer;   
	private Integer responsTotalFinalPer;	
	private Integer tipoBajaCredito;   
	private Integer montoReconocidoQuebranto;   
	private Integer productoComercial;
	
	
	public SqlReporte443(){
		super();
	}
	
	public SqlReporte443(String claveFormulario, Integer numeroSecuencia, String identificadorAcreditado, String rfc, String nombreAcreditado, String identificadorCredito, String identCreditoCnbv,
			Integer idenAgrupacion, Integer numDispoCredito, String fechaDispoCredito, Integer califAcreditadoMi, Integer califAcreditadoMiPc, Integer califAcreditadoMiPe,
			String califEquivalenteCnbv, String califEquivalenteCnbvPc, Integer califPorOperacionCnbv, Integer situacionCredito, Integer saldoPrincipalInicioCredito, Double tasaIntBrutaPer,
			Integer montoCredDispuesto, Integer montoPagExig, Integer montoEfecPagado, Integer montoInteresPagado, Integer montoComisDeven, Integer numDiasVdos, Integer saldoPrincipalFinalPer,
			Integer responsTotalFinalPer, Integer tipoBajaCredito, Integer montoReconocidoQuebranto, Integer productoComercial) {
		super();
		this.claveFormulario = claveFormulario;
		this.numeroSecuencia = numeroSecuencia;
		this.identificadorAcreditado = identificadorAcreditado;
		this.rfc = rfc;
		this.nombreAcreditado = nombreAcreditado;
		this.identificadorCredito = identificadorCredito;
		this.identCreditoCnbv = identCreditoCnbv;
		this.idenAgrupacion = idenAgrupacion;
		this.numDispoCredito = numDispoCredito;
		this.fechaDispoCredito = fechaDispoCredito;
		this.califAcreditadoMi = califAcreditadoMi;
		this.califAcreditadoMiPc = califAcreditadoMiPc;
		this.califAcreditadoMiPe = califAcreditadoMiPe;
		this.califEquivalenteCnbv = califEquivalenteCnbv;
		this.califEquivalenteCnbvPc = califEquivalenteCnbvPc;
		this.califPorOperacionCnbv = califPorOperacionCnbv;
		this.situacionCredito = situacionCredito;
		this.saldoPrincipalInicioCredito = saldoPrincipalInicioCredito;
		this.tasaIntBrutaPer = tasaIntBrutaPer;
		this.montoCredDispuesto = montoCredDispuesto;
		this.montoPagExig = montoPagExig;
		this.montoEfecPagado = montoEfecPagado;
		this.montoInteresPagado = montoInteresPagado;
		this.montoComisDeven = montoComisDeven;
		this.numDiasVdos = numDiasVdos;
		this.saldoPrincipalFinalPer = saldoPrincipalFinalPer;
		this.responsTotalFinalPer = responsTotalFinalPer;
		this.tipoBajaCredito = tipoBajaCredito;
		this.montoReconocidoQuebranto = montoReconocidoQuebranto;
		this.productoComercial = productoComercial;
	}

	public String getClaveFormulario() {
		return claveFormulario;
	}

	public void setClaveFormulario(String claveFormulario) {
		this.claveFormulario = claveFormulario;
	}

	public Integer getNumeroSecuencia() {
		return numeroSecuencia;
	}

	public void setNumeroSecuencia(Integer numeroSecuencia) {
		this.numeroSecuencia = numeroSecuencia;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public String getIdentificadorAcreditado() {
		return identificadorAcreditado;
	}

	public void setIdentificadorAcreditado(String identificadorAcreditado) {
		this.identificadorAcreditado = identificadorAcreditado;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombreAcreditado() {
		return nombreAcreditado;
	}

	public void setNombreAcreditado(String nombreAcreditado) {
		this.nombreAcreditado = nombreAcreditado;
	}

	public String getIdentificadorCredito() {
		return identificadorCredito;
	}

	public void setIdentificadorCredito(String identificadorCredito) {
		this.identificadorCredito = identificadorCredito;
	}

	public String getIdentCreditoCnbv() {
		return identCreditoCnbv;
	}

	public void setIdentCreditoCnbv(String identCreditoCnbv) {
		this.identCreditoCnbv = identCreditoCnbv;
	}

	public Integer getIdenAgrupacion() {
		return idenAgrupacion;
	}

	public void setIdenAgrupacion(Integer idenAgrupacion) {
		this.idenAgrupacion = idenAgrupacion;
	}

	public Integer getNumDispoCredito() {
		return numDispoCredito;
	}

	public void setNumDispoCredito(Integer numDispoCredito) {
		this.numDispoCredito = numDispoCredito;
	}

	public String getFechaDispoCredito() {
		return fechaDispoCredito;
	}

	public void setFechaDispoCredito(String fechaDispoCredito) {
		this.fechaDispoCredito = fechaDispoCredito;
	}

	public Integer getCalifAcreditadoMi() {
		return califAcreditadoMi;
	}

	public void setCalifAcreditadoMi(Integer califAcreditadoMi) {
		this.califAcreditadoMi = califAcreditadoMi;
	}

	public Integer getCalifAcreditadoMiPc() {
		return califAcreditadoMiPc;
	}

	public void setCalifAcreditadoMiPc(Integer califAcreditadoMiPc) {
		this.califAcreditadoMiPc = califAcreditadoMiPc;
	}

	public Integer getCalifAcreditadoMiPe() {
		return califAcreditadoMiPe;
	}

	public void setCalifAcreditadoMiPe(Integer califAcreditadoMiPe) {
		this.califAcreditadoMiPe = califAcreditadoMiPe;
	}

	public String getCalifEquivalenteCnbv() {
		return califEquivalenteCnbv;
	}

	public void setCalifEquivalenteCnbv(String califEquivalenteCnbv) {
		this.califEquivalenteCnbv = califEquivalenteCnbv;
	}

	public String getCalifEquivalenteCnbvPc() {
		return califEquivalenteCnbvPc;
	}

	public void setCalifEquivalenteCnbvPc(String califEquivalenteCnbvPc) {
		this.califEquivalenteCnbvPc = califEquivalenteCnbvPc;
	}

	public Integer getCalifPorOperacionCnbv() {
		return califPorOperacionCnbv;
	}

	public void setCalifPorOperacionCnbv(Integer califPorOperacionCnbv) {
		this.califPorOperacionCnbv = califPorOperacionCnbv;
	}

	public Integer getSituacionCredito() {
		return situacionCredito;
	}

	public void setSituacionCredito(Integer situacionCredito) {
		this.situacionCredito = situacionCredito;
	}

	public Integer getSaldoPrincipalInicioCredito() {
		return saldoPrincipalInicioCredito;
	}

	public void setSaldoPrincipalInicioCredito(Integer saldoPrincipalInicioCredito) {
		this.saldoPrincipalInicioCredito = saldoPrincipalInicioCredito;
	}

	public Double getTasaIntBrutaPer() {
		return tasaIntBrutaPer;
	}

	public void setTasaIntBrutaPer(Double tasaIntBrutaPer) {
		this.tasaIntBrutaPer = tasaIntBrutaPer;
	}

	public Integer getMontoCredDispuesto() {
		return montoCredDispuesto;
	}

	public void setMontoCredDispuesto(Integer montoCredDispuesto) {
		this.montoCredDispuesto = montoCredDispuesto;
	}

	public Integer getMontoPagExig() {
		return montoPagExig;
	}

	public void setMontoPagExig(Integer montoPagExig) {
		this.montoPagExig = montoPagExig;
	}

	public Integer getMontoEfecPagado() {
		return montoEfecPagado;
	}

	public void setMontoEfecPagado(Integer montoEfecPagado) {
		this.montoEfecPagado = montoEfecPagado;
	}

	public Integer getMontoInteresPagado() {
		return montoInteresPagado;
	}

	public void setMontoInteresPagado(Integer montoInteresPagado) {
		this.montoInteresPagado = montoInteresPagado;
	}

	public Integer getMontoComisDeven() {
		return montoComisDeven;
	}

	public void setMontoComisDeven(Integer montoComisDeven) {
		this.montoComisDeven = montoComisDeven;
	}

	public Integer getNumDiasVdos() {
		return numDiasVdos;
	}

	public void setNumDiasVdos(Integer numDiasVdos) {
		this.numDiasVdos = numDiasVdos;
	}

	public Integer getSaldoPrincipalFinalPer() {
		return saldoPrincipalFinalPer;
	}

	public void setSaldoPrincipalFinalPer(Integer saldoPrincipalFinalPer) {
		this.saldoPrincipalFinalPer = saldoPrincipalFinalPer;
	}

	public Integer getResponsTotalFinalPer() {
		return responsTotalFinalPer;
	}

	public void setResponsTotalFinalPer(Integer responsTotalFinalPer) {
		this.responsTotalFinalPer = responsTotalFinalPer;
	}

	public Integer getTipoBajaCredito() {
		return tipoBajaCredito;
	}

	public void setTipoBajaCredito(Integer tipoBajaCredito) {
		this.tipoBajaCredito = tipoBajaCredito;
	}

	public Integer getMontoReconocidoQuebranto() {
		return montoReconocidoQuebranto;
	}

	public void setMontoReconocidoQuebranto(Integer montoReconocidoQuebranto) {
		this.montoReconocidoQuebranto = montoReconocidoQuebranto;
	}

	public Integer getProductoComercial() {
		return productoComercial;
	}

	public void setProductoComercial(Integer productoComercial) {
		this.productoComercial = productoComercial;
	}
	
}

