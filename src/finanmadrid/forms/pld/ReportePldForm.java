package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTimpagoMoraCalculado;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlCalculadoContraAsignado;
import finanmadrid.persistencia.pojo.SqlConsultaDeudaComisionInteres;
import finanmadrid.persistencia.pojo.SqlMalasAplicacionesCobro;
import finanmadrid.persistencia.pojo.SqlVisitados;

public class ReportePldForm  extends BaseForm{
	private static final long serialVersionUID = 1L;
	
	private String fechaInicialAddresses;
	private String fechaFinAddresses;
	private String fechaInicialCustomers;
	private String fechaFinCustomers;
	private String fechaInicialTransactions;
	private String fechaFinTransactions;
	private String fechaInicialAccounts;
	private String fechaFinAccounts;
	private String mensajeCargaExito;
	private String ejecutar;
	private String fechaInicialTransactionsT;
	private String fechaFinTransactionsT;
	
	private Long solicitud;
	private Long estatus;
	private Long idEstatus;
	private Long idPeriodo;
	private Long idPropietario;
	
	//CAT Origen
	private Long idProsOperCat;
	
	private Long idPeriodoFactura;
	private Long idPropietarioFactura;	
	
	private String fechaNacimiento;
	private String nombreRfc;
	private String paternoRfc;
	private String maternoRfc;
	private String rfc;
	private Long   idPersona;
	private List<Fisicas> listaFisicas;
	
	private String razonSocial;
	private String rfcM;
	private Long   idPersonaM;
	private List<Fisicas> listaMorales;
	
	
	private String conjuntoFecha;
	private String conjuntoIdOper;
	
	private String conjuntoIdOperAplicados;
	private String conjuntoIdDetCobroAplicados;
	
	private Long   idProsOperDictamen;
	private String rfcProspecto;
	
	private List<SqlVisitados> listaAplicados;
	private List<SqlVisitados> listaFinales;
	
	private String refernciaDet;
	private Long   idObservacion;
	private String observacion;
	
	private String observacionIdOper;
	private String observacionOcular;
	private String observacionIdOperTxt;
	
	//-parcial de cobros
	
	
	private String idCuenta;
	private String tipoReferencia;
	private String idTransaccion;
	private String idContabilidad;
	private String subIdentificador;
	private String importeDinero;
	private String naturaleza;
	private String reciboConta;
	private String referencia;
	private String reverso;
	
	private String estatusPros;
	private String rolPros;
	private String accesorioPros;
	
	private String idCalidad;
	
	private List<Prospecto>  listaProspectoUnico;
	private String idAccesorio;
	
	private String fechaUno;
	private String fechaDos;
	
	
	private String fechaInicioCovid;
	
	private String fechaInicialCustomersT;
	private String fechaFinCustomersT;
	private String fechaInicialAddressT;
	private String fechaFinAddressT;
	private String fechaInicialAccountT;
	private String fechaFinAccountT; 
	
	private Double comisionForma;
	private Double ivaForma;
	private Long   reciboForma;
	
	private String fechaArranqueComision;
	
	private Long propietarioOperaciones;
	
	private Long idDetCobroReverso;
	private Long numeroReciboReverso;
	private Long idOperReverso;
	private String campoPagoCapital;
	
	private Long idOperTablaDetalle;
	private String fechaFirmaTablaDetalle;
	
	
	private String calle;
	private String tipocalle;
	private String colonia;
	private String cp;
	private String ciudad;
	private String estado;
	private String numeroExt;
	private String numeroInt;
	
	private String telefono;
	private String extension;
	private String lada;
	
	private Double calculoMoratorio;
	private Long   reciboMoratorioCalculado;
	private Long   idOperMoratorioCalculado;
	private Long   idCalculado;
	private List<FmatfTimpagoMoraCalculado> calculoMoratorioList;
	private List<SqlCalculadoContraAsignado> calculadoContraAsignadoList;
	private String fechaEntradaIndividual;
	
	
	private  Long   idBusquedaIva;
	private  Long   claveIva;
	private  String fechaInicioIva;
	private  String fechaFinIva;
	private  Long   tipoCarteraIva;
	
	private Long idContabilidadElimina;
	private Long idTransaccionElimina;
	private String idOperElimina;
	
	private Long idContabilidadConsulta;
	private Long idProsOperPolizaVida;
	
