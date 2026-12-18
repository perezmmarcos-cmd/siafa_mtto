package finanmadrid.beans.amortizador;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.dominio.seguros.ConstantesSeguros;

public class AmortizadorBean extends ValidatorForm implements ValueObject, Aplazable{
	private static final long serialVersionUID = 1L;
	/*
	 mens 			R mensualidad 
	 monFinan 		E monto financiado
	 interes 		i tasa + iva
	 pagAnual (12)	m cobros al año
	 plazo 			p plazo
	*/
	private double mens = 0.0;
	private double mensExt = 0.0;
	private double monFinan = 0.0;
	private double interes = 0.0;
	private double tasa = 0.0;
	private double iva = 0.0;
	private int pagAnual = 12;
	private int plazo = 0;
	private double varia = 0.0;
	private List<PagoBean> pagos = null;
	
	
	private Double importePrincipal;
	private Double importeSeguroVidaDoceMeses;
	private Double importeSeguroAutoDoceMeses;
	private Double importeSeguroVidaResiduoMeses;
	private Double importeSeguroAutoResiduoMeses;
	private Double importeSeguroExternoDoceMeses;
	private String tipoPoliza;
	private Double mensualidadSeguroVidaDoceMeses;
	private Double mensualidadSeguroAutoDoceMeses;
	private Double mensualidadSeguroVidaResiduoMeses;
	private Double mensualidadSeguroAutoResiduoMeses;
	private List<PagoBean> pagosVidaDoceMeses;
	private List<PagoBean> pagosVidaResiduoMeses;
	private List<PagoBean> pagosAutoDoceMeses;
	private List<PagoBean> pagosAutoResiduoMeses;
	private List<PagoBean> pagosAutoDoceMesesSubsecuente;
	private List<PagoBean> pagosAutoResiduoMesesSubsecuente;
	private long plazoTablaResiduo = 0;

	private Double importeSeguroAutoDoceMesesSubsecuente;
	//private Double importeSeguroAutoResiduoMesesSubsecuente;
	private Double mensualidadSeguroAutoDoceMesesSubsecuente;
	//private Double mensualidadSeguroAutoResiduoMesesSubsecuente;
	
	private boolean seguroGratisActivo;
	private boolean seguroExternoActivo;
	private boolean seguroContadoActivo;
	private boolean seguroExternoContadoActivo;
	
