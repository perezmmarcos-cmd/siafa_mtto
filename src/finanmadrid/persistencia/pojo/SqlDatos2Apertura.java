package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlDatos2Apertura implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   idProsOper;
	private String oficina;
	private String asesor;
	private String tipoProveedor;
	private String nombre;
	private String paterno;
	private String materno;
	private String genero;
	private Date fechaNacimiento;
	private String paisNacimiento;
	private String nacionalidad;
	private String entidadFederativa;
	private String curp;
	private String rfc;
	private String efirma;
	private String identifi;
	private String actividad;
	private String parentesco;
	private String numIdentFiscal;
	private String paisQueAsigna;
	private String numPasaporte;
	private Date fechaVencimiPasap;
	private String residenciaEnPais;
	private String idTipoResidencia;

	private Long aniosResidencia;
	private String ducumMigratorio;
	private String numeroDocumMigratorio;
	private Date fechaVencimiFormaMig;
	private String tipoProveedorRecurso;
	private String otrosTipoProveedor;
	
	private String tipoCalle;
	private String calle;
	private String noExt;
	private String noInt;
	private String colonia;
	private String ciudad;
	private String estado;
	private String cp;
	private String pais;
	
	private Long antiguedadVivienda;
	private String tipoVivienda;
	private String telefonoDomicilio;
	private String telefonoCelular;

	private String telefonoTrabajo;
	private String telefonoTrabajoExt;
	private String emailPersonal;
	private String emailTrabajo;
	
	private String nombreCompleto;
	private Date fecha_entrada; 
	private String p_exp_titular_si_no;
	private String cliente_politi_expuesto;
	private String entidad;
	private String pais_que_asigna;
	
	public SqlDatos2Apertura() {

	}

	public SqlDatos2Apertura(Long idProsOper, String oficina, String asesor,
			String tipoProveedor, String nombre, String paterno,
			String materno, String genero, Date fechaNacimiento,
			String paisNacimiento, String nacionalidad,
			String entidadFederativa, String curp, String rfc, String efirma,
			String identifi, String actividad, String parentesco,
			String numIdentFiscal, String paisQueAsigna, String numPasaporte,
			Date fechaVencimiPasap, String residenciaEnPais,
			String idTipoResidencia, Long aniosResidencia,
			String ducumMigratorio, String numeroDocumMigratorio,
			Date fechaVencimiFormaMig, String tipoProveedorRecurso,
			String otrosTipoProveedor, String tipoCalle, String calle,
			String noExt, String noInt, String colonia, String ciudad,
			String estado, String cp, String pais, Long antiguedadVivienda,
			String tipoVivienda, String telefonoDomicilio,
			String telefonoCelular, String telefonoTrabajo,
			String telefonoTrabajoExt, String emailPersonal,
			String emailTrabajo, String nombreCompleto, Date fechaEntrada,
			String pExpTitularSiNo, String clientePolitiExpuesto,
			String entidad, String paisQueAsigna2) {
		super();
		this.idProsOper = idProsOper;
		this.oficina = oficina;
		this.asesor = asesor;
		this.tipoProveedor = tipoProveedor;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.genero = genero;
		this.fechaNacimiento = fechaNacimiento;
		this.paisNacimiento = paisNacimiento;
		this.nacionalidad = nacionalidad;
		this.entidadFederativa = entidadFederativa;
		this.curp = curp;
		this.rfc = rfc;
		this.efirma = efirma;
		this.identifi = identifi;
		this.actividad = actividad;
		this.parentesco = parentesco;
		this.numIdentFiscal = numIdentFiscal;
		this.paisQueAsigna = paisQueAsigna;
		this.numPasaporte = numPasaporte;
		this.fechaVencimiPasap = fechaVencimiPasap;
		this.residenciaEnPais = residenciaEnPais;
		this.idTipoResidencia = idTipoResidencia;
		this.aniosResidencia = aniosResidencia;
		this.ducumMigratorio = ducumMigratorio;
		this.numeroDocumMigratorio = numeroDocumMigratorio;
		this.fechaVencimiFormaMig = fechaVencimiFormaMig;
		this.tipoProveedorRecurso = tipoProveedorRecurso;
		this.otrosTipoProveedor = otrosTipoProveedor;
		this.tipoCalle = tipoCalle;
		this.calle = calle;
		this.noExt = noExt;
		this.noInt = noInt;
		this.colonia = colonia;
		this.ciudad = ciudad;
		this.estado = estado;
		this.cp = cp;
		this.pais = pais;
		this.antiguedadVivienda = antiguedadVivienda;
		this.tipoVivienda = tipoVivienda;
		this.telefonoDomicilio = telefonoDomicilio;
		this.telefonoCelular = telefonoCelular;
		this.telefonoTrabajo = telefonoTrabajo;
		this.telefonoTrabajoExt = telefonoTrabajoExt;
		this.emailPersonal = emailPersonal;
		this.emailTrabajo = emailTrabajo;
		this.nombreCompleto = nombreCompleto;
		fecha_entrada = fechaEntrada;
		p_exp_titular_si_no = pExpTitularSiNo;
		cliente_politi_expuesto = clientePolitiExpuesto;
		this.entidad = entidad;
		pais_que_asigna = paisQueAsigna2;
	}








	public String getPais_que_asigna() {
		return pais_que_asigna;
	}

	public void setPais_que_asigna(String paisQueAsigna) {
		pais_que_asigna = paisQueAsigna;
	}

	public String getEntidad() {
		return entidad;
	}

	public void setEntidad(String entidad) {
		this.entidad = entidad;
	}

	public String getCliente_politi_expuesto() {
		return cliente_politi_expuesto;
	}

	public void setCliente_politi_expuesto(String clientePolitiExpuesto) {
		cliente_politi_expuesto = clientePolitiExpuesto;
	}

	public String getP_exp_titular_si_no() {
		return p_exp_titular_si_no;
	}

	public void setP_exp_titular_si_no(String pExpTitularSiNo) {
		p_exp_titular_si_no = pExpTitularSiNo;
	}

	public Date getFecha_entrada() {
		return fecha_entrada;
	}

	public void setFecha_entrada(Date fechaEntrada) {
		fecha_entrada = fechaEntrada;
	}

	public String getTipoCalle() {
		return tipoCalle;
	}

	public void setTipoCalle(String tipoCalle) {
		this.tipoCalle = tipoCalle;
	}

	public String getOtrosTipoProveedor() {
		return otrosTipoProveedor;
	}




	public void setOtrosTipoProveedor(String otrosTipoProveedor) {
		this.otrosTipoProveedor = otrosTipoProveedor;
	}




	public Long getIdProsOper() {
		return idProsOper;
	}


	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}


	public String getOficina() {
		return oficina;
	}


	public void setOficina(String oficina) {
		this.oficina = oficina;
	}


	public String getAsesor() {
		return asesor;
	}


	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}


	public String getTipoProveedor() {
		return tipoProveedor;
	}


	public void setTipoProveedor(String tipoProveedor) {
		this.tipoProveedor = tipoProveedor;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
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


	public String getGenero() {
		return genero;
	}


	public void setGenero(String genero) {
		this.genero = genero;
	}


	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}


	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}


	public String getPaisNacimiento() {
		return paisNacimiento;
	}


	public void setPaisNacimiento(String paisNacimiento) {
		this.paisNacimiento = paisNacimiento;
	}


	public String getNacionalidad() {
		return nacionalidad;
	}


	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}


	public String getEntidadFederativa() {
		return entidadFederativa;
	}


	public void setEntidadFederativa(String entidadFederativa) {
		this.entidadFederativa = entidadFederativa;
	}


	public String getCurp() {
		return curp;
	}


	public void setCurp(String curp) {
		this.curp = curp;
	}


	public String getRfc() {
		return rfc;
	}


	public void setRfc(String rfc) {
		this.rfc = rfc;
	}


	public String getEfirma() {
		return efirma;
	}


	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}


	public String getIdentifi() {
		return identifi;
	}


	public void setIdentifi(String identifi) {
		this.identifi = identifi;
	}


	public String getActividad() {
		return actividad;
	}


	public void setActividad(String actividad) {
		this.actividad = actividad;
	}


	public String getParentesco() {
		return parentesco;
	}


	public void setParentesco(String parentesco) {
		this.parentesco = parentesco;
	}


	public String getNumIdentFiscal() {
		return numIdentFiscal;
	}


	public void setNumIdentFiscal(String numIdentFiscal) {
		this.numIdentFiscal = numIdentFiscal;
	}


	public String getPaisQueAsigna() {
		return paisQueAsigna;
	}


	public void setPaisQueAsigna(String paisQueAsigna) {
		this.paisQueAsigna = paisQueAsigna;
	}


	public String getNumPasaporte() {
		return numPasaporte;
	}


	public void setNumPasaporte(String numPasaporte) {
		this.numPasaporte = numPasaporte;
	}


	public Date getFechaVencimiPasap() {
		return fechaVencimiPasap;
	}


	public void setFechaVencimiPasap(Date fechaVencimiPasap) {
		this.fechaVencimiPasap = fechaVencimiPasap;
	}


	public String getResidenciaEnPais() {
		return residenciaEnPais;
	}


	public void setResidenciaEnPais(String residenciaEnPais) {
		this.residenciaEnPais = residenciaEnPais;
	}


	public String getIdTipoResidencia() {
		return idTipoResidencia;
	}


	public void setIdTipoResidencia(String idTipoResidencia) {
		this.idTipoResidencia = idTipoResidencia;
	}


	public Long getAniosResidencia() {
		return aniosResidencia;
	}


	public void setAniosResidencia(Long aniosResidencia) {
		this.aniosResidencia = aniosResidencia;
	}


	public String getDucumMigratorio() {
		return ducumMigratorio;
	}


	public void setDucumMigratorio(String ducumMigratorio) {
		this.ducumMigratorio = ducumMigratorio;
	}


	public String getNumeroDocumMigratorio() {
		return numeroDocumMigratorio;
	}


	public void setNumeroDocumMigratorio(String numeroDocumMigratorio) {
		this.numeroDocumMigratorio = numeroDocumMigratorio;
	}

	public Date getFechaVencimiFormaMig() {
		return fechaVencimiFormaMig;
	}


	public void setFechaVencimiFormaMig(Date fechaVencimiFormaMig) {
		this.fechaVencimiFormaMig = fechaVencimiFormaMig;
	}


	public String getTipoProveedorRecurso() {
		return tipoProveedorRecurso;
	}


	public void setTipoProveedorRecurso(String tipoProveedorRecurso) {
		this.tipoProveedorRecurso = tipoProveedorRecurso;
	}


	public String getCalle() {
		return calle;
	}


	public void setCalle(String calle) {
		this.calle = calle;
	}


	public String getNoExt() {
		return noExt;
	}


	public void setNoExt(String noExt) {
		this.noExt = noExt;
	}


	public String getNoInt() {
		return noInt;
	}


	public void setNoInt(String noInt) {
		this.noInt = noInt;
	}


	public String getColonia() {
		return colonia;
	}


	public void setColonia(String colonia) {
		this.colonia = colonia;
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


	public String getCp() {
		return cp;
	}


	public void setCp(String cp) {
		this.cp = cp;
	}


	public String getPais() {
		return pais;
	}


	public void setPais(String pais) {
		this.pais = pais;
	}


	public Long getAntiguedadVivienda() {
		return antiguedadVivienda;
	}


	public void setAntiguedadVivienda(Long antiguedadVivienda) {
		this.antiguedadVivienda = antiguedadVivienda;
	}


	public String getTipoVivienda() {
		return tipoVivienda;
	}


	public void setTipoVivienda(String tipoVivienda) {
		this.tipoVivienda = tipoVivienda;
	}


	public String getTelefonoDomicilio() {
		return telefonoDomicilio;
	}


	public void setTelefonoDomicilio(String telefonoDomicilio) {
		this.telefonoDomicilio = telefonoDomicilio;
	}


	public String getTelefonoCelular() {
		return telefonoCelular;
	}


	public void setTelefonoCelular(String telefonoCelular) {
		this.telefonoCelular = telefonoCelular;
	}


	public String getTelefonoTrabajo() {
		return telefonoTrabajo;
	}


	public void setTelefonoTrabajo(String telefonoTrabajo) {
		this.telefonoTrabajo = telefonoTrabajo;
	}


	public String getTelefonoTrabajoExt() {
		return telefonoTrabajoExt;
	}


	public void setTelefonoTrabajoExt(String telefonoTrabajoExt) {
		this.telefonoTrabajoExt = telefonoTrabajoExt;
	}


	public String getEmailPersonal() {
		return emailPersonal;
	}


	public void setEmailPersonal(String emailPersonal) {
		this.emailPersonal = emailPersonal;
	}


	public String getEmailTrabajo() {
		return emailTrabajo;
	}


	public void setEmailTrabajo(String emailTrabajo) {
		this.emailTrabajo = emailTrabajo;
	}


	public String getNombreCompleto() {
		return nombreCompleto;
	}


	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
	
	
	

	
}
