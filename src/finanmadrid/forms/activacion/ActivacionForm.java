package finanmadrid.forms.activacion;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.beans.activacion.DocumentPdfBean;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.procesos.conta.ActivaContaBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.VwActivacionPago;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public class ActivacionForm extends BaseForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	
	private String idOper = "";
	private String txtFecIni = "";
	private String txtFecFin = "";
	private String txtNombre = "";
	private String txtPaterno = "";
	private String txtMaterno = "";
	private String txtContrato = "";
	private String txtSerie = "";
	private String txtMotor = "";
	private String txtPlaca = "";
	private String opera = "";
	private String idProsOper = "";
	private String fecFirma = "";
	private String fecActiva = "";
	private String seguroAuto = "";
	private String seguroVida = "";
	private String proveedor = "";
	private String proveedorSeguro = "";
	private String pagoProveedor = "";
	private String pagoLocalizador = "";
	private String polizaSeguro;
	private String tipoSeguro = "";
	private String txtFactura = "";
	private String fechaVigenciaPoliza;
	private Long   comboAseguradoras;		
	
	private ActivaContaBean conta;
	private FormFile pago = null;
	private OperacionBean oper = null;
	private List<DocumentPdfBean> pdf = new ArrayList<DocumentPdfBean>();
	private List<VwMenuActiva> lisOperaActBean = new ArrayList<VwMenuActiva>();
	private List<VwActivacionPago> lstPagoPend = null;
	private List<ClaveDescripcion> listaAseguradoras;
	
	private Long   idTipoBroker; 
	private Long   solicitud;
	private Long   idCotizacion;
	private String polizaAuto;
	private String polizaVida;
	private String permiteEmisionMultiple;
	private String urlEmisionPolizaVida;
	private String urlEmisionPolizaAuto;
	private String nombreAseguradoraTxt;
	private Long   tpPersona;
	
	private String nciRepuve;
	
	
	private String nombrePdfPago;
	private String pathPdfPago;
	
	private String mensajeNoActivarXPeriodoConta;
	private String mensajeGuardadoArchivo;
	
	private String mensajeCandadosApertura;
	private String mensajeValidaSeguroExterno;
	
	
	private Long comboOrigenExterno;
	private Long comboBrokerExterno;
	private List<ClaveDescripcion> listaBrokerExterno;
	private List<ClaveDescripcion> listaOrigenExterno;
	
	private Double primaNetaExterno;
	private Double ivaPrimaExterno;
	private Double derechoPolExterno;
	private String txtCombinacionValidaPrimaNeta;
	
	
	public String getMensajeValidaSeguroExterno() {
		return mensajeValidaSeguroExterno;
	}
	public void setMensajeValidaSeguroExterno(String mensajeValidaSeguroExterno) {
		this.mensajeValidaSeguroExterno = mensajeValidaSeguroExterno;
	}
	public String getMensajeCandadosApertura() {
		return mensajeCandadosApertura;
	}
	public void setMensajeCandadosApertura(String mensajeCandadosApertura) {
		this.mensajeCandadosApertura = mensajeCandadosApertura;
	}
	public Long getComboOrigenExterno() {
		return comboOrigenExterno;
	}
	public void setComboOrigenExterno(Long comboOrigenExterno) {
		this.comboOrigenExterno = comboOrigenExterno;
	}
	public Long getComboBrokerExterno() {
		return comboBrokerExterno;
	}
	public void setComboBrokerExterno(Long comboBrokerExterno) {
		this.comboBrokerExterno = comboBrokerExterno;
	}
	public List<ClaveDescripcion> getListaBrokerExterno() {
		return listaBrokerExterno;
	}
	public void setListaBrokerExterno(List<ClaveDescripcion> listaBrokerExterno) {
		this.listaBrokerExterno = listaBrokerExterno;
	}
	public List<ClaveDescripcion> getListaOrigenExterno() {
		return listaOrigenExterno;
	}
	public void setListaOrigenExterno(List<ClaveDescripcion> listaOrigenExterno) {
		this.listaOrigenExterno = listaOrigenExterno;
	}
	public String getMensajeGuardadoArchivo() {
		return mensajeGuardadoArchivo;
	}
	public void setMensajeGuardadoArchivo(String mensajeGuardadoArchivo) {
		this.mensajeGuardadoArchivo = mensajeGuardadoArchivo;
	}
	public String getMensajeNoActivarXPeriodoConta() {
		return mensajeNoActivarXPeriodoConta;
	}
	public void setMensajeNoActivarXPeriodoConta(
			String mensajeNoActivarXPeriodoConta) {
		this.mensajeNoActivarXPeriodoConta = mensajeNoActivarXPeriodoConta;
	}
	public Long getTpPersona() {
		return tpPersona;
	}
	public void setTpPersona(Long tpPersona) {
		this.tpPersona = tpPersona;
	}
	public String getNombreAseguradoraTxt() {
		return nombreAseguradoraTxt;
	}
	public void setNombreAseguradoraTxt(String nombreAseguradoraTxt) {
		this.nombreAseguradoraTxt = nombreAseguradoraTxt;
	}
	public String getPolizaAuto() {
		return polizaAuto;
	}
	public void setPolizaAuto(String polizaAuto) {
		this.polizaAuto = polizaAuto;
	}
	public String getUrlEmisionPolizaVida() {
		return urlEmisionPolizaVida;
	}
	public void setUrlEmisionPolizaVida(String urlEmisionPolizaVida) {
		this.urlEmisionPolizaVida = urlEmisionPolizaVida;
	}
	public String getUrlEmisionPolizaAuto() {
		return urlEmisionPolizaAuto;
	}
	public void setUrlEmisionPolizaAuto(String urlEmisionPolizaAuto) {
		this.urlEmisionPolizaAuto = urlEmisionPolizaAuto;
	}
	public String getPermiteEmisionMultiple() {
		return permiteEmisionMultiple;
	}
	public void setPermiteEmisionMultiple(String permiteEmisionMultiple) {
		this.permiteEmisionMultiple = permiteEmisionMultiple;
	}
	public String getPolizaVida() {
		return polizaVida;
	}
	public void setPolizaVida(String polizaVida) {
		this.polizaVida = polizaVida;
	}
	public Long getIdCotizacion() {
		return idCotizacion;
	}
	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}
	public Long getSolicitud() {
		return solicitud;
	}
	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}
	public Long getIdTipoBroker() {
		return idTipoBroker;
	}
	public void setIdTipoBroker(Long idTipoBroker) {
		this.idTipoBroker = idTipoBroker;
	}
	public Long getComboAseguradoras() {
		return comboAseguradoras;
	}
	public void setComboAseguradoras(Long comboAseguradoras) {
		this.comboAseguradoras = comboAseguradoras;
	}
	public List<ClaveDescripcion> getListaAseguradoras() {
		return listaAseguradoras;
	}
	public void setListaAseguradoras(List<ClaveDescripcion> listaAseguradoras) {
		this.listaAseguradoras = listaAseguradoras;
	}
	public String getFechaVigenciaPoliza() {
		return fechaVigenciaPoliza;
	}
	public void setFechaVigenciaPoliza(String fechaVigenciaPoliza) {
		this.fechaVigenciaPoliza = fechaVigenciaPoliza;
	}
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
	
	public List<VwActivacionPago> getLstPagoPend() {
		return lstPagoPend;
	}
	public void setLstPagoPend(List<VwActivacionPago> lstPagoPend) {
		this.lstPagoPend = lstPagoPend;
	}
	public List<VwMenuActiva> getLisOperaActBean() {
		return lisOperaActBean;
	}
	public void setLisOperaActBean(List<VwMenuActiva> lisOperaActBean) {
		this.lisOperaActBean = lisOperaActBean;
	}
	public ActivaContaBean getConta() {
		return conta;
	}
	public void setConta(ActivaContaBean conta) {
		this.conta = conta;
	}
	
	public String getTxtSerie() {
		return txtSerie;
	}
	public void setTxtSerie(String txtSerie) {
		this.txtSerie = txtSerie;
	}
	public String getTxtMotor() {
		return txtMotor;
	}
	public void setTxtMotor(String txtMotor) {
		this.txtMotor = txtMotor;
	}
	
	public String getOpera() {
		return opera;
	}
	public void setOpera(String opera) {
		this.opera = opera;
	}
	public String getTxtFecIni() {
		return txtFecIni;
	}
	public void setTxtFecIni(String txtFecIni) {
		this.txtFecIni = txtFecIni;
	}
	public String getTxtFecFin() {
		return txtFecFin;
	}
	public void setTxtFecFin(String txtFecFin) {
		this.txtFecFin = txtFecFin;
	}
	public String getTxtNombre() {
		return txtNombre;
	}
	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}
	public String getTxtPaterno() {
		return txtPaterno;
	}
	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}
	public String getTxtMaterno() {
		return txtMaterno;
	}
	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	public String getTxtFactura() {
		return txtFactura;
	}
	public void setTxtFactura(String txtFactura) {
		this.txtFactura = txtFactura;
	}
	public List<DocumentPdfBean> getPdf() {
		return pdf;
	}
	public void setPdf(List<DocumentPdfBean> pdf) {
		this.pdf = pdf;
	}
	public FormFile getPago() {
		return pago;
	}
	public void setPago(FormFile pago) {
		this.pago = pago;
	}
	public String getFecFirma() {
		return fecFirma;
	}
	public void setFecFirma(String fecFirma) {
		this.fecFirma = fecFirma;
	}
	public String getTxtPlaca() {
		return txtPlaca;
	}
	public void setTxtPlaca(String txtPlaca) {
		this.txtPlaca = txtPlaca;
	}
	public String getFecActiva() {
		return fecActiva;
	}
	public void setFecActiva(String fecActiva) {
		this.fecActiva = fecActiva;
	}
	public String getSeguroAuto() {
		return seguroAuto;
	}
	public void setSeguroAuto(String seguroAuto) {
		this.seguroAuto = seguroAuto;
	}
	public String getSeguroVida() {
		return seguroVida;
	}
	public void setSeguroVida(String seguroVida) {
		this.seguroVida = seguroVida;
	}
	public String getProveedor() {
		return proveedor;
	}
	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}
	public String getPagoProveedor() {
		return pagoProveedor;
	}
	public void setPagoProveedor(String pagoProveedor) {
		this.pagoProveedor = pagoProveedor;
	}
	public OperacionBean getOper() {
		return oper;
	}
	public void setOper(OperacionBean oper) {
		this.oper = oper;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getPagoLocalizador() {
		return pagoLocalizador;
	}
	public void setPagoLocalizador(String pagoLocalizador) {
		this.pagoLocalizador = pagoLocalizador;
	}
	public String getProveedorSeguro() {
		return proveedorSeguro;
	}
	public void setProveedorSeguro(String proveedorSeguro) {
		this.proveedorSeguro = proveedorSeguro;
	}
	public String getPolizaSeguro() {
		return polizaSeguro;
	}
	public void setPolizaSeguro(String polizaSeguro) {
		this.polizaSeguro = polizaSeguro;
	}
	public String getTipoSeguro() {
		return tipoSeguro;
	}
	public void setTipoSeguro(String tipoSeguro) {
		this.tipoSeguro = tipoSeguro;
	}
	public String getNciRepuve() {
		return nciRepuve;
	}
	public void setNciRepuve(String nciRepuve) {
		this.nciRepuve = nciRepuve;
	}
	public String getNombrePdfPago() {
		return nombrePdfPago;
	}
	public void setNombrePdfPago(String nombrePdfPago) {
		this.nombrePdfPago = nombrePdfPago;
	}
	public String getPathPdfPago() {
		return pathPdfPago;
	}
	public void setPathPdfPago(String pathPdfPago) {
		this.pathPdfPago = pathPdfPago;
	}
	public Double getPrimaNetaExterno() {
		return primaNetaExterno;
	}
	public void setPrimaNetaExterno(Double primaNetaExterno) {
		this.primaNetaExterno = primaNetaExterno;
	}
	public Double getIvaPrimaExterno() {
		return ivaPrimaExterno;
	}
	public void setIvaPrimaExterno(Double ivaPrimaExterno) {
		this.ivaPrimaExterno = ivaPrimaExterno;
	}
	public Double getDerechoPolExterno() {
		return derechoPolExterno;
	}
	public void setDerechoPolExterno(Double derechoPolExterno) {
		this.derechoPolExterno = derechoPolExterno;
	}
	public String getTxtCombinacionValidaPrimaNeta() {
		return txtCombinacionValidaPrimaNeta;
	}
	public void setTxtCombinacionValidaPrimaNeta(
			String txtCombinacionValidaPrimaNeta) {
		this.txtCombinacionValidaPrimaNeta = txtCombinacionValidaPrimaNeta;
	}
	
	
	

}