	private Long idProsOper;
	
	
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Double getImporteSeguroExternoDoceMeses() {
		if(importeSeguroExternoDoceMeses == null) {
			importeSeguroExternoDoceMeses = 0.0;
		}
		return importeSeguroExternoDoceMeses;
	}
	public void setImporteSeguroExternoDoceMeses(Double importeSeguroExternoDoceMeses) {
		this.importeSeguroExternoDoceMeses = importeSeguroExternoDoceMeses;
	}
	public boolean isSeguroExternoContadoActivo() {
		return seguroExternoContadoActivo;
	}
	public void setSeguroExternoContadoActivo(boolean seguroExternoContadoActivo) {
		this.seguroExternoContadoActivo = seguroExternoContadoActivo;
	}
	public Double getImporteSeguroAutoDoceMesesSubsecuente() {
		if(importeSeguroAutoDoceMesesSubsecuente ==null) {
			importeSeguroAutoDoceMesesSubsecuente = 0.0;
		}
		return importeSeguroAutoDoceMesesSubsecuente;
	}
	public void setImporteSeguroAutoDoceMesesSubsecuente(Double importeSeguroAutoDoceMesesSubsecuente) {
		this.importeSeguroAutoDoceMesesSubsecuente = importeSeguroAutoDoceMesesSubsecuente;
	}
//	public Double getImporteSeguroAutoResiduoMesesSubsecuente() {
//		return importeSeguroAutoResiduoMesesSubsecuente;
//	}
//	public void setImporteSeguroAutoResiduoMesesSubsecuente(Double importeSeguroAutoResiduoMesesSubsecuente) {
//		this.importeSeguroAutoResiduoMesesSubsecuente = importeSeguroAutoResiduoMesesSubsecuente;
//	}
	public Double getMensualidadSeguroAutoDoceMesesSubsecuente() {
		return mensualidadSeguroAutoDoceMesesSubsecuente;
	}
	public void setMensualidadSeguroAutoDoceMesesSubsecuente(Double mensualidadSeguroAutoDoceMesesSubsecuente) {
		this.mensualidadSeguroAutoDoceMesesSubsecuente = mensualidadSeguroAutoDoceMesesSubsecuente;
	}
//	public Double getMensualidadSeguroAutoResiduoMesesSubsecuente() {
//		return mensualidadSeguroAutoResiduoMesesSubsecuente;
//	}
//	public void setMensualidadSeguroAutoResiduoMesesSubsecuente(Double mensualidadSeguroAutoResiduoMesesSubsecuente) {
//		this.mensualidadSeguroAutoResiduoMesesSubsecuente = mensualidadSeguroAutoResiduoMesesSubsecuente;
//	}
	public boolean isSeguroContadoActivo() {
		return seguroContadoActivo;
	}
	public void setSeguroContadoActivo(boolean seguroContadoActivo) {
		this.seguroContadoActivo = seguroContadoActivo;
	}
	public long getPlazoTablaResiduo() {
		return plazoTablaResiduo;
	}
	public void setPlazoTablaResiduo(long plazoTablaResiduo) {
		this.plazoTablaResiduo = plazoTablaResiduo;
	}
	public Double getMensualidadSeguroVidaResiduoMeses() {
		return mensualidadSeguroVidaResiduoMeses;
	}
	public void setMensualidadSeguroVidaResiduoMeses(
			Double mensualidadSeguroVidaResiduoMeses) {
		this.mensualidadSeguroVidaResiduoMeses = mensualidadSeguroVidaResiduoMeses;
	}
	public Double getMensualidadSeguroAutoResiduoMeses() {
		return mensualidadSeguroAutoResiduoMeses;
	}
	public void setMensualidadSeguroAutoResiduoMeses(
			Double mensualidadSeguroAutoResiduoMeses) {
		this.mensualidadSeguroAutoResiduoMeses = mensualidadSeguroAutoResiduoMeses;
	}
	public Double getImporteSeguroVidaDoceMeses() {
		return importeSeguroVidaDoceMeses;
	}
	public void setImporteSeguroVidaDoceMeses(Double importeSeguroVidaDoceMeses) {
		this.importeSeguroVidaDoceMeses = importeSeguroVidaDoceMeses;
	}
	public Double getImporteSeguroAutoDoceMeses() {
		return importeSeguroAutoDoceMeses;
	}
	public void setImporteSeguroAutoDoceMeses(Double importeSeguroAutoDoceMeses) {
		this.importeSeguroAutoDoceMeses = importeSeguroAutoDoceMeses;
	}
	public Double getImporteSeguroVidaResiduoMeses() {
		return importeSeguroVidaResiduoMeses;
	}
	public void setImporteSeguroVidaResiduoMeses(
			Double importeSeguroVidaResiduoMeses) {
		this.importeSeguroVidaResiduoMeses = importeSeguroVidaResiduoMeses;
	}
	public Double getImporteSeguroAutoResiduoMeses() {
		return importeSeguroAutoResiduoMeses;
	}
	public void setImporteSeguroAutoResiduoMeses(
			Double importeSeguroAutoResiduoMeses) {
		this.importeSeguroAutoResiduoMeses = importeSeguroAutoResiduoMeses;
	}
	public Double getMensualidadSeguroVidaDoceMeses() {
		return mensualidadSeguroVidaDoceMeses;
	}
	public void setMensualidadSeguroVidaDoceMeses(
			Double mensualidadSeguroVidaDoceMeses) {
		this.mensualidadSeguroVidaDoceMeses = mensualidadSeguroVidaDoceMeses;
	}
	public Double getMensualidadSeguroAutoDoceMeses() {
		return mensualidadSeguroAutoDoceMeses;
	}
	public void setMensualidadSeguroAutoDoceMeses(
			Double mensualidadSeguroAutoDoceMeses) {
		this.mensualidadSeguroAutoDoceMeses = mensualidadSeguroAutoDoceMeses;
	}
	