	private Long idServicio;
	private Long tipoServicio;
	private Long idAmbiente;
	private Long idProveedor;
	private String passwordRemoto;
	private Integer timeout;
	
	private Long idGuia;
	private String tablaGuia;
	private String campoGuia;
	private Long idTransaccionGuia;
	private String naturalezaGuia;
	private Long idCuentaGuia;
	private String condicionGuia;
	private Integer idSubIdntificadorGuia;
	
	private FormFile archivoPanelSolar;
	private String nombreArchivoEntrada;
	
	Long idProsOperCovid;
	Double comisionInteresTotalCovid;
	Double comisionIvaTotalCovid;
	Long plazoTablaCovid;
	String fechaInicioCovidDos;
	Long numeroReciboArranqueCovid;
	
	private Long idOperBitac;
	private Long idBitac;;
	private List<FmatfTBitAmortizaModifica> listaBitac;
	
	public List<FmatfTBitAmortizaModifica> getListaBitac() {
		if(listaBitac==null) {
			listaBitac = new ArrayList<FmatfTBitAmortizaModifica>();
		}
		return listaBitac;
	}

	public void setListaBitac(List<FmatfTBitAmortizaModifica> listaBitac) {
		this.listaBitac = listaBitac;
	}

	public Long getIdOperBitac() {
		return idOperBitac;
	}

	public void setIdOperBitac(Long idOperBitac) {
		this.idOperBitac = idOperBitac;
	}
	
	public Long getIdBitac() {
		return idBitac;
	}

	public void setIdBitac(Long idBitac) {
		this.idBitac = idBitac;
	}

	public Long getIdProsOperCovid() {
		return idProsOperCovid;
	}

	public void setIdProsOperCovid(Long idProsOperCovid) {
		this.idProsOperCovid = idProsOperCovid;
	}

	public Double getComisionInteresTotalCovid() {
		return comisionInteresTotalCovid;
	}

	public void setComisionInteresTotalCovid(Double comisionInteresTotalCovid) {
		this.comisionInteresTotalCovid = comisionInteresTotalCovid;
	}

	public Double getComisionIvaTotalCovid() {
		return comisionIvaTotalCovid;
	}

	public void setComisionIvaTotalCovid(Double comisionIvaTotalCovid) {
		this.comisionIvaTotalCovid = comisionIvaTotalCovid;
	}

	public Long getPlazoTablaCovid() {
		return plazoTablaCovid;
	}

	public void setPlazoTablaCovid(Long plazoTablaCovid) {
		this.plazoTablaCovid = plazoTablaCovid;
	}

	public String getFechaInicioCovidDos() {
		return fechaInicioCovidDos;
	}

	public void setFechaInicioCovidDos(String fechaInicioCovidDos) {
		this.fechaInicioCovidDos = fechaInicioCovidDos;
	}

	public Long getNumeroReciboArranqueCovid() {
		return numeroReciboArranqueCovid;
	}

