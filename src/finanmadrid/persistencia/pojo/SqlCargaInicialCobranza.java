package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCargaInicialCobranza implements Serializable {
	private static final long serialVersionUID = 1L;

	Long idOper;
	String  numeroCredito ;
	String  nombre ;
	String  rfc ;
	String  cuentaPago ;
	String  aval ;
	String  telAvalCasa ;
	String  telTitCasa ;
	String  telTitTrabajo ;
	String  telTitCel ;
	String  email ;
	String  nombreRef1 ;
	String  parentesco1 ;
	String  telRef1Casa ;
	String  telRef1Ofi ;
	String  telRef1Cel ;
	String  nombreRef2 ;
	String  parentesco2 ;
	String  telRef2Casa ;
	String  telRef2Ofi ;
	String  telRef2Cel ;
	String  nombreRef3 ;
	String  parentesco3 ;
	String  telRef3Casa ;
	String  telRef3Ofi ;
	String  telRef3Cel ;
	String  direccionCalle ;
	String  numeroExt ;
	String  numInterior ;
	String  colonia ;
	String  delegMunicipio ;
	String  ciudad ;
	String  estado ;
	String  codigoPostal ;
	String  saldoInicial ;
	String  tipoGarantia ;
	String  marca ;
	String  modelo ;
	String  anio ;
	Double  valorGarantia ;
	String  plazo ;
	Double  tasa ;
	String  fechaInicio ;
	String  fechaFin ;
	Double  mensualidad ;
	String  agencia ;
	Double  saldoInsoluto ;
	Double  interesPeriodo ;
	Double  ivaPeriodo ;
	Double  capitalVencido ;
	Double  interesVencido ;
	Double  ivaVencido ;
	Double  cargos ;
	Double  interesMoratorio ;
	Double  ivaMoratorio ;
	Double  totalVencido ;
	Double  totalLiquidar ;
	Double  igual30Dias ;
	Double  igual60Dias ;
	Double  igual90Dias ;
	Double  igual120Dias ;
	Double  igual150Dias ;
	Double  igual180Dias ;
	Double  igual210Dias ;
	Double  igual240Dias ;
	Double  mayor240Dias ;
	Double  pagoRealizado ;
	Double  montoPagado ;
	String  fechaUltimoPago ;
	Double  montoUltimoPago ;
	String  estadoActualCobranza ;
	String  producto ;
	String  cuentaClabe ;
	Double  diasImpago ;
	Double  totalInteresCovid ;
	Double  totalIvaCovid ;
	Double  totalCovid ;
	Double  pagoMensualIntCovid ;
	Double  pagoMensualIvaCovid ;
	Double  totalMensualCovid ;
	Double  assumaProxPagoMasCovid ;
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumeroCredito() {
		return numeroCredito;
	}
	public void setNumeroCredito(String numeroCredito) {
		this.numeroCredito = numeroCredito;
	}
	public String getNombre() {
		return (nombre!=null?nombre:"");
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getRfc() {
		return (rfc!=null?rfc:"");
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCuentaPago() {
		return (cuentaPago!=null?cuentaPago:"");
	}
	public void setCuentaPago(String cuentaPago) {
		this.cuentaPago = cuentaPago;
	}
	public String getAval() {
		return (aval!=null?aval:"");
	}
	public void setAval(String aval) {
		this.aval = aval;
	}
	public String getTelAvalCasa() {
		return (telAvalCasa!=null?telAvalCasa:"");
	}
	public void setTelAvalCasa(String telAvalCasa) {
		this.telAvalCasa = telAvalCasa;
	}
	public String getTelTitCasa() {
		return (telTitCasa!=null?telTitCasa:"");
	}
	public void setTelTitCasa(String telTitCasa) {
		this.telTitCasa = telTitCasa;
	}
	public String getTelTitTrabajo() {
		return (telTitTrabajo!=null?telTitTrabajo:"");
	}
	public void setTelTitTrabajo(String telTitTrabajo) {
		this.telTitTrabajo = telTitTrabajo;
	}
	public String getTelTitCel() {
		return (telTitCel!=null?telTitCel:"");
	}
	public void setTelTitCel(String telTitCel) {
		this.telTitCel = telTitCel;
	}
	public String getEmail() {
		return (email!=null?email:"");
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getNombreRef1() {
		return (nombreRef1!=null?nombreRef1:"");
	}
	public void setNombreRef1(String nombreRef1) {
		this.nombreRef1 = nombreRef1;
	}
	public String getParentesco1() {
		return (parentesco1!=null?parentesco1:"");
	}
	public void setParentesco1(String parentesco1) {
		this.parentesco1 = parentesco1;
	}
	public String getTelRef1Casa() {
		return (telRef1Casa!=null?telRef1Casa:"");
	}
	public void setTelRef1Casa(String telRef1Casa) {
		this.telRef1Casa = telRef1Casa;
	}
	public String getTelRef1Ofi() {
		return (telRef1Ofi!=null?telRef1Ofi:"");
	}
	public void setTelRef1Ofi(String telRef1Ofi) {
		this.telRef1Ofi = telRef1Ofi;
	}
	public String getTelRef1Cel() {
		return (telRef1Cel!=null?telRef1Cel:"");
	}
	public void setTelRef1Cel(String telRef1Cel) {
		this.telRef1Cel = telRef1Cel;
	}
	public String getNombreRef2() {
		return (nombreRef2!=null?nombreRef2:"");
	}
	public void setNombreRef2(String nombreRef2) {
		this.nombreRef2 = nombreRef2;
	}
	public String getParentesco2() {
		return (parentesco2!=null?parentesco2:"");
	}
	public void setParentesco2(String parentesco2) {
		this.parentesco2 = parentesco2;
	}
	public String getTelRef2Casa() {
		return (telRef2Casa!=null?telRef2Casa:"");
	}
	public void setTelRef2Casa(String telRef2Casa) {
		this.telRef2Casa = telRef2Casa;
	}
	public String getTelRef2Ofi() {
		return (telRef2Ofi!=null?telRef2Ofi:"");
	}
	public void setTelRef2Ofi(String telRef2Ofi) {
		this.telRef2Ofi = telRef2Ofi;
	}
	public String getTelRef2Cel() {
		return (telRef2Cel!=null?telRef2Cel:"");
	}
	public void setTelRef2Cel(String telRef2Cel) {
		this.telRef2Cel = telRef2Cel;
	}
	public String getNombreRef3() {
		return (nombreRef3!=null?nombreRef3:"");
	}
	public void setNombreRef3(String nombreRef3) {
		this.nombreRef3 = nombreRef3;
	}
	public String getParentesco3() {
		return (parentesco3!=null?parentesco3:"");
	}
	public void setParentesco3(String parentesco3) {
		this.parentesco3 = parentesco3;
	}
	public String getTelRef3Casa() {
		return (telRef3Casa!=null?telRef3Casa:"");
	}
	public void setTelRef3Casa(String telRef3Casa) {
		this.telRef3Casa = telRef3Casa;
	}
	public String getTelRef3Ofi() {
		return (telRef3Ofi!=null?telRef3Ofi:"");
	}
	public void setTelRef3Ofi(String telRef3Ofi) {
		this.telRef3Ofi = telRef3Ofi;
	}
	public String getTelRef3Cel() {
		return (telRef3Cel!=null?telRef3Cel:"");
	}
	public void setTelRef3Cel(String telRef3Cel) {
		this.telRef3Cel = telRef3Cel;
	}
	public String getDireccionCalle() {
		return (direccionCalle!=null?direccionCalle:"");
	}
	public void setDireccionCalle(String direccionCalle) {
		this.direccionCalle = direccionCalle;
	}
	public String getNumeroExt() {
		return (numeroExt!=null?numeroExt:"");
	}
	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}
	public String getNumInterior() {
		return (numInterior!=null?numInterior:"");
	}
	public void setNumInterior(String numInterior) {
		this.numInterior = numInterior;
	}
	public String getColonia() {
		return (colonia!=null?colonia:"");
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getDelegMunicipio() {
		return (delegMunicipio!=null?delegMunicipio:"");
	}
	public void setDelegMunicipio(String delegMunicipio) {
		this.delegMunicipio = delegMunicipio;
	}
	public String getCiudad() {
		return (ciudad!=null?ciudad:"");
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getEstado() {
		return (estado!=null?estado:"");
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getCodigoPostal() {
		return (codigoPostal!=null?codigoPostal:"");
	}
	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}
	public String getSaldoInicial() {
		return (saldoInicial!=null?saldoInicial:"");
	}
	public void setSaldoInicial(String saldoInicial) {
		this.saldoInicial = saldoInicial;
	}
	public String getTipoGarantia() {
		return (tipoGarantia!=null?tipoGarantia:"");
	}
	public void setTipoGarantia(String tipoGarantia) {
		this.tipoGarantia = tipoGarantia;
	}
	public String getMarca() {
		return (marca!=null?marca:"");
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return (modelo!=null?modelo:"");
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getAnio() {
		return (anio!=null?anio:"");
	}
	public void setAnio(String anio) {
		this.anio = anio;
	}
	public Double getValorGarantia() {
		return (valorGarantia!=null?valorGarantia:0.0);
	}
	public void setValorGarantia(Double valorGarantia) {
		this.valorGarantia = valorGarantia;
	}
	public String getPlazo() {
		return (plazo!=null?plazo:"");
	}
	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}
	public Double getTasa() {
		return (tasa!=null?tasa:0.0);
	}
	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}
	public String getFechaInicio() {
		return (fechaInicio!=null?fechaInicio:"");
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return (fechaFin!=null?fechaFin:"");
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public Double getMensualidad() {
		return (mensualidad!=null?mensualidad:0.0);
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public String getAgencia() {
		return (agencia!=null?agencia:"");
	}
	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}
	public Double getSaldoInsoluto() {
		return (saldoInsoluto!=null?saldoInsoluto:0.0);
	}
	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	public Double getInteresPeriodo() {
		return (interesPeriodo!=null?interesPeriodo:0.0);
	}
	public void setInteresPeriodo(Double interesPeriodo) {
		this.interesPeriodo = interesPeriodo;
	}
	public Double getIvaPeriodo() {
		return (ivaPeriodo!=null?ivaPeriodo:0.0);
	}
	public void setIvaPeriodo(Double ivaPeriodo) {
		this.ivaPeriodo = ivaPeriodo;
	}
	public Double getCapitalVencido() {
		return (capitalVencido!=null?capitalVencido:0.0);
	}
	public void setCapitalVencido(Double capitalVencido) {
		this.capitalVencido = capitalVencido;
	}
	public Double getInteresVencido() {
		return (interesVencido!=null?interesVencido:0.0);
	}
	public void setInteresVencido(Double interesVencido) {
		this.interesVencido = interesVencido;
	}
	public Double getIvaVencido() {
		return (ivaVencido!=null?ivaVencido:0.0);
	}
	public void setIvaVencido(Double ivaVencido) {
		this.ivaVencido = ivaVencido;
	}
	public Double getCargos() {
		return (cargos!=null?cargos:0.0);
	}
	public void setCargos(Double cargos) {
		this.cargos = cargos;
	}
	public Double getInteresMoratorio() {
		return (interesMoratorio!=null?interesMoratorio:0.0);
	}
	public void setInteresMoratorio(Double interesMoratorio) {
		this.interesMoratorio = interesMoratorio;
	}
	public Double getIvaMoratorio() {
		return (ivaMoratorio!=null?ivaMoratorio:0.0);
	}
	public void setIvaMoratorio(Double ivaMoratorio) {
		this.ivaMoratorio = ivaMoratorio;
	}
	public Double getTotalVencido() {
		return (totalVencido!=null?totalVencido:0.0);
	}
	public void setTotalVencido(Double totalVencido) {
		this.totalVencido = totalVencido;
	}
	public Double getTotalLiquidar() {
		return (totalLiquidar!=null?totalLiquidar:0.0);
	}
	public void setTotalLiquidar(Double totalLiquidar) {
		this.totalLiquidar = totalLiquidar;
	}
	public Double getIgual30Dias() {
		return (igual30Dias!=null?igual30Dias:0.0);
	}
	public void setIgual30Dias(Double igual30Dias) {
		this.igual30Dias = igual30Dias;
	}
	public Double getIgual60Dias() {
		return (igual60Dias!=null?igual60Dias:0.0);
	}
	public void setIgual60Dias(Double igual60Dias) {
		this.igual60Dias = igual60Dias;
	}
	public Double getIgual90Dias() {
		return (igual90Dias!=null?igual90Dias:0.0);
	}
	public void setIgual90Dias(Double igual90Dias) {
		this.igual90Dias = igual90Dias;
	}
	public Double getIgual120Dias() {
		return (igual120Dias!=null?igual120Dias:0.0);
	}
	public void setIgual120Dias(Double igual120Dias) {
		this.igual120Dias = igual120Dias;
	}
	public Double getIgual150Dias() {
		return (igual150Dias!=null?igual150Dias:0.0);
	}
	public void setIgual150Dias(Double igual150Dias) {
		this.igual150Dias = igual150Dias;
	}
	public Double getIgual180Dias() {
		return (igual180Dias!=null?igual180Dias:0.0);
	}
	public void setIgual180Dias(Double igual180Dias) {
		this.igual180Dias = igual180Dias;
	}
	public Double getIgual210Dias() {
		return (igual210Dias!=null?igual210Dias:0.0);
	}
	public void setIgual210Dias(Double igual210Dias) {
		this.igual210Dias = igual210Dias;
	}
	public Double getIgual240Dias() {
		return (igual240Dias!=null?igual240Dias:0.0);
	}
	public void setIgual240Dias(Double igual240Dias) {
		this.igual240Dias = igual240Dias;
	}
	public Double getMayor240Dias() {
		return (mayor240Dias!=null?mayor240Dias:0.0);
	}
	public void setMayor240Dias(Double mayor240Dias) {
		this.mayor240Dias = mayor240Dias;
	}
	public Double getPagoRealizado() {
		return (pagoRealizado!=null?pagoRealizado:0.0);
	}
	public void setPagoRealizado(Double pagoRealizado) {
		this.pagoRealizado = pagoRealizado;
	}
	public Double getMontoPagado() {
		return (montoPagado!=null?montoPagado:0.0) ;
	}
	public void setMontoPagado(Double montoPagado) {
		this.montoPagado = montoPagado;
	}
	public String getFechaUltimoPago() {
		return (fechaUltimoPago!=null?fechaUltimoPago:"");
	}
	public void setFechaUltimoPago(String fechaUltimoPago) {
		this.fechaUltimoPago = fechaUltimoPago;
	}
	public Double getMontoUltimoPago() {
		return (montoUltimoPago!=null?montoUltimoPago:0.0);
	}
	public void setMontoUltimoPago(Double montoUltimoPago) {
		this.montoUltimoPago = montoUltimoPago;
	}
	public String getEstadoActualCobranza() {
		return (estadoActualCobranza!=null?estadoActualCobranza:"");
	}
	public void setEstadoActualCobranza(String estadoActualCobranza) {
		this.estadoActualCobranza = estadoActualCobranza;
	}
	public String getProducto() {
		return (producto!=null?producto:"");
	}
	public void setProducto(String producto) {
		this.producto = producto;
	}
	public String getCuentaClabe() {
		return (cuentaClabe!=null?cuentaClabe:"");
	}
	public void setCuentaClabe(String cuentaClabe) {
		this.cuentaClabe = cuentaClabe;
	}
	public Double getDiasImpago() {
		return (diasImpago!=null?diasImpago:0.0);
	}
	public void setDiasImpago(Double diasImpago) {
		this.diasImpago = diasImpago;
	}
	public Double getTotalInteresCovid() {
		return (totalInteresCovid!=null?totalInteresCovid:0.0);
	}
	public void setTotalInteresCovid(Double totalInteresCovid) {
		this.totalInteresCovid = totalInteresCovid;
	}
	public Double getTotalIvaCovid() {
		return (totalIvaCovid!=null?totalIvaCovid:0.0);
	}
	public void setTotalIvaCovid(Double totalIvaCovid) {
		this.totalIvaCovid = totalIvaCovid;
	}
	public Double getTotalCovid() {
		return (totalCovid!=null?totalCovid:0.0);
	}
	public void setTotalCovid(Double totalCovid) {
		this.totalCovid = totalCovid;
	}
	public Double getPagoMensualIntCovid() {
		return (pagoMensualIntCovid!=null?pagoMensualIntCovid:0.0);
	}
	public void setPagoMensualIntCovid(Double pagoMensualIntCovid) {
		this.pagoMensualIntCovid = pagoMensualIntCovid;
	}
	public Double getPagoMensualIvaCovid() {
		return (pagoMensualIvaCovid!=null?pagoMensualIvaCovid:0.0);
	}
	public void setPagoMensualIvaCovid(Double pagoMensualIvaCovid) {
		this.pagoMensualIvaCovid = pagoMensualIvaCovid;
	}
	public Double getTotalMensualCovid() {
		return (totalMensualCovid!=null?totalMensualCovid:0.0);
	}
	public void setTotalMensualCovid(Double totalMensualCovid) {
		this.totalMensualCovid = totalMensualCovid;
	}
	public Double getAssumaProxPagoMasCovid() {
		return (assumaProxPagoMasCovid!=null?assumaProxPagoMasCovid:0.0);
	}
	public void setAssumaProxPagoMasCovid(Double assumaProxPagoMasCovid) {
		this.assumaProxPagoMasCovid = assumaProxPagoMasCovid;
	}
	@Override
	public String toString() {
		return numeroCredito +"|"
				+ this.getNombre() +"|"
				+ this.getRfc() +"|"
				+ this.getCuentaPago() +"|"
				+ this.getAval() +"|"
				+ this.getTelAvalCasa() +"|"
				+ this.getTelTitCasa() +"|"
				+ this.getTelTitTrabajo() +"|"
				+ this.getTelTitCel() +"|"
				+ this.getEmail() +"|"
				+ this.getNombreRef1() +"|"
				+ this.getParentesco1() +"|"
				+ this.getTelRef1Casa() +"|"
				+ this.getTelRef1Ofi() +"|"
				+ this.getTelRef1Cel() +"|"
				+ this.getNombreRef2() +"|"
				+ this.getParentesco2() +"|"
				+ this.getTelRef2Casa() +"|"
				+ this.getTelRef2Ofi()  +"|"
				+ this.getTelRef2Cel() +"|"
				+ this.getNombreRef3()  +"|"
				+ this.getParentesco3() +"|"
				+ this.getTelRef3Casa() +"|"
				+ this.getTelRef3Ofi() +"|"
				+ this.getTelRef3Cel()  +"|"
				+ this.getDireccionCalle()  +"|"
				+ this.getNumeroExt() +"|"
				+ this.getNumInterior() +"|"
				+ this.getColonia() +"|"
				+ this.getDelegMunicipio() +"|"
				+ this.getCiudad() +"|"
				+ this.getEstado()  +"|"
				+ this.getCodigoPostal() +"|"
				+ this.getSaldoInicial() +"|"
				+ this.getTipoGarantia() +"|"
				+ this.getMarca() +"|"
				+ this.getModelo() +"|"
				+ this.getAnio() +"|"
				+ this.getValorGarantia() +"|"
				+ this.getPlazo() +"|"
				+ this.getTasa() +"|"
				+ this.getFechaInicio() +"|"
				+ this.getFechaFin() +"|"
				+ this.getMensualidad() +"|"
				+ this.getAgencia() +"|"
				+ this.getSaldoInsoluto() +"|"
				+ this.getInteresPeriodo() +"|"
				+ this.getIvaPeriodo() +"|"
				+ this.getCapitalVencido() +"|"
				+ this.getInteresVencido() +"|"
				+ this.getIvaVencido() +"|"
				+ this.getCargos() +"|"
				+ this.getInteresMoratorio() +"|"
				+ this.getIvaMoratorio() +"|"
				+ this.getTotalVencido() +"|"
				+ this.getTotalLiquidar() +"|"
				+ this.getIgual30Dias() +"|"
				+ this.getIgual60Dias() +"|"
				+ this.getIgual90Dias() +"|"
				+ this.getIgual120Dias() +"|"
				+ this.getIgual150Dias() +"|"
				+ this.getIgual180Dias() +"|"
				+ this.getIgual210Dias() +"|"
				+ this.getIgual240Dias() +"|"
				+ this.getMayor240Dias() +"|"
				+ this.getPagoRealizado() +"|"
				+ this.getMontoPagado() +"|"
				+ this.getFechaUltimoPago() +"|"
				+ this.getMontoUltimoPago()  +"|"
				+ this.getEstadoActualCobranza() +"|"
				+ this.getProducto() +"|"
				+ this.getCuentaClabe() +"|"
				+ this.getDiasImpago() +"|"
				+ this.getTotalInteresCovid() +"|"
				+ this.getTotalIvaCovid() +"|"
				+ this.getTotalCovid() +"|"
				+ this.getPagoMensualIntCovid() +"|"
				+ this.getPagoMensualIvaCovid() +"|"
				+ this.getTotalMensualCovid() +"|"
				+ this.getAssumaProxPagoMasCovid();
	}
	
	
	
}
