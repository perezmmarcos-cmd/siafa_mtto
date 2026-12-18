package finanmadrid.forms.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.beans.solicitud.FacturaBean;
import finanmadrid.beans.solicitud.MultiCotizacionBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.pojo.Prospecto;

/**
 * Forma de validación
 * @author Oliver Murillo Cornejo
 * 		jBalderas
 */
public class CotizadorForm extends AperturaBaseForm implements ValueObject {
	private static final long serialVersionUID = 1L;
	private CotizadorBean cotiza;
	private FacturaBean factura;
	private String mail;
	
	private Long tipoCartera; 
	//control
	private String focus = "";
	// Operacion
	private String idCotizacion;
	private String iniPlazo = "";
	private String finPlazo = "";
	private String mensualidadAnual = null;
	private String domiciliado;
	private String facturado;
	
	private String exento;
	private String idCondicion;
	private String moneda;
	private String confia = null;
	private String extra = null; 
	private String tconf=""; 
	private String sinPagos = null;
	private String conPagos = null;
	private String textra="";

	//condiciones de operacion
	private String tarifas;
	private String meses = null;
	private String iva;
	private String importe = null;
	private String perEnganche="";
	private String impEnganche = "";
	private String plazoSegMaxVida = "";
	private String mensualidad;
	private String pagoInicial = null;
	private String pagoInicialSeguro = "";
	private String importeTotal;
	private String totalFinanciar = null;

	//proveedor
	private String provRfc = null;
	private String nomProv = null;
	private String vendedor = null;
	private String numeroCuentaAgencia;

	//informacion de banco
	private String bancos;
	private String tipoCuenta;
	private String txtCuenta1 = null;
	private String txtCuenta2 = null;
	private String txtCuenta3 = null;
	private String txtCuenta4 = null;
	private String txtCuenta5 = null;
	private String txtCuenta6 = null;
	private String txtCuenta7 = null;
	private String txtCuenta8 = null;
	private String txtCuenta9 = null;
	private String txtCuenta10 = null;
	private String txtCuenta11 = null;
	private String txtCuenta12 = null;
	private String txtCuenta13 = null;
	private String txtCuenta14 = null;
	private String txtCuenta15 = null;
	private String txtCuenta16 = null;
	private String txtCuenta17 = null;
	private String txtCuenta18 = null;
	private String txtValCuenta1 = null;
	private String txtValCuenta2 = null;
	private String txtValCuenta3 = null;
	private String txtValCuenta4 = null;
	private String txtValCuenta5 = null;
	private String txtValCuenta6 = null;
	private String txtValCuenta7 = null;
	private String txtValCuenta8 = null;
	private String txtValCuenta9 = null;
	private String txtValCuenta10 = null;
	private String txtValCuenta11 = null;
	private String txtValCuenta12 = null;
	private String txtValCuenta13 = null;
	private String txtValCuenta14 = null;
	private String txtValCuenta15 = null;
	private String txtValCuenta16 = null;
	private String txtValCuenta17 = null;
	private String txtValCuenta18 = null;	
	private String txtNombreCuenta = null;
	private String txtRfc = null;
	private String bandera = null;
	
	private String txtUsado = "";
	private String modelo = "";
			
	private List<ClaveDescripcion> idsBanco = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaBanco = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaProveedor = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaDesProveedor = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaTarifas = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaIva = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaTipoCta = new ArrayList<ClaveDescripcion>();
	
	private String isTipoSeguro;
	//private Long   idTipoSeguro;
	
	private List<MultiCotizacionBean>  listaMultiAseguradoras;
	private Long    idCotizacionMultiple;
	private Long    idCotizacionReserva; 
	private String nombreAseguradora;
	private String nombrePaquete;
	private String nombreAseguradoraTxt;
	private Double derechoPoliza;
	private Double primaNeta;
	private Double ivaPrimaNeta;
	private String urlCotiza;
	private Double montoSubsecuentes;
	private Double derechoPolizaSubsecuentes;
	private Double ivaPolizaSubsecuentes;
	private Double primaNetaPolizaSubsecuentes;
	
	private boolean limpiarCotizacion;
	private String  validadorFinanciado;
	private boolean seguroGratis;
	private MultiCotizacionBean cotizacionLorant;
	private String leyendaDocumentosFaltantes;
	
	private Long   idTipoBroker;
	private Prospecto prospectoSave;
	private Prospecto prospectoInactive;
	private String aseguradoraID;
	
	private String montoBeneficiaMensual;
	private boolean garantiaEstetica;
	
	private String codigoCuentaValidador;
	
	private String montoSeguroVida;
	
	private String determinaMenuCotizador;
	
	private String comisioInterIva;
	
