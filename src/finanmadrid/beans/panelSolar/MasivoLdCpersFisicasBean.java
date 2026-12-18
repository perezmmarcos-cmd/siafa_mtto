package finanmadrid.beans.panelSolar;

public class MasivoLdCpersFisicasBean {
	
	private String determinanteGuardarDato;

	
	private String nuevoUsado;
	private Long   cveTipoVehiculo;
	private Double tasa;
	private Long   plazoOriginal;
	private Long   plazoNuevo;
	private Double importeFinanciarOriginal;
	private Double seguroAutoOriginal;
	private Double seguroVidaOriginal;
	private String aseguradoraVida;
	private String aseguradoraAuto;
	private String ld;
	private Double catOrigen;
	private Double mensualidadOrigen;
	private Double valorVehiculo;
	private Double importeFinanciarNuevo;
	private Long   cveUsoVehiculo;
	
	private String paterno;
	private String materno;
	private String nombre;
	private String   fechaNacimiento;
	private String rfc;
	private String sexo;
	private Long cveEdoCivil;//CatEstadosCivil catEstadosCivil;
	private String cveNacionalidad;//CatNacionalidades catNacionalidades;
	private Long cveGradoEstudios;//CatEstudios catEstudios;
	private Long cveEstado;//CatEstados catEstados;
	private Long dependiente;
	private String curp;
	private String email;
	private Long cveVivienda; //CatSituacionVivienda catSituacionVivienda;
	private String ocupadoCargoSiNo;
	private String cargo;
	private Long cveTipoCalle;//CatTiposCalle catTiposCalle;
	private String nombreCalle;
	private String numExterno;
	private String numInterno;
	private Long idTiposDomicilios;//FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	private String claveCodigoPostal;
	private String claveEstado;
	private String claveCiudad;
	private String claveColonia;
	private Long antiguedadAnios;
	private Long antiguedadMeses;
	private String ladaCelular;
	private String celularNumero;
	private Long   idDatosPerNivel;//DatosPerNiveles datosPerNiveles
	
	private Long idRegimenFiscal;//FmatfTCatRegimenFiscal FmatfTCatRegimenFiscal;
	private Long cveProfesion;//CatProfesiones catProfesiones;
	private String inicioLaboral;
	private Long idClienteEmpleado;//FmatfTCatClienteEmpleado fmatfTCatClienteEmpleado;
	private Long idEmpleoInegi;//FmatFtEmpleoInegi fmatFtEmpleoInegi;
	private Long idActividadEcoCnbv;//FmatfTCatActividadEcoCnbv fmatfTCatActividadEcoCnbv;
	private String fechaContratoActual;
	private Long cveContrato;//CatTiposContrato catTiposContrato;
	private String puesto;
	private String empresa;
	private Long cveActividad;//CatActividades catActividades;
	private Long idCatSectorEmpresa;//FmatfTCatSectorEmpresa fmatfTCatSectorEmpresa;
	private String actividadPrincipal;
	private String emailLaborales;
	private Long antiguedadAniosLaborales;
	private Long antiguedadMesesLaborales;
	private Long cveTipoCalleLaborales;//CatTiposCalle catTiposCalle;
	private String nombreCalleLaborales;
	private String numExternoLaborales;
	private String numInternoLaborales;
	private String claveCodigoPostalLaborales;
	private String claveEstadoLaborales;
	private String claveCiudadLaborales;
	private String claveColoniaLaborales;
	private String ladaOficina;
	private String oficinaNumero;
	private String oficinaExt;
	
	private Double bruto;
	private Double neto;
	private Double egresoMensualFijo;
	private Double egresoAlquilerHipoteca;
	private Double variable;
	private String conceptoVariable;
	private Double otrosIngresos;
	private String conceptoOtrosIngresos;
	private String vehiculoPropio;
	private String vehiculoPropioDescripcion;
	private Double valorPatrimonio;
	private String valorPatrimonioDescripcion;
	private Long idOrigenRecursos;//FmatfTCatOrigenRecursos fmatfTCatOrigenRecursos;
	private String efirma;
	
