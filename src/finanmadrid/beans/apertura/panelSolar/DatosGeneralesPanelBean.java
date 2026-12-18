package finanmadrid.beans.apertura.panelSolar;

import java.util.Date;

public class DatosGeneralesPanelBean implements java.io.Serializable {
	private static final long serialVersionUID = -2971758296428768308L;
	
	private String paterno;
	private String materno;
	private String nombre;
	private Date   fechaNacimiento;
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
	private Double tarifa;
	private Long   plazoOriginal;
	private Long   plazoNuevo;
	private Double localizador;
	private Double asistenciaIntegral;
	private Double garantiaEstetica;
	private Double ceroDeducible;
	private Double llantaRinLlaves;
	private Double asistenciaFuneraria;
	private Double carCover;
	private Double seguroAuto;
	private Double seguroVida;
	private String aseguradoraAuto;
	private String ld;
	private Double catOrigen;
	private Double mensualidadOrigen;
	private Double valorVehiculo;
	private Double importeFinanciarNuevo;
	private Double importeFinanciarOriginal;
	private String fechaFirma;
	
	public DatosGeneralesPanelBean() {
		super();
	}

	

	public DatosGeneralesPanelBean(String paterno, String materno, String nombre, Date fechaNacimiento, String rfc,
			String sexo, Long cveEdoCivil, String cveNacionalidad, Long cveGradoEstudios, Long cveEstado,
			Long dependiente, String curp, String email, Long cveVivienda, String ocupadoCargoSiNo, String cargo,
			Long cveTipoCalle, String nombreCalle, String numExterno, String numInterno, Long idTiposDomicilios,
			String claveCodigoPostal, String claveEstado, String claveCiudad, String claveColonia, Long antiguedadAnios,
			Long antiguedadMeses, String ladaCelular, String celularNumero, Long idDatosPerNivel, Double tarifa,
			Long plazoOriginal, Long plazoNuevo, Double localizador, Double asistenciaIntegral, Double garantiaEstetica,
			Double ceroDeducible, Double llantaRinLlaves, Double asistenciaFuneraria, Double carCover,
			Double seguroAuto, Double seguroVida, String aseguradoraAuto, String ld, Double catOrigen,
			Double mensualidadOrigen, Double valorVehiculo, Double importeFinanciarNuevo) {
		super();
		this.paterno = paterno;
		this.materno = materno;
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.rfc = rfc;
		this.sexo = sexo;
		this.cveEdoCivil = cveEdoCivil;
		this.cveNacionalidad = cveNacionalidad;
		this.cveGradoEstudios = cveGradoEstudios;
		this.cveEstado = cveEstado;
		this.dependiente = dependiente;
		this.curp = curp;
		this.email = email;
		this.cveVivienda = cveVivienda;
		this.ocupadoCargoSiNo = ocupadoCargoSiNo;
		this.cargo = cargo;
		this.cveTipoCalle = cveTipoCalle;
		this.nombreCalle = nombreCalle;
		this.numExterno = numExterno;
		this.numInterno = numInterno;
		this.idTiposDomicilios = idTiposDomicilios;
		this.claveCodigoPostal = claveCodigoPostal;
		this.claveEstado = claveEstado;
		this.claveCiudad = claveCiudad;
		this.claveColonia = claveColonia;
		this.antiguedadAnios = antiguedadAnios;
		this.antiguedadMeses = antiguedadMeses;
		this.ladaCelular = ladaCelular;
		this.celularNumero = celularNumero;
		this.idDatosPerNivel = idDatosPerNivel;
		this.tarifa = tarifa;
		this.plazoOriginal = plazoOriginal;
		this.plazoNuevo = plazoNuevo;
		this.localizador = localizador;
		this.asistenciaIntegral = asistenciaIntegral;
		this.garantiaEstetica = garantiaEstetica;
		this.ceroDeducible = ceroDeducible;
		this.llantaRinLlaves = llantaRinLlaves;
		this.asistenciaFuneraria = asistenciaFuneraria;
		this.carCover = carCover;
		this.seguroAuto = seguroAuto;
		this.seguroVida = seguroVida;
		this.aseguradoraAuto = aseguradoraAuto;
		this.ld = ld;
		this.catOrigen = catOrigen;
		this.mensualidadOrigen = mensualidadOrigen;
		this.valorVehiculo = valorVehiculo;
		this.importeFinanciarNuevo = importeFinanciarNuevo;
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

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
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


	public Double getLocalizador() {
		return localizador;
	}

	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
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

	public Double getCeroDeducible() {
		return ceroDeducible;
	}

	public void setCeroDeducible(Double ceroDeducible) {
		this.ceroDeducible = ceroDeducible;
	}

	public Double getLlantaRinLlaves() {
		return llantaRinLlaves;
	}

	public void setLlantaRinLlaves(Double llantaRinLlaves) {
		this.llantaRinLlaves = llantaRinLlaves;
	}

	public Double getAsistenciaFuneraria() {
		return asistenciaFuneraria;
	}

	public void setAsistenciaFuneraria(Double asistenciaFuneraria) {
		this.asistenciaFuneraria = asistenciaFuneraria;
	}

	public Double getCarCover() {
		return carCover;
	}

	public void setCarCover(Double carCover) {
		this.carCover = carCover;
	}

	public Double getSeguroAuto() {
		return seguroAuto;
	}

	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}

	public Double getSeguroVida() {
		return seguroVida;
	}

	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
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

	public Double getTarifa() {
		return tarifa;
	}

	public void setTarifa(Double tarifa) {
		this.tarifa = tarifa;
	}

	public Double getImporteFinanciarNuevo() {
		return importeFinanciarNuevo;
	}

	public void setImporteFinanciarNuevo(Double importeFinanciarNuevo) {
		this.importeFinanciarNuevo = importeFinanciarNuevo;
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



	public String getFechaFirma() {
		return fechaFirma;
	}



	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	
	
}
