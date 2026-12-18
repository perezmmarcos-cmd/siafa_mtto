package finanmadrid.forms.cobranza.masivo;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import finanmadrid.beans.apertura.pfisicas.infLaboral.EmpleoBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;

@SuppressWarnings("serial")
public class ReestructuraCobranzaForm extends ActivacionForm   {
	
	private String idProsOper = "";
	private Long   idPersona;
	private Double mensualidadCovid;
	private Double mensualidadNormal;
	
	private String numeroContratoNuevo;
	private String solicitudNuevo;
	
	private String propietario;
	private String estatus;
	
	private Double auto;
	private Double seguroVidaFinan;
	private Double seguroAutoFinan;
	private Double comisionApertura;
	private Double localizador;
	private Double garantiaExtendida;
	private Double accesorios;
	private Double otrosGastos;	
	private Double asistenciaIntegral;
	private Double garantiaEstetica;
	private Double totalFinanciado;
	
	private Double pendienteComisionInteres;
	private Double cobradoComisionInteres;
	private Double origenComisionInteres;
	private Double totalDeuda;
	private Double pendienteCapital;
	
	private String tarifas;
	private List<ClaveDescripcion> listaTarifas = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> plazoExtendidoLista;
	private Long cboPlazoExtendido;
	private Double tarifaReestructuraTxt;
	private Long plazoReestrucuturaTxt;
	
	private Cotizaciones cotizacion;
	private Vehiculos vehiculo;
	private List<SqlConsultaDomicilios> domicilios;
	private List<Telefonos> telefonos;
	private  Map<Integer, EmpleoBean> empleos;

	private Double brutosTxt;
	private Double netoTxt;
	private Double variableTxt;
	private Double otrosIngresosTxt;
	
	private String ingresoOtroConceptoTxt;
	private String ingresoBienRaizOtroConceptoTxt;
	
	private String txtBanco;
	private String txtCuenta;
	
	private String nombreCompleto;
	private String mensajeReestructuras;
	private Long   tipoPersona;
	private String botonFormalizacion;
    private String botonCobranza;
    private String botonAnalisis;
    
    private String fechaFinNuevoContrato;
    
    private String comentarioAnalisis;
    private String comentarioCobranza;
    
    private String laboralesAnterioresViejosInactivo;
    private String laboralesAnterioresViejosInactivoDirecion;
   
	public String getLaboralesAnterioresViejosInactivoDirecion() {
		return laboralesAnterioresViejosInactivoDirecion;
	}

	public void setLaboralesAnterioresViejosInactivoDirecion(
			String laboralesAnterioresViejosInactivoDirecion) {
		this.laboralesAnterioresViejosInactivoDirecion = laboralesAnterioresViejosInactivoDirecion;
	}

	public String getLaboralesAnterioresViejosInactivo() {
		return laboralesAnterioresViejosInactivo;
	}

	public void setLaboralesAnterioresViejosInactivo(
			String laboralesAnterioresViejosInactivo) {
		this.laboralesAnterioresViejosInactivo = laboralesAnterioresViejosInactivo;
	}

	public String getBotonAnalisis() {
		return botonAnalisis;
	}

	public void setBotonAnalisis(String botonAnalisis) {
		this.botonAnalisis = botonAnalisis;
	}

	public String getComentarioAnalisis() {
		return comentarioAnalisis;
	}

	public void setComentarioAnalisis(String comentarioAnalisis) {
		this.comentarioAnalisis = comentarioAnalisis;
	}

	public String getComentarioCobranza() {
		return comentarioCobranza;
	}

	public void setComentarioCobranza(String comentarioCobranza) {
		this.comentarioCobranza = comentarioCobranza;
	}

	public Double getPendienteCapital() {
		return pendienteCapital;
	}

	public void setPendienteCapital(Double pendienteCapital) {
		this.pendienteCapital = pendienteCapital;
	}

	public String getFechaFinNuevoContrato() {
		return fechaFinNuevoContrato;
	}

	public void setFechaFinNuevoContrato(String fechaFinNuevoContrato) {
		this.fechaFinNuevoContrato = fechaFinNuevoContrato;
	}

	public String getBotonFormalizacion() {
		return botonFormalizacion;
	}

