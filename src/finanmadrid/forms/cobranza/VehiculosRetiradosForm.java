package finanmadrid.forms.cobranza;

 	

import java.util.List;

import finanmadrid.beans.cobranza.VehiculosRetiradosBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.consulta.ConsultaDetalleForm;
import finanmadrid.persistencia.pojo.SeguimientosVehiculo;

public class VehiculosRetiradosForm extends ConsultaDetalleForm 
{
	private static final long serialVersionUID = 1L;
	
	// para paginacion
	private Paginador paginadorVehiculos;
	
	//para combos
	private SeguimientosVehiculo seguimientosVehiculo;
	private Long cboRetirados;
	private Long cboRetirados2;
	private List<ClaveDescripcion> lstRetirados;
	private List<ClaveDescripcion> lstRetirados2;
	
	// fields jsp editarVehiculosRetirados
	private Long idOper;
	private Double txtMontoVenta;
	private Long txtIdProsOper;
	private String montoVentaActualTxt;
	private String solicitudActualTxt;
	private Long montoVenta;
//	private Long idProsOperAnterior;
	private String fechaVentaTxt;
	private String txtTitleAuto;
	
	// fields of vehiculos retirados 'filtros'
	private String contratoField;
	private String nombreField;
	private String 	paternoField;
	private String 	maternoField;
	
	// fields beans
	private VehiculosRetiradosBean vehiculosRetiradosBean;
	/*
	private ConsulDetalleBean consulDetalleBean;
	private ConsultaDetalleBean consultaDetalle;
	private OperacionBean opera;
	
	//fiels detalle 
	private List<Telefonos> telefonos;
	private String txtInsoluto;
	private String txtVencido;
	private String txtPendiente;
	private String txtNoDevengado;
	private String txtPlazoActual;
	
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
	private String txtYear; //txtAnio
	private String txtAuto;
	private String txtPfinanciado;
	private String txtTerminoc;
	private String txtPvehiculo;
	private String txtIimpagado;
	private String txtComiCedida;
	private String txtSeguroauto;
	private String txtSegurovida;
	private String txtComisionapertura;
	private String txtAccesorios;
	private String txtLocaliza;
	private String txtGaranExt;
	private String txtOtros;
	private String muestraAccesorio;
	private String muestraLocalizador;
	private String factura;	
	private String idProsOper;
	private String mail;
	private Long tp;
	private String peorCartera;//-->antes era bigDecimal
	*/
	public String getTxtTitleAuto() {
		return txtTitleAuto;
	}

	public void setTxtTitleAuto(String txtTitleAuto) {
		this.txtTitleAuto = txtTitleAuto;
	}

	public String getFechaVentaTxt() {
		return fechaVentaTxt;
	}

	public void setFechaVentaTxt(String fechaVentaTxt) {
		this.fechaVentaTxt = fechaVentaTxt;
	}

	public List<ClaveDescripcion> getLstRetirados2() {
		return lstRetirados2;
	}

	public void setLstRetirados2(List<ClaveDescripcion> lstRetirados2) {
		this.lstRetirados2 = lstRetirados2;
	}
	public VehiculosRetiradosBean getVehiculosRetiradosBean() {
		if (vehiculosRetiradosBean == null){
			vehiculosRetiradosBean = new VehiculosRetiradosBean();
		}
		return vehiculosRetiradosBean;
	}

	public void setVehiculosRetiradosBean(
			VehiculosRetiradosBean vehiculosRetiradosBean) {
		this.vehiculosRetiradosBean = vehiculosRetiradosBean;
	}
	/*
	public Long getIdProsOperAnterior() {
		return idProsOperAnterior;
	}

	public void setIdProsOperAnterior(Long idProsOperAnterior) {
		this.idProsOperAnterior = idProsOperAnterior;
	}*/

	public String getPaternoField() {
		return paternoField;
	}

	public void setPaternoField(String paternoField) {
		this.paternoField = paternoField;
	}

	public String getMaternoField() {
		return maternoField;
	}

	public void setMaternoField(String maternoField) {
		this.maternoField = maternoField;
	}

	public String getContratoField() {
		return contratoField;
	}

	public void setContratoField(String contratoField) {
		this.contratoField = contratoField;
	}

	public String getNombreField() {
		return nombreField;
	}

	public void setNombreField(String nombreField) {
		this.nombreField = nombreField;
	}

	public Long getMontoVenta() {
		return montoVenta;
	}

	public void setMontoVenta(Long montoVenta) {
		this.montoVenta = montoVenta;
	}

	public String getMontoVentaActualTxt() {
		return montoVentaActualTxt;
	}

	public void setMontoVentaActualTxt(String montoVentaActualTxt) {
		this.montoVentaActualTxt = montoVentaActualTxt;
	}

	public String getSolicitudActualTxt() {
		return solicitudActualTxt;
	}

	public void setSolicitudActualTxt(String solicitudActualTxt) {
		this.solicitudActualTxt = solicitudActualTxt;
	}

	public Long getCboRetirados2() {
		return cboRetirados2;
	}

	public void setCboRetirados2(Long cboRetirados2) {
		this.cboRetirados2 = cboRetirados2;
	}

	public Double getTxtMontoVenta() {
		return txtMontoVenta;
	}

	public void setTxtMontoVenta(Double txtMontoVenta) {
		this.txtMontoVenta = txtMontoVenta;
	}

	public Long getTxtIdProsOper() {
		return txtIdProsOper;
	}

	public void setTxtIdProsOper(Long txtIdProsOper) {
		this.txtIdProsOper = txtIdProsOper;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public List<ClaveDescripcion> getLstRetirados() {
		return lstRetirados;
	}

	public void setLstRetirados(List<ClaveDescripcion> lstRetirados) {
		this.lstRetirados = lstRetirados;
	}

	public Long getCboRetirados() {
		return cboRetirados;
	}

	public void setCboRetirados(Long cboRetirados) {
		this.cboRetirados = cboRetirados;
	}

	public SeguimientosVehiculo getSeguimientosVehiculo() {
		if (seguimientosVehiculo == null){
			seguimientosVehiculo = new SeguimientosVehiculo();
		}
		return seguimientosVehiculo;
	}

	public void setSeguimientosVehiculo(SeguimientosVehiculo seguimientosVehiculo) {
		this.seguimientosVehiculo = seguimientosVehiculo;
	}

	public Paginador getPaginadorVehiculos() {
		if (paginadorVehiculos == null){
			paginadorVehiculos = new Paginador("d-7689967-p");
		}
		return paginadorVehiculos;
	}

	public void setPaginadorVehiculos(Paginador paginadorVehiculos) {
		this.paginadorVehiculos = paginadorVehiculos;
	}
	
	
	// getters y setters de la implementacion, acceso a datos de operacion
	/*
	public ConsultaDetalleBean getDetail() {
		return consultaDetalle;
	}
	
	public void setDetail(ConsultaDetalleBean detail) {
		this.consultaDetalle = detail;
	}
	
	public OperacionBean getOpera() {
		return opera;
	}
	
	public void setOpera(OperacionBean opera) {
		this.opera = opera;
	}
	*/

}