	private String paternoReferenciaUno;
	private String maternoReferenciaUno;
	private String nombreReferenciaUno;
	private Long   aniosConocerloReferenciaUno;
	private Long   cveParentescoReferenciaUno;//CatParentescos catParentescos;
	private String ladaReferenciaUno;
	private String numeroReferenciaUno;
	private String extensionReferenciaUno;
	private Long   cveTipoTelefonoReferenciaUno;//CatTipoTelefonos catTipoTelefonos;
	
	private String paternoReferenciaDos;
	private String maternoReferenciaDos;
	private String nombreReferenciaDos;
	private Long   aniosConocerloReferenciaDos;
	private Long   cveParentescoReferenciaDos;//CatParentescos catParentescos;
	private String ladaReferenciaDos;
	private String numeroReferenciaDos;
	private String extensionReferenciaDos;
	private Long   cveTipoTelefonoReferenciaDos;//CatTipoTelefonos catTipoTelefonos;
	
	private Long   idDocumento;//CatDocumentos catDocumentos;
	private String numeroIdentificacion;	
	private String   fechaExpiracion;
	
	//AVAL
	
	private Long   cveParentescoAval;
	private String paternoAval;
	private String maternoAval;
	private String nombreAval;
	private String   fechaNacimientoAval;
	private String rfcAval;
	private String sexoAval;
	private Long cveEdoCivilAval;//CatEstadosCivil catEstadosCivil;
	private String cveNacionalidadAval;//CatNacionalidades catNacionalidades;
	private Long cveGradoEstudiosAval;//CatEstudios catEstudios;
	private Long cveEstadoAval;//CatEstados catEstados;
	private Long dependienteAval;
	private String curpAval;
	private String emailAval;
	private Long cveViviendaAval; //CatSituacionVivienda catSituacionVivienda;
	private String ocupadoCargoSiNoAval;
	private String cargoAval;
	private Long cveTipoCalleAval;//CatTiposCalle catTiposCalle;
	private String nombreCalleAval;
	private String numExternoAval;
	private String numInternoAval;
	private Long idTiposDomiciliosAval;//FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	private String claveCodigoPostalAval;
	private String claveEstadoAval;
	private String claveCiudadAval;
	private String claveColoniaAval;
	private Long antiguedadAniosAval;
	private Long antiguedadMesesAval;
	private String ladaCelularAval;
	private String celularNumeroAval;
	
	private Long idRegimenFiscalAval;//FmatfTCatRegimenFiscal FmatfTCatRegimenFiscal;
	private Long cveProfesionAval;//CatProfesiones catProfesiones;
	private String inicioLaboralAval;
	private Long idClienteEmpleadoAval;//FmatfTCatClienteEmpleado fmatfTCatClienteEmpleado;
	private Long idEmpleoInegiAval;//FmatFtEmpleoInegi fmatFtEmpleoInegi;
	private Long idActividadEcoCnbvAval;//FmatfTCatActividadEcoCnbv fmatfTCatActividadEcoCnbv;
	private String fechaContratoActualAval;
	private Long cveContratoAval;//CatTiposContrato catTiposContrato;
	private String puestoAval;
	private String empresaAval;
	private Long cveActividadAval;//CatActividades catActividades;
	private Long idCatSectorEmpresaAval;//FmatfTCatSectorEmpresa fmatfTCatSectorEmpresa;
	private String actividadPrincipalAval;
	private String emailLaboralesAval;//private String emailAval;
	private Long antiguedadAniosLaboralesAval;
	private Long antiguedadMesesLaboralesAval;
	private Long cveTipoCalleLaboralesAval;//CatTiposCalle catTiposCalle;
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
	private Long idOrigenRecursosAval;//FmatfTCatOrigenRecursos fmatfTCatOrigenRecursos;
	private String efirmaAval;
	