	private int plazoCarencia;
	private Double comision;
	private Double ivaComision;
	
	private String montoPlusKey;
	private String habilita;
	
	private String  montoLlantaRin;
	private String apagarAnualNivelado;
	private boolean detenerPorDigitoVerificador;
	
	private String importeSeguroExterno;
	private Boolean seguroExternoContado;
	private Boolean seguroContado;
	private Double importeSeguroVida;
	private Double importeSeguroAuto;
	private boolean empleadoCibancoActivo;
	
	private boolean banSeguroVidaIntegrado;
	private String txtMontoSeguroVidaIntegrado;
	private String txtMontoAsistFuneraria;
	
	private boolean excepcionEdadVida;
	private Long comboRenovacionAnticipada;
	
	
	public Long getComboRenovacionAnticipada() {
		return comboRenovacionAnticipada;
	}
	public void setComboRenovacionAnticipada(Long comboRenovacionAnticipada) {
		this.comboRenovacionAnticipada = comboRenovacionAnticipada;
	}
	public String getImporteSeguroExterno() {
		return importeSeguroExterno;
	}
	public void setImporteSeguroExterno(String importeSeguroExterno) {
		this.importeSeguroExterno = importeSeguroExterno;
	}
	public Boolean getSeguroExternoContado() {
		return seguroExternoContado;
	}
	public void setSeguroExternoContado(Boolean seguroExternoContado) {
		this.seguroExternoContado = seguroExternoContado;
	}
	public Boolean getSeguroContado() {
		return seguroContado;
	}
	public void setSeguroContado(Boolean seguroContado) {
		this.seguroContado = seguroContado;
	}
	public Double getImporteSeguroVida() {
		return importeSeguroVida;
	}
	public void setImporteSeguroVida(Double importeSeguroVida) {
		this.importeSeguroVida = importeSeguroVida;
	}
	public Double getImporteSeguroAuto() {
		return importeSeguroAuto;
	}
	public void setImporteSeguroAuto(Double importeSeguroAuto) {
		this.importeSeguroAuto = importeSeguroAuto;
	}
	public boolean isDetenerPorDigitoVerificador() {
		return detenerPorDigitoVerificador;
	}
	public void setDetenerPorDigitoVerificador(boolean detenerPorDigitoVerificador) {
		this.detenerPorDigitoVerificador = detenerPorDigitoVerificador;
	}
	public String getApagarAnualNivelado() {
		return apagarAnualNivelado;
	}
	public void setApagarAnualNivelado(String apagarAnualNivelado) {
		this.apagarAnualNivelado = apagarAnualNivelado;
	}
	public int getPlazoCarencia() {
		return plazoCarencia;
	}
	public void setPlazoCarencia(int plazoCarencia) {
		this.plazoCarencia = plazoCarencia;
	}
	public Double getComision() {
		return comision;
	}
	public void setComision(Double comision) {
		this.comision = comision;
	}
	public Double getIvaComision() {
		return ivaComision;
	}
	public void setIvaComision(Double ivaComision) {
		this.ivaComision = ivaComision;
	}
	public String getDeterminaMenuCotizador() {
		return determinaMenuCotizador;
	}
	public void setDeterminaMenuCotizador(String determinaMenuCotizador) {
		this.determinaMenuCotizador = determinaMenuCotizador;
	}
	public String getCodigoCuentaValidador() {
		return codigoCuentaValidador;
	}
	public void setCodigoCuentaValidador(String codigoCuentaValidador) {
		this.codigoCuentaValidador = codigoCuentaValidador;
	}
	public String getLeyendaDocumentosFaltantes() {
		return leyendaDocumentosFaltantes;
	}
	public void setLeyendaDocumentosFaltantes(String leyendaDocumentosFaltantes) {
		this.leyendaDocumentosFaltantes = leyendaDocumentosFaltantes;
	}
	public boolean isSeguroGratis() {
		return seguroGratis;
	}
	public void setSeguroGratis(boolean seguroGratis) {
		this.seguroGratis = seguroGratis;
	}
	
	public String getValidadorFinanciado() {
		return validadorFinanciado;
	}
	public void setValidadorFinanciado(String validadorFinanciado) {
		this.validadorFinanciado = validadorFinanciado;
	}
	public boolean isLimpiarCotizacion() {
		return limpiarCotizacion;
	}
	public void setLimpiarCotizacion(boolean limpiarCotizacion) {
		this.limpiarCotizacion = limpiarCotizacion;
	}
	public Long getIdCotizacionReserva() {
		return idCotizacionReserva;
	}
	public void setIdCotizacionReserva(Long idCotizacionReserva) {
		this.idCotizacionReserva = idCotizacionReserva;
	}
	public String getNombrePaquete() {
		return nombrePaquete;
	}
	public void setNombrePaquete(String nombrePaquete) {
		this.nombrePaquete = nombrePaquete;
	}
	public String getUrlCotiza() {
		return urlCotiza;
	}
	public void setUrlCotiza(String urlCotiza) {
		this.urlCotiza = urlCotiza;
	}
	public String getNombreAseguradoraTxt() {
		return nombreAseguradoraTxt;
	}