	public void setBotonFormalizacion(String botonFormalizacion) {
		this.botonFormalizacion = botonFormalizacion;
	}

	public String getBotonCobranza() {
		return botonCobranza;
	}

	public void setBotonCobranza(String botonCobranza) {
		this.botonCobranza = botonCobranza;
	}

	public Double getMensualidadCovid() {
		return mensualidadCovid;
	}

	public void setMensualidadCovid(Double mensualidadCovid) {
		this.mensualidadCovid = mensualidadCovid;
	}

	public Double getMensualidadNormal() {
		return mensualidadNormal;
	}

	public void setMensualidadNormal(Double mensualidadNormal) {
		this.mensualidadNormal = mensualidadNormal;
	}

	public Long getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public Double getTarifaReestructuraTxt() {
		return tarifaReestructuraTxt;
	}

	public void setTarifaReestructuraTxt(Double tarifaReestructuraTxt) {
		this.tarifaReestructuraTxt = tarifaReestructuraTxt;
	}

	public Long getPlazoReestrucuturaTxt() {
		return plazoReestrucuturaTxt;
	}

	public void setPlazoReestrucuturaTxt(Long plazoReestrucuturaTxt) {
		this.plazoReestrucuturaTxt = plazoReestrucuturaTxt;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public String getMensajeReestructuras() {
		return mensajeReestructuras;
	}

	public void setMensajeReestructuras(String mensajeReestructuras) {
		this.mensajeReestructuras = mensajeReestructuras;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}

	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}

	public String getNumeroContratoNuevo() {
		return numeroContratoNuevo;
	}

	public void setNumeroContratoNuevo(String numeroContratoNuevo) {
		this.numeroContratoNuevo = numeroContratoNuevo;
	}

	public String getSolicitudNuevo() {
		return solicitudNuevo;
	}