	private Long   idDocumentoAval;//CatDocumentos catDocumentos;
	private String numeroIdentificacionAval;	
	private String   fechaExpiracionAval;
	private String fechaFirma;
	
	
	private Long cveTipoCalleFiscal;//CatTiposCalle catTiposCalle;
	private String nombreCalleFiscal;
	private String numExternoFiscal;
	private String numInternoFiscal;
	private Long idTiposDomiciliosFiscal;//FmatfTCatTiposDomicilios fmatfTCatTiposDomicilios;
	private String claveCodigoPostalFiscal;
	private String claveEstadoFiscal;
	private String claveCiudadFiscal;
	private String claveColoniaFiscal;
	
	public MasivoLdCpersFisicasBean() {

	}


	public String getDeterminanteGuardarDato() {
		return determinanteGuardarDato;
	}


	public void setDeterminanteGuardarDato(String determinanteGuardarDato) {
		this.determinanteGuardarDato = determinanteGuardarDato;
	}


	public String getNuevoUsado() {
		return nuevoUsado;
	}


	public void setNuevoUsado(String nuevoUsado) {
		this.nuevoUsado = nuevoUsado;
	}


	public Long getCveTipoVehiculo() {
		return cveTipoVehiculo;
	}


	public void setCveTipoVehiculo(Long cveTipoVehiculo) {
		this.cveTipoVehiculo = cveTipoVehiculo;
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


	public Double getImporteFinanciarOriginal() {
		return importeFinanciarOriginal;
	}


	public void setImporteFinanciarOriginal(Double importeFinanciarOriginal) {
		this.importeFinanciarOriginal = importeFinanciarOriginal;
	}


	public Double getSeguroAutoOriginal() {
		return seguroAutoOriginal;
	}


	public void setSeguroAutoOriginal(Double seguroAutoOriginal) {
		this.seguroAutoOriginal = seguroAutoOriginal;
	}


	public Double getSeguroVidaOriginal() {
		return seguroVidaOriginal;
	}


	public void setSeguroVidaOriginal(Double seguroVidaOriginal) {
		this.seguroVidaOriginal = seguroVidaOriginal;
	}


	public String getAseguradoraVida() {
		return aseguradoraVida;
	}


	public void setAseguradoraVida(String aseguradoraVida) {
		this.aseguradoraVida = aseguradoraVida;
	}


	public String getAseguradoraAuto() {
		return aseguradoraAuto;
	}


	public void setAseguradoraAuto(String aseguradoraAuto) {
		this.aseguradoraAuto = aseguradoraAuto;
	}


	public String getLd() {
		return ld;
	}


	public void setLd(String ld) {
		this.ld = ld;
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


	public Long getCveUsoVehiculo() {
		return cveUsoVehiculo;
	}


	public void setCveUsoVehiculo(Long cveUsoVehiculo) {
		this.cveUsoVehiculo = cveUsoVehiculo;
	}


	public String getPaterno() {
		return paterno;
	}


	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}


	public String getMaterno() {
		return materno;
	}


	public void setMaterno(String materno) {
		this.materno = materno;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getFechaNacimiento() {
		return fechaNacimiento;
	}


	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	public String getRfc() {
		return rfc;
	}


	public void setRfc(String rfc) {
		this.rfc = rfc;
	}


	public String getSexo() {
		return sexo;
	}


	public void setSexo(String sexo) {
		this.sexo = sexo;
	}


	public Long getCveEdoCivil() {
		return cveEdoCivil;
	}


	public void setCveEdoCivil(Long cveEdoCivil) {
		this.cveEdoCivil = cveEdoCivil;
	}


	public String getCveNacionalidad() {
		return cveNacionalidad;
	}


	public void setCveNacionalidad(String cveNacionalidad) {
		this.cveNacionalidad = cveNacionalidad;
	}


	public Long getCveGradoEstudios() {
		return cveGradoEstudios;
	}


	public void setCveGradoEstudios(Long cveGradoEstudios) {
		this.cveGradoEstudios = cveGradoEstudios;
	}


	public Long getCveEstado() {
		return cveEstado;
	}


	public void setCveEstado(Long cveEstado) {
		this.cveEstado = cveEstado;
	}


	public Long getDependiente() {
		return dependiente;
	}


	public void setDependiente(Long dependiente) {
		this.dependiente = dependiente;
	}


	public String getCurp() {
		return curp;
	}


	public void setCurp(String curp) {
		this.curp = curp;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Long getCveVivienda() {
		return cveVivienda;
	}


	public void setCveVivienda(Long cveVivienda) {
		this.cveVivienda = cveVivienda;
	}


	public String getOcupadoCargoSiNo() {
		return ocupadoCargoSiNo;
	}


	public void setOcupadoCargoSiNo(String ocupadoCargoSiNo) {
		this.ocupadoCargoSiNo = ocupadoCargoSiNo;
	}


	public String getCargo() {
		return cargo;
	}


	public void setCargo(String cargo) {
		this.cargo = cargo;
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


	public Long getAntiguedadAnios() {
		return antiguedadAnios;
	}


	public void setAntiguedadAnios(Long antiguedadAnios) {
		this.antiguedadAnios = antiguedadAnios;
	}


	public Long getAntiguedadMeses() {
		return antiguedadMeses;
	}


	public void setAntiguedadMeses(Long antiguedadMeses) {
		this.antiguedadMeses = antiguedadMeses;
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


	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}


	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}


	public Long getIdRegimenFiscal() {
		return idRegimenFiscal;
	}


	public void setIdRegimenFiscal(Long idRegimenFiscal) {
		this.idRegimenFiscal = idRegimenFiscal;
	}


	public Long getCveProfesion() {
		return cveProfesion;
	}


	public void setCveProfesion(Long cveProfesion) {
		this.cveProfesion = cveProfesion;
	}


	public String getInicioLaboral() {
		return inicioLaboral;
	}


	public void setInicioLaboral(String inicioLaboral) {
		this.inicioLaboral = inicioLaboral;
	}


	public Long getIdClienteEmpleado() {
		return idClienteEmpleado;
	}


	public void setIdClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}


	public Long getIdEmpleoInegi() {
		return idEmpleoInegi;
	}


	public void setIdEmpleoInegi(Long idEmpleoInegi) {
		this.idEmpleoInegi = idEmpleoInegi;
	}


	public Long getIdActividadEcoCnbv() {
		return idActividadEcoCnbv;
	}


	public void setIdActividadEcoCnbv(Long idActividadEcoCnbv) {
		this.idActividadEcoCnbv = idActividadEcoCnbv;
	}


	public String getFechaContratoActual() {
		return fechaContratoActual;
	}


	public void setFechaContratoActual(String fechaContratoActual) {
		this.fechaContratoActual = fechaContratoActual;
	}


	public Long getCveContrato() {
		return cveContrato;
	}


	public void setCveContrato(Long cveContrato) {
		this.cveContrato = cveContrato;
	}


	public String getPuesto() {
		return puesto;
	}


	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}


	public String getEmpresa() {
		return empresa;
	}


	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}


