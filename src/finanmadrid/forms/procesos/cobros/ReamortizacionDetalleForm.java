package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.procesos.ProcesosSiafaForm;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;

public class ReamortizacionDetalleForm extends ProcesosSiafaForm{	
	private static final long serialVersionUID = 1L;
	private String mensajeExitoProceso;
	
	private String polizaAutoActual;

	private String cliente;
	private String contrato;
	private String propietario;
	
	private String txtContrato;
	private String txtRecibo;
	private String txtFechaAplicacion;

	private String txtPoliza;
	private String tipoPoliza;
	private String txtPrimaNeta;
	private String txtDerecho;
	private String txtIva;
	private String txtMontoPrima;
	private String txtAseguradora;
	private String txtFechaInicial;
	private String txtFechaFinal;
	private String txtArchivo;
	private String txtMensAnt;
	private String txtMensAct;
	private String txtPlazoAnt;
	private String txtPlazoAct;
	private String txtIdPolizaSeguros;
	private String txtIdCatEstatusPoliza;
	private String txtIdBit;
	
	private String txtIdOper;
	private String txtNumeroReciboRel;
	private String txtIdPolizaSegurosRel;
	
	private List<Amortizaciones> tablaAmortizacionActualList;
	private List<Amortizaciones> tablaAmortizacionSimulacionList;
	private List<FmatfTBitAmortizaModifica> tablaBitacoraList;
	private List<FmatfTBitAmortizaModifica> tablaPolizaSeguroList;
	private List<FmatfTRelAmortizaSeguro> tablaRelReciboSeguroList;
	
	private String mensajeReciboIncremento;
	private String mensajeExistenPagosAReversar;
	private String mensajeIluminarReciboPivote;
	private String mensajeNORecibosAreversar;
	
	private Long idProsOper;
	private String subOp;
	private String op;
	
	private FormFile archivoRenovaciones;
	
	public String getMensajeNORecibosAreversar() {
		return mensajeNORecibosAreversar;
	}
	public void setMensajeNORecibosAreversar(String mensajeNORecibosAreversar) {
		this.mensajeNORecibosAreversar = mensajeNORecibosAreversar;
	}
	public String getMensajeIluminarReciboPivote() {
		return mensajeIluminarReciboPivote;
	}
	public void setMensajeIluminarReciboPivote(String mensajeIluminarReciboPivote) {
		this.mensajeIluminarReciboPivote = mensajeIluminarReciboPivote;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getTxtRecibo() {
		return txtRecibo;
	}
	public void setTxtRecibo(String txtRecibo) {
		this.txtRecibo = txtRecibo;
	}
	public String getTxtFechaAplicacion() {
		return txtFechaAplicacion;
	}
	public void setTxtFechaAplicacion(String txtFechaAplicacion) {
		this.txtFechaAplicacion = txtFechaAplicacion;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getSubOp() {
		return subOp;
	}
	public void setSubOp(String subOp) {
		this.subOp = subOp;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getPolizaAutoActual() {
		return polizaAutoActual;
	}
	public void setPolizaAutoActual(String polizaAutoActual) {
		this.polizaAutoActual = polizaAutoActual;
	}
	
	public String getTxtPoliza() {
		return txtPoliza;
	}
	public void setTxtPoliza(String txtPoliza) {
		this.txtPoliza = txtPoliza;
	}
	public String getTipoPoliza() {
		return tipoPoliza;
	}
	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}
	public String getTxtDerecho() {
		return txtDerecho;
	}
	public void setTxtDerecho(String txtDerecho) {
		this.txtDerecho = txtDerecho;
	}
	public String getTxtIva() {
		return txtIva;
	}
	public void setTxtIva(String txtIva) {
		this.txtIva = txtIva;
	}
	public String getTxtPrimaNeta() {
		return txtPrimaNeta;
	}
	public void setTxtPrimaNeta(String txtPrimaNeta) {
		this.txtPrimaNeta = txtPrimaNeta;
	}
	public String getTxtMontoPrima() {
		return txtMontoPrima;
	}
	public void setTxtMontoPrima(String txtMontoPrima) {
		this.txtMontoPrima = txtMontoPrima;
	}
	public String getTxtAseguradora() {
		return txtAseguradora;
	}
	public void setTxtAseguradora(String txtAseguradora) {
		this.txtAseguradora = txtAseguradora;
	}
	public String getTxtFechaInicial() {
		return txtFechaInicial;
	}
	public void setTxtFechaInicial(String txtFechaInicial) {
		this.txtFechaInicial = txtFechaInicial;
	}
	public String getTxtFechaFinal() {
		return txtFechaFinal;
	}
	public void setTxtFechaFinal(String txtFechaFinal) {
		this.txtFechaFinal = txtFechaFinal;
	}
	public String getTxtArchivo() {
		return txtArchivo;
	}
	public void setTxtArchivo(String txtArchivo) {
		this.txtArchivo = txtArchivo;
	}
	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}
	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}
	public List<Amortizaciones> getTablaAmortizacionActualList() {
		if(tablaAmortizacionActualList == null){
			tablaAmortizacionActualList = new ArrayList<Amortizaciones>();
		} 
		return tablaAmortizacionActualList;
	}
	public void setTablaAmortizacionActualList(
			List<Amortizaciones> tablaAmortizacionActualList) {
		this.tablaAmortizacionActualList = tablaAmortizacionActualList;
	}
	public List<Amortizaciones> getTablaAmortizacionSimulacionList() {
		if(tablaAmortizacionSimulacionList == null){
			tablaAmortizacionSimulacionList = new ArrayList<Amortizaciones>();
		} 
		return tablaAmortizacionSimulacionList;
		
	}
	public void setTablaAmortizacionSimulacionList(
			List<Amortizaciones> tablaAmortizacionSimulacionList) {
		this.tablaAmortizacionSimulacionList = tablaAmortizacionSimulacionList;
	}
	public List<FmatfTBitAmortizaModifica> getTablaBitacoraList() {
		return tablaBitacoraList;
	}
	