	public void setNombreAseguradoraTxt(String nombreAseguradoraTxt) {
		this.nombreAseguradoraTxt = nombreAseguradoraTxt;
	}

	public String getNombreAseguradora() {
		return nombreAseguradora;
	}

	public void setNombreAseguradora(String nombreAseguradora) {
		this.nombreAseguradora = nombreAseguradora;
	}

	public Long getIdCotizacionMultiple() {
		return idCotizacionMultiple;
	}

	public void setIdCotizacionMultiple(Long idCotizacionMultiple) {
		this.idCotizacionMultiple = idCotizacionMultiple;
	}

	public List<MultiCotizacionBean> getListaMultiAseguradoras() {
		if(listaMultiAseguradoras ==null){
			listaMultiAseguradoras = new ArrayList<MultiCotizacionBean>();
		}
		return listaMultiAseguradoras;
	}

	public void setListaMultiAseguradoras(
			List<MultiCotizacionBean> listaMultiAseguradoras) {
		this.listaMultiAseguradoras = listaMultiAseguradoras;
	}



//	public Long getIdTipoSeguro() {
//		return idTipoSeguro;
//	}
//
//	public void setIdTipoSeguro(Long idTipoSeguro) {
//		this.idTipoSeguro = idTipoSeguro;
//	}

	public String getIsTipoSeguro() {
		return isTipoSeguro;
	}

	public void setIsTipoSeguro(String isTipoSeguro) {
		this.isTipoSeguro = isTipoSeguro;
	}

	public Long getIdUsr() {
		if(getUser() == null)
			return null;
		return getUser().getIdUsuario();
	}	
	
	private int tipoSeguro;

	public int getTipoSeguro() {
		return tipoSeguro;
	}

	public void setTipoSeguro(int tipoSeguro) {
		this.tipoSeguro = tipoSeguro;
	}

	public List<PagoBean> getPagos() {
		initCotiza();
		return cotiza.getPagos();
	}

	public void setPagos(List<PagoBean> pagos) {
		initCotiza();
		cotiza.setPagos(pagos);
	}
	
	public PagoBean getPago(int index)
	{
		if(getPagos() == null)
			setPagos(new ArrayList<PagoBean>());
		if(getPagos().size() <= index)
		{	
			for(int i = getPagos().size(); i <= index; i++)
				getPagos().add(i, new PagoBean());	
		}			
		return getPagos().get(index);
	}
		
	public AccesorioFinanciableBean getAccFinan(int index)
	{
		initCotiza();
		return cotiza.getAccFinan(index);
	}

	public List<ClaveDescripcion> getListaIva() {
		return listaIva;
	}

	public void setListaIva(List<ClaveDescripcion> listaIva) {
		this.listaIva = listaIva;
	}

	public List<ClaveDescripcion> getListaTarifas() {
		return listaTarifas;
	}

	public void setListaTarifas(List<ClaveDescripcion> listaTarifas) {
		this.listaTarifas = listaTarifas;
	}

	public List<ClaveDescripcion> getListaDesProveedor() {
		return listaDesProveedor;
	}

	public void setListaDesProveedor(List<ClaveDescripcion> listaDesProveedor) {
		this.listaDesProveedor = listaDesProveedor;
	}

	public List<ClaveDescripcion> getListaProveedor() {
		return listaProveedor;
	}

	public void setListaProveedor(List<ClaveDescripcion> listaProveedor) {
		this.listaProveedor = listaProveedor;
	}
	
	public String getImpEnganche() {
		if(impEnganche==null)
			impEnganche="0";
		return impEnganche;
	}

	public void setImpEnganche(String impEnganche) {
		this.impEnganche = impEnganche;
	}

	public String getImporte() {
		if(importe==null)
			importe="0";
		return importe;
	}

	public void setImporte(String importe) {
		this.importe = importe;
	}

	public String getMensualidadAnual() {
		if(mensualidadAnual==null)
			mensualidadAnual="0";
		return mensualidadAnual;
	}

	public void setMensualidadAnual(String mensualidadAnual) {
		this.mensualidadAnual = mensualidadAnual;
	}

	public String getMeses() {		
		return meses;
	}

