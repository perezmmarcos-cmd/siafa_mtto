package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.cobranza.AccionCobraBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.CobradorNombre;
import finanmadrid.persistencia.pojo.SqlAccionesCobranza;
import finanmadrid.persistencia.pojo.SqlGestionesAutomaticas;
import finanmadrid.persistencia.pojo.SqlPagosCobranza;
import finanmadrid.persistencia.pojo.SqlReportePromesasPagoCobranza;

public class AccionCobraForm extends BaseForm implements ValueObject{
	private static final long serialVersionUID = 1L;
	private AccionCobraBean cobraBean;
	
	private String idRdc;
	private Long   idOper;
	private Long   idProsOper;
	
	private String txtComent;
	private String txtFecha = Parser.mkSFDate(new Date(),"dd/MM/yyyy");
	private String cboActCobra;
	private String cboSegCobra;
	private String cboResCobra;
	private boolean tipoCartera=true;
	private boolean juridicoPDF = false;
	
	private List<NombreValor>lstResCobra;
	private List<NombreValor>lstActCobra;
	private List<NombreValor>lstSegCobra;
	
	private Paginador paginadorAcciones = new Paginador("d-1333811-p", 10);
	private List<SqlAccionesCobranza> lstAccOper;
	
	private List<SqlGestionesAutomaticas>lstGestAuto;
	private List<SqlPagosCobranza> lstPagos;
	private List<SqlReportePromesasPagoCobranza> listaPromesas;
	
	private List<SqlGestionesAutomaticas>lstGestAutoWelcome;

	
	private List<CobradorNombre> visitadores;
	private Long visitadorSelected;
	
	private String fechaPromesa = Parser.mkSFDate(new Date(),"dd/MM/yyyy");
	private Double montoPromesa;
	private String estatusPromesa;
	
	private Double montoCondonacion;
	private String condonacionUsuario;
	private Long   reciboCondonacion;
	private Long 		idLlamada;
	
	private String cliente;
	private String domiciliado;
	private String fechaFirma;
	private String fechaImpagado;
	private String fechaTerminoContrato;
	private String fechaUltimoPago;
	private String insoluto;
	private String numeroContrato;
	private Long numeroImpagados;
	private String pago;
	private Long plazo;
	private String prescriptor;
	private String propietarioDato;
	private String proveedor;
	private String referenciaUnica;
	private String saldosImpagados;
	private String telefonos;
	private String totalFinanciar;
	private String vehiculo;
	private String reverso;
	private String campania;
	
	private String comisionInteresDeuda;
	private String comisionIvaDeuda;
	
	private String deudaUnificadaCovidNormal;
	
	private String banderaActivo;
	
	
	public String getBanderaActivo() {
		return banderaActivo;
	}

	public void setBanderaActivo(String banderaActivo) {
		this.banderaActivo = banderaActivo;
	}

	public String getDeudaUnificadaCovidNormal() {
		return deudaUnificadaCovidNormal;
	}

	public void setDeudaUnificadaCovidNormal(String deudaUnificadaCovidNormal) {
		this.deudaUnificadaCovidNormal = deudaUnificadaCovidNormal;
	}

	public String getComisionInteresDeuda() {
		return comisionInteresDeuda;
	}

	public void setComisionInteresDeuda(String comisionInteresDeuda) {
		this.comisionInteresDeuda = comisionInteresDeuda;
	}

	public String getComisionIvaDeuda() {
		return comisionIvaDeuda;
	}

	public void setComisionIvaDeuda(String comisionIvaDeuda) {
		this.comisionIvaDeuda = comisionIvaDeuda;
	}

	public String getReverso() {
		return reverso;
	}

	public void setReverso(String reverso) {
		this.reverso = reverso;
	}

	public String getCampania() {
		return campania;
	}

