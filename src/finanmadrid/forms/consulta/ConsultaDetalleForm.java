package finanmadrid.forms.consulta;

import java.io.Serializable;
import java.util.List;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.beans.consulta.Detallable;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Telefonos;

public class ConsultaDetalleForm extends BaseForm implements ValueObject, Serializable, Detallable 
{
	private static final long serialVersionUID = 1L;
	private OperacionBean opera;
	private ConsultaDetalleBean detail;
	
	private String txtContrato;
	private String txtReferencia = "";
	private String txtFechaF;
	private String txtStatus;

	private String txtTasa;
	private String txtTarifa;
	private String txtFormapago;
	private String txtBanco;
	private String txtCuenta;
	private String txtCampana;
	private String txtCAT;

	private String txtTotalfinancear;
	private String txtNumPagos;	
	private String txtPagosrealizados;
	private String txtCimpagadas;
	private String txtIncidencias;
	private String txtImpImpag;
	private String txtNumImpag;
	private String txtPagosReali;
		
	private String txtFechaAct;
	private String txtFechaini;
	private String txtMinicial;
	private String txtPlazo;
	private String txtPlazoAct;
	private String txtMensIni;
	private String txtMactual;
	private String txtFinContAct;
	private String txtFinContIni;
	
	private String txtNombre;
	private String txtRFC;

	private String idDomicilio;
	private String calle;
	private String exterior;
	private String interio;
	private String cp;
	private String txtDireccion;
	
	private String idTelefono1;
	private String lada1;
	private String telefono1;
	private String txtTel1;
	private String idTelefono2;
	private String lada2;
	private String telefono2;
	private String txtTel2;
	private String txtTel3;
	
	private String txtPrescriptor;
	private String txtProveedor;
	
	private String txtMarca;
	private String txtModelo;
	private String txtYear;
			
	private String txtPfinanciado;
	private String txtTerminoc;
	private String txtPvehiculo;
	private String txtIimpagado;
		
	private String txtComiCedida;
	
	private String exento;

	private String factura;	
	private String idProsOper;
	private String mail;
	private Long tp;
	private String peorCartera;
	private String propietario;
	
	private String txtPendienteCapital;
	private String txtPendienteInteres;
	private String txtPendienteIva;
	private String txtPendienteTotalMora;
	private String txtPendienteTotal;
	private String seguroContado;
	private String seguroGratis;
	private boolean muestraBotonRegresar = false;
	
	public boolean isMuestraBotonRegresar() {
		return muestraBotonRegresar;
	}
	public void setMuestraBotonRegresar(boolean muestraBotonRegresar) {
		this.muestraBotonRegresar = muestraBotonRegresar;
	}
	public String getSeguroGratis() {
		return seguroGratis;
	}
	public void setSeguroGratis(String seguroGratis) {
		this.seguroGratis = seguroGratis;
	}
	