	public void setMeses(String meses) {
		this.meses = meses;
	}

	public String getPagoInicial() {
		if(pagoInicial==null)
			pagoInicial="0";
		return pagoInicial;
	}

	public void setPagoInicial(String pagoInicial) {
		this.pagoInicial = pagoInicial;
	}

	public String getPlazoSegMaxVida() {
		if(plazoSegMaxVida == null)
			plazoSegMaxVida = "1";
		return plazoSegMaxVida;
	}

	public void setPlazoSegMaxVida(String plazoSeguro) {
		this.plazoSegMaxVida = plazoSeguro;
	}

	public String getConPagos() {
		return conPagos;
	}

	public void setConPagos(String conPagos) {
		this.conPagos = conPagos;
	}

	public String getSinPagos() {
		if(sinPagos==null)
			sinPagos="0";
		return sinPagos;
	}

	public void setSinPagos(String sinPagos) {
		this.sinPagos = sinPagos;
	}

	public String getTotalFinanciar() {
		if(totalFinanciar==null)
			totalFinanciar="0";
		return totalFinanciar;
	}

	public void setTotalFinanciar(String totalFinanciar) {
		this.totalFinanciar = totalFinanciar;
	}

	public String getVendedor() {
		return vendedor;
	}

	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}

	public String getNomProv() {
		return nomProv;
	}

	public void setNomProv(String nomProv) {
		this.nomProv = nomProv;
	}

	public String getProvRfc() {
		return provRfc;
	}

	public void setProvRfc(String provRfc) {
		this.provRfc = provRfc;
	}

	public String getBancos() {
		return bancos;
	}

	public void setBancos(String bancos) {
		this.bancos = bancos;
	}

	public String getDomiciliado() {
		if(domiciliado == null)
			domiciliado = "S";
		return domiciliado;
	}

	public void setDomiciliado(String domiciliado) {
		this.domiciliado = domiciliado;
	}

	public String getIdCondicion() {
		return idCondicion;
	}

	public void setIdCondicion(String idCondicion) {
		this.idCondicion = idCondicion;
	}

	public String getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(String idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public String getImporteTotal() 
	{
		return importeTotal;
	}

	public void setImporteTotal(String importeTotal) {
		this.importeTotal = importeTotal;
	}

	public String getIva() {
		if(iva == null)
			iva = "1";
		return iva;
	}

	public void setIva(String iva) {
		this.iva = iva;
	}

	public String getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(String mensualidad) {
		this.mensualidad = mensualidad;
	}

	public String getMoneda() {
		if(moneda == null)
			moneda = "1";
		return moneda;
	}

	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}

	public String getTarifas() {
		return tarifas;
	}

	public void setTarifas(String tarifas) {
		this.tarifas = tarifas;
	}

	public String getTipoCuenta() {
		return tipoCuenta;
	}

	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

	public String getTxtCuenta1() {
		return txtCuenta1;
	}

	public void setTxtCuenta1(String txtCuenta1) {
		this.txtCuenta1 = txtCuenta1;
	}

	public String getTxtCuenta10() {
		return txtCuenta10;
	}

	public void setTxtCuenta10(String txtCuenta10) {
		this.txtCuenta10 = txtCuenta10;
	}

	public String getTxtCuenta11() {
		return txtCuenta11;
	}

	public void setTxtCuenta11(String txtCuenta11) {
		this.txtCuenta11 = txtCuenta11;
	}

	public String getTxtCuenta12() {
		return txtCuenta12;
	}

	public void setTxtCuenta12(String txtCuenta12) {
		this.txtCuenta12 = txtCuenta12;
	}

	public String getTxtCuenta13() {
		return txtCuenta13;
	}


	public void setTxtCuenta13(String txtCuenta13) {
		this.txtCuenta13 = txtCuenta13;
	}

	public String getTxtCuenta14() {
		return txtCuenta14;
	}

	public void setTxtCuenta14(String txtCuenta14) {
		this.txtCuenta14 = txtCuenta14;
	}

	public String getTxtCuenta15() {
		return txtCuenta15;
	}

	public void setTxtCuenta15(String txtCuenta15) {
		this.txtCuenta15 = txtCuenta15;
	}

	public String getTxtCuenta16() {
		return txtCuenta16;
	}

	public void setTxtCuenta16(String txtCuenta16) {
		this.txtCuenta16 = txtCuenta16;
	}

	public String getTxtCuenta17() {
		return txtCuenta17;
	}

	public void setTxtCuenta17(String txtCuenta17) {
		this.txtCuenta17 = txtCuenta17;
	}

	public String getTxtCuenta18() {
		return txtCuenta18;
	}

	public void setTxtCuenta18(String txtCuenta18) {
		this.txtCuenta18 = txtCuenta18;
	}

	public String getTxtCuenta2() {
		return txtCuenta2;
	}

	public void setTxtCuenta2(String txtCuenta2) {
		this.txtCuenta2 = txtCuenta2;
	}

	public String getTxtCuenta3() {
		return txtCuenta3;
	}

	public void setTxtCuenta3(String txtCuenta3) {
		this.txtCuenta3 = txtCuenta3;
	}

	public String getTxtCuenta4() {
		return txtCuenta4;
	}

	public void setTxtCuenta4(String txtCuenta4) {
		this.txtCuenta4 = txtCuenta4;
	}

	public String getTxtCuenta5() {
		return txtCuenta5;
	}

	public void setTxtCuenta5(String txtCuenta5) {
		this.txtCuenta5 = txtCuenta5;
	}

	public String getTxtCuenta6() {
		return txtCuenta6;
	}

	public void setTxtCuenta6(String txtCuenta6) {
		this.txtCuenta6 = txtCuenta6;
	}

	public String getTxtCuenta7() {
		return txtCuenta7;
	}

	public void setTxtCuenta7(String txtCuenta7) {
		this.txtCuenta7 = txtCuenta7;
	}

	public String getTxtCuenta8() {
		return txtCuenta8;
	}

	public void setTxtCuenta8(String txtCuenta8) {
		this.txtCuenta8 = txtCuenta8;
	}

	public String getTxtCuenta9() {
		return txtCuenta9;
	}

	public void setTxtCuenta9(String txtCuenta9) {
		this.txtCuenta9 = txtCuenta9;
	}

	public String getTxtValCuenta1() {
		return txtValCuenta1;
	}
	public void setTxtValCuenta1(String txtValCuenta1) {
		this.txtValCuenta1 = txtValCuenta1;
	}
	public String getTxtValCuenta2() {
		return txtValCuenta2;
	}
	public void setTxtValCuenta2(String txtValCuenta2) {
		this.txtValCuenta2 = txtValCuenta2;
	}
	public String getTxtValCuenta3() {
		return txtValCuenta3;
	}
	public void setTxtValCuenta3(String txtValCuenta3) {
		this.txtValCuenta3 = txtValCuenta3;
	}
	public String getTxtValCuenta4() {
		return txtValCuenta4;
	}
	public void setTxtValCuenta4(String txtValCuenta4) {
		this.txtValCuenta4 = txtValCuenta4;
	}
	public String getTxtValCuenta5() {
		return txtValCuenta5;
	}
	public void setTxtValCuenta5(String txtValCuenta5) {
		this.txtValCuenta5 = txtValCuenta5;
	}
	public String getTxtValCuenta6() {
		return txtValCuenta6;
	}
	public void setTxtValCuenta6(String txtValCuenta6) {
		this.txtValCuenta6 = txtValCuenta6;
	}
	public String getTxtValCuenta7() {
		return txtValCuenta7;
	}
	public void setTxtValCuenta7(String txtValCuenta7) {
		this.txtValCuenta7 = txtValCuenta7;
	}
	public String getTxtValCuenta8() {
		return txtValCuenta8;
	}
	public void setTxtValCuenta8(String txtValCuenta8) {
		this.txtValCuenta8 = txtValCuenta8;
	}
	public String getTxtValCuenta9() {
		return txtValCuenta9;
	}
	public void setTxtValCuenta9(String txtValCuenta9) {
		this.txtValCuenta9 = txtValCuenta9;
	}
	public String getTxtValCuenta10() {
		return txtValCuenta10;
	}
	public void setTxtValCuenta10(String txtValCuenta10) {
		this.txtValCuenta10 = txtValCuenta10;
	}
	public String getTxtValCuenta11() {
		return txtValCuenta11;
	}
	public void setTxtValCuenta11(String txtValCuenta11) {
		this.txtValCuenta11 = txtValCuenta11;
	}
	public String getTxtValCuenta12() {
		return txtValCuenta12;
	}
	public void setTxtValCuenta12(String txtValCuenta12) {
		this.txtValCuenta12 = txtValCuenta12;
	}
	public String getTxtValCuenta13() {
		return txtValCuenta13;
	}
	public void setTxtValCuenta13(String txtValCuenta13) {
		this.txtValCuenta13 = txtValCuenta13;
	}
	public String getTxtValCuenta14() {
		return txtValCuenta14;
	}
	public void setTxtValCuenta14(String txtValCuenta14) {
		this.txtValCuenta14 = txtValCuenta14;
	}
	public String getTxtValCuenta15() {
		return txtValCuenta15;
	}
	public void setTxtValCuenta15(String txtValCuenta15) {
		this.txtValCuenta15 = txtValCuenta15;
	}
	public String getTxtValCuenta16() {
		return txtValCuenta16;
	}
	public void setTxtValCuenta16(String txtValCuenta16) {
		this.txtValCuenta16 = txtValCuenta16;
	}
	public String getTxtValCuenta17() {
		return txtValCuenta17;
	}
	public void setTxtValCuenta17(String txtValCuenta17) {
		this.txtValCuenta17 = txtValCuenta17;
	}
	public String getTxtValCuenta18() {
		return txtValCuenta18;
	}
	public void setTxtValCuenta18(String txtValCuenta18) {
		this.txtValCuenta18 = txtValCuenta18;
	}
	public String getTxtNombreCuenta() {
		return txtNombreCuenta;
	}
	public void setTxtNombreCuenta(String txtNombreCuenta) {
		this.txtNombreCuenta = txtNombreCuenta;
	}
	public List<ClaveDescripcion> getListaBanco() {
		return listaBanco;
	}

	public void setListaBanco(List<ClaveDescripcion> listaBanco) {
		this.listaBanco = listaBanco;
	}

	public List<ClaveDescripcion> getIdsBanco() {
		return idsBanco;
	}

	public void setIdsBanco(List<ClaveDescripcion> idsBanco) {
		this.idsBanco = idsBanco;
	}

	public List<ClaveDescripcion> getListaTipoCta() {
		return listaTipoCta;
	}

	public void setListaTipoCta(List<ClaveDescripcion> listaTipoCta) {
		this.listaTipoCta = listaTipoCta;
	}
	
	public String getIniPlazo() {
		return iniPlazo;
	}

	public void setIniPlazo(String iniPlazo) {
		this.iniPlazo = iniPlazo;
	}

	public String getFinPlazo() {
		return finPlazo;
	}

	public void setFinPlazo(String finPlazo) {
		this.finPlazo = finPlazo;
	}

	public String getConfia() {
		return confia;
	}

	public void setConfia(String confia) {
		this.confia = confia;
	}

	public String getTextra() {
		return textra;
	}

	public void setTextra(String textra) {
		this.textra = textra;
	}
	public String getTconf() {
		return tconf;
	}

	public void setTconf(String tconf) {
		this.tconf = tconf;
	}
	public String getFocus() {
		return focus;
	}

	public void setFocus(String focus) {
		this.focus = focus;
	}
	public String getTotal(int field)
	{
		double monto=0;
		for(int i=0;i< getPagos().size();i++)
		{
			PagoBean pago = getPagos().get(i);
			if(field == 0)
				monto += pago.getInsol();
			if(field == 1)
				monto += pago.getAmor();
			if(field == 2)
				monto += pago.getInter();
			if(field == 3)
				monto += pago.getIva();
			if(field == 4)
				monto += pago.getExtra();
			if(field == 5)
				monto += pago.getMensual();
		}
		return "$ " + Double.toString(Parser.round(monto));
	}
	public String getExtra() {
		return extra;
	}

	public void setExtra(String extra) {
		this.extra = extra;
	}
