package finanmadrid.beans.panelSolar;

public class MasivoPanelSolarMoralesBean {
	
	private String determinanteGuardarDato;

	private String razonSocial;
	private String rfc;
	private Long   idDatosPerNivel;
	private String email;
	private String paginaWeb;
	private String ld;
	private Long   cveTipoCalle;
	private String nombreCalle;
	private String numExterno;
	private String numInterno;
	private Long   idTiposDomicilios;
	private String claveCodigoPostal;
	private String claveEstado;
	private String claveCiudad;
	private String claveColonia;
	private String ladaCelular;
	private String celularNumero;
	private Double tasa;
	private Long   plazoOriginal;
	private Long   plazoNuevo;
	private Double seguroAuto;
	private Double importeFinanciarOriginal;
	private String aseguradoraAuto;
	private Double catOrigen;
	private Double mensualidadOrigen;
	private Double valorVehiculo;
	private Double importeFinanciarNuevo;
	
	private String representanteLegal;
	private String rfcRepresentanteLegal;
	private String escrituraPublica;
	private String fechaEscrituraPublica;
	private String numNotario;
	private String nombreNotario;
	private String folioMercantil;
	private String escrituraPoderes;
	private String fechaEscrituraPoderes;
	private String numNotarioPoderes;
	private String nombreNotarioPoderes;
	private String folioPoderes;
	private String razonSocialCorta;
	
	private Long   numEmpleados;
	private Double activo;
	private Double pasivo;
	private Double deudores;
	private Double acredores;
	private Double capitalSocial;
	private Double capitalContable;
	private Double facturacionUltimoMes;
	private Double facturacionUltimoEjercicio;
	private Double utilidadUltimoEjercicio;
	private Double otrosPasivos;
	private Double proveedores;
	private Double pasivoCortoPlazo;
	private Double pasivoLargoPlazo;
	private Double activoFijo;
	private Double activoCirculante;
	private Long   idOrigenRecursos;
	private String descripcionOrigenRecursos;
	private String detalleOrigenOtros;
	private Double utilidadOperativaActual;
	private Double utilidadOperativaAnterior;
	private Double ebitda;
	private Double bancosCortoPlazo;
	private Double filialesCortoPlazo;
	private Double bancosLargoPlazo;
	private Double filialesLargoPlazo;
	private Double valorCapacidadPago;
	
//	private Long   cveRelacionComercial;
//	private String razonSocialRefComercial;
	private String paternoAccionista;
	private String maternoAccionista;
	private String fechaNacimientoAccionista;
	private String rfcAccionista;
	private String nombreAccionista;
	private String cargoPublico;
	private Long   participacionPorcentaje;
	private Double participacionMonto;
	
	private Long   idDocumento;
	private String numeroIdentificacion;	
	private String   fechaExpiracion;
	
	private String nuevoUsado;

	
	//AVAL
	
	private Long   cveParentescoAval;
	private String paternoAval;
	private String maternoAval;
	private String nombreAval;
	private String   fechaNacimientoAval;
	private String rfcAval;
	private String sexoAval;
	private Long cveEdoCivilAval;
	private String cveNacionalidadAval;
	private Long cveGradoEstudiosAval;
	private Long cveEstadoAval;
	private Long dependienteAval;
	private String curpAval;
	private String emailAval;
	private Long cveViviendaAval; 
	private String ocupadoCargoSiNoAval;
	private String cargoAval;
	private Long cveTipoCalleAval;
	private String nombreCalleAval;
	private String numExternoAval;
	private String numInternoAval;
	private Long idTiposDomiciliosAval;
	private String claveCodigoPostalAval;
	private String claveEstadoAval;
	private String claveCiudadAval;
	private String claveColoniaAval;
	private Long antiguedadAniosAval;
	private Long antiguedadMesesAval;
	private String ladaCelularAval;
	private String celularNumeroAval;
	
	private Long idRegimenFiscalAval;
	private Long cveProfesionAval;
	private String inicioLaboralAval;
	private Long idClienteEmpleadoAval;
	private Long idEmpleoInegiAval;
	private Long idActividadEcoCnbvAval;
	private String fechaContratoActualAval;
	private Long cveContratoAval;
	private String puestoAval;
	private String empresaAval;
	private Long cveActividadAval;
	private Long idCatSectorEmpresaAval;
	private String actividadPrincipalAval;
	private String emailLaboralesAval;
	private Long antiguedadAniosLaboralesAval;
	private Long antiguedadMesesLaboralesAval;
	private Long cveTipoCalleLaboralesAval;
	private String nombreCalleLaboralesAval;
	private String numExternoLaboralesAval;
	private String numInternoLaboralesAval;
	private String claveCodigoPostalLaboralesAval;
	private String claveEstadoLaboralesAval;
	private String claveCiudadLaboralesAval;
	private String claveColoniaLaboralesAval;
	private String ladaOficinaAval;
	private String oficinaNumeroAval;
	private String oficinaExtAval;
	