	public Long getCveActividad() {
		return cveActividad;
	}


	public void setCveActividad(Long cveActividad) {
		this.cveActividad = cveActividad;
	}


	public Long getIdCatSectorEmpresa() {
		return idCatSectorEmpresa;
	}


	public void setIdCatSectorEmpresa(Long idCatSectorEmpresa) {
		this.idCatSectorEmpresa = idCatSectorEmpresa;
	}


	public String getActividadPrincipal() {
		return actividadPrincipal;
	}


	public void setActividadPrincipal(String actividadPrincipal) {
		this.actividadPrincipal = actividadPrincipal;
	}


	public String getEmailLaborales() {
		return emailLaborales;
	}


	public void setEmailLaborales(String emailLaborales) {
		this.emailLaborales = emailLaborales;
	}


	public Long getAntiguedadAniosLaborales() {
		return antiguedadAniosLaborales;
	}


	public void setAntiguedadAniosLaborales(Long antiguedadAniosLaborales) {
		this.antiguedadAniosLaborales = antiguedadAniosLaborales;
	}


	public Long getAntiguedadMesesLaborales() {
		return antiguedadMesesLaborales;
	}


	public void setAntiguedadMesesLaborales(Long antiguedadMesesLaborales) {
		this.antiguedadMesesLaborales = antiguedadMesesLaborales;
	}