/*
	public String getHinPlazo() {
		return hinPlazo;
	}

	public void setHinPlazo(String hinPlazo) {
		this.hinPlazo = hinPlazo;
	}

	public String getHfiPlazo() {
		return hfiPlazo;
	}

	public void setHfiPlazo(String hfiPlazo) {
		this.hfiPlazo = hfiPlazo;
	}
*/
	
	public String getNumeroCuenta() {
		return (getTxtCuenta1().trim() + getTxtCuenta2().trim() + getTxtCuenta3().trim() + getTxtCuenta4().trim() + 
			getTxtCuenta5().trim() + getTxtCuenta6().trim() + getTxtCuenta7().trim() + getTxtCuenta8().trim() + 
			getTxtCuenta9().trim() + getTxtCuenta10().trim() + getTxtCuenta11().trim() + getTxtCuenta12().trim() + 
			getTxtCuenta13().trim() + getTxtCuenta14().trim() + getTxtCuenta15().trim()+ getTxtCuenta16().trim() + 
			getTxtCuenta17().trim() + getTxtCuenta18().trim());
	}

	public String getValNumeroCuenta() {
		return (getTxtValCuenta1().trim() + getTxtValCuenta2().trim() + getTxtValCuenta3().trim() + getTxtValCuenta4().trim() + 
			getTxtValCuenta5().trim() + getTxtValCuenta6().trim() + getTxtValCuenta7().trim() + getTxtValCuenta8().trim() + 
			getTxtValCuenta9().trim() + getTxtValCuenta10().trim() + getTxtValCuenta11().trim() + getTxtValCuenta12().trim() + 
			getTxtValCuenta13().trim() + getTxtValCuenta14().trim() + getTxtValCuenta15().trim()+ getTxtValCuenta16().trim() + 
			getTxtValCuenta17().trim() + getTxtValCuenta18().trim());
	}
	
	public List<AccesorioFinanciableBean> getListAccFinan() 
	{
		initCotiza();
		return cotiza.getListAccFinan();
	}

	public void setListAccFinan(List<AccesorioFinanciableBean> listAccFinan) 
	{
		initCotiza();
		cotiza.setListAccFinan(listAccFinan);
	}