	public void setNumeroReciboArranqueCovid(Long numeroReciboArranqueCovid) {
		this.numeroReciboArranqueCovid = numeroReciboArranqueCovid;
	}

	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}

	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}

	public FormFile getArchivoPanelSolar() {
		return archivoPanelSolar;
	}

	public void setArchivoPanelSolar(FormFile archivoPanelSolar) {
		this.archivoPanelSolar = archivoPanelSolar;
	}

	public Long getIdGuia() {
		return idGuia;
	}

	public void setIdGuia(Long idGuia) {
		this.idGuia = idGuia;
	}

	public String getTablaGuia() {
		return tablaGuia;
	}

	public void setTablaGuia(String tablaGuia) {
		this.tablaGuia = tablaGuia;
	}

	public String getCampoGuia() {
		return campoGuia;
	}

	public void setCampoGuia(String campoGuia) {
		this.campoGuia = campoGuia;
	}

	public Long getIdTransaccionGuia() {
		return idTransaccionGuia;
	}

	public void setIdTransaccionGuia(Long idTransaccionGuia) {
		this.idTransaccionGuia = idTransaccionGuia;
	}

	public String getNaturalezaGuia() {
		return naturalezaGuia;
	}

	public void setNaturalezaGuia(String naturalezaGuia) {
		this.naturalezaGuia = naturalezaGuia;
	}

	public Long getIdCuentaGuia() {
		return idCuentaGuia;
	}

	public void setIdCuentaGuia(Long idCuentaGuia) {
		this.idCuentaGuia = idCuentaGuia;
	}

	public String getCondicionGuia() {
		return condicionGuia;
	}

	public void setCondicionGuia(String condicionGuia) {
		this.condicionGuia = condicionGuia;
	}

	public Integer getIdSubIdntificadorGuia() {
		return idSubIdntificadorGuia;
	}

	public void setIdSubIdntificadorGuia(Integer idSubIdntificadorGuia) {
		this.idSubIdntificadorGuia = idSubIdntificadorGuia;
	}

	public Long getIdServicio() {
		return idServicio;
	}

	public void setIdServicio(Long idServicio) {
		this.idServicio = idServicio;
	}

	public Long getTipoServicio() {
		return tipoServicio;
	}

	public void setTipoServicio(Long tipoServicio) {
		this.tipoServicio = tipoServicio;
	}

	public Long getIdAmbiente() {
		return idAmbiente;
	}

	public void setIdAmbiente(Long idAmbiente) {
		this.idAmbiente = idAmbiente;
	}

	public Long getIdProveedor() {
		return idProveedor;
	}

	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}

	public String getPasswordRemoto() {
		return passwordRemoto;
	}

	public void setPasswordRemoto(String passwordRemoto) {
		this.passwordRemoto = passwordRemoto;
	}

	public Integer getTimeout() {
		return timeout;
	}

	public void setTimeout(Integer timeout) {
		this.timeout = timeout;
	}

	public Long getIdProsOperPolizaVida() {
		return idProsOperPolizaVida;
	}

	public void setIdProsOperPolizaVida(Long idProsOperPolizaVida) {
		this.idProsOperPolizaVida = idProsOperPolizaVida;
	}

	public Long getIdContabilidadConsulta() {
		return idContabilidadConsulta;
	}

	public void setIdContabilidadConsulta(Long idContabilidadConsulta) {
		this.idContabilidadConsulta = idContabilidadConsulta;
	}

	public Long getIdContabilidadElimina() {
		return idContabilidadElimina;
	}

	public void setIdContabilidadElimina(Long idContabilidadElimina) {
		this.idContabilidadElimina = idContabilidadElimina;
	}

	public Long getIdTransaccionElimina() {
		return idTransaccionElimina;
	}

	public void setIdTransaccionElimina(Long idTransaccionElimina) {
		this.idTransaccionElimina = idTransaccionElimina;
	}

	public String getIdOperElimina() {
		return idOperElimina;
	}

	public void setIdOperElimina(String idOperElimina) {
		this.idOperElimina = idOperElimina;
	}

	public Long getIdBusquedaIva() {
		return idBusquedaIva;
	}

	public void setIdBusquedaIva(Long idBusquedaIva) {
		this.idBusquedaIva = idBusquedaIva;
	}

	public Long getClaveIva() {
		return claveIva;
	}

	public void setClaveIva(Long claveIva) {
		this.claveIva = claveIva;
	}

	public String getFechaInicioIva() {
		return fechaInicioIva;
	}

	public void setFechaInicioIva(String fechaInicioIva) {
		this.fechaInicioIva = fechaInicioIva;
	}

	public String getFechaFinIva() {
		return fechaFinIva;
	}

	public void setFechaFinIva(String fechaFinIva) {
		this.fechaFinIva = fechaFinIva;
	}

	public Long getTipoCarteraIva() {
		return tipoCarteraIva;
	}

	public void setTipoCarteraIva(Long tipoCarteraIva) {
		this.tipoCarteraIva = tipoCarteraIva;
	}

	public String getFechaEntradaIndividual() {
		return fechaEntradaIndividual;
	}

	public void setFechaEntradaIndividual(String fechaEntradaIndividual) {
		this.fechaEntradaIndividual = fechaEntradaIndividual;
	}

	public List<SqlCalculadoContraAsignado> getCalculadoContraAsignadoList() {
		if(calculadoContraAsignadoList==null){
			calculadoContraAsignadoList = new ArrayList<SqlCalculadoContraAsignado>();
		}
		return calculadoContraAsignadoList;
	}

	public void setCalculadoContraAsignadoList(
			List<SqlCalculadoContraAsignado> calculadoContraAsignadoList) {
		this.calculadoContraAsignadoList = calculadoContraAsignadoList;
	}

	public List<FmatfTimpagoMoraCalculado> getCalculoMoratorioList() {
		if(calculoMoratorioList==null){
			calculoMoratorioList = new ArrayList<FmatfTimpagoMoraCalculado>();
		}
		return calculoMoratorioList;
	}

	public void setCalculoMoratorioList(
			List<FmatfTimpagoMoraCalculado> calculoMoratorioList) {
		this.calculoMoratorioList = calculoMoratorioList;
	}

	public Long getIdCalculado() {
		return idCalculado;
	}

	public void setIdCalculado(Long idCalculado) {
		this.idCalculado = idCalculado;
	}

	public Double getCalculoMoratorio() {
		return calculoMoratorio;
	}

	public void setCalculoMoratorio(Double calculoMoratorio) {
		this.calculoMoratorio = calculoMoratorio;
	}

	public Long getReciboMoratorioCalculado() {
		return reciboMoratorioCalculado;
	}

	public void setReciboMoratorioCalculado(Long reciboMoratorioCalculado) {
		this.reciboMoratorioCalculado = reciboMoratorioCalculado;
	}

	public Long getIdOperMoratorioCalculado() {
		return idOperMoratorioCalculado;
	}

	public void setIdOperMoratorioCalculado(Long idOperMoratorioCalculado) {
		this.idOperMoratorioCalculado = idOperMoratorioCalculado;
	}
	private List<SqlMalasAplicacionesCobro>malasAplicacionesList;
	
	public List<SqlMalasAplicacionesCobro> getMalasAplicacionesList() {
		return malasAplicacionesList;
	}

	public void setMalasAplicacionesList(
			List<SqlMalasAplicacionesCobro> malasAplicacionesList) {
		this.malasAplicacionesList = malasAplicacionesList;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public String getLada() {
		return lada;
	}

	public void setLada(String lada) {
		this.lada = lada;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getTipocalle() {
		return tipocalle;
	}

	public void setTipocalle(String tipocalle) {
		this.tipocalle = tipocalle;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getNumeroExt() {
		return numeroExt;
	}

	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}

	public String getNumeroInt() {
		return numeroInt;
	}

	public void setNumeroInt(String numeroInt) {
		this.numeroInt = numeroInt;
	}

	public String getCampoPagoCapital() {
		return campoPagoCapital;
	}

	public void setCampoPagoCapital(String campoPagoCapital) {
		this.campoPagoCapital = campoPagoCapital;
	}

	public Long getIdDetCobroReverso() {
		return idDetCobroReverso;
	}

	public void setIdDetCobroReverso(Long idDetCobroReverso) {
		this.idDetCobroReverso = idDetCobroReverso;
	}

	public Long getNumeroReciboReverso() {
		return numeroReciboReverso;
	}

	public void setNumeroReciboReverso(Long numeroReciboReverso) {
		this.numeroReciboReverso = numeroReciboReverso;
	}

	public Long getIdOperReverso() {
		return idOperReverso;
	}

	public void setIdOperReverso(Long idOperReverso) {
		this.idOperReverso = idOperReverso;
	}
	private List<SqlConsultaDeudaComisionInteres> listaAgrupador;
	
	public List<SqlConsultaDeudaComisionInteres> getListaAgrupador() {
		if(listaAgrupador==null){
			listaAgrupador = new ArrayList<SqlConsultaDeudaComisionInteres>();
		}
		return listaAgrupador;
	}

	public void setListaAgrupador(
			List<SqlConsultaDeudaComisionInteres> listaAgrupador) {
		this.listaAgrupador = listaAgrupador;
	}

	public Long getPropietarioOperaciones() {
		return propietarioOperaciones;
	}

	public void setPropietarioOperaciones(Long propietarioOperaciones) {
		this.propietarioOperaciones = propietarioOperaciones;
	}

	public String getFechaArranqueComision() {
		return fechaArranqueComision;
	}

	public void setFechaArranqueComision(String fechaArranqueComision) {
		this.fechaArranqueComision = fechaArranqueComision;
	}

	public Long getReciboForma() {
		return reciboForma;
	}

	public void setReciboForma(Long reciboForma) {
		this.reciboForma = reciboForma;
	}

	public Double getComisionForma() {
		return comisionForma;
	}

	public void setComisionForma(Double comisionForma) {
		this.comisionForma = comisionForma;
	}

	public Double getIvaForma() {
		return ivaForma;
	}

	public void setIvaForma(Double ivaForma) {
		this.ivaForma = ivaForma;
	}

	public String getFechaInicialCustomersT() {
		return fechaInicialCustomersT;
	}

	public void setFechaInicialCustomersT(String fechaInicialCustomersT) {
		this.fechaInicialCustomersT = fechaInicialCustomersT;
	}

	public String getFechaFinCustomersT() {
		return fechaFinCustomersT;
	}

	public void setFechaFinCustomersT(String fechaFinCustomersT) {
		this.fechaFinCustomersT = fechaFinCustomersT;
	}

	public String getFechaInicialAddressT() {
		return fechaInicialAddressT;
	}

	public void setFechaInicialAddressT(String fechaInicialAddressT) {
		this.fechaInicialAddressT = fechaInicialAddressT;
	}

	public String getFechaFinAddressT() {
		return fechaFinAddressT;
	}

	public void setFechaFinAddressT(String fechaFinAddressT) {
		this.fechaFinAddressT = fechaFinAddressT;
	}

	public String getFechaInicialAccountT() {
		return fechaInicialAccountT;
	}

	public void setFechaInicialAccountT(String fechaInicialAccountT) {
		this.fechaInicialAccountT = fechaInicialAccountT;
	}

	public String getFechaFinAccountT() {
		return fechaFinAccountT;
	}

	public void setFechaFinAccountT(String fechaFinAccountT) {
		this.fechaFinAccountT = fechaFinAccountT;
	}

	public String getFechaInicioCovid() {
		return fechaInicioCovid;
	}

	public void setFechaInicioCovid(String fechaInicioCovid) {
		this.fechaInicioCovid = fechaInicioCovid;
	}

	public String getFechaUno() {
		return fechaUno;
	}

	public void setFechaUno(String fechaUno) {
		this.fechaUno = fechaUno;
	}

	public String getFechaDos() {
		return fechaDos;
	}

	public void setFechaDos(String fechaDos) {
		this.fechaDos = fechaDos;
	}

	public String getIdAccesorio() {
		return idAccesorio;
	}

	public void setIdAccesorio(String idAccesorio) {
		this.idAccesorio = idAccesorio;
	}

	public List<Prospecto> getListaProspectoUnico() {
		if(listaProspectoUnico==null){
			listaProspectoUnico = new ArrayList<Prospecto>();
		}
		return listaProspectoUnico;
	}

	public void setListaProspectoUnico(List<Prospecto> listaProspectoUnico) {
		this.listaProspectoUnico = listaProspectoUnico;
	}

	public String getIdCalidad() {
		return idCalidad;
	}

	public void setIdCalidad(String idCalidad) {
		this.idCalidad = idCalidad;
	}

	public String getEstatusPros() {
		return estatusPros;
	}

	public void setEstatusPros(String estatusPros) {
		this.estatusPros = estatusPros;
	}

	public String getRolPros() {
		return rolPros;
	}

	public void setRolPros(String rolPros) {
		this.rolPros = rolPros;
	}

	public String getAccesorioPros() {
		return accesorioPros;
	}

	public void setAccesorioPros(String accesorioPros) {
		this.accesorioPros = accesorioPros;
	}

	public String getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(String idCuenta) {
		this.idCuenta = idCuenta;
	}

	public String getTipoReferencia() {
		return tipoReferencia;
	}

	public void setTipoReferencia(String tipoReferencia) {
		this.tipoReferencia = tipoReferencia;
	}

	public String getIdTransaccion() {
		return idTransaccion;
	}

	public void setIdTransaccion(String idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	public String getIdContabilidad() {
		return idContabilidad;
	}

	public void setIdContabilidad(String idContabilidad) {
		this.idContabilidad = idContabilidad;
	}

	public String getSubIdentificador() {
		return subIdentificador;
	}

	public void setSubIdentificador(String subIdentificador) {
		this.subIdentificador = subIdentificador;
	}
	
	public String getImporteDinero() {
		return importeDinero;
	}

	public void setImporteDinero(String importeDinero) {
		this.importeDinero = importeDinero;
	}

	public String getNaturaleza() {
		return naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public String getReciboConta() {
		return reciboConta;
	}

	public void setReciboConta(String reciboConta) {
		this.reciboConta = reciboConta;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getReverso() {
		return reverso;
	}

	public void setReverso(String reverso) {
		this.reverso = reverso;
	}

	public String getObservacionIdOperTxt() {
		return observacionIdOperTxt;
	}

	public void setObservacionIdOperTxt(String observacionIdOperTxt) {
		this.observacionIdOperTxt = observacionIdOperTxt;
	}

	public String getObservacionIdOper() {
		return observacionIdOper;
	}

	public void setObservacionIdOper(String observacionIdOper) {
		this.observacionIdOper = observacionIdOper;
	}

	public String getObservacionOcular() {
		return observacionOcular;
	}

	public void setObservacionOcular(String observacionOcular) {
		this.observacionOcular = observacionOcular;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public Long getIdObservacion() {
		return idObservacion;
	}

	public void setIdObservacion(Long idObservacion) {
		this.idObservacion = idObservacion;
	}

	public String getRefernciaDet() {
		return refernciaDet;
	}

	public void setRefernciaDet(String refernciaDet) {
		this.refernciaDet = refernciaDet;
	}
	private List<Penalizaciones> listaPenalizacion;
	private List<CobrosPenalizacion> listaCobrosPenalizacion;
	
	private List<CobrosAmortizacion> listaCobrosAmortizacion;
	private List<Amortizaciones> listaAmortizaciones;
	
	private List<DetCobros> listaDetCobros;
	private List<Cobros> listaCobr;
	private List<AsientosContables> listaAsientosContables;
	
	
	
	
	private Long idConsultas;
	private Long recibo;
	
	private Double amortizacion;
	private Double interes;
	private Double iva;
	private String fechaCobro;
	private Long   idTipoAplicacion;
	private Double importeContable;	
	private String bandera;
	
	private Double cargoMora;
	private Double moraIva; 
	private Long reciboMora;
	
	private Long formatoPago;
	private String refPoliza;

	private Long idPenalizacion;
	private Long idDetCobro;
	
	private Double mensualidad;
	
	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public Long getIdPenalizacion() {
		return idPenalizacion;
	}

	public void setIdPenalizacion(Long idPenalizacion) {
		this.idPenalizacion = idPenalizacion;
	}

	public Long getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public Double getCargoMora() {
		return cargoMora;
	}

	public void setCargoMora(Double cargoMora) {
		this.cargoMora = cargoMora;
	}

	public Double getMoraIva() {
		return moraIva;
	}

	public void setMoraIva(Double moraIva) {
		this.moraIva = moraIva;
	}
	
	public Long getReciboMora() {
		return reciboMora;
	}

	public void setReciboMora(Long reciboMora) {
		this.reciboMora = reciboMora;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getRfcM() {
		return rfcM;
	}

	public void setRfcM(String rfcM) {
		this.rfcM = rfcM;
	}

	public Long getIdPersonaM() {
		return idPersonaM;
	}

	public void setIdPersonaM(Long idPersonaM) {
		this.idPersonaM = idPersonaM;
	}

	public List<Fisicas> getListaMorales() {
		return listaMorales;
	}

	public void setListaMorales(List<Fisicas> listaMorales) {
		this.listaMorales = listaMorales;
	}

	public String getRefPoliza() {
		return refPoliza;
	}

	public void setRefPoliza(String refPoliza) {
		this.refPoliza = refPoliza;
	}

	public Long getFormatoPago() {
		return formatoPago;
	}

	public void setFormatoPago(Long formatoPago) {
		this.formatoPago = formatoPago;
	}

	public String getBandera() {
		return bandera;
	}

	public void setBandera(String bandera) {
		this.bandera = bandera;
	}

	public Double getImporteContable() {
		return importeContable;
	}

	public void setImporteContable(Double importeContable) {
		this.importeContable = importeContable;
	}

	public Long getIdTipoAplicacion() {
		return idTipoAplicacion;
	}

	public void setIdTipoAplicacion(Long idTipoAplicacion) {
		this.idTipoAplicacion = idTipoAplicacion;
	}

	public String getFechaCobro() {
		return fechaCobro;
	}

	public void setFechaCobro(String fechaCobro) {
		this.fechaCobro = fechaCobro;
	}

	public Double getAmortizacion() {
		return amortizacion;
	}

	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Long getRecibo() {
		return recibo;
	}

	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}

	public Long getIdConsultas() {
		return idConsultas;
	}

	public void setIdConsultas(Long idConsultas) {
		this.idConsultas = idConsultas;
	}

	public List<Penalizaciones> getListaPenalizacion() {
		return listaPenalizacion;
	}

	public void setListaPenalizacion(List<Penalizaciones> listaPenalizacion) {
		this.listaPenalizacion = listaPenalizacion;
	}

	public List<CobrosPenalizacion> getListaCobrosPenalizacion() {
		return listaCobrosPenalizacion;
	}

	public void setListaCobrosPenalizacion(
			List<CobrosPenalizacion> listaCobrosPenalizacion) {
		this.listaCobrosPenalizacion = listaCobrosPenalizacion;
	}

	public List<CobrosAmortizacion> getListaCobrosAmortizacion() {
		return listaCobrosAmortizacion;
	}

	public void setListaCobrosAmortizacion(
			List<CobrosAmortizacion> listaCobrosAmortizacion) {
		this.listaCobrosAmortizacion = listaCobrosAmortizacion;
	}

	public List<Amortizaciones> getListaAmortizaciones() {
		return listaAmortizaciones;
	}

	public void setListaAmortizaciones(List<Amortizaciones> listaAmortizaciones) {
		this.listaAmortizaciones = listaAmortizaciones;
	}

	public List<DetCobros> getListaDetCobros() {
		return listaDetCobros;
	}

	public void setListaDetCobros(List<DetCobros> listaDetCobros) {
		this.listaDetCobros = listaDetCobros;
	}

	public List<Cobros> getListaCobr() {
		return listaCobr;
	}

	public void setListaCobr(List<Cobros> listaCobr) {
		this.listaCobr = listaCobr;
	}

	public List<AsientosContables> getListaAsientosContables() {
		return listaAsientosContables;
	}

	public void setListaAsientosContables(
			List<AsientosContables> listaAsientosContables) {
		this.listaAsientosContables = listaAsientosContables;
	}

	public String getRfcProspecto() {
		return rfcProspecto;
	}

	public void setRfcProspecto(String rfcProspecto) {
		this.rfcProspecto = rfcProspecto;
	}

	public Long getIdProsOperDictamen() {
		return idProsOperDictamen;
	}

	public void setIdProsOperDictamen(Long idProsOperDictamen) {
		this.idProsOperDictamen = idProsOperDictamen;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public List<SqlVisitados> getListaFinales() {
		if(listaFinales == null){
			listaFinales =  new ArrayList<SqlVisitados>(); 
		}
		
		return listaFinales;
	}

	public void setListaFinales(List<SqlVisitados> listaFinales) {
		this.listaFinales = listaFinales;
	}

	public String getConjuntoIdOperAplicados() {
		return conjuntoIdOperAplicados;
	}

	public void setConjuntoIdOperAplicados(String conjuntoIdOperAplicados) {
		this.conjuntoIdOperAplicados = conjuntoIdOperAplicados;
	}

	public String getConjuntoIdDetCobroAplicados() {
		return conjuntoIdDetCobroAplicados;
	}

	public void setConjuntoIdDetCobroAplicados(String conjuntoIdDetCobroAplicados) {
		this.conjuntoIdDetCobroAplicados = conjuntoIdDetCobroAplicados;
	}

	public List<SqlVisitados> getListaAplicados() {
		if(listaAplicados == null){
			listaAplicados =  new ArrayList<SqlVisitados>(); 
		}
		return listaAplicados;
	}
	
	public void setListaAplicados(List<SqlVisitados> listaAplicados) {
		this.listaAplicados = listaAplicados;
	}
	public String getConjuntoFecha() {
		return conjuntoFecha;
	}
	public void setConjuntoFecha(String conjuntoFecha) {
		this.conjuntoFecha = conjuntoFecha;
	}
	public String getConjuntoIdOper() {
		return conjuntoIdOper;
	}
	public void setConjuntoIdOper(String conjuntoIdOper) {
		this.conjuntoIdOper = conjuntoIdOper;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public List<Fisicas> getListaFisicas() {
		if(listaFisicas == null){
			listaFisicas =  new ArrayList<Fisicas>(); 
		}
		return listaFisicas;
	}
	public void setListaFisicas(List<Fisicas> listaFisicas) {
		this.listaFisicas = listaFisicas;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getNombreRfc() {
		return nombreRfc;
	}
	public void setNombreRfc(String nombreRfc) {
		this.nombreRfc = nombreRfc;
	}
	public String getPaternoRfc() {
		return paternoRfc;
	}
	public void setPaternoRfc(String paternoRfc) {
		this.paternoRfc = paternoRfc;
	}
	public String getMaternoRfc() {
		return maternoRfc;
	}
	public void setMaternoRfc(String maternoRfc) {
		this.maternoRfc = maternoRfc;
	}
	public Long getSolicitud() {
		return solicitud;
	}
	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}
	public Long getEstatus() {
		return estatus;
	}
	public void setEstatus(Long estatus) {
		this.estatus = estatus;
	}
	public String getFechaInicialTransactionsT() {
		return fechaInicialTransactionsT;
	}
	public void setFechaInicialTransactionsT(String fechaInicialTransactionsT) {
		this.fechaInicialTransactionsT = fechaInicialTransactionsT;
	}
	public String getFechaFinTransactionsT() {
		return fechaFinTransactionsT;
	}
	public void setFechaFinTransactionsT(String fechaFinTransactionsT) {
		this.fechaFinTransactionsT = fechaFinTransactionsT;
	}
	public String getEjecutar() {
		return ejecutar;
	}
	public void setEjecutar(String ejecutar) {
		this.ejecutar = ejecutar;
	}

	
	public String getMensajeCargaExito() {
		return mensajeCargaExito;
	}
	public void setMensajeCargaExito(String mensajeCargaExito) {
		this.mensajeCargaExito = mensajeCargaExito;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getFechaInicialAddresses() {
		return fechaInicialAddresses;
	}
	public void setFechaInicialAddresses(String fechaInicialAddresses) {
		this.fechaInicialAddresses = fechaInicialAddresses;
	}
	public String getFechaFinAddresses() {
		return fechaFinAddresses;
	}
	public void setFechaFinAddresses(String fechaFinAddresses) {
		this.fechaFinAddresses = fechaFinAddresses;
	}
	public String getFechaInicialCustomers() {
		return fechaInicialCustomers;
	}
	public void setFechaInicialCustomers(String fechaInicialCustomers) {
		this.fechaInicialCustomers = fechaInicialCustomers;
	}
	public String getFechaFinCustomers() {
		return fechaFinCustomers;
	}
	public void setFechaFinCustomers(String fechaFinCustomers) {
		this.fechaFinCustomers = fechaFinCustomers;
	}
	public String getFechaInicialTransactions() {
		return fechaInicialTransactions;
	}
	public void setFechaInicialTransactions(String fechaInicialTransactions) {
		this.fechaInicialTransactions = fechaInicialTransactions;
	}
	public String getFechaFinTransactions() {
		return fechaFinTransactions;
	}
	public void setFechaFinTransactions(String fechaFinTransactions) {
		this.fechaFinTransactions = fechaFinTransactions;
	}
	public String getFechaInicialAccounts() {
		return fechaInicialAccounts;
	}
	public void setFechaInicialAccounts(String fechaInicialAccounts) {
		this.fechaInicialAccounts = fechaInicialAccounts;
	}
	public String getFechaFinAccounts() {
		return fechaFinAccounts;
	}
	public void setFechaFinAccounts(String fechaFinAccounts) {
		this.fechaFinAccounts = fechaFinAccounts;
	}

	public Long getIdEstatus() {
		return idEstatus;
	}

	public void setIdEstatus(Long idEstatus) {
		this.idEstatus = idEstatus;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public Long getIdPeriodoFactura() {
		return idPeriodoFactura;
	}

	public void setIdPeriodoFactura(Long idPeriodoFactura) {
		this.idPeriodoFactura = idPeriodoFactura;
	}

	public Long getIdPropietarioFactura() {
		return idPropietarioFactura;
	}

	public void setIdPropietarioFactura(Long idPropietarioFactura) {
		this.idPropietarioFactura = idPropietarioFactura;
	}

	public Long getIdProsOperCat() {
		return idProsOperCat;
	}

	public void setIdProsOperCat(Long idProsOperCat) {
		this.idProsOperCat = idProsOperCat;
	}

	public Long getIdOperTablaDetalle() {
		return idOperTablaDetalle;
	}

	public void setIdOperTablaDetalle(Long idOperTablaDetalle) {
		this.idOperTablaDetalle = idOperTablaDetalle;
	}

	public String getFechaFirmaTablaDetalle() {
		return fechaFirmaTablaDetalle;
	}

	public void setFechaFirmaTablaDetalle(String fechaFirmaTablaDetalle) {
		this.fechaFirmaTablaDetalle = fechaFirmaTablaDetalle;
	}
	
	
	
}