	public Long getCveTipoCalleLaborales() {
		return cveTipoCalleLaborales;
	}


	public void setCveTipoCalleLaborales(Long cveTipoCalleLaborales) {
		this.cveTipoCalleLaborales = cveTipoCalleLaborales;
	}


	public String getNombreCalleLaborales() {
		return nombreCalleLaborales;
	}


	public void setNombreCalleLaborales(String nombreCalleLaborales) {
		this.nombreCalleLaborales = nombreCalleLaborales;
	}


	public String getNumExternoLaborales() {
		return numExternoLaborales;
	}


	public void setNumExternoLaborales(String numExternoLaborales) {
		this.numExternoLaborales = numExternoLaborales;
	}


	public String getNumInternoLaborales() {
		return numInternoLaborales;
	}


	public void setNumInternoLaborales(String numInternoLaborales) {
		this.numInternoLaborales = numInternoLaborales;
	}


	public String getClaveCodigoPostalLaborales() {
		return claveCodigoPostalLaborales;
	}


	public void setClaveCodigoPostalLaborales(String claveCodigoPostalLaborales) {
		this.claveCodigoPostalLaborales = claveCodigoPostalLaborales;
	}


	public String getClaveEstadoLaborales() {
		return claveEstadoLaborales;
	}


	public void setClaveEstadoLaborales(String claveEstadoLaborales) {
		this.claveEstadoLaborales = claveEstadoLaborales;
	}


	public String getClaveCiudadLaborales() {
		return claveCiudadLaborales;
	}


	public void setClaveCiudadLaborales(String claveCiudadLaborales) {
		this.claveCiudadLaborales = claveCiudadLaborales;
	}


	public String getClaveColoniaLaborales() {
		return claveColoniaLaborales;
	}


	public void setClaveColoniaLaborales(String claveColoniaLaborales) {
		this.claveColoniaLaborales = claveColoniaLaborales;
	}


	public String getLadaOficina() {
		return ladaOficina;
	}


	public void setLadaOficina(String ladaOficina) {
		this.ladaOficina = ladaOficina;
	}


	public String getOficinaNumero() {
		return oficinaNumero;
	}


	public void setOficinaNumero(String oficinaNumero) {
		this.oficinaNumero = oficinaNumero;
	}


	public String getOficinaExt() {
		return oficinaExt;
	}


	public void setOficinaExt(String oficinaExt) {
		this.oficinaExt = oficinaExt;
	}


	public Double getBruto() {
		return bruto;
	}


	public void setBruto(Double bruto) {
		this.bruto = bruto;
	}


	public Double getNeto() {
		return neto;
	}


	public void setNeto(Double neto) {
		this.neto = neto;
	}


	public Double getEgresoMensualFijo() {
		return egresoMensualFijo;
	}


	public void setEgresoMensualFijo(Double egresoMensualFijo) {
		this.egresoMensualFijo = egresoMensualFijo;
	}


	public Double getEgresoAlquilerHipoteca() {
		return egresoAlquilerHipoteca;
	}


	public void setEgresoAlquilerHipoteca(Double egresoAlquilerHipoteca) {
		this.egresoAlquilerHipoteca = egresoAlquilerHipoteca;
	}


	public Double getVariable() {
		return variable;
	}


	public void setVariable(Double variable) {
		this.variable = variable;
	}


	public String getConceptoVariable() {
		return conceptoVariable;
	}


	public void setConceptoVariable(String conceptoVariable) {
		this.conceptoVariable = conceptoVariable;
	}


	public Double getOtrosIngresos() {
		return otrosIngresos;
	}


	public void setOtrosIngresos(Double otrosIngresos) {
		this.otrosIngresos = otrosIngresos;
	}


	public String getConceptoOtrosIngresos() {
		return conceptoOtrosIngresos;
	}


	public void setConceptoOtrosIngresos(String conceptoOtrosIngresos) {
		this.conceptoOtrosIngresos = conceptoOtrosIngresos;
	}


	public String getVehiculoPropio() {
		return vehiculoPropio;
	}