/*
	public AmortizadorBean getAmortiza() {
		if(amortiza == null)
			amortiza = new AmortizadorBean();
		return amortiza;
	}

	public void setAmortiza(AmortizadorBean amortiza) {
		this.amortiza = amortiza;
	}
	*/
	
	public void setPlazo(Long plazo)
	{
		if(plazo == null)
			return;
		setPlazo(plazo.intValue());
	}
		
	public String getPagoInicialSeguro() {
		return pagoInicialSeguro;
	}

	public void setPagoInicialSeguro(String pagoInicialSeguro) {
		this.pagoInicialSeguro = pagoInicialSeguro;
	}
/*
	public int getCotizarSeguro() {
		return cotizarSeguro;
	}

	public void setCotizarSeguro(int cotizarSeguro) {
		this.cotizarSeguro = cotizarSeguro;
	}
*/
	public void setFacturado(String facturado) {
		this.facturado = facturado;
	}

	public String getFacturado() {
		return facturado;
	}
	
	public void initCotiza()
	{
		if(cotiza == null)
			cotiza = new CotizadorBean();
	}
	public void initFactura()
	{
		if(factura == null)
			factura = new FacturaBean();
	}	
	
	public CotizadorBean getCotiza() {
		return cotiza;
	}

	public void setCotiza(CotizadorBean cotiza) {
		this.cotiza = cotiza;
	}

	public FacturaBean getFactura() {
		return factura;
	}

	public void setFactura(FacturaBean factura) {
		this.factura = factura;
	}

	public int getPlazo()
	{
		if(cotiza == null || cotiza.getAmortiza() == null)
			return 0;
		return cotiza.getAmortiza().getPlazo();
	}
	
	public void setPlazo(int plazo)
	{
		if(cotiza == null)
			cotiza = new CotizadorBean();
		if(cotiza.getAmortiza() == null)
			cotiza.setAmortiza(new AmortizadorBean());
		cotiza.getAmortiza().setPlazo(plazo);
	}

	public String getPerEnganche() {
		return perEnganche;
	}

	public void setPerEnganche(String perEnganche) {
		this.perEnganche = perEnganche;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public String getExento() {
		return exento;
	}

	public void setExento(String exento) {
		this.exento = exento;
	}

	public String getTxtUsado() {
		return txtUsado;
	}

	public void setTxtUsado(String txtUsado) {
		this.txtUsado = txtUsado;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public MultiCotizacionBean getCotizacionLorant() {
		return cotizacionLorant;
	}
	public void setCotizacionLorant(MultiCotizacionBean cotizacionLorant) {
		this.cotizacionLorant = cotizacionLorant;
	}
	public Double getDerechoPoliza() {
		return derechoPoliza;
	}
	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}
	public Long getIdTipoBroker() {
		return idTipoBroker;
	}
	public void setIdTipoBroker(Long idTipoBroker) {
		this.idTipoBroker = idTipoBroker;
	}
	public Prospecto getProspectoSave() {
		return prospectoSave;
	}
	public void setProspectoSave(Prospecto prospectoSave) {
		this.prospectoSave = prospectoSave;
	}
	public Prospecto getProspectoInactive() {
		return prospectoInactive;
	}
	public void setProspectoInactive(Prospecto prospectoInactive) {
		this.prospectoInactive = prospectoInactive;
	}
	public String getAseguradoraID() {
		return aseguradoraID;
	}
	public void setAseguradoraID(String aseguradoraID) {
		this.aseguradoraID = aseguradoraID;
	}
	public String getTxtRfc() {
		return txtRfc;
	}
	public void setTxtRfc(String txtRfc) {
		this.txtRfc = txtRfc;
	}
	public String getBandera() {
		return bandera;
	}
	public void setBandera(String bandera) {
		this.bandera = bandera;
	}
	public String getMontoBeneficiaMensual() {
		return montoBeneficiaMensual;
	}
	public void setMontoBeneficiaMensual(String montoBeneficiaMensual) {
		this.montoBeneficiaMensual = montoBeneficiaMensual;
	}
	public boolean isGarantiaEstetica() {
		return garantiaEstetica;
	}
	public void setGarantiaEstetica(boolean garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}
	public Long getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(Long tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public Double getPrimaNeta() {
		return primaNeta;
	}
	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}
	public Double getIvaPrimaNeta() {
		return ivaPrimaNeta;
	}
	public void setIvaPrimaNeta(Double ivaPrimaNeta) {
		this.ivaPrimaNeta = ivaPrimaNeta;
	}
	public String getMontoSeguroVida() {
		return montoSeguroVida;
	}
	public void setMontoSeguroVida(String montoSeguroVida) {
		this.montoSeguroVida = montoSeguroVida;
	}
//	public String getComisionInteresTotal() {
//		return comisionInteresTotal;
//	}
//	public void setComisionInteresTotal(String comisionInteresTotal) {
//		this.comisionInteresTotal = comisionInteresTotal;
//	}
//	public String getComisionIvaTotal() {
//		return comisionIvaTotal;
//	}
//	public void setComisionIvaTotal(String comisionIvaTotal) {
//		this.comisionIvaTotal = comisionIvaTotal;
//	}
	public String getComisioInterIva() {
		return comisioInterIva;
	}
	public void setComisioInterIva(String comisioInterIva) {
		this.comisioInterIva = comisioInterIva;
	}
	public String getMontoPlusKey() {
		return montoPlusKey;
	}
	public void setMontoPlusKey(String montoPlusKey) {
		this.montoPlusKey = montoPlusKey;
	}
	public String getHabilita() {
		return habilita;
	}

	public void setHabilita(String habilita) {
		this.habilita = habilita;
	}
	public String getMontoLlantaRin() {
		return montoLlantaRin;
	}
	public void setMontoLlantaRin(String montoLlantaRin) {
		this.montoLlantaRin = montoLlantaRin;
	}
	public Double getMontoSubsecuentes() {
		return montoSubsecuentes;
	}
	public void setMontoSubsecuentes(Double montoSubsecuentes) {
		this.montoSubsecuentes = montoSubsecuentes;
	}
	public String getNumeroCuentaAgencia() {
		return numeroCuentaAgencia;
	}
	public void setNumeroCuentaAgencia(String numeroCuentaAgencia) {
		this.numeroCuentaAgencia = numeroCuentaAgencia;
	}
	public Double getDerechoPolizaSubsecuentes() {
		return derechoPolizaSubsecuentes;
	}
	public void setDerechoPolizaSubsecuentes(Double derechoPolizaSubsecuentes) {
		this.derechoPolizaSubsecuentes = derechoPolizaSubsecuentes;
	}
	public Double getIvaPolizaSubsecuentes() {
		return ivaPolizaSubsecuentes;
	}
	public void setIvaPolizaSubsecuentes(Double ivaPolizaSubsecuentes) {
		this.ivaPolizaSubsecuentes = ivaPolizaSubsecuentes;
	}
	public Double getPrimaNetaPolizaSubsecuentes() {
		return primaNetaPolizaSubsecuentes;
	}
	public void setPrimaNetaPolizaSubsecuentes(Double primaNetaPolizaSubsecuentes) {
		this.primaNetaPolizaSubsecuentes = primaNetaPolizaSubsecuentes;
	}
	public boolean isEmpleadoCibancoActivo() {
		return empleadoCibancoActivo;
	}
	public void setEmpleadoCibancoActivo(boolean empleadoCibancoActivo) {
		this.empleadoCibancoActivo = empleadoCibancoActivo;
	}
	public boolean isBanSeguroVidaIntegrado() {
		return banSeguroVidaIntegrado;
	}
	public void setBanSeguroVidaIntegrado(boolean banSeguroVidaIntegrado) {
		this.banSeguroVidaIntegrado = banSeguroVidaIntegrado;
	}
	public String getTxtMontoSeguroVidaIntegrado() {
		return txtMontoSeguroVidaIntegrado;
	}
	public void setTxtMontoSeguroVidaIntegrado(String txtMontoSeguroVidaIntegrado) {
		this.txtMontoSeguroVidaIntegrado = txtMontoSeguroVidaIntegrado;
	}
	public String getTxtMontoAsistFuneraria() {
		return txtMontoAsistFuneraria;
	}
	public void setTxtMontoAsistFuneraria(String txtMontoAsistFuneraria) {
		this.txtMontoAsistFuneraria = txtMontoAsistFuneraria;
	}
	public boolean isExcepcionEdadVida() {
		return excepcionEdadVida;
	}
	public void setExcepcionEdadVida(boolean excepcionEdadVida) {
		this.excepcionEdadVida = excepcionEdadVida;
	}
	
	
	
}