	private Double brutoAval;
	private Double netoAval;
	private Double egresoMensualFijoAval;
	private Double egresoAlquilerHipotecaAval;
	private Double variableAval;
	private String conceptoVariableAval;
	private Double otrosIngresosAval;
	private String conceptoOtrosIngresosAval;
	private String vehiculoPropioAval;
	private String vehiculoPropioDescripcionAval;
	private Double valorPatrimonioAval;
	private String valorPatrimonioDescripcionAval;
	private Long idOrigenRecursosAval;
	private String efirmaAval;
	
	private Long   idDocumentoAval;
	private String numeroIdentificacionAval;	
	private String   fechaExpiracionAval;
	private String fechaFirma;
	
	public MasivoPanelSolarMoralesBean() {

	}


	public String getDeterminanteGuardarDato() {
		return determinanteGuardarDato;
	}


	public void setDeterminanteGuardarDato(String determinanteGuardarDato) {
		this.determinanteGuardarDato = determinanteGuardarDato;
	}


	public String getRazonSocial() {
		return razonSocial;
	}


	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}


	public String getRfc() {
		return rfc;
	}


	public void setRfc(String rfc) {
		this.rfc = rfc;
	}


	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}


	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getPaginaWeb() {
		return paginaWeb;
	}


	public void setPaginaWeb(String paginaWeb) {
		this.paginaWeb = paginaWeb;
	}


	public String getLd() {
		return ld;
	}


	public void setLd(String ld) {
		this.ld = ld;
	}


	public Long getCveTipoCalle() {
		return cveTipoCalle;
	}


	public void setCveTipoCalle(Long cveTipoCalle) {
		this.cveTipoCalle = cveTipoCalle;
	}


	public String getNombreCalle() {
		return nombreCalle;
	}


	public void setNombreCalle(String nombreCalle) {
		this.nombreCalle = nombreCalle;
	}


	public String getNumExterno() {
		return numExterno;
	}


	public void setNumExterno(String numExterno) {
		this.numExterno = numExterno;
	}


	public String getNumInterno() {
		return numInterno;
	}


	public void setNumInterno(String numInterno) {
		this.numInterno = numInterno;
	}


	public Long getIdTiposDomicilios() {
		return idTiposDomicilios;
	}


	public void setIdTiposDomicilios(Long idTiposDomicilios) {
		this.idTiposDomicilios = idTiposDomicilios;
	}


	public String getClaveCodigoPostal() {
		return claveCodigoPostal;
	}


	public void setClaveCodigoPostal(String claveCodigoPostal) {
		this.claveCodigoPostal = claveCodigoPostal;
	}


	public String getClaveEstado() {
		return claveEstado;
	}


	public void setClaveEstado(String claveEstado) {
		this.claveEstado = claveEstado;
	}


	public String getClaveCiudad() {
		return claveCiudad;
	}


	public void setClaveCiudad(String claveCiudad) {
		this.claveCiudad = claveCiudad;
	}


	public String getClaveColonia() {
		return claveColonia;
	}


	public void setClaveColonia(String claveColonia) {
		this.claveColonia = claveColonia;
	}


	public String getLadaCelular() {
		return ladaCelular;
	}


	public void setLadaCelular(String ladaCelular) {
		this.ladaCelular = ladaCelular;
	}


	public String getCelularNumero() {
		return celularNumero;
	}


	public void setCelularNumero(String celularNumero) {
		this.celularNumero = celularNumero;
	}


	public Double getTasa() {
		return tasa;
	}


	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}


	public Long getPlazoOriginal() {
		return plazoOriginal;
	}


	public void setPlazoOriginal(Long plazoOriginal) {
		this.plazoOriginal = plazoOriginal;
	}


	public Long getPlazoNuevo() {
		return plazoNuevo;
	}


	public void setPlazoNuevo(Long plazoNuevo) {
		this.plazoNuevo = plazoNuevo;
	}


	public Double getSeguroAuto() {
		return seguroAuto;
	}


	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}

	public Double getImporteFinanciarOriginal() {
		return importeFinanciarOriginal;
	}


	public void setImporteFinanciarOriginal(Double importeFinanciarOriginal) {
		this.importeFinanciarOriginal = importeFinanciarOriginal;
	}


	public String getAseguradoraAuto() {
		return aseguradoraAuto;
	}


	public void setAseguradoraAuto(String aseguradoraAuto) {
		this.aseguradoraAuto = aseguradoraAuto;
	}


	public Double getCatOrigen() {
		return catOrigen;
	}


	public void setCatOrigen(Double catOrigen) {
		this.catOrigen = catOrigen;
	}


	public Double getMensualidadOrigen() {
		return mensualidadOrigen;
	}


	public void setMensualidadOrigen(Double mensualidadOrigen) {
		this.mensualidadOrigen = mensualidadOrigen;
	}


	public Double getValorVehiculo() {
		return valorVehiculo;
	}


	public void setValorVehiculo(Double valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}


	public Double getImporteFinanciarNuevo() {
		return importeFinanciarNuevo;
	}


	public void setImporteFinanciarNuevo(Double importeFinanciarNuevo) {
		this.importeFinanciarNuevo = importeFinanciarNuevo;
	}


	public Long getIdDocumento() {
		return idDocumento;
	}


	public void setIdDocumento(Long idDocumento) {
		this.idDocumento = idDocumento;
	}


	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}


	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}


	public String getFechaExpiracion() {
		return fechaExpiracion;
	}


	public void setFechaExpiracion(String fechaExpiracion) {
		this.fechaExpiracion = fechaExpiracion;
	}


	public Long getCveParentescoAval() {
		return cveParentescoAval;
	}


	public void setCveParentescoAval(Long cveParentescoAval) {
		this.cveParentescoAval = cveParentescoAval;
	}


	public String getPaternoAval() {
		return paternoAval;
	}


	public void setPaternoAval(String paternoAval) {
		this.paternoAval = paternoAval;
	}


	public String getMaternoAval() {
		return maternoAval;
	}


	public void setMaternoAval(String maternoAval) {
		this.maternoAval = maternoAval;
	}


	public String getNombreAval() {
		return nombreAval;
	}


	public void setNombreAval(String nombreAval) {
		this.nombreAval = nombreAval;
	}


	public String getFechaNacimientoAval() {
		return fechaNacimientoAval;
	}


	public void setFechaNacimientoAval(String fechaNacimientoAval) {
		this.fechaNacimientoAval = fechaNacimientoAval;
	}


	public String getRfcAval() {
		return rfcAval;
	}


	public void setRfcAval(String rfcAval) {
		this.rfcAval = rfcAval;
	}


	public String getSexoAval() {
		return sexoAval;
	}


	public void setSexoAval(String sexoAval) {
		this.sexoAval = sexoAval;
	}


	public Long getCveEdoCivilAval() {
		return cveEdoCivilAval;
	}


	public void setCveEdoCivilAval(Long cveEdoCivilAval) {
		this.cveEdoCivilAval = cveEdoCivilAval;
	}


	public String getCveNacionalidadAval() {
		return cveNacionalidadAval;
	}


	public void setCveNacionalidadAval(String cveNacionalidadAval) {
		this.cveNacionalidadAval = cveNacionalidadAval;
	}


	public Long getCveGradoEstudiosAval() {
		return cveGradoEstudiosAval;
	}


	public void setCveGradoEstudiosAval(Long cveGradoEstudiosAval) {
		this.cveGradoEstudiosAval = cveGradoEstudiosAval;
	}


	public Long getCveEstadoAval() {
		return cveEstadoAval;
	}


	public void setCveEstadoAval(Long cveEstadoAval) {
		this.cveEstadoAval = cveEstadoAval;
	}


	public Long getDependienteAval() {
		return dependienteAval;
	}


	public void setDependienteAval(Long dependienteAval) {
		this.dependienteAval = dependienteAval;
	}


	public String getCurpAval() {
		return curpAval;
	}


	public void setCurpAval(String curpAval) {
		this.curpAval = curpAval;
	}


	public String getEmailAval() {
		return emailAval;
	}


	public void setEmailAval(String emailAval) {
		this.emailAval = emailAval;
	}


	public Long getCveViviendaAval() {
		return cveViviendaAval;
	}


	public void setCveViviendaAval(Long cveViviendaAval) {
		this.cveViviendaAval = cveViviendaAval;
	}


	public String getOcupadoCargoSiNoAval() {
		return ocupadoCargoSiNoAval;
	}


	public void setOcupadoCargoSiNoAval(String ocupadoCargoSiNoAval) {
		this.ocupadoCargoSiNoAval = ocupadoCargoSiNoAval;
	}


	public String getCargoAval() {
		return cargoAval;
	}


	public void setCargoAval(String cargoAval) {
		this.cargoAval = cargoAval;
	}


	public Long getCveTipoCalleAval() {
		return cveTipoCalleAval;
	}


	public void setCveTipoCalleAval(Long cveTipoCalleAval) {
		this.cveTipoCalleAval = cveTipoCalleAval;
	}


	public String getNombreCalleAval() {
		return nombreCalleAval;
	}


	public void setNombreCalleAval(String nombreCalleAval) {
		this.nombreCalleAval = nombreCalleAval;
	}


	public String getNumExternoAval() {
		return numExternoAval;
	}


	public void setNumExternoAval(String numExternoAval) {
		this.numExternoAval = numExternoAval;
	}


	public String getNumInternoAval() {
		return numInternoAval;
	}


	public void setNumInternoAval(String numInternoAval) {
		this.numInternoAval = numInternoAval;
	}


	public Long getIdTiposDomiciliosAval() {
		return idTiposDomiciliosAval;
	}


	public void setIdTiposDomiciliosAval(Long idTiposDomiciliosAval) {
		this.idTiposDomiciliosAval = idTiposDomiciliosAval;
	}


	public String getClaveCodigoPostalAval() {
		return claveCodigoPostalAval;
	}


	public void setClaveCodigoPostalAval(String claveCodigoPostalAval) {
		this.claveCodigoPostalAval = claveCodigoPostalAval;
	}


	public String getClaveEstadoAval() {
		return claveEstadoAval;
	}


	public void setClaveEstadoAval(String claveEstadoAval) {
		this.claveEstadoAval = claveEstadoAval;
	}


	public String getClaveCiudadAval() {
		return claveCiudadAval;
	}


	public void setClaveCiudadAval(String claveCiudadAval) {
		this.claveCiudadAval = claveCiudadAval;
	}


	public String getClaveColoniaAval() {
		return claveColoniaAval;
	}


	public void setClaveColoniaAval(String claveColoniaAval) {
		this.claveColoniaAval = claveColoniaAval;
	}


	public Long getAntiguedadAniosAval() {
		return antiguedadAniosAval;
	}


	public void setAntiguedadAniosAval(Long antiguedadAniosAval) {
		this.antiguedadAniosAval = antiguedadAniosAval;
	}


	public Long getAntiguedadMesesAval() {
		return antiguedadMesesAval;
	}


	public void setAntiguedadMesesAval(Long antiguedadMesesAval) {
		this.antiguedadMesesAval = antiguedadMesesAval;
	}


	public String getLadaCelularAval() {
		return ladaCelularAval;
	}


	public void setLadaCelularAval(String ladaCelularAval) {
		this.ladaCelularAval = ladaCelularAval;
	}


	public String getCelularNumeroAval() {
		return celularNumeroAval;
	}


	public void setCelularNumeroAval(String celularNumeroAval) {
		this.celularNumeroAval = celularNumeroAval;
	}


	public Long getIdRegimenFiscalAval() {
		return idRegimenFiscalAval;
	}


	public void setIdRegimenFiscalAval(Long idRegimenFiscalAval) {
		this.idRegimenFiscalAval = idRegimenFiscalAval;
	}


	public Long getCveProfesionAval() {
		return cveProfesionAval;
	}


	public void setCveProfesionAval(Long cveProfesionAval) {
		this.cveProfesionAval = cveProfesionAval;
	}


	public String getInicioLaboralAval() {
		return inicioLaboralAval;
	}


	public void setInicioLaboralAval(String inicioLaboralAval) {
		this.inicioLaboralAval = inicioLaboralAval;
	}


	public Long getIdClienteEmpleadoAval() {
		return idClienteEmpleadoAval;
	}


	public void setIdClienteEmpleadoAval(Long idClienteEmpleadoAval) {
		this.idClienteEmpleadoAval = idClienteEmpleadoAval;
	}


	public Long getIdEmpleoInegiAval() {
		return idEmpleoInegiAval;
	}


	public void setIdEmpleoInegiAval(Long idEmpleoInegiAval) {
		this.idEmpleoInegiAval = idEmpleoInegiAval;
	}


	public Long getIdActividadEcoCnbvAval() {
		return idActividadEcoCnbvAval;
	}


	public void setIdActividadEcoCnbvAval(Long idActividadEcoCnbvAval) {
		this.idActividadEcoCnbvAval = idActividadEcoCnbvAval;
	}


	public String getFechaContratoActualAval() {
		return fechaContratoActualAval;
	}


	public void setFechaContratoActualAval(String fechaContratoActualAval) {
		this.fechaContratoActualAval = fechaContratoActualAval;
	}


	public Long getCveContratoAval() {
		return cveContratoAval;
	}


	public void setCveContratoAval(Long cveContratoAval) {
		this.cveContratoAval = cveContratoAval;
	}


	public String getPuestoAval() {
		return puestoAval;
	}


	public void setPuestoAval(String puestoAval) {
		this.puestoAval = puestoAval;
	}


	public String getEmpresaAval() {
		return empresaAval;
	}


	public void setEmpresaAval(String empresaAval) {
		this.empresaAval = empresaAval;
	}


	public Long getCveActividadAval() {
		return cveActividadAval;
	}


	public void setCveActividadAval(Long cveActividadAval) {
		this.cveActividadAval = cveActividadAval;
	}


	public Long getIdCatSectorEmpresaAval() {
		return idCatSectorEmpresaAval;
	}


	public void setIdCatSectorEmpresaAval(Long idCatSectorEmpresaAval) {
		this.idCatSectorEmpresaAval = idCatSectorEmpresaAval;
	}


	public String getActividadPrincipalAval() {
		return actividadPrincipalAval;
	}


	public void setActividadPrincipalAval(String actividadPrincipalAval) {
		this.actividadPrincipalAval = actividadPrincipalAval;
	}


	public String getEmailLaboralesAval() {
		return emailLaboralesAval;
	}


	public void setEmailLaboralesAval(String emailLaboralesAval) {
		this.emailLaboralesAval = emailLaboralesAval;
	}


	public Long getAntiguedadAniosLaboralesAval() {
		return antiguedadAniosLaboralesAval;
	}


	public void setAntiguedadAniosLaboralesAval(Long antiguedadAniosLaboralesAval) {
		this.antiguedadAniosLaboralesAval = antiguedadAniosLaboralesAval;
	}


	public Long getAntiguedadMesesLaboralesAval() {
		return antiguedadMesesLaboralesAval;
	}


	public void setAntiguedadMesesLaboralesAval(Long antiguedadMesesLaboralesAval) {
		this.antiguedadMesesLaboralesAval = antiguedadMesesLaboralesAval;
	}


	public Long getCveTipoCalleLaboralesAval() {
		return cveTipoCalleLaboralesAval;
	}


	public void setCveTipoCalleLaboralesAval(Long cveTipoCalleLaboralesAval) {
		this.cveTipoCalleLaboralesAval = cveTipoCalleLaboralesAval;
	}


	public String getNombreCalleLaboralesAval() {
		return nombreCalleLaboralesAval;
	}


	public void setNombreCalleLaboralesAval(String nombreCalleLaboralesAval) {
		this.nombreCalleLaboralesAval = nombreCalleLaboralesAval;
	}


	public String getNumExternoLaboralesAval() {
		return numExternoLaboralesAval;
	}


	public void setNumExternoLaboralesAval(String numExternoLaboralesAval) {
		this.numExternoLaboralesAval = numExternoLaboralesAval;
	}


	public String getNumInternoLaboralesAval() {
		return numInternoLaboralesAval;
	}


	public void setNumInternoLaboralesAval(String numInternoLaboralesAval) {
		this.numInternoLaboralesAval = numInternoLaboralesAval;
	}


	public String getClaveCodigoPostalLaboralesAval() {
		return claveCodigoPostalLaboralesAval;
	}


	public void setClaveCodigoPostalLaboralesAval(String claveCodigoPostalLaboralesAval) {
		this.claveCodigoPostalLaboralesAval = claveCodigoPostalLaboralesAval;
	}


	public String getClaveEstadoLaboralesAval() {
		return claveEstadoLaboralesAval;
	}


	public void setClaveEstadoLaboralesAval(String claveEstadoLaboralesAval) {
		this.claveEstadoLaboralesAval = claveEstadoLaboralesAval;
	}


	public String getClaveCiudadLaboralesAval() {
		return claveCiudadLaboralesAval;
	}


	public void setClaveCiudadLaboralesAval(String claveCiudadLaboralesAval) {
		this.claveCiudadLaboralesAval = claveCiudadLaboralesAval;
	}


	public String getClaveColoniaLaboralesAval() {
		return claveColoniaLaboralesAval;
	}


	public void setClaveColoniaLaboralesAval(String claveColoniaLaboralesAval) {
		this.claveColoniaLaboralesAval = claveColoniaLaboralesAval;
	}


	public String getLadaOficinaAval() {
		return ladaOficinaAval;
	}


	public void setLadaOficinaAval(String ladaOficinaAval) {
		this.ladaOficinaAval = ladaOficinaAval;
	}


	public String getOficinaNumeroAval() {
		return oficinaNumeroAval;
	}


	public void setOficinaNumeroAval(String oficinaNumeroAval) {
		this.oficinaNumeroAval = oficinaNumeroAval;
	}


	public String getOficinaExtAval() {
		return oficinaExtAval;
	}


	public void setOficinaExtAval(String oficinaExtAval) {
		this.oficinaExtAval = oficinaExtAval;
	}


	public Double getBrutoAval() {
		return brutoAval;
	}


	public void setBrutoAval(Double brutoAval) {
		this.brutoAval = brutoAval;
	}


	public Double getNetoAval() {
		return netoAval;
	}


	public void setNetoAval(Double netoAval) {
		this.netoAval = netoAval;
	}


	public Double getEgresoMensualFijoAval() {
		return egresoMensualFijoAval;
	}


	public void setEgresoMensualFijoAval(Double egresoMensualFijoAval) {
		this.egresoMensualFijoAval = egresoMensualFijoAval;
	}


	public Double getEgresoAlquilerHipotecaAval() {
		return egresoAlquilerHipotecaAval;
	}


	public void setEgresoAlquilerHipotecaAval(Double egresoAlquilerHipotecaAval) {
		this.egresoAlquilerHipotecaAval = egresoAlquilerHipotecaAval;
	}


	public Double getVariableAval() {
		return variableAval;
	}


	public void setVariableAval(Double variableAval) {
		this.variableAval = variableAval;
	}


	public String getConceptoVariableAval() {
		return conceptoVariableAval;
	}


	public void setConceptoVariableAval(String conceptoVariableAval) {
		this.conceptoVariableAval = conceptoVariableAval;
	}


	public Double getOtrosIngresosAval() {
		return otrosIngresosAval;
	}


	public void setOtrosIngresosAval(Double otrosIngresosAval) {
		this.otrosIngresosAval = otrosIngresosAval;
	}


	public String getConceptoOtrosIngresosAval() {
		return conceptoOtrosIngresosAval;
	}


	public void setConceptoOtrosIngresosAval(String conceptoOtrosIngresosAval) {
		this.conceptoOtrosIngresosAval = conceptoOtrosIngresosAval;
	}


	public String getVehiculoPropioAval() {
		return vehiculoPropioAval;
	}


	public void setVehiculoPropioAval(String vehiculoPropioAval) {
		this.vehiculoPropioAval = vehiculoPropioAval;
	}


	public String getVehiculoPropioDescripcionAval() {
		return vehiculoPropioDescripcionAval;
	}


	public void setVehiculoPropioDescripcionAval(String vehiculoPropioDescripcionAval) {
		this.vehiculoPropioDescripcionAval = vehiculoPropioDescripcionAval;
	}


	public Double getValorPatrimonioAval() {
		return valorPatrimonioAval;
	}


	public void setValorPatrimonioAval(Double valorPatrimonioAval) {
		this.valorPatrimonioAval = valorPatrimonioAval;
	}


	public String getValorPatrimonioDescripcionAval() {
		return valorPatrimonioDescripcionAval;
	}


	public void setValorPatrimonioDescripcionAval(String valorPatrimonioDescripcionAval) {
		this.valorPatrimonioDescripcionAval = valorPatrimonioDescripcionAval;
	}


	public Long getIdOrigenRecursosAval() {
		return idOrigenRecursosAval;
	}


	public void setIdOrigenRecursosAval(Long idOrigenRecursosAval) {
		this.idOrigenRecursosAval = idOrigenRecursosAval;
	}


	public String getEfirmaAval() {
		return efirmaAval;
	}


	public void setEfirmaAval(String efirmaAval) {
		this.efirmaAval = efirmaAval;
	}


	public Long getIdDocumentoAval() {
		return idDocumentoAval;
	}


	public void setIdDocumentoAval(Long idDocumentoAval) {
		this.idDocumentoAval = idDocumentoAval;
	}


	public String getNumeroIdentificacionAval() {
		return numeroIdentificacionAval;
	}


	public void setNumeroIdentificacionAval(String numeroIdentificacionAval) {
		this.numeroIdentificacionAval = numeroIdentificacionAval;
	}


	public String getFechaExpiracionAval() {
		return fechaExpiracionAval;
	}


	public void setFechaExpiracionAval(String fechaExpiracionAval) {
		this.fechaExpiracionAval = fechaExpiracionAval;
	}


	public String getRepresentanteLegal() {
		return representanteLegal;
	}


	public void setRepresentanteLegal(String representanteLegal) {
		this.representanteLegal = representanteLegal;
	}


	public String getRfcRepresentanteLegal() {
		return rfcRepresentanteLegal;
	}


	public void setRfcRepresentanteLegal(String rfcRepresentanteLegal) {
		this.rfcRepresentanteLegal = rfcRepresentanteLegal;
	}


	public String getEscrituraPublica() {
		return escrituraPublica;
	}


	public void setEscrituraPublica(String escrituraPublica) {
		this.escrituraPublica = escrituraPublica;
	}

	public String getNumNotario() {
		return numNotario;
	}


	public void setNumNotario(String numNotario) {
		this.numNotario = numNotario;
	}


	public String getNombreNotario() {
		return nombreNotario;
	}


	public void setNombreNotario(String nombreNotario) {
		this.nombreNotario = nombreNotario;
	}


	public String getFolioMercantil() {
		return folioMercantil;
	}


	public void setFolioMercantil(String folioMercantil) {
		this.folioMercantil = folioMercantil;
	}


	public String getEscrituraPoderes() {
		return escrituraPoderes;
	}


	public void setEscrituraPoderes(String escrituraPoderes) {
		this.escrituraPoderes = escrituraPoderes;
	}

	public String getNumNotarioPoderes() {
		return numNotarioPoderes;
	}


	public void setNumNotarioPoderes(String numNotarioPoderes) {
		this.numNotarioPoderes = numNotarioPoderes;
	}


	public String getNombreNotarioPoderes() {
		return nombreNotarioPoderes;
	}


	public void setNombreNotarioPoderes(String nombreNotarioPoderes) {
		this.nombreNotarioPoderes = nombreNotarioPoderes;
	}


	public String getFolioPoderes() {
		return folioPoderes;
	}


	public void setFolioPoderes(String folioPoderes) {
		this.folioPoderes = folioPoderes;
	}


	public String getRazonSocialCorta() {
		return razonSocialCorta;
	}


	public void setRazonSocialCorta(String razonSocialCorta) {
		this.razonSocialCorta = razonSocialCorta;
	}


	public Long getNumEmpleados() {
		return numEmpleados;
	}


	public void setNumEmpleados(Long numEmpleados) {
		this.numEmpleados = numEmpleados;
	}


	public Double getActivo() {
		return activo;
	}


	public void setActivo(Double activo) {
		this.activo = activo;
	}


	public Double getPasivo() {
		return pasivo;
	}


	public void setPasivo(Double pasivo) {
		this.pasivo = pasivo;
	}


	public Double getDeudores() {
		return deudores;
	}


	public void setDeudores(Double deudores) {
		this.deudores = deudores;
	}


	public Double getAcredores() {
		return acredores;
	}


	public void setAcredores(Double acredores) {
		this.acredores = acredores;
	}


	public Double getCapitalSocial() {
		return capitalSocial;
	}


	public void setCapitalSocial(Double capitalSocial) {
		this.capitalSocial = capitalSocial;
	}


	public Double getCapitalContable() {
		return capitalContable;
	}


	public void setCapitalContable(Double capitalContable) {
		this.capitalContable = capitalContable;
	}


	public Double getFacturacionUltimoMes() {
		return facturacionUltimoMes;
	}


	public void setFacturacionUltimoMes(Double facturacionUltimoMes) {
		this.facturacionUltimoMes = facturacionUltimoMes;
	}


	public Double getFacturacionUltimoEjercicio() {
		return facturacionUltimoEjercicio;
	}


	public void setFacturacionUltimoEjercicio(Double facturacionUltimoEjercicio) {
		this.facturacionUltimoEjercicio = facturacionUltimoEjercicio;
	}


	public Double getUtilidadUltimoEjercicio() {
		return utilidadUltimoEjercicio;
	}


	public void setUtilidadUltimoEjercicio(Double utilidadUltimoEjercicio) {
		this.utilidadUltimoEjercicio = utilidadUltimoEjercicio;
	}


	public Double getOtrosPasivos() {
		return otrosPasivos;
	}


	public void setOtrosPasivos(Double otrosPasivos) {
		this.otrosPasivos = otrosPasivos;
	}


	public Double getProveedores() {
		return proveedores;
	}


	public void setProveedores(Double proveedores) {
		this.proveedores = proveedores;
	}


	public Double getPasivoCortoPlazo() {
		return pasivoCortoPlazo;
	}


	public void setPasivoCortoPlazo(Double pasivoCortoPlazo) {
		this.pasivoCortoPlazo = pasivoCortoPlazo;
	}


	public Double getPasivoLargoPlazo() {
		return pasivoLargoPlazo;
	}


	public void setPasivoLargoPlazo(Double pasivoLargoPlazo) {
		this.pasivoLargoPlazo = pasivoLargoPlazo;
	}


	public Double getActivoFijo() {
		return activoFijo;
	}


	public void setActivoFijo(Double activoFijo) {
		this.activoFijo = activoFijo;
	}


	public Double getActivoCirculante() {
		return activoCirculante;
	}


	public void setActivoCirculante(Double activoCirculante) {
		this.activoCirculante = activoCirculante;
	}


	public Long getIdOrigenRecursos() {
		return idOrigenRecursos;
	}


	public void setIdOrigenRecursos(Long idOrigenRecursos) {
		this.idOrigenRecursos = idOrigenRecursos;
	}


	public String getDescripcionOrigenRecursos() {
		return descripcionOrigenRecursos;
	}


	public void setDescripcionOrigenRecursos(String descripcionOrigenRecursos) {
		this.descripcionOrigenRecursos = descripcionOrigenRecursos;
	}


	public String getDetalleOrigenOtros() {
		return detalleOrigenOtros;
	}


	public void setDetalleOrigenOtros(String detalleOrigenOtros) {
		this.detalleOrigenOtros = detalleOrigenOtros;
	}


	public Double getUtilidadOperativaActual() {
		return utilidadOperativaActual;
	}


	public void setUtilidadOperativaActual(Double utilidadOperativaActual) {
		this.utilidadOperativaActual = utilidadOperativaActual;
	}


	public Double getUtilidadOperativaAnterior() {
		return utilidadOperativaAnterior;
	}


	public void setUtilidadOperativaAnterior(Double utilidadOperativaAnterior) {
		this.utilidadOperativaAnterior = utilidadOperativaAnterior;
	}


	public Double getEbitda() {
		return ebitda;
	}


	public void setEbitda(Double ebitda) {
		this.ebitda = ebitda;
	}


	public Double getBancosCortoPlazo() {
		return bancosCortoPlazo;
	}


	public void setBancosCortoPlazo(Double bancosCortoPlazo) {
		this.bancosCortoPlazo = bancosCortoPlazo;
	}


	public Double getFilialesCortoPlazo() {
		return filialesCortoPlazo;
	}


	public void setFilialesCortoPlazo(Double filialesCortoPlazo) {
		this.filialesCortoPlazo = filialesCortoPlazo;
	}


	public Double getBancosLargoPlazo() {
		return bancosLargoPlazo;
	}


	public void setBancosLargoPlazo(Double bancosLargoPlazo) {
		this.bancosLargoPlazo = bancosLargoPlazo;
	}


	public Double getFilialesLargoPlazo() {
		return filialesLargoPlazo;
	}


	public void setFilialesLargoPlazo(Double filialesLargoPlazo) {
		this.filialesLargoPlazo = filialesLargoPlazo;
	}


	public Double getValorCapacidadPago() {
		return valorCapacidadPago;
	}


	public void setValorCapacidadPago(Double valorCapacidadPago) {
		this.valorCapacidadPago = valorCapacidadPago;
	}


