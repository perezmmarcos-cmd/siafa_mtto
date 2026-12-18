package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDatosPucBuc implements Serializable {

	private static final long serialVersionUID = 1L;
 
	  private SqlDatosPucBucId id;
	  private String idEnAplicativo;
	  private Integer operacionRegistro;
	  private String idAplicativo;
	  private Integer idPUC;
	  private String bucPuc;
	  private String idUsuario;
	  private String paterno;
	  private String materno;
	  private String nombre;
	  private String fchNac;
	  private String sexo;
	  private String curp;
	  private Integer edoCivil;
	  
	  
	  private String rfc;
	  private String fiel;
	  private Integer regimen;
	  private Integer cveOcupacion;
	  private Integer cvePais;
	  private Integer cveEstado;
	  private Integer paisnald;
	  private Integer estadonald;
	  
	  private Integer clasificacionCte;
	  private String estadoextr;
	  private Integer tiempoResid;
	  private Integer usuariocrea;
	  private String fchcreacion;
	  
	  
	  
	  private Integer numDireccion;
	  private Integer nacional;
	  private Integer tipoDireccion;
	  private Integer swDefault;
	  private String estadoNormal;
	  private String  delegMunicipio;
	  private String ciudadPoblacion;
	  private String colonia;
	  private String codigoPostal;
	  private String calle;
	  private String numeroInterior;
	  private String numeroExterior;
	  private Integer cvePaisDomicilio;
	  private Integer arraigo;
	  private Integer arraigomeses;
	  private Integer visitado;
	  private String estadostr;
	  private Integer tipoinmueble;
	  private Integer idDomi;
	  
	  
	  private Integer nacional_empl;
	  private Integer tipoDireccion_empl;
	  private Integer swDefaultEmpl;
	  private String  estado_empl;
	  private String ciudad_empl;
	  private String ciudadPoblacion_empl;
	  private String colonia_empl;
	  private String cp_empl;
	  private String calle_empl;
	  private String numeroInt_empl;
	  private String numeroExt_empl;
	  private Integer cvePaisDomicilio_empl;
	  private Integer anios_residencia_empl;
	  private Integer meses_residencia_empl;
	  private Integer visitado_empl;
	  private String  estadostr_empl;
	  private Integer tipoinmueble_empl;
	  private Integer idDomi_empl;
	  
	  
	  private String empresa;
	  private Integer encigrupo;
	  private String puesto;
	  private Integer antiguedad;
	  private Integer antmeses;
	  private Integer idactvcnbv;
	  private Integer idsector;
	  private Integer idindustria;
	  private Integer numcontactoCorreoTitular;
	  private String email;
 
	  private Integer tipo_email;
	  private Integer numContactoPaginaTitular;
	  private String telefono;
	  private Integer tipo_telefono;
	  private String extension;
	  private String lada;
	  private String tipo_solicitante;
	  private Integer numContactoTelefonoTitular;
 
	  private String pagina_web;
	  
	  private Integer espep;
	  private Integer idcargopep;
	  private Integer espepextr;
	  private Integer idcargopepextr;
	  private Integer tienenrelpep;
	  
	  private Integer secuencialrelsWeb;
	  private String nombrerelrelsWeb;
	  
	  private String apaternorelrelsWeb;
	  private String apmaternorelrelsWeb;
	  private Integer idcargorelpeprelsWeb;
	  private Integer relacionrelsWeb;
	  private Integer espepextrrelsWeb;
	  private Integer idcargopepextrrelsWeb;
	  private String relacionextrrelsWeb;
	  private String listanegrarelsWeb;
	  private String fchconslnegrarelsWeb;
      
	  private String origenlnegrarelsWeb;
	  private String tipoasociadoTerceros;
	  private Integer actuaxctapropiaTerceros;
	  
	  private Integer secuencialTerceros;
	  private String apellPaternoTerceros;
	  private String apellMaternoTerceros;
	  private String nombreTerceros;
	  private Integer idgeneroTerceros;
	  private String fchnacTerceros;
	  private Integer idpaisTerceros;
	  private Integer idpaisnacionalidadTerceros;
	  private Integer idestadoTerceros;
	  private String rfcTerceros;
	  private String numidentiffiscalTerceros;
	  private String curpTerceros;
	  private String fielTerceros;
	  private String numpasaporteTerceros;
	  private String numdocmigratorioTerceros;
	  private Integer residenciaenelpaisTerceros;
	  private Integer residenciapermtemporalTerceros;
	  private Integer aniosresidenpaisTerceros;
	  private Integer idocupacionTerceros;
	  private Integer cveActividadCnbvTerceros; 
	  private String listanegraTerceros;
	  private String fchconslnegraTerceros;
	  private String origenlnegraTerceros;
	  private Integer idNacExtTerceros;
	  private Integer idparentescoTerceros;
	  private String estadoextrTerceros;
	  private String porcentajeTerceros;
	  private Integer tipopersonaTerceros;
	  private Integer tiposociedadTerceros;
	  private String consideraproveedorTerceros;
	  
	  private Integer idTerceros;
	  private Integer idTercerosDomi;
	  private Integer numDireccionTerceros;
	  private Integer nacionalTerceros;
	  private Integer tipoDireccionTerceros;
	  private Integer swDefaultTerceros;
	  private String  estadoTerceros;
	  private String delegMunicipioTerceros;
	  private String ciudadPoblacionTerceros;
	  private String coloniaTerceros;
	  private String codigoPostalTerceros;
	  private String calleTerceros;
	  private String numeroInteriorTerceros;
	  private String numeroExteriorTerceros;
	  private Integer cvePaisTerceros;
	  private Integer arraigoTerceros;
	  private Integer arraigomesesTerceros;
	  private Integer visitadoTerceros;
	  private String estadostrTerceros;
	  private Integer tipoinmuebleTerceros;
	  
	  private Integer numcontactoTelefonosTerceros;
	  private String telefonoTerceros;
	  private Integer tipotelefonoTerceros;
	  private String extensionTerceros;
	  private String ladaTerceros;
	 
	  private String emailTerceros;
	  private Integer tipoemailTerceros;
	  
	  private Integer idproductoperfilTrnsac;
	  private Integer secuenciaperfilTrnsac;
	  private Integer montoperfilTrnsac;
	  
	  private String  idAsentaCpconsAval;
	  private String  idAsentaCpconsEmpleo;
	  private String  idAsentaCpconsParticular;

	  private Integer idDomicilioTitularEmpleo;
	  private Integer idDomicilioTitularNormal;
	  private Integer idDomicilioAvalNormal;
	  private Integer plazo;
	  
	  private String codRegionS;
	  private String numeroIdentificacion;
	  private String fechaIdentificacionExpirada;
	  private Integer tipoDocumento;
	  
	  private Integer TIPO_COMPROBANTE_DOMICILIO_TITULAR;
	  private Integer TIPO_COMPROBANTE_DOMICILIO_AVAL;
	  private Integer TIPO_IDENTIFICACION_DOCUMENTO_TITULAR;
	  private Integer TIPO_IDENTIFICACION_DOCUMENTO_AVAL;
	  
	  
	  
	public SqlDatosPucBuc() {

	}
	
	
	





	public Integer getTIPO_COMPROBANTE_DOMICILIO_TITULAR() {
		return TIPO_COMPROBANTE_DOMICILIO_TITULAR;
	}








	public void setTIPO_COMPROBANTE_DOMICILIO_TITULAR(
			Integer tIPOCOMPROBANTEDOMICILIOTITULAR) {
		TIPO_COMPROBANTE_DOMICILIO_TITULAR = tIPOCOMPROBANTEDOMICILIOTITULAR;
	}








	public Integer getTIPO_COMPROBANTE_DOMICILIO_AVAL() {
		return TIPO_COMPROBANTE_DOMICILIO_AVAL;
	}








	public void setTIPO_COMPROBANTE_DOMICILIO_AVAL(
			Integer tIPOCOMPROBANTEDOMICILIOAVAL) {
		TIPO_COMPROBANTE_DOMICILIO_AVAL = tIPOCOMPROBANTEDOMICILIOAVAL;
	}








	public Integer getTIPO_IDENTIFICACION_DOCUMENTO_TITULAR() {
		return TIPO_IDENTIFICACION_DOCUMENTO_TITULAR;
	}








	public void setTIPO_IDENTIFICACION_DOCUMENTO_TITULAR(
			Integer tIPOIDENTIFICACIONDOCUMENTOTITULAR) {
		TIPO_IDENTIFICACION_DOCUMENTO_TITULAR = tIPOIDENTIFICACIONDOCUMENTOTITULAR;
	}








	public Integer getTIPO_IDENTIFICACION_DOCUMENTO_AVAL() {
		return TIPO_IDENTIFICACION_DOCUMENTO_AVAL;
	}








	public void setTIPO_IDENTIFICACION_DOCUMENTO_AVAL(
			Integer tIPOIDENTIFICACIONDOCUMENTOAVAL) {
		TIPO_IDENTIFICACION_DOCUMENTO_AVAL = tIPOIDENTIFICACIONDOCUMENTOAVAL;
	}








	public String getNumeroIdentificacion() {
		return numeroIdentificacion;
	}



	public void setNumeroIdentificacion(String numeroIdentificacion) {
		this.numeroIdentificacion = numeroIdentificacion;
	}



	public String getFechaIdentificacionExpirada() {
		return fechaIdentificacionExpirada;
	}



	public void setFechaIdentificacionExpirada(String fechaIdentificacionExpirada) {
		this.fechaIdentificacionExpirada = fechaIdentificacionExpirada;
	}



	public Integer getTipoDocumento() {
		return tipoDocumento;
	}



	public void setTipoDocumento(Integer tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}



	public String getCodRegionS() {
		return codRegionS;
	}

	public void setCodRegionS(String codRegionS) {
		this.codRegionS = codRegionS;
	}

	public Integer getPlazo() {
		return plazo;
	}





	public void setPlazo(Integer plazo) {
		this.plazo = plazo;
	}





	public Integer getIdDomicilioTitularEmpleo() {
		return idDomicilioTitularEmpleo;
	}

	public void setIdDomicilioTitularEmpleo(Integer idDomicilioTitularEmpleo) {
		this.idDomicilioTitularEmpleo = idDomicilioTitularEmpleo;
	}

	public Integer getIdDomicilioTitularNormal() {
		return idDomicilioTitularNormal;
	}

	public void setIdDomicilioTitularNormal(Integer idDomicilioTitularNormal) {
		this.idDomicilioTitularNormal = idDomicilioTitularNormal;
	}

	public Integer getIdDomicilioAvalNormal() {
		return idDomicilioAvalNormal;
	}

	public void setIdDomicilioAvalNormal(Integer idDomicilioAvalNormal) {
		this.idDomicilioAvalNormal = idDomicilioAvalNormal;
	}




	public String getIdAsentaCpconsAval() {
		return idAsentaCpconsAval;
	}

	public void setIdAsentaCpconsAval(String idAsentaCpconsAval) {
		this.idAsentaCpconsAval = idAsentaCpconsAval;
	}

	public String getIdAsentaCpconsEmpleo() {
		return idAsentaCpconsEmpleo;
	}

	public void setIdAsentaCpconsEmpleo(String idAsentaCpconsEmpleo) {
		this.idAsentaCpconsEmpleo = idAsentaCpconsEmpleo;
	}

	public String getIdAsentaCpconsParticular() {
		return idAsentaCpconsParticular;
	}

	public void setIdAsentaCpconsParticular(String idAsentaCpconsParticular) {
		this.idAsentaCpconsParticular = idAsentaCpconsParticular;
	}

	public Integer getIdTercerosDomi() {
		return idTercerosDomi;
	}

	public void setIdTercerosDomi(Integer idTercerosDomi) {
		this.idTercerosDomi = idTercerosDomi;
	}

	public Integer getIdTerceros() {
		return idTerceros;
	}

	public void setIdTerceros(Integer idTerceros) {
		this.idTerceros = idTerceros;
	}

	public String getDelegMunicipio() {
		return delegMunicipio;
	}

	public void setDelegMunicipio(String delegMunicipio) {
		this.delegMunicipio = delegMunicipio;
	}

	public Integer getIdDomi() {
		return idDomi;
	}





	public void setIdDomi(Integer idDomi) {
		this.idDomi = idDomi;
	}





	public Integer getNacional_empl() {
		return nacional_empl;
	}





	public void setNacional_empl(Integer nacionalEmpl) {
		nacional_empl = nacionalEmpl;
	}





	public Integer getTipoDireccion_empl() {
		return tipoDireccion_empl;
	}





	public void setTipoDireccion_empl(Integer tipoDireccionEmpl) {
		tipoDireccion_empl = tipoDireccionEmpl;
	}





	public Integer getSwDefaultEmpl() {
		return swDefaultEmpl;
	}





	public void setSwDefaultEmpl(Integer swDefaultEmpl) {
		this.swDefaultEmpl = swDefaultEmpl;
	}






	public String getCiudad_empl() {
		return ciudad_empl;
	}



	public void setCiudad_empl(String ciudadEmpl) {
		ciudad_empl = ciudadEmpl;
	}



	public String getCiudadPoblacion_empl() {
		return ciudadPoblacion_empl;
	}





	public void setCiudadPoblacion_empl(String ciudadPoblacionEmpl) {
		ciudadPoblacion_empl = ciudadPoblacionEmpl;
	}





	public String getColonia_empl() {
		return colonia_empl;
	}





	public void setColonia_empl(String coloniaEmpl) {
		colonia_empl = coloniaEmpl;
	}





	public String getCp_empl() {
		return cp_empl;
	}





	public void setCp_empl(String cpEmpl) {
		cp_empl = cpEmpl;
	}





	public String getCalle_empl() {
		return calle_empl;
	}





	public void setCalle_empl(String calleEmpl) {
		calle_empl = calleEmpl;
	}





	public String getNumeroInt_empl() {
		return numeroInt_empl;
	}





	public void setNumeroInt_empl(String numeroIntEmpl) {
		numeroInt_empl = numeroIntEmpl;
	}





	public String getNumeroExt_empl() {
		return numeroExt_empl;
	}





	public void setNumeroExt_empl(String numeroExtEmpl) {
		numeroExt_empl = numeroExtEmpl;
	}





	public Integer getCvePaisDomicilio_empl() {
		return cvePaisDomicilio_empl;
	}





	public void setCvePaisDomicilio_empl(Integer cvePaisDomicilioEmpl) {
		cvePaisDomicilio_empl = cvePaisDomicilioEmpl;
	}





	public Integer getAnios_residencia_empl() {
		return anios_residencia_empl;
	}





	public void setAnios_residencia_empl(Integer aniosResidenciaEmpl) {
		anios_residencia_empl = aniosResidenciaEmpl;
	}





	public Integer getMeses_residencia_empl() {
		return meses_residencia_empl;
	}





	public void setMeses_residencia_empl(Integer mesesResidenciaEmpl) {
		meses_residencia_empl = mesesResidenciaEmpl;
	}





	public Integer getVisitado_empl() {
		return visitado_empl;
	}





	public void setVisitado_empl(Integer visitadoEmpl) {
		visitado_empl = visitadoEmpl;
	}





	public String getEstadostr_empl() {
		return estadostr_empl;
	}





	public void setEstadostr_empl(String estadostrEmpl) {
		estadostr_empl = estadostrEmpl;
	}





	public Integer getTipoinmueble_empl() {
		return tipoinmueble_empl;
	}





	public void setTipoinmueble_empl(Integer tipoinmuebleEmpl) {
		tipoinmueble_empl = tipoinmuebleEmpl;
	}





	public Integer getIdDomi_empl() {
		return idDomi_empl;
	}





	public void setIdDomi_empl(Integer idDomiEmpl) {
		idDomi_empl = idDomiEmpl;
	}





	public Integer getNumDireccion() {
		return numDireccion;
	}



	public void setNumDireccion(Integer numDireccion) {
		this.numDireccion = numDireccion;
	}



	public Integer getTipopersonaTerceros() {
		return tipopersonaTerceros;
	}



	public void setTipopersonaTerceros(Integer tipopersonaTerceros) {
		this.tipopersonaTerceros = tipopersonaTerceros;
	}

	public String getIdEnAplicativo() {
		return idEnAplicativo;
	}


	public void setIdEnAplicativo(String idEnAplicativo) {
		this.idEnAplicativo = idEnAplicativo;
	}


	public Integer getOperacionRegistro() {
		return operacionRegistro;
	}


	public void setOperacionRegistro(Integer operacionRegistro) {
		this.operacionRegistro = operacionRegistro;
	}


	public String getIdAplicativo() {
		return idAplicativo;
	}


	public void setIdAplicativo(String idAplicativo) {
		this.idAplicativo = idAplicativo;
	}



	public Integer getIdPUC() {
		return idPUC;
	}




	public void setIdPUC(Integer idPUC) {
		this.idPUC = idPUC;
	}




	public String getBucPuc() {
		return bucPuc;
	}


	public void setBucPuc(String bucPuc) {
		this.bucPuc = bucPuc;
	}


	public String getIdUsuario() {
		return idUsuario;
	}


	public void setIdUsuario(String idUsuario) {
		this.idUsuario = idUsuario;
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


	public String getFchNac() {
		return fchNac;
	}


	public void setFchNac(String fchNac) {
		this.fchNac = fchNac;
	}


	public String getSexo() {
		return sexo;
	}


	public void setSexo(String sexo) {
		this.sexo = sexo;
	}


	public String getCurp() {
		return curp;
	}


	public void setCurp(String curp) {
		this.curp = curp;
	}


	public Integer getEdoCivil() {
		return edoCivil;
	}


	public void setEdoCivil(Integer edoCivil) {
		this.edoCivil = edoCivil;
	}


	public String getRfc() {
		return rfc;
	}


	public void setRfc(String rfc) {
		this.rfc = rfc;
	}


	public String getFiel() {
		return fiel;
	}


	public void setFiel(String fiel) {
		this.fiel = fiel;
	}


	public Integer getRegimen() {
		return regimen;
	}


	public void setRegimen(Integer regimen) {
		this.regimen = regimen;
	}


	public Integer getCveOcupacion() {
		return cveOcupacion;
	}


	public void setCveOcupacion(Integer cveOcupacion) {
		this.cveOcupacion = cveOcupacion;
	}


	public Integer getCvePais() {
		return cvePais;
	}


	public void setCvePais(Integer cvePais) {
		this.cvePais = cvePais;
	}


	public Integer getCveEstado() {
		return cveEstado;
	}


	public void setCveEstado(Integer cveEstado) {
		this.cveEstado = cveEstado;
	}


	public Integer getPaisnald() {
		return paisnald;
	}


	public void setPaisnald(Integer paisnald) {
		this.paisnald = paisnald;
	}


	public Integer getEstadonald() {
		return estadonald;
	}


	public void setEstadonald(Integer estadonald) {
		this.estadonald = estadonald;
	}


	public Integer getClasificacionCte() {
		return clasificacionCte;
	}


	public void setClasificacionCte(Integer clasificacionCte) {
		this.clasificacionCte = clasificacionCte;
	}


	public String getEstadoextr() {
		return estadoextr;
	}


	public void setEstadoextr(String estadoextr) {
		this.estadoextr = estadoextr;
	}


	public Integer getTiempoResid() {
		return tiempoResid;
	}


	public void setTiempoResid(Integer tiempoResid) {
		this.tiempoResid = tiempoResid;
	}


	public Integer getUsuariocrea() {
		return usuariocrea;
	}


	public void setUsuariocrea(Integer usuariocrea) {
		this.usuariocrea = usuariocrea;
	}


	public String getFchcreacion() {
		return fchcreacion;
	}


	public void setFchcreacion(String fchcreacion) {
		this.fchcreacion = fchcreacion;
	}


	public Integer getNacional() {
		return nacional;
	}


	public void setNacional(Integer nacional) {
		this.nacional = nacional;
	}


	public Integer getTipoDireccion() {
		return tipoDireccion;
	}


	public void setTipoDireccion(Integer tipoDireccion) {
		this.tipoDireccion = tipoDireccion;
	}


	public Integer getSwDefault() {
		return swDefault;
	}


	public void setSwDefault(Integer swDefault) {
		this.swDefault = swDefault;
	}



	public String getCiudadPoblacion() {
		return ciudadPoblacion;
	}


	public void setCiudadPoblacion(String ciudadPoblacion) {
		this.ciudadPoblacion = ciudadPoblacion;
	}


	public String getColonia() {
		return colonia;
	}


	public void setColonia(String colonia) {
		this.colonia = colonia;
	}


	public String getCodigoPostal() {
		return codigoPostal;
	}


	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}


	public String getCalle() {
		return calle;
	}


	public void setCalle(String calle) {
		this.calle = calle;
	}


	public String getNumeroInterior() {
		return numeroInterior;
	}


	public void setNumeroInterior(String numeroInterior) {
		this.numeroInterior = numeroInterior;
	}


	public String getNumeroExterior() {
		return numeroExterior;
	}


	public void setNumeroExterior(String numeroExterior) {
		this.numeroExterior = numeroExterior;
	}


	public Integer getCvePaisDomicilio() {
		return cvePaisDomicilio;
	}


	public void setCvePaisDomicilio(Integer cvePaisDomicilio) {
		this.cvePaisDomicilio = cvePaisDomicilio;
	}


	public Integer getArraigo() {
		return arraigo;
	}


	public void setArraigo(Integer arraigo) {
		this.arraigo = arraigo;
	}


	public Integer getArraigomeses() {
		return arraigomeses;
	}


	public void setArraigomeses(Integer arraigomeses) {
		this.arraigomeses = arraigomeses;
	}


	public Integer getVisitado() {
		return visitado;
	}


	public void setVisitado(Integer visitado) {
		this.visitado = visitado;
	}


	public String getEstadostr() {
		return estadostr;
	}


	public void setEstadostr(String estadostr) {
		this.estadostr = estadostr;
	}


	public Integer getTipoinmueble() {
		return tipoinmueble;
	}


	public void setTipoinmueble(Integer tipoinmueble) {
		this.tipoinmueble = tipoinmueble;
	}


	public String getEmpresa() {
		return empresa;
	}


	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}


	public Integer getEncigrupo() {
		return encigrupo;
	}


	public void setEncigrupo(Integer encigrupo) {
		this.encigrupo = encigrupo;
	}


	public String getPuesto() {
		return puesto;
	}


	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}


	public Integer getAntiguedad() {
		return antiguedad;
	}


	public void setAntiguedad(Integer antiguedad) {
		this.antiguedad = antiguedad;
	}


	public Integer getAntmeses() {
		return antmeses;
	}


	public void setAntmeses(Integer antmeses) {
		this.antmeses = antmeses;
	}


	public Integer getIdactvcnbv() {
		return idactvcnbv;
	}


	public void setIdactvcnbv(Integer idactvcnbv) {
		this.idactvcnbv = idactvcnbv;
	}


	public Integer getIdsector() {
		return idsector;
	}


	public void setIdsector(Integer idsector) {
		this.idsector = idsector;
	}


	public Integer getIdindustria() {
		return idindustria;
	}


	public void setIdindustria(Integer idindustria) {
		this.idindustria = idindustria;
	}



	public Integer getNumcontactoCorreoTitular() {
		return numcontactoCorreoTitular;
	}

	public void setNumcontactoCorreoTitular(Integer numcontactoCorreoTitular) {
		this.numcontactoCorreoTitular = numcontactoCorreoTitular;
	}

	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public Integer getTipo_email() {
		return tipo_email;
	}


	public void setTipo_email(Integer tipoEmail) {
		tipo_email = tipoEmail;
	}


	public String getTelefono() {
		return telefono;
	}


	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}


	public Integer getTipo_telefono() {
		return tipo_telefono;
	}


	public void setTipo_telefono(Integer tipoTelefono) {
		tipo_telefono = tipoTelefono;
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


	public String getTipo_solicitante() {
		return tipo_solicitante;
	}


	public void setTipo_solicitante(String tipoSolicitante) {
		tipo_solicitante = tipoSolicitante;
	}


	public String getPagina_web() {
		return pagina_web;
	}


	public void setPagina_web(String paginaWeb) {
		pagina_web = paginaWeb;
	}


	public Integer getEspep() {
		return espep;
	}


	public void setEspep(Integer espep) {
		this.espep = espep;
	}


	public Integer getIdcargopep() {
		return idcargopep;
	}


	public void setIdcargopep(Integer idcargopep) {
		this.idcargopep = idcargopep;
	}


	public Integer getEspepextr() {
		return espepextr;
	}


	public void setEspepextr(Integer espepextr) {
		this.espepextr = espepextr;
	}


	public Integer getIdcargopepextr() {
		return idcargopepextr;
	}


	public void setIdcargopepextr(Integer idcargopepextr) {
		this.idcargopepextr = idcargopepextr;
	}


	public Integer getTienenrelpep() {
		return tienenrelpep;
	}


	public void setTienenrelpep(Integer tienenrelpep) {
		this.tienenrelpep = tienenrelpep;
	}


	public Integer getSecuencialrelsWeb() {
		return secuencialrelsWeb;
	}


	public void setSecuencialrelsWeb(Integer secuencialrelsWeb) {
		this.secuencialrelsWeb = secuencialrelsWeb;
	}


	public String getNombrerelrelsWeb() {
		return nombrerelrelsWeb;
	}


	public void setNombrerelrelsWeb(String nombrerelrelsWeb) {
		this.nombrerelrelsWeb = nombrerelrelsWeb;
	}


	public String getApaternorelrelsWeb() {
		return apaternorelrelsWeb;
	}


	public void setApaternorelrelsWeb(String apaternorelrelsWeb) {
		this.apaternorelrelsWeb = apaternorelrelsWeb;
	}


	public String getApmaternorelrelsWeb() {
		return apmaternorelrelsWeb;
	}


	public void setApmaternorelrelsWeb(String apmaternorelrelsWeb) {
		this.apmaternorelrelsWeb = apmaternorelrelsWeb;
	}


	public Integer getIdcargorelpeprelsWeb() {
		return idcargorelpeprelsWeb;
	}


	public void setIdcargorelpeprelsWeb(Integer idcargorelpeprelsWeb) {
		this.idcargorelpeprelsWeb = idcargorelpeprelsWeb;
	}


	public Integer getRelacionrelsWeb() {
		return relacionrelsWeb;
	}




	public void setRelacionrelsWeb(Integer relacionrelsWeb) {
		this.relacionrelsWeb = relacionrelsWeb;
	}




	public Integer getEspepextrrelsWeb() {
		return espepextrrelsWeb;
	}


	public void setEspepextrrelsWeb(Integer espepextrrelsWeb) {
		this.espepextrrelsWeb = espepextrrelsWeb;
	}


	public Integer getIdcargopepextrrelsWeb() {
		return idcargopepextrrelsWeb;
	}


	public void setIdcargopepextrrelsWeb(Integer idcargopepextrrelsWeb) {
		this.idcargopepextrrelsWeb = idcargopepextrrelsWeb;
	}


	public String getRelacionextrrelsWeb() {
		return relacionextrrelsWeb;
	}


	public void setRelacionextrrelsWeb(String relacionextrrelsWeb) {
		this.relacionextrrelsWeb = relacionextrrelsWeb;
	}


	public String getListanegrarelsWeb() {
		return listanegrarelsWeb;
	}


	public void setListanegrarelsWeb(String listanegrarelsWeb) {
		this.listanegrarelsWeb = listanegrarelsWeb;
	}


	public String getFchconslnegrarelsWeb() {
		return fchconslnegrarelsWeb;
	}


	public void setFchconslnegrarelsWeb(String fchconslnegrarelsWeb) {
		this.fchconslnegrarelsWeb = fchconslnegrarelsWeb;
	}


	public String getOrigenlnegrarelsWeb() {
		return origenlnegrarelsWeb;
	}


	public void setOrigenlnegrarelsWeb(String origenlnegrarelsWeb) {
		this.origenlnegrarelsWeb = origenlnegrarelsWeb;
	}


	public String getTipoasociadoTerceros() {
		return tipoasociadoTerceros;
	}


	public void setTipoasociadoTerceros(String tipoasociadoTerceros) {
		this.tipoasociadoTerceros = tipoasociadoTerceros;
	}


	public Integer getActuaxctapropiaTerceros() {
		return actuaxctapropiaTerceros;
	}


	public void setActuaxctapropiaTerceros(Integer actuaxctapropiaTerceros) {
		this.actuaxctapropiaTerceros = actuaxctapropiaTerceros;
	}


	public Integer getSecuencialTerceros() {
		return secuencialTerceros;
	}


	public void setSecuencialTerceros(Integer secuencialTerceros) {
		this.secuencialTerceros = secuencialTerceros;
	}


	public String getApellPaternoTerceros() {
		return apellPaternoTerceros;
	}


	public void setApellPaternoTerceros(String apellPaternoTerceros) {
		this.apellPaternoTerceros = apellPaternoTerceros;
	}


	public String getApellMaternoTerceros() {
		return apellMaternoTerceros;
	}


	public void setApellMaternoTerceros(String apellMaternoTerceros) {
		this.apellMaternoTerceros = apellMaternoTerceros;
	}


	public String getNombreTerceros() {
		return nombreTerceros;
	}


	public void setNombreTerceros(String nombreTerceros) {
		this.nombreTerceros = nombreTerceros;
	}


	public Integer getIdgeneroTerceros() {
		return idgeneroTerceros;
	}


	public void setIdgeneroTerceros(Integer idgeneroTerceros) {
		this.idgeneroTerceros = idgeneroTerceros;
	}


	public String getFchnacTerceros() {
		return fchnacTerceros;
	}


	public void setFchnacTerceros(String fchnacTerceros) {
		this.fchnacTerceros = fchnacTerceros;
	}


	public Integer getIdpaisTerceros() {
		return idpaisTerceros;
	}


	public void setIdpaisTerceros(Integer idpaisTerceros) {
		this.idpaisTerceros = idpaisTerceros;
	}


	public Integer getIdpaisnacionalidadTerceros() {
		return idpaisnacionalidadTerceros;
	}


	public void setIdpaisnacionalidadTerceros(Integer idpaisnacionalidadTerceros) {
		this.idpaisnacionalidadTerceros = idpaisnacionalidadTerceros;
	}


	public Integer getIdestadoTerceros() {
		return idestadoTerceros;
	}


	public void setIdestadoTerceros(Integer idestadoTerceros) {
		this.idestadoTerceros = idestadoTerceros;
	}


	public String getRfcTerceros() {
		return rfcTerceros;
	}


	public void setRfcTerceros(String rfcTerceros) {
		this.rfcTerceros = rfcTerceros;
	}


	public String getNumidentiffiscalTerceros() {
		return numidentiffiscalTerceros;
	}


	public void setNumidentiffiscalTerceros(String numidentiffiscalTerceros) {
		this.numidentiffiscalTerceros = numidentiffiscalTerceros;
	}


	public String getCurpTerceros() {
		return curpTerceros;
	}


	public void setCurpTerceros(String curpTerceros) {
		this.curpTerceros = curpTerceros;
	}


	public String getFielTerceros() {
		return fielTerceros;
	}


	public void setFielTerceros(String fielTerceros) {
		this.fielTerceros = fielTerceros;
	}


	public String getNumpasaporteTerceros() {
		return numpasaporteTerceros;
	}


	public void setNumpasaporteTerceros(String numpasaporteTerceros) {
		this.numpasaporteTerceros = numpasaporteTerceros;
	}


	public String getNumdocmigratorioTerceros() {
		return numdocmigratorioTerceros;
	}


	public void setNumdocmigratorioTerceros(String numdocmigratorioTerceros) {
		this.numdocmigratorioTerceros = numdocmigratorioTerceros;
	}


	public Integer getResidenciaenelpaisTerceros() {
		return residenciaenelpaisTerceros;
	}


	public void setResidenciaenelpaisTerceros(Integer residenciaenelpaisTerceros) {
		this.residenciaenelpaisTerceros = residenciaenelpaisTerceros;
	}


	public Integer getResidenciapermtemporalTerceros() {
		return residenciapermtemporalTerceros;
	}


	public void setResidenciapermtemporalTerceros(
			Integer residenciapermtemporalTerceros) {
		this.residenciapermtemporalTerceros = residenciapermtemporalTerceros;
	}


	public Integer getAniosresidenpaisTerceros() {
		return aniosresidenpaisTerceros;
	}


	public void setAniosresidenpaisTerceros(Integer aniosresidenpaisTerceros) {
		this.aniosresidenpaisTerceros = aniosresidenpaisTerceros;
	}


	public Integer getIdocupacionTerceros() {
		return idocupacionTerceros;
	}


	public void setIdocupacionTerceros(Integer idocupacionTerceros) {
		this.idocupacionTerceros = idocupacionTerceros;
	}


	public Integer getCveActividadCnbvTerceros() {
		return cveActividadCnbvTerceros;
	}


	public void setCveActividadCnbvTerceros(Integer cveActividadCnbvTerceros) {
		this.cveActividadCnbvTerceros = cveActividadCnbvTerceros;
	}


	public String getListanegraTerceros() {
		return listanegraTerceros;
	}


	public void setListanegraTerceros(String listanegraTerceros) {
		this.listanegraTerceros = listanegraTerceros;
	}


	public String getFchconslnegraTerceros() {
		return fchconslnegraTerceros;
	}


	public void setFchconslnegraTerceros(String fchconslnegraTerceros) {
		this.fchconslnegraTerceros = fchconslnegraTerceros;
	}


	public String getOrigenlnegraTerceros() {
		return origenlnegraTerceros;
	}


	public void setOrigenlnegraTerceros(String origenlnegraTerceros) {
		this.origenlnegraTerceros = origenlnegraTerceros;
	}


	public Integer getIdNacExtTerceros() {
		return idNacExtTerceros;
	}


	public void setIdNacExtTerceros(Integer idNacExtTerceros) {
		this.idNacExtTerceros = idNacExtTerceros;
	}


	public Integer getIdparentescoTerceros() {
		return idparentescoTerceros;
	}


	public void setIdparentescoTerceros(Integer idparentescoTerceros) {
		this.idparentescoTerceros = idparentescoTerceros;
	}


	public String getEstadoextrTerceros() {
		return estadoextrTerceros;
	}


	public void setEstadoextrTerceros(String estadoextrTerceros) {
		this.estadoextrTerceros = estadoextrTerceros;
	}


	public String getPorcentajeTerceros() {
		return porcentajeTerceros;
	}


	public void setPorcentajeTerceros(String porcentajeTerceros) {
		this.porcentajeTerceros = porcentajeTerceros;
	}

	public Integer getTiposociedadTerceros() {
		return tiposociedadTerceros;
	}


	public void setTiposociedadTerceros(Integer tiposociedadTerceros) {
		this.tiposociedadTerceros = tiposociedadTerceros;
	}


	public String getConsideraproveedorTerceros() {
		return consideraproveedorTerceros;
	}


	public void setConsideraproveedorTerceros(String consideraproveedorTerceros) {
		this.consideraproveedorTerceros = consideraproveedorTerceros;
	}


	public Integer getNumDireccionTerceros() {
		return numDireccionTerceros;
	}


	public void setNumDireccionTerceros(Integer numDireccionTerceros) {
		this.numDireccionTerceros = numDireccionTerceros;
	}


	public Integer getNacionalTerceros() {
		return nacionalTerceros;
	}


	public void setNacionalTerceros(Integer nacionalTerceros) {
		this.nacionalTerceros = nacionalTerceros;
	}




	public Integer getTipoDireccionTerceros() {
		return tipoDireccionTerceros;
	}



	public void setTipoDireccionTerceros(Integer tipoDireccionTerceros) {
		this.tipoDireccionTerceros = tipoDireccionTerceros;
	}



	public Integer getSwDefaultTerceros() {
		return swDefaultTerceros;
	}


	public void setSwDefaultTerceros(Integer swDefaultTerceros) {
		this.swDefaultTerceros = swDefaultTerceros;
	}

	public String getDelegMunicipioTerceros() {
		return delegMunicipioTerceros;
	}


	public void setDelegMunicipioTerceros(String delegMunicipioTerceros) {
		this.delegMunicipioTerceros = delegMunicipioTerceros;
	}


	public String getCiudadPoblacionTerceros() {
		return ciudadPoblacionTerceros;
	}


	public void setCiudadPoblacionTerceros(String ciudadPoblacionTerceros) {
		this.ciudadPoblacionTerceros = ciudadPoblacionTerceros;
	}


	public String getColoniaTerceros() {
		return coloniaTerceros;
	}


	public void setColoniaTerceros(String coloniaTerceros) {
		this.coloniaTerceros = coloniaTerceros;
	}


	public String getCodigoPostalTerceros() {
		return codigoPostalTerceros;
	}


	public void setCodigoPostalTerceros(String codigoPostalTerceros) {
		this.codigoPostalTerceros = codigoPostalTerceros;
	}


	public String getCalleTerceros() {
		return calleTerceros;
	}


	public void setCalleTerceros(String calleTerceros) {
		this.calleTerceros = calleTerceros;
	}


	public String getNumeroInteriorTerceros() {
		return numeroInteriorTerceros;
	}


	public void setNumeroInteriorTerceros(String numeroInteriorTerceros) {
		this.numeroInteriorTerceros = numeroInteriorTerceros;
	}


	public String getNumeroExteriorTerceros() {
		return numeroExteriorTerceros;
	}


	public void setNumeroExteriorTerceros(String numeroExteriorTerceros) {
		this.numeroExteriorTerceros = numeroExteriorTerceros;
	}


	public Integer getCvePaisTerceros() {
		return cvePaisTerceros;
	}


	public void setCvePaisTerceros(Integer cvePaisTerceros) {
		this.cvePaisTerceros = cvePaisTerceros;
	}


	public Integer getArraigoTerceros() {
		return arraigoTerceros;
	}


	public void setArraigoTerceros(Integer arraigoTerceros) {
		this.arraigoTerceros = arraigoTerceros;
	}


	public Integer getArraigomesesTerceros() {
		return arraigomesesTerceros;
	}


	public void setArraigomesesTerceros(Integer arraigomesesTerceros) {
		this.arraigomesesTerceros = arraigomesesTerceros;
	}


	public Integer getVisitadoTerceros() {
		return visitadoTerceros;
	}


	public void setVisitadoTerceros(Integer visitadoTerceros) {
		this.visitadoTerceros = visitadoTerceros;
	}


	public String getEstadostrTerceros() {
		return estadostrTerceros;
	}


	public void setEstadostrTerceros(String estadostrTerceros) {
		this.estadostrTerceros = estadostrTerceros;
	}


	public Integer getTipoinmuebleTerceros() {
		return tipoinmuebleTerceros;
	}


	public void setTipoinmuebleTerceros(Integer tipoinmuebleTerceros) {
		this.tipoinmuebleTerceros = tipoinmuebleTerceros;
	}

	public Integer getNumcontactoTelefonosTerceros() {
		return numcontactoTelefonosTerceros;
	}

	public void setNumcontactoTelefonosTerceros(Integer numcontactoTelefonosTerceros) {
		this.numcontactoTelefonosTerceros = numcontactoTelefonosTerceros;
	}

	public String getTelefonoTerceros() {
		return telefonoTerceros;
	}


	public void setTelefonoTerceros(String telefonoTerceros) {
		this.telefonoTerceros = telefonoTerceros;
	}


	public Integer getTipotelefonoTerceros() {
		return tipotelefonoTerceros;
	}


	public void setTipotelefonoTerceros(Integer tipotelefonoTerceros) {
		this.tipotelefonoTerceros = tipotelefonoTerceros;
	}


	public String getExtensionTerceros() {
		return extensionTerceros;
	}


	public void setExtensionTerceros(String extensionTerceros) {
		this.extensionTerceros = extensionTerceros;
	}


	public String getLadaTerceros() {
		return ladaTerceros;
	}


	public void setLadaTerceros(String ladaTerceros) {
		this.ladaTerceros = ladaTerceros;
	}


	public String getEmailTerceros() {
		return emailTerceros;
	}


	public void setEmailTerceros(String emailTerceros) {
		this.emailTerceros = emailTerceros;
	}


	public Integer getTipoemailTerceros() {
		return tipoemailTerceros;
	}


	public void setTipoemailTerceros(Integer tipoemailTerceros) {
		this.tipoemailTerceros = tipoemailTerceros;
	}


	public Integer getIdproductoperfilTrnsac() {
		return idproductoperfilTrnsac;
	}


	public void setIdproductoperfilTrnsac(Integer idproductoperfilTrnsac) {
		this.idproductoperfilTrnsac = idproductoperfilTrnsac;
	}


	public Integer getSecuenciaperfilTrnsac() {
		return secuenciaperfilTrnsac;
	}


	public void setSecuenciaperfilTrnsac(Integer secuenciaperfilTrnsac) {
		this.secuenciaperfilTrnsac = secuenciaperfilTrnsac;
	}


	public Integer getMontoperfilTrnsac() {
		return montoperfilTrnsac;
	}


	public void setMontoperfilTrnsac(Integer montoperfilTrnsac) {
		this.montoperfilTrnsac = montoperfilTrnsac;
	}

	public SqlDatosPucBucId getId() {
		return id;
	}

	public void setId(SqlDatosPucBucId id) {
		this.id = id;
	}

	public Integer getNumContactoPaginaTitular() {
		return numContactoPaginaTitular;
	}

	public void setNumContactoPaginaTitular(Integer numContactoPaginaTitular) {
		this.numContactoPaginaTitular = numContactoPaginaTitular;
	}

	public Integer getNumContactoTelefonoTitular() {
		return numContactoTelefonoTitular;
	}

	public void setNumContactoTelefonoTitular(Integer numContactoTelefonoTitular) {
		this.numContactoTelefonoTitular = numContactoTelefonoTitular;
	}

	
	
	
	public String getEstadoNormal() {
		return estadoNormal;
	}

	public void setEstadoNormal(String estadoNormal) {
		this.estadoNormal = estadoNormal;
	}

	public String getEstado_empl() {
		return estado_empl;
	}

	public void setEstado_empl(String estadoEmpl) {
		estado_empl = estadoEmpl;
	}

	public String getEstadoTerceros() {
		return estadoTerceros;
	}

	public void setEstadoTerceros(String estadoTerceros) {
		this.estadoTerceros = estadoTerceros;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
