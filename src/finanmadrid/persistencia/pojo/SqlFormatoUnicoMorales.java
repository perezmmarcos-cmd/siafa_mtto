package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlFormatoUnicoMorales implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   idFormatoUnicoMoral;
	private Long   idProsOper;
	private String nombre;
	private String paterno;
	private String materno;
	private String genero;
	private Date   fecha_nacimiento;
	private String nacionalidad;
	private String lugar_nacimiento;
	private String curp;
	private String rfc;
	private String efirma;
	private String documento;
	private String tipo_persona;
	private String identificacion_numero;
	private Date   identificacion_vencimiento;
	private String actividad;
	private String nacionalidad_2;
	private String calle;
	private String no_ext;
	private String no_int;
	private String cp;
	private String estado;
	private String colonia;
	private Long   antiguedad_vivienda;
	private String telefono_domicilio;
	private String telefono_celular;
	private String telefono_trabajo;
	private String telefono_trabajo_ext;
	private String email_personal;
	private String email_trabajo;
	
	private String parentesco;
	private String ciudad;
	
	private String num_ident_fiscal;
	private String pais_que_asigna;
	private String num_pasaporte;
	private Date   fecha_vencimi_pasap;
	private String residencia_en_pais;
	private Long anios_residencia_extran;
	private String numero_docum_migratorio;
	private Date   fecha_vencimi_forma_mig;
	private Long   id_persona;

	private String   tipo_residencia;
	private String   documento_migratorio;
	
	private String   oficina;
	private String   asesor;
	private Date     fecha_entrada;
	
	private String tipo_residencia_extranjero;
	
	
	
	public String getTipo_residencia_extranjero() {
		return tipo_residencia_extranjero;
	}

	public void setTipo_residencia_extranjero(String tipoResidenciaExtranjero) {
		tipo_residencia_extranjero = tipoResidenciaExtranjero;
	}

	public SqlFormatoUnicoMorales() {
	
	}
	
	public Date getFecha_entrada() {
		return fecha_entrada;
	}



	public void setFecha_entrada(Date fechaEntrada) {
		fecha_entrada = fechaEntrada;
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





	public String getTipo_residencia() {
		return tipo_residencia;
	}





	public void setTipo_residencia(String tipoResidencia) {
		tipo_residencia = tipoResidencia;
	}





	public String getDocumento_migratorio() {
		return documento_migratorio;
	}





	public void setDocumento_migratorio(String documentoMigratorio) {
		documento_migratorio = documentoMigratorio;
	}





	public String getNum_ident_fiscal() {
		return num_ident_fiscal;
	}

	public void setNum_ident_fiscal(String numIdentFiscal) {
		num_ident_fiscal = numIdentFiscal;
	}

	public String getPais_que_asigna() {
		return pais_que_asigna;
	}

	public void setPais_que_asigna(String paisQueAsigna) {
		pais_que_asigna = paisQueAsigna;
	}

	public String getNum_pasaporte() {
		return num_pasaporte;
	}

	public void setNum_pasaporte(String numPasaporte) {
		num_pasaporte = numPasaporte;
	}






	public Date getFecha_vencimi_pasap() {
		return fecha_vencimi_pasap;
	}






	public void setFecha_vencimi_pasap(Date fechaVencimiPasap) {
		fecha_vencimi_pasap = fechaVencimiPasap;
	}






	public String getResidencia_en_pais() {
		return residencia_en_pais;
	}






	public void setResidencia_en_pais(String residenciaEnPais) {
		residencia_en_pais = residenciaEnPais;
	}






	public Long getAnios_residencia_extran() {
		return anios_residencia_extran;
	}






	public void setAnios_residencia_extran(Long aniosResidenciaExtran) {
		anios_residencia_extran = aniosResidenciaExtran;
	}






	public String getNumero_docum_migratorio() {
		return numero_docum_migratorio;
	}






	public void setNumero_docum_migratorio(String numeroDocumMigratorio) {
		numero_docum_migratorio = numeroDocumMigratorio;
	}






	public Date getFecha_vencimi_forma_mig() {
		return fecha_vencimi_forma_mig;
	}






	public void setFecha_vencimi_forma_mig(Date fechaVencimiFormaMig) {
		fecha_vencimi_forma_mig = fechaVencimiFormaMig;
	}






	public Long getId_persona() {
		return id_persona;
	}






	public void setId_persona(Long idPersona) {
		id_persona = idPersona;
	}






	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public Long getIdFormatoUnicoMoral() {
		return idFormatoUnicoMoral;
	}

	public void setIdFormatoUnicoMoral(Long idFormatoUnicoMoral) {
		this.idFormatoUnicoMoral = idFormatoUnicoMoral;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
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

	public Date getFecha_nacimiento() {
		return fecha_nacimiento;
	}

	public void setFecha_nacimiento(Date fechaNacimiento) {
		fecha_nacimiento = fechaNacimiento;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public String getLugar_nacimiento() {
		return lugar_nacimiento;
	}

	public void setLugar_nacimiento(String lugarNacimiento) {
		lugar_nacimiento = lugarNacimiento;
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

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getTipo_persona() {
		return tipo_persona;
	}

	public void setTipo_persona(String tipoPersona) {
		tipo_persona = tipoPersona;
	}

	public String getIdentificacion_numero() {
		return identificacion_numero;
	}

	public void setIdentificacion_numero(String identificacionNumero) {
		identificacion_numero = identificacionNumero;
	}

	public Date getIdentificacion_vencimiento() {
		return identificacion_vencimiento;
	}

	public void setIdentificacion_vencimiento(Date identificacionVencimiento) {
		identificacion_vencimiento = identificacionVencimiento;
	}

	public String getActividad() {
		return actividad;
	}

	public void setActividad(String actividad) {
		this.actividad = actividad;
	}

	public String getNacionalidad_2() {
		return nacionalidad_2;
	}

	public void setNacionalidad_2(String nacionalidad_2) {
		this.nacionalidad_2 = nacionalidad_2;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getNo_ext() {
		return no_ext;
	}

	public void setNo_ext(String noExt) {
		no_ext = noExt;
	}

	public String getNo_int() {
		return no_int;
	}

	public void setNo_int(String noInt) {
		no_int = noInt;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public Long getAntiguedad_vivienda() {
		return antiguedad_vivienda;
	}

	public void setAntiguedad_vivienda(Long antiguedadVivienda) {
		antiguedad_vivienda = antiguedadVivienda;
	}

	public String getTelefono_domicilio() {
		return telefono_domicilio;
	}

	public void setTelefono_domicilio(String telefonoDomicilio) {
		telefono_domicilio = telefonoDomicilio;
	}

	public String getTelefono_celular() {
		return telefono_celular;
	}

	public void setTelefono_celular(String telefonoCelular) {
		telefono_celular = telefonoCelular;
	}

	public String getTelefono_trabajo() {
		return telefono_trabajo;
	}

	public void setTelefono_trabajo(String telefonoTrabajo) {
		telefono_trabajo = telefonoTrabajo;
	}

	public String getTelefono_trabajo_ext() {
		return telefono_trabajo_ext;
	}

	public void setTelefono_trabajo_ext(String telefonoTrabajoExt) {
		telefono_trabajo_ext = telefonoTrabajoExt;
	}

	public String getEmail_personal() {
		return email_personal;
	}

	public void setEmail_personal(String emailPersonal) {
		email_personal = emailPersonal;
	}

	public String getEmail_trabajo() {
		return email_trabajo;
	}

	public void setEmail_trabajo(String emailTrabajo) {
		email_trabajo = emailTrabajo;
	}

	public String getParentesco() {
		return parentesco;
	}

	public void setParentesco(String parentesco) {
		this.parentesco = parentesco;
	}
	
	
}