//	public Long getCveRelacionComercial() {
//		return cveRelacionComercial;
//	}
//
//
//	public void setCveRelacionComercial(Long cveRelacionComercial) {
//		this.cveRelacionComercial = cveRelacionComercial;
//	}
//
//
//	public String getRazonSocialRefComercial() {
//		return razonSocialRefComercial;
//	}
//
//
//	public void setRazonSocialRefComercial(String razonSocialRefComercial) {
//		this.razonSocialRefComercial = razonSocialRefComercial;
//	}


	public String getPaternoAccionista() {
		return paternoAccionista;
	}


	public void setPaternoAccionista(String paternoAccionista) {
		this.paternoAccionista = paternoAccionista;
	}


	public String getMaternoAccionista() {
		return maternoAccionista;
	}


	public void setMaternoAccionista(String maternoAccionista) {
		this.maternoAccionista = maternoAccionista;
	}

	public String getRfcAccionista() {
		return rfcAccionista;
	}


	public void setRfcAccionista(String rfcAccionista) {
		this.rfcAccionista = rfcAccionista;
	}


	public String getNombreAccionista() {
		return nombreAccionista;
	}


	public void setNombreAccionista(String nombreAccionista) {
		this.nombreAccionista = nombreAccionista;
	}


	public String getCargoPublico() {
		return cargoPublico;
	}


	public void setCargoPublico(String cargoPublico) {
		this.cargoPublico = cargoPublico;
	}


	public Long getParticipacionPorcentaje() {
		return participacionPorcentaje;
	}


	public void setParticipacionPorcentaje(Long participacionPorcentaje) {
		this.participacionPorcentaje = participacionPorcentaje;
	}


	public Double getParticipacionMonto() {
		return participacionMonto;
	}


	public void setParticipacionMonto(Double participacionMonto) {
		this.participacionMonto = participacionMonto;
	}


	public String getNuevoUsado() {
		return nuevoUsado;
	}


	public void setNuevoUsado(String nuevoUsado) {
		this.nuevoUsado = nuevoUsado;
	}


	public String getFechaEscrituraPublica() {
		return fechaEscrituraPublica;
	}


	public void setFechaEscrituraPublica(String fechaEscrituraPublica) {
		this.fechaEscrituraPublica = fechaEscrituraPublica;
	}


	public String getFechaEscrituraPoderes() {
		return fechaEscrituraPoderes;
	}


	public void setFechaEscrituraPoderes(String fechaEscrituraPoderes) {
		this.fechaEscrituraPoderes = fechaEscrituraPoderes;
	}


	public String getFechaNacimientoAccionista() {
		return fechaNacimientoAccionista;
	}


	public void setFechaNacimientoAccionista(String fechaNacimientoAccionista) {
		this.fechaNacimientoAccionista = fechaNacimientoAccionista;
	}


	public String getFechaFirma() {
		return fechaFirma;
	}


	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	
	
	
}