	public String getTipoPoliza() {
		return tipoPoliza;
	}
	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}
	public AmortizadorBean(){
		pagos = new ArrayList<PagoBean>();
		pagosVidaDoceMeses = new ArrayList<PagoBean>();
		pagosVidaResiduoMeses = new ArrayList<PagoBean>();
		pagosAutoDoceMeses = new ArrayList<PagoBean>();
		pagosAutoResiduoMeses = new ArrayList<PagoBean>();
		pagosAutoDoceMesesSubsecuente = new ArrayList<PagoBean>();
		pagosAutoResiduoMesesSubsecuente = new ArrayList<PagoBean>();
		
		
	}
//	public AmortizadorBean(double monFinan, double tasa, double iva, int pagAnual, int plazo)
//	{
//		this.monFinan = monFinan;
//		this.interes = tasa + iva;
//		this.tasa = tasa;
//		this.iva = iva;
//		this.pagAnual = pagAnual;
//		this.plazo = plazo;
//		
//		pagos = new ArrayList<PagoBean>();
//		for(int i=0; i < plazo; i++)
//		{
//			PagoBean pago = new PagoBean();
//			pagos.add(pago);
//		}
//	}

	
	
	public double getInteres() {
		return interes;
	}
	public void setInteres(double interes) {
		this.interes = interes;
	}
	public double getIva() {
		return iva;
	}
	public void setIva(double iva) {
		this.iva = iva;
	}
	public double getMonFinan() {
		return monFinan;
	}
	public void setMonFinan(double monFinan) {
		this.monFinan = monFinan;
	}
	public int getPagAnual() {
		return pagAnual;
	}
	public void setPagAnual(int pagAnual) {
		this.pagAnual = pagAnual;
	}
	public int getPlazo() {
		return plazo;
	}
	public void setPlazo(int plazo) {
		this.plazo = plazo;		
		for(int i=pagos.size(); i < plazo; i++)
		{
			PagoBean pago = new PagoBean();
			pagos.add(pago);
		}
		for(int i=pagosVidaDoceMeses.size(); i < ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue(); i++)
		{
			PagoBean pago = new PagoBean();
			pagosVidaDoceMeses.add(pago);
		}
		for(int i=pagosVidaResiduoMeses.size(); i < (int)plazoTablaResiduo; i++)
		{
			PagoBean pago = new PagoBean();
			pagosVidaResiduoMeses.add(pago);
		}
		for(int i=pagosAutoDoceMeses.size(); i < ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue(); i++)
		{
			PagoBean pago = new PagoBean();
			pagosAutoDoceMeses.add(pago);
		}
		for(int i=pagosAutoResiduoMeses.size(); i < (int)plazoTablaResiduo; i++)
		{
			PagoBean pago = new PagoBean();
			pagosAutoResiduoMeses.add(pago);
		}
		for(int i=pagosAutoDoceMesesSubsecuente.size(); i < ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue(); i++)
		{
			PagoBean pago = new PagoBean();
			pagosAutoDoceMesesSubsecuente.add(pago);
		}
		for(int i=pagosAutoResiduoMesesSubsecuente.size(); i < (int)plazoTablaResiduo; i++)
		{
			PagoBean pago = new PagoBean();
			pagosAutoResiduoMesesSubsecuente.add(pago);
		}
		
		
	}
	public double getTasa() {
		return tasa;
	}
	public void setTasa(double tasa) {
		this.tasa = tasa;
	}

		public double getMens() {
		return mens;
	}
	public void setMens(double mens) {
		this.mens = mens;
	}
	public double getVaria() {
		return varia;
	}
	public void setVaria(double varia) {
		this.varia = varia;
	}
	public double getMensExt() {
		return mensExt;
	}
	public void setMensExt(double mensExt) {
		this.mensExt = mensExt;
	}
	public List<PagoBean> getPagos() {
		return pagos;
	}
	public void setPagos(List<PagoBean> pagos) {
		this.pagos = pagos;
	}
	public List<PagoBean> getPagosVidaDoceMeses() {
		if(pagosVidaDoceMeses==null){
			pagosVidaDoceMeses = new ArrayList<PagoBean>();
		}
		return pagosVidaDoceMeses;
	}
	public void setPagosVidaDoceMeses(List<PagoBean> pagosVidaDoceMeses) {
		this.pagosVidaDoceMeses = pagosVidaDoceMeses;
	}
	public List<PagoBean> getPagosVidaResiduoMeses() {
		if(pagosVidaResiduoMeses==null){
			pagosVidaResiduoMeses = new ArrayList<PagoBean>();
		}
		return pagosVidaResiduoMeses;
	}
	public void setPagosVidaResiduoMeses(List<PagoBean> pagosVidaResiduoMeses) {
		this.pagosVidaResiduoMeses = pagosVidaResiduoMeses;
	}
	public List<PagoBean> getPagosAutoDoceMeses() {
		if(pagosAutoDoceMeses == null){
			pagosAutoDoceMeses = new ArrayList<PagoBean>();
		}
		return pagosAutoDoceMeses;
	}
	public void setPagosAutoDoceMeses(List<PagoBean> pagosAutoDoceMeses) {
		this.pagosAutoDoceMeses = pagosAutoDoceMeses;
	}
	public List<PagoBean> getPagosAutoResiduoMeses() {
		if(pagosAutoResiduoMeses == null){
			pagosAutoResiduoMeses = new ArrayList<PagoBean>();
		}
		return pagosAutoResiduoMeses;
	}
	public void setPagosAutoResiduoMeses(List<PagoBean> pagosAutoResiduoMeses) {
		this.pagosAutoResiduoMeses = pagosAutoResiduoMeses;
	}
	public boolean isSeguroGratisActivo() {
		return seguroGratisActivo;
	}
	public void setSeguroGratisActivo(boolean seguroGratisActivo) {
		this.seguroGratisActivo = seguroGratisActivo;
	}
	public boolean isSeguroExternoActivo() {
		return seguroExternoActivo;
	}
	public void setSeguroExternoActivo(boolean seguroExternoActivo) {
		this.seguroExternoActivo = seguroExternoActivo;
	}
	public List<PagoBean> getPagosAutoDoceMesesSubsecuente() {
		if(pagosAutoDoceMesesSubsecuente == null){
			pagosAutoDoceMesesSubsecuente = new ArrayList<PagoBean>();
		}
		return pagosAutoDoceMesesSubsecuente;
	}
	public void setPagosAutoDoceMesesSubsecuente(List<PagoBean> pagosAutoDoceMesesSubsecuente) {
		this.pagosAutoDoceMesesSubsecuente = pagosAutoDoceMesesSubsecuente;
	}
	public List<PagoBean> getPagosAutoResiduoMesesSubsecuente() {
		if(pagosAutoResiduoMesesSubsecuente == null){
			pagosAutoResiduoMesesSubsecuente = new ArrayList<PagoBean>();
		}
		return pagosAutoResiduoMesesSubsecuente;
	}
	public void setPagosAutoResiduoMesesSubsecuente(List<PagoBean> pagosAutoResiduoMesesSubsecuente) {
		this.pagosAutoResiduoMesesSubsecuente = pagosAutoResiduoMesesSubsecuente;
	}
	public Double getImportePrincipal() {
		return importePrincipal;
	}
	public void setImportePrincipal(Double importePrincipal) {
		this.importePrincipal = importePrincipal;
	}
	
	
}