	public String getSeguroContado() {
		return seguroContado;
	}
	public void setSeguroContado(String seguroContado) {
		this.seguroContado = seguroContado;
	}
	public String getTxtPendienteTotal() {
		return txtPendienteTotal;
	}
	public void setTxtPendienteTotal(String txtPendienteTotal) {
		this.txtPendienteTotal = txtPendienteTotal;
	}
	public String getTxtPendienteTotalMora() {
		return txtPendienteTotalMora;
	}
	public void setTxtPendienteTotalMora(String txtPendienteTotalMora) {
		this.txtPendienteTotalMora = txtPendienteTotalMora;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public String getPeorCartera() {
		return peorCartera;
	}
	public void setPeorCartera(String peorCartera) {
		this.peorCartera = peorCartera;
	}
	private List<Telefonos> telefonos;
	/**
	 * capital
	 */
	private String txtInsoluto; 
	private String txtVencido;
	private String txtNoDevengado;
	/**
	 * adeudo capital e intereses
	 */
	private String txtPendiente;
	private String tipoCartera;
	private String fechaVencimientoPoliza;
	private String poliza;
	private Long idOper;
	
	private String catOrigen;
	
	public String getCatOrigen() {
		return catOrigen;
	}
	public void setCatOrigen(String catOrigen) {
		this.catOrigen = catOrigen;
	}
	public String getPoliza() {
		return poliza;
	}
	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getFechaVencimientoPoliza() {
		return fechaVencimientoPoliza;
	}
	public void setFechaVencimientoPoliza(String fechaVencimientoPoliza) {
		this.fechaVencimientoPoliza = fechaVencimientoPoliza;
	}
	public String getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public String getTxtComiCedida() {
		return txtComiCedida;
	}
	public void setTxtComiCedida(String txtComiCedida) {
		this.txtComiCedida = txtComiCedida;
	}
	public String getTxtPagosReali() {
		return txtPagosReali;
	}
	public void setTxtPagosReali(String txtPagosReali) {
		this.txtPagosReali = txtPagosReali;
	}
	public String getTxtFinContIni() {
		return txtFinContIni;
	}
	public void setTxtFinContIni(String txtFinContIni) {
		this.txtFinContIni = txtFinContIni;
	}
	public String getTxtImpImpag() {
		return txtImpImpag;
	}
	public void setTxtImpImpag(String txtImpImpag) {
		this.txtImpImpag = txtImpImpag;
	}
	public String getTxtNumImpag() {
		return txtNumImpag;
	}
	public void setTxtNumImpag(String txtNumImpag) {
		this.txtNumImpag = txtNumImpag;
	}
	public String getTxtCampana() {
		return txtCampana;
	}
	public void setTxtCampana(String txtCampana) {
		this.txtCampana = txtCampana;
	}
	public String getTxtCAT() {
		return txtCAT;
	}
	public void setTxtCAT(String txtCAT) {
		this.txtCAT = txtCAT;
	}
	public String getTxtMensIni() {
		return txtMensIni;
	}
	public void setTxtMensIni(String txtMensIni) {
		this.txtMensIni = txtMensIni;
	}
	public String getTxtNumPagos() {
		return txtNumPagos;
	}
	public void setTxtNumPagos(String txtNumPagos) {
		this.txtNumPagos = txtNumPagos;
	}
	
	public String getLada1() {
		return lada1;
	}
	public void setLada1(String lada1) {
		this.lada1 = lada1;
	}
	public String getTelefono1() {
		return telefono1;
	}
	public void setTelefono1(String telefono1) {
		this.telefono1 = telefono1;
	}
	public String getLada2() {
		return lada2;
	}
	public void setLada2(String lada2) {
		this.lada2 = lada2;
	}
	public String getTelefono2() {
		return telefono2;
	}
	public void setTelefono2(String telefono2) {
		this.telefono2 = telefono2;
	}
	public String getTxtFechaini() {
		return txtFechaini;
	}
	public void setTxtFechaini(String txtFechaini) {
		this.txtFechaini = txtFechaini;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	
	public String getTxtNombre() {
		return txtNombre;
	}
	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}
	public String getTxtRFC() {
		return txtRFC;
	}
	public void setTxtRFC(String txtRFC) {
		this.txtRFC = txtRFC;
	}
	public String getTxtFechaF() {
		return txtFechaF;
	}
	public void setTxtFechaF(String txtFechaF) {
		this.txtFechaF = txtFechaF;
	}
	public String getTxtStatus() {
		return txtStatus;
	}
	public void setTxtStatus(String txtStatus) {
		this.txtStatus = txtStatus;
	}
	public String getTxtDireccion() {
		return txtDireccion;
	}
	public void setTxtDireccion(String txtDireccion) {
		this.txtDireccion = txtDireccion;
	}
	public String getTxtTel1() {
		return txtTel1;
	}
	public void setTxtTel1(String txtTel1) {
		this.txtTel1 = txtTel1;
	}
	public String getTxtTel2() {
		return txtTel2;
	}
	public void setTxtTel2(String txtTel2) {
		this.txtTel2 = txtTel2;
	}
	public String getTxtPrescriptor() {
		return txtPrescriptor;
	}
	public void setTxtPrescriptor(String txtPrescriptor) {
		this.txtPrescriptor = txtPrescriptor;
	}
	public String getTxtProveedor() {
		return txtProveedor;
	}
	public void setTxtProveedor(String txtProveedor) {
		this.txtProveedor = txtProveedor;
	}
	public String getTxtMarca() {
		return txtMarca;
	}
	public void setTxtMarca(String txtMarca) {
		this.txtMarca = txtMarca;
	}
	public String getTxtModelo() {
		return txtModelo;
	}
	public void setTxtModelo(String txtModelo) {
		this.txtModelo = txtModelo;
	}
	public String getTxtInsoluto() {
		return txtInsoluto;
	}
	public void setTxtInsoluto(String txtInsoluto) {
		this.txtInsoluto = txtInsoluto;
	}
	public String getTxtPagosrealizados() {
		return txtPagosrealizados;
	}
	public void setTxtPagosrealizados(String txtPagosrealizados) {
		this.txtPagosrealizados = txtPagosrealizados;
	}
	public String getTxtPfinanciado() {
		return txtPfinanciado;
	}
	public void setTxtPfinanciado(String txtPfinanciado) {
		this.txtPfinanciado = txtPfinanciado;
	}
	public String getTxtIncidencias() {
		return txtIncidencias;
	}
	public void setTxtIncidencias(String txtIncidencias) {
		this.txtIncidencias = txtIncidencias;
	}
	public String getTxtTasa() {
		return txtTasa;
	}
	public void setTxtTasa(String txtTasa) {
		this.txtTasa = txtTasa;
	}
	public String getTxtCimpagadas() {
		return txtCimpagadas;
	}
	public void setTxtCimpagadas(String txtCimpagadas) {
		this.txtCimpagadas = txtCimpagadas;
	}
	public String getTxtMinicial() {
		return txtMinicial;
	}
	public void setTxtMinicial(String txtMinicial) {
		this.txtMinicial = txtMinicial;
	}
	public String getTxtIimpagado() {
		return txtIimpagado;
	}
	public void setTxtIimpagado(String txtIimpagado) {
		this.txtIimpagado = txtIimpagado;
	}
	public String getTxtMactual() {
		return txtMactual;
	}
	public void setTxtMactual(String txtMactual) {
		this.txtMactual = txtMactual;
	}
	public String getTxtFormapago() {
		return txtFormapago;
	}
	public void setTxtFormapago(String txtFormapago) {
		this.txtFormapago = txtFormapago;
	}
	public String getTxtPlazo() {
		return txtPlazo;
	}
	public void setTxtPlazo(String txtPlazo) {
		this.txtPlazo = txtPlazo;
	}
	public String getTxtBanco() {
		return txtBanco;
	}
	public void setTxtBanco(String txtBanco) {
		this.txtBanco = txtBanco;
	}
	public String getTxtTerminoc() {
		return txtTerminoc;
	}
	public void setTxtTerminoc(String txtTerminoc) {
		this.txtTerminoc = txtTerminoc;
	}
	public String getTxtCuenta() {
		return txtCuenta;
	}
	public void setTxtCuenta(String txtCuenta) {
		this.txtCuenta = txtCuenta;
	}
	public String getTxtTel3() {
		return txtTel3;
	}
	public void setTxtTel3(String txtTel3) {
		this.txtTel3 = txtTel3;
	}
	public String getTxtTotalfinancear() {
		return txtTotalfinancear;
	}
	public void setTxtTotalfinancear(String txtTotalfinancear) {
		this.txtTotalfinancear = txtTotalfinancear;
	}
	public String getTxtPvehiculo() {
		return txtPvehiculo;
	}
	public void setTxtPvehiculo(String txtPvehiculo) {
		this.txtPvehiculo = txtPvehiculo;
	}
	public String getIdDomicilio() {
		return idDomicilio;
	}
	public void setIdDomicilio(String idDomicilio) {
		this.idDomicilio = idDomicilio;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getExterior() {
		return exterior;
	}
	public void setExterior(String exterior) {
		this.exterior = exterior;
	}
	public String getInterio() {
		return interio;
	}
	public void setInterio(String interio) {
		this.interio = interio;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getIdTelefono1() {
		return idTelefono1;
	}
	public void setIdTelefono1(String idTelefono1) {
		this.idTelefono1 = idTelefono1;
	}
	public String getIdTelefono2() {
		return idTelefono2;
	}
	public void setIdTelefono2(String idTelefono2) {
		this.idTelefono2 = idTelefono2;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTxtReferencia() {
		return txtReferencia;
	}
	public void setTxtReferencia(String txtReferencia) {
		this.txtReferencia = txtReferencia;
	}
	public String getTxtFechaAct() {
		return txtFechaAct;
	}
	public void setTxtFechaAct(String txtFechaAct) {
		this.txtFechaAct = txtFechaAct;
	}
	public String getTxtPlazoAct() {
		return txtPlazoAct;
	}
	public void setTxtPlazoAct(String txtPlazoAct) {
		this.txtPlazoAct = txtPlazoAct;
	}
	public String getTxtFinContAct() {
		return txtFinContAct;
	}
	public void setTxtFinContAct(String txtFinContAct) {
		this.txtFinContAct = txtFinContAct;
	}
	public String getTxtTarifa() {
		return txtTarifa;
	}
	public void setTxtTarifa(String txtTarifa) {
		this.txtTarifa = txtTarifa;
	}
	public String getTxtYear() {
		return txtYear;
	}
	public void setTxtYear(String txtYear) {
		this.txtYear = txtYear;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public Long getTp() {
		return tp;
	}
	public void setTp(Long tp) {
		this.tp = tp;
	}
	public List<Telefonos> getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(List<Telefonos> telefonos) {
		this.telefonos = telefonos;
	}
	public String getFactura() {
		return factura;
	}
	public void setFactura(String factura) {
		this.factura = factura;
	}
	public String getTxtVencido() {
		return txtVencido;
	}
	public void setTxtVencido(String txtVencido) {
		this.txtVencido = txtVencido;
	}
	public String getTxtNoDevengado() {
		return txtNoDevengado;
	}
	public void setTxtNoDevengado(String txtNoDevengado) {
		this.txtNoDevengado = txtNoDevengado;
	}
	public String getTxtPendiente() {
		return txtPendiente;
	}
	public void setTxtPendiente(String txtPendiente) {
		this.txtPendiente = txtPendiente;
	}
	public OperacionBean getOpera() {
		return opera;
	}
	public void setOpera(OperacionBean opera) {
		this.opera = opera;
	}
	public ConsultaDetalleBean getDetail() {
		return detail;
	}
	public void setDetail(ConsultaDetalleBean detail) {
		this.detail = detail;
	}
	public String getExento() {
		return exento;
	}
	public void setExento(String exento) {
		this.exento = exento;
	}
	public String getTxtPendienteCapital() {
		return txtPendienteCapital;
	}
	public void setTxtPendienteCapital(String txtPendienteCapital) {
		this.txtPendienteCapital = txtPendienteCapital;
	}
	public String getTxtPendienteInteres() {
		return txtPendienteInteres;
	}
	public void setTxtPendienteInteres(String txtPendienteInteres) {
		this.txtPendienteInteres = txtPendienteInteres;
	}
	public String getTxtPendienteIva() {
		return txtPendienteIva;
	}
	public void setTxtPendienteIva(String txtPendienteIva) {
		this.txtPendienteIva = txtPendienteIva;
	}

	
}