	public void setVehiculoPropio(String vehiculoPropio) {
		this.vehiculoPropio = vehiculoPropio;
	}


	public String getVehiculoPropioDescripcion() {
		return vehiculoPropioDescripcion;
	}


	public void setVehiculoPropioDescripcion(String vehiculoPropioDescripcion) {
		this.vehiculoPropioDescripcion = vehiculoPropioDescripcion;
	}


	public Double getValorPatrimonio() {
		return valorPatrimonio;
	}


	public void setValorPatrimonio(Double valorPatrimonio) {
		this.valorPatrimonio = valorPatrimonio;
	}


	public String getValorPatrimonioDescripcion() {
		return valorPatrimonioDescripcion;
	}


	public void setValorPatrimonioDescripcion(String valorPatrimonioDescripcion) {
		this.valorPatrimonioDescripcion = valorPatrimonioDescripcion;
	}


	public Long getIdOrigenRecursos() {
		return idOrigenRecursos;
	}


	public void setIdOrigenRecursos(Long idOrigenRecursos) {
		this.idOrigenRecursos = idOrigenRecursos;
	}


	public String getEfirma() {
		return efirma;
	}


	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}


	public String getPaternoReferenciaUno() {
		return paternoReferenciaUno;
	}


	public void setPaternoReferenciaUno(String paternoReferenciaUno) {
		this.paternoReferenciaUno = paternoReferenciaUno;
	}


	public String getMaternoReferenciaUno() {
		return maternoReferenciaUno;
	}


	public void setMaternoReferenciaUno(String maternoReferenciaUno) {
		this.maternoReferenciaUno = maternoReferenciaUno;
	}


	public String getNombreReferenciaUno() {
		return nombreReferenciaUno;
	}


	public void setNombreReferenciaUno(String nombreReferenciaUno) {
		this.nombreReferenciaUno = nombreReferenciaUno;
	}


	public Long getAniosConocerloReferenciaUno() {
		return aniosConocerloReferenciaUno;
	}


	public void setAniosConocerloReferenciaUno(Long aniosConocerloReferenciaUno) {
		this.aniosConocerloReferenciaUno = aniosConocerloReferenciaUno;
	}


	public Long getCveParentescoReferenciaUno() {
		return cveParentescoReferenciaUno;
	}


	public void setCveParentescoReferenciaUno(Long cveParentescoReferenciaUno) {
		this.cveParentescoReferenciaUno = cveParentescoReferenciaUno;
	}


	public String getLadaReferenciaUno() {
		return ladaReferenciaUno;
	}


	public void setLadaReferenciaUno(String ladaReferenciaUno) {
		this.ladaReferenciaUno = ladaReferenciaUno;
	}


	public String getNumeroReferenciaUno() {
		return numeroReferenciaUno;
	}


	public void setNumeroReferenciaUno(String numeroReferenciaUno) {
		this.numeroReferenciaUno = numeroReferenciaUno;
	}


	public String getExtensionReferenciaUno() {
		return extensionReferenciaUno;
	}


	public void setExtensionReferenciaUno(String extensionReferenciaUno) {
		this.extensionReferenciaUno = extensionReferenciaUno;
	}


	public Long getCveTipoTelefonoReferenciaUno() {
		return cveTipoTelefonoReferenciaUno;
	}


	public void setCveTipoTelefonoReferenciaUno(Long cveTipoTelefonoReferenciaUno) {
		this.cveTipoTelefonoReferenciaUno = cveTipoTelefonoReferenciaUno;
	}


	public String getPaternoReferenciaDos() {
		return paternoReferenciaDos;
	}


	public void setPaternoReferenciaDos(String paternoReferenciaDos) {
		this.paternoReferenciaDos = paternoReferenciaDos;
	}


	public String getMaternoReferenciaDos() {
		return maternoReferenciaDos;
	}


	public void setMaternoReferenciaDos(String maternoReferenciaDos) {
		this.maternoReferenciaDos = maternoReferenciaDos;
	}


	public String getNombreReferenciaDos() {
		return nombreReferenciaDos;
	}


	public void setNombreReferenciaDos(String nombreReferenciaDos) {
		this.nombreReferenciaDos = nombreReferenciaDos;
	}


	public Long getAniosConocerloReferenciaDos() {
		return aniosConocerloReferenciaDos;
	}


	public void setAniosConocerloReferenciaDos(Long aniosConocerloReferenciaDos) {
		this.aniosConocerloReferenciaDos = aniosConocerloReferenciaDos;
	}


	public Long getCveParentescoReferenciaDos() {
		return cveParentescoReferenciaDos;
	}


	public void setCveParentescoReferenciaDos(Long cveParentescoReferenciaDos) {
		this.cveParentescoReferenciaDos = cveParentescoReferenciaDos;
	}


	public String getLadaReferenciaDos() {
		return ladaReferenciaDos;
	}


	public void setLadaReferenciaDos(String ladaReferenciaDos) {
		this.ladaReferenciaDos = ladaReferenciaDos;
	}


	public String getNumeroReferenciaDos() {
		return numeroReferenciaDos;
	}


	public void setNumeroReferenciaDos(String numeroReferenciaDos) {
		this.numeroReferenciaDos = numeroReferenciaDos;
	}


	public String getExtensionReferenciaDos() {
		return extensionReferenciaDos;
	}


	public void setExtensionReferenciaDos(String extensionReferenciaDos) {
		this.extensionReferenciaDos = extensionReferenciaDos;
	}


	public Long getCveTipoTelefonoReferenciaDos() {
		return cveTipoTelefonoReferenciaDos;
	}


	public void setCveTipoTelefonoReferenciaDos(Long cveTipoTelefonoReferenciaDos) {
		this.cveTipoTelefonoReferenciaDos = cveTipoTelefonoReferenciaDos;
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


	public String getFechaFirma() {
		return fechaFirma;
	}


	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}


	public Long getCveTipoCalleFiscal() {
		return cveTipoCalleFiscal;
	}


	public void setCveTipoCalleFiscal(Long cveTipoCalleFiscal) {
		this.cveTipoCalleFiscal = cveTipoCalleFiscal;
	}


	public String getNombreCalleFiscal() {
		return nombreCalleFiscal;
	}


	public void setNombreCalleFiscal(String nombreCalleFiscal) {
		this.nombreCalleFiscal = nombreCalleFiscal;
	}


	public String getNumExternoFiscal() {
		return numExternoFiscal;
	}


	public void setNumExternoFiscal(String numExternoFiscal) {
		this.numExternoFiscal = numExternoFiscal;
	}


	public String getNumInternoFiscal() {
		return numInternoFiscal;
	}


	public void setNumInternoFiscal(String numInternoFiscal) {
		this.numInternoFiscal = numInternoFiscal;
	}


	public Long getIdTiposDomiciliosFiscal() {
		return idTiposDomiciliosFiscal;
	}


	public void setIdTiposDomiciliosFiscal(Long idTiposDomiciliosFiscal) {
		this.idTiposDomiciliosFiscal = idTiposDomiciliosFiscal;
	}


	public String getClaveCodigoPostalFiscal() {
		return claveCodigoPostalFiscal;
	}


	public void setClaveCodigoPostalFiscal(String claveCodigoPostalFiscal) {
		this.claveCodigoPostalFiscal = claveCodigoPostalFiscal;
	}


	public String getClaveEstadoFiscal() {
		return claveEstadoFiscal;
	}


	public void setClaveEstadoFiscal(String claveEstadoFiscal) {
		this.claveEstadoFiscal = claveEstadoFiscal;
	}


	public String getClaveCiudadFiscal() {
		return claveCiudadFiscal;
	}


	public void setClaveCiudadFiscal(String claveCiudadFiscal) {
		this.claveCiudadFiscal = claveCiudadFiscal;
	}


	public String getClaveColoniaFiscal() {
		return claveColoniaFiscal;
	}


	public void setClaveColoniaFiscal(String claveColoniaFiscal) {
		this.claveColoniaFiscal = claveColoniaFiscal;
	}
	
	
}