	public void setSolicitudNuevo(String solicitudNuevo) {
		this.solicitudNuevo = solicitudNuevo;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Long getCboPlazoExtendido() {
		return cboPlazoExtendido;
	}

	public void setCboPlazoExtendido(Long cboPlazoExtendido) {
		this.cboPlazoExtendido = cboPlazoExtendido;
	}

	public List<ClaveDescripcion> getPlazoExtendidoLista() {
		if(plazoExtendidoLista==null){
			plazoExtendidoLista = new ArrayList<ClaveDescripcion>();
		}
		return plazoExtendidoLista;
	}

	public void setPlazoExtendidoLista(List<ClaveDescripcion> plazoExtendidoLista) {
		this.plazoExtendidoLista = plazoExtendidoLista;
	}

	public String getTxtBanco() {
		return txtBanco;
	}

	public void setTxtBanco(String txtBanco) {
		this.txtBanco = txtBanco;
	}

	public String getTxtCuenta() {
		return txtCuenta;
	}

	public void setTxtCuenta(String txtCuenta) {
		this.txtCuenta = txtCuenta;
	}

	public Double getBrutosTxt() {
		return brutosTxt;
	}

	public void setBrutosTxt(Double brutosTxt) {
		this.brutosTxt = brutosTxt;
	}

	public Double getNetoTxt() {
		return netoTxt;
	}

	public void setNetoTxt(Double netoTxt) {
		this.netoTxt = netoTxt;
	}

	public Double getVariableTxt() {
		return variableTxt;
	}

	public void setVariableTxt(Double variableTxt) {
		this.variableTxt = variableTxt;
	}

	public Double getOtrosIngresosTxt() {
		return otrosIngresosTxt;
	}

	public void setOtrosIngresosTxt(Double otrosIngresosTxt) {
		this.otrosIngresosTxt = otrosIngresosTxt;
	}

	public String getIngresoOtroConceptoTxt() {
		return ingresoOtroConceptoTxt;
	}

	public void setIngresoOtroConceptoTxt(String ingresoOtroConceptoTxt) {
		this.ingresoOtroConceptoTxt = ingresoOtroConceptoTxt;
	}

	public String getIngresoBienRaizOtroConceptoTxt() {
		return ingresoBienRaizOtroConceptoTxt;
	}

	public void setIngresoBienRaizOtroConceptoTxt(
			String ingresoBienRaizOtroConceptoTxt) {
		this.ingresoBienRaizOtroConceptoTxt = ingresoBienRaizOtroConceptoTxt;
	}

	public Map<Integer, EmpleoBean> getEmpleos() {
		return empleos;
	}

	public void setEmpleos(Map<Integer, EmpleoBean> empleos) {
		this.empleos = empleos;
	}
	
	public List<Telefonos> getTelefonos() {
		return telefonos;
	}

	public void setTelefonos(List<Telefonos> telefonos) {
		this.telefonos = telefonos;
	}

	public List<SqlConsultaDomicilios> getDomicilios() {
		return domicilios;
	}

	public void setDomicilios(List<SqlConsultaDomicilios> domicilios) {
		this.domicilios = domicilios;
	}

	public Cotizaciones getCotizacion() {
		if (cotizacion == null){
			cotizacion = new Cotizaciones();
		}
		return cotizacion;
	}


	public void setCotizacion(Cotizaciones cotizacion) {
		this.cotizacion = cotizacion;
	}

	public Vehiculos getVehiculo() {
		if (vehiculo == null){
			vehiculo = new Vehiculos();
		}
		return vehiculo;
	}

	public void setVehiculo(Vehiculos vehiculo) {
		this.vehiculo = vehiculo;
	}




	public Double getPorcentajeEnganche(){
		double indice = 0.0;
		if (cotizacion.getValorVehiculo() != null && cotizacion.getEnganche() != null){
			indice = (cotizacion.getEnganche() * 100) / cotizacion.getValorVehiculo(); 
		}
		return indice;
	}
	
	
	
	
	public String getTarifas() {
		return tarifas;
	}
	public void setTarifas(String tarifas) {
		this.tarifas = tarifas;
	}
	public Double getTotalDeuda() {
		return totalDeuda;
	}
	public void setTotalDeuda(Double totalDeuda) {
		this.totalDeuda = totalDeuda;
	}
	public List<ClaveDescripcion> getListaTarifas() {
		return listaTarifas;
	}
	public void setListaTarifas(List<ClaveDescripcion> listaTarifas) {
		this.listaTarifas = listaTarifas;
	}
	public Double getPendienteComisionInteres() {
		return pendienteComisionInteres;
	}
	public void setPendienteComisionInteres(Double pendienteComisionInteres) {
		this.pendienteComisionInteres = pendienteComisionInteres;
	}
	public Double getCobradoComisionInteres() {
		return cobradoComisionInteres;
	}
	public void setCobradoComisionInteres(Double cobradoComisionInteres) {
		this.cobradoComisionInteres = cobradoComisionInteres;
	}
	public Double getOrigenComisionInteres() {
		return origenComisionInteres;
	}
	public void setOrigenComisionInteres(Double origenComisionInteres) {
		this.origenComisionInteres = origenComisionInteres;
	}
	
	public Double getTotalFinanciado() {
		return totalFinanciado;
	}
	public void setTotalFinanciado(Double totalFinanciado) {
		this.totalFinanciado = totalFinanciado;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Double getAuto() {
		return auto;
	}
	public void setAuto(Double auto) {
		this.auto = auto;
	}
	
	public Double getSeguroVidaFinan() {
		return seguroVidaFinan;
	}

	public void setSeguroVidaFinan(Double seguroVidaFinan) {
		this.seguroVidaFinan = seguroVidaFinan;
	}

	public Double getSeguroAutoFinan() {
		return seguroAutoFinan;
	}

	public void setSeguroAutoFinan(Double seguroAutoFinan) {
		this.seguroAutoFinan = seguroAutoFinan;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}
	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}
	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}
	public Double getAccesorios() {
		return accesorios;
	}
	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}
	public Double getOtrosGastos() {
		return otrosGastos;
	}
	public void setOtrosGastos(Double otrosGastos) {
		this.otrosGastos = otrosGastos;
	}
	public Double getAsistenciaIntegral() {
		return asistenciaIntegral;
	}
	public void setAsistenciaIntegral(Double asistenciaIntegral) {
		this.asistenciaIntegral = asistenciaIntegral;
	}
	public Double getGarantiaEstetica() {
		return garantiaEstetica;
	}
	public void setGarantiaEstetica(Double garantiaEstetica) {
		this.garantiaEstetica = garantiaEstetica;
	}


	
	
	
}