	public void setTablaBitacoraList(
			List<FmatfTBitAmortizaModifica> tablaBitacoraList) {
		this.tablaBitacoraList = tablaBitacoraList;
	}
	
	public List<FmatfTBitAmortizaModifica> getTablaPolizaSeguroList() {
		return tablaPolizaSeguroList;
	}
	
	public void setTablaPolizaSeguroList(
			List<FmatfTBitAmortizaModifica> tablaPolizaSeguroList) {
		this.tablaPolizaSeguroList = tablaPolizaSeguroList;
	}
	
	public List<FmatfTRelAmortizaSeguro> getTablaRelReciboSeguroList() {
		return tablaRelReciboSeguroList;
	}
	public void setTablaRelReciboSeguroList(
			List<FmatfTRelAmortizaSeguro> tablaRelReciboSeguroList) {
		this.tablaRelReciboSeguroList = tablaRelReciboSeguroList;
	}
	public String getMensajeReciboIncremento() {
		return mensajeReciboIncremento;
	}
	public void setMensajeReciboIncremento(String mensajeReciboIncremento) {
		this.mensajeReciboIncremento = mensajeReciboIncremento;
	}
	public String getMensajeExistenPagosAReversar() {
		return mensajeExistenPagosAReversar;
	}
	public void setMensajeExistenPagosAReversar(String mensajeExistenPagosAReversar) {
		this.mensajeExistenPagosAReversar = mensajeExistenPagosAReversar;
	}
	
	public FormFile getArchivoRenovaciones() {
		return archivoRenovaciones;
	}

	public void setArchivoRenovaciones(FormFile archivoRenovaciones) {
		this.archivoRenovaciones = archivoRenovaciones;
	}
	public String getTxtMensAnt() {
		return txtMensAnt;
	}
	public void setTxtMensAnt(String txtMensAnt) {
		this.txtMensAnt = txtMensAnt;
	}
	public String getTxtMensAct() {
		return txtMensAct;
	}
	public void setTxtMensAct(String txtMensAct) {
		this.txtMensAct = txtMensAct;
	}
	public String getTxtPlazoAnt() {
		return txtPlazoAnt;
	}
	public void setTxtPlazoAnt(String txtPlazoAnt) {
		this.txtPlazoAnt = txtPlazoAnt;
	}
	public String getTxtPlazoAct() {
		return txtPlazoAct;
	}
	public void setTxtPlazoAct(String txtPlazoAct) {
		this.txtPlazoAct = txtPlazoAct;
	}
	public String getTxtIdPolizaSeguros() {
		return txtIdPolizaSeguros;
	}
	public void setTxtIdPolizaSeguros(String txtIdPolizaSeguros) {
		this.txtIdPolizaSeguros = txtIdPolizaSeguros;
	}
	public String getTxtIdCatEstatusPoliza() {
		return txtIdCatEstatusPoliza;
	}
	public void setTxtIdCatEstatusPoliza(String txtIdCatEstatusPoliza) {
		this.txtIdCatEstatusPoliza = txtIdCatEstatusPoliza;
	}
	public String getTxtIdOper() {
		return txtIdOper;
	}
	public void setTxtIdOper(String txtIdOper) {
		this.txtIdOper = txtIdOper;
	}
	public String getTxtNumeroReciboRel() {
		return txtNumeroReciboRel;
	}
	public void setTxtNumeroReciboRel(String txtNumeroReciboRel) {
		this.txtNumeroReciboRel = txtNumeroReciboRel;
	}
	public String getTxtIdPolizaSegurosRel() {
		return txtIdPolizaSegurosRel;
	}
	public void setTxtIdPolizaSegurosRel(String txtIdPolizaSegurosRel) {
		this.txtIdPolizaSegurosRel = txtIdPolizaSegurosRel;
	}
	public String getTxtIdBit() {
		return txtIdBit;
	}
	public void setTxtIdBit(String txtIdBit) {
		this.txtIdBit = txtIdBit;
	}
	
}