	public void setCampania(String campania) {
		this.campania = campania;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getDomiciliado() {
		return domiciliado;
	}

	public void setDomiciliado(String domiciliado) {
		this.domiciliado = domiciliado;
	}

	public String getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public String getFechaImpagado() {
		return fechaImpagado;
	}

	public void setFechaImpagado(String fechaImpagado) {
		this.fechaImpagado = fechaImpagado;
	}

	public String getFechaTerminoContrato() {
		return fechaTerminoContrato;
	}

	public void setFechaTerminoContrato(String fechaTerminoContrato) {
		this.fechaTerminoContrato = fechaTerminoContrato;
	}

	public String getFechaUltimoPago() {
		return fechaUltimoPago;
	}

	public void setFechaUltimoPago(String fechaUltimoPago) {
		this.fechaUltimoPago = fechaUltimoPago;
	}

	public String getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(String insoluto) {
		this.insoluto = insoluto;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Long getNumeroImpagados() {
		return numeroImpagados;
	}

	public void setNumeroImpagados(Long numeroImpagados) {
		this.numeroImpagados = numeroImpagados;
	}

	public String getPago() {
		return pago;
	}

	public void setPago(String pago) {
		this.pago = pago;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getPrescriptor() {
		return prescriptor;
	}

	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}

	public String getPropietarioDato() {
		return propietarioDato;
	}

	public void setPropietarioDato(String propietarioDato) {
		this.propietarioDato = propietarioDato;
	}

	
	
	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public String getReferenciaUnica() {
		return referenciaUnica;
	}

	public void setReferenciaUnica(String referenciaUnica) {
		this.referenciaUnica = referenciaUnica;
	}

	public String getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(String saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	public String getTelefonos() {
		return telefonos;
	}

	public void setTelefonos(String telefonos) {
		this.telefonos = telefonos;
	}

	public String getTotalFinanciar() {
		return totalFinanciar;
	}

	public void setTotalFinanciar(String totalFinanciar) {
		this.totalFinanciar = totalFinanciar;
	}

	public String getVehiculo() {
		return vehiculo;
	}

	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}

	public Long getReciboCondonacion() {
		return reciboCondonacion;
	}

	public void setReciboCondonacion(Long reciboCondonacion) {
		this.reciboCondonacion = reciboCondonacion;
	}

	public String getCondonacionUsuario() {
		return condonacionUsuario;
	}

	public void setCondonacionUsuario(String condonacionUsuario) {
		this.condonacionUsuario = condonacionUsuario;
	}

	public Double getMontoCondonacion() {
		return montoCondonacion;
	}

	public void setMontoCondonacion(Double montoCondonacion) {
		this.montoCondonacion = montoCondonacion;
	}

	public List<SqlReportePromesasPagoCobranza> getListaPromesas() {
		if(listaPromesas == null){
			listaPromesas = new ArrayList<SqlReportePromesasPagoCobranza>();
		}
		return listaPromesas;
	}

	public void setListaPromesas(List<SqlReportePromesasPagoCobranza> listaPromesas) {
		this.listaPromesas = listaPromesas;
	}

	public String getEstatusPromesa() {
		return estatusPromesa;
	}

	public void setEstatusPromesa(String estatusPromesa) {
		this.estatusPromesa = estatusPromesa;
	}

	public Long getVisitadorSelected() {
		return visitadorSelected;
	}

	public void setVisitadorSelected(Long visitadorSelected) {
		this.visitadorSelected = visitadorSelected;
	}
	
	public List<CobradorNombre> getVisitadores() {
		return visitadores;
	}

	public void setVisitadores(List<CobradorNombre> visitadores) {
		this.visitadores = visitadores;
	}

	private SqlAccionesCobranza ultimaAccion;

	public void setUltimaAccion(SqlAccionesCobranza ultimaAccion) {
		this.ultimaAccion = ultimaAccion;
	}
	public String getTxtComent() {
		return txtComent;
	}
	public void setTxtComent(String txtComent) {
		this.txtComent = txtComent;
	}
	public String getTxtFecha() {
		return txtFecha;
	}
	public void setTxtFecha(String txtFecha) {
		this.txtFecha = txtFecha;
	}
	public String getCboActCobra() {
		return cboActCobra;
	}
	public void setCboActCobra(String cboActCobra) {
		this.cboActCobra = cboActCobra;
	}
	public String getCboSegCobra() {
		return cboSegCobra;
	}
	public void setCboSegCobra(String cboSegCobra) {
		this.cboSegCobra = cboSegCobra;
	}
	public List<NombreValor> getLstActCobra() {
		return lstActCobra;
	}
	public void setLstActCobra(List<NombreValor> lstActCobra) {
		this.lstActCobra = lstActCobra;
	}
	public List<NombreValor> getLstSegCobra() {
		return lstSegCobra;
	}
	public void setLstSegCobra(List<NombreValor> lstSegCobra) {
		this.lstSegCobra = lstSegCobra;
	}
	public void setIdRdc(String idRdc) {
		this.idRdc = idRdc;
	}
	public String getIdRdc() {
		return idRdc;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public List<SqlAccionesCobranza> getLstAccOper() {
		return lstAccOper;
	}
	public void setLstAccOper(List<SqlAccionesCobranza> lstAccOper) {
		this.lstAccOper = lstAccOper;
	}
	public String getCboResCobra() {
		return cboResCobra;
	}
	public void setCboResCobra(String cboResCobra) {
		this.cboResCobra = cboResCobra;
	}
	public List<NombreValor> getLstResCobra() {
		return lstResCobra;
	}
	public void setLstResCobra(List<NombreValor> lstResCobra) {
		this.lstResCobra = lstResCobra;
	}
	public AccionCobraBean getCobraBean() {
		return cobraBean;
	}
	public void setCobraBean(AccionCobraBean cobraBean) {
		this.cobraBean = cobraBean;
	}
	public SqlAccionesCobranza getUltimaAccion(){
		return ultimaAccion;
	}
	public List<SqlPagosCobranza> getLstPagos() {
		return lstPagos;
	}
	public void setLstPagos(List<SqlPagosCobranza> lstPagos) {
		this.lstPagos = lstPagos;
	}
	public List<SqlGestionesAutomaticas> getLstGestAuto() {
		return lstGestAuto;
	}
	public void setLstGestAuto(List<SqlGestionesAutomaticas> lstGestAuto) {
		this.lstGestAuto = lstGestAuto;
	}
	public boolean isTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(boolean tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public boolean isJuridicoPDF() {
		return juridicoPDF;
	}
	public void setJuridicoPDF(boolean juridicoPDF) {
		this.juridicoPDF = juridicoPDF;
	}
	public String getFechaPromesa() {
		return fechaPromesa;
	}
	public void setFechaPromesa(String fechaPromesa) {
		this.fechaPromesa = fechaPromesa;
	}
	public Double getMontoPromesa() {
		return montoPromesa;
	}
	public void setMontoPromesa(Double montoPromesa) {
		this.montoPromesa = montoPromesa;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdLlamada() {
		return idLlamada;
	}

	public void setIdLlamada(Long idLlamada) {
		this.idLlamada = idLlamada;
	}

	public Paginador getPaginadorAcciones() {
		return paginadorAcciones;
	}

	public void setPaginadorAcciones(Paginador paginadorAcciones) {
		this.paginadorAcciones = paginadorAcciones;
	}

	public List<SqlGestionesAutomaticas> getLstGestAutoWelcome() {
		if(lstGestAutoWelcome == null){
			lstGestAutoWelcome = new ArrayList<SqlGestionesAutomaticas>();
		}
		return lstGestAutoWelcome;
	}

	public void setLstGestAutoWelcome(
			List<SqlGestionesAutomaticas> lstGestAutoWelcome) {
		this.lstGestAutoWelcome = lstGestAutoWelcome;
	}
	
	

}