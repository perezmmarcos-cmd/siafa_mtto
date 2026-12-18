package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class PepsPldForm extends BaseForm {

	private String idProsOper;
	
	private String paterno;
	private String materno;
	private String nombre;

	private String genero;
	private String fechaNacimiento;

	private String cboNacionalidad;
	private List<ClaveDescripcion> listaNacionalidad;
	
	
	private String cboEstadoNacimiento;
	private List<ClaveDescripcion> listEdoNacimiento;

	private String cboPuestoPep;
	private List<ClaveDescripcion> listPuestoPep;

	private String cboPuestoPepExtranjero;
	private List<ClaveDescripcion> listPuestoPepExtranjero;
	
	
	private String curp;
	

	private String rfc;
	private String efirma;
	
	private String identificacionTipo;
	private String identificacionNumero;
	private String identificacionVencimiento;
	
	private String comboParentesco;
	private List<ClaveDescripcion> listaParentesco;
	
	private String actividad;
	private String comboPais;
	private List<ClaveDescripcion> listaPais;
	
	
	private String txtCalle;
	private String comboTipoCalle;
	private List<ClaveDescripcion> listaTipoCalle;
	private String txtNoInt;
	private String txtNoExt;
	private String txtCP;
	
	private String cboCiudad;
	private String cboEstado;
	private String cboColonia;
	private List<ClaveDescripcion> listCd;
	private List<ClaveDescripcion> listEdo;
	private List<ClaveDescripcion> listCol;
	private List<ClaveDescripcion> listDocumentos;
	
	private String antiguedad;
	
	private String comboTipoDomicilio;
	private List<ClaveDescripcion> listaTipoDomicilio;	
	
	
	private String telefono_domicilio;
	private String telefono_celular;
	private String telefono_trabajo;
	private String telefono_trabajo_ext;
	private String email_personal;
	private String email_trabajo;
	
	private String mensajeDatos;
	
	
	private String num_ident_fiscal;
	private Long   pais_que_asigna;
	private List<ClaveDescripcion> listNacioExtranjero;
	private String num_pasaporte;
	private String fecha_vencimi_pasap;
	private String residencia_en_pais;
	private Long id_tipo_residencia;
	private String anios_residencia;
	private Long id_documento_migratorio;
	private String numero_docum_migratorio;
	private String fecha_vencimi_forma_mig;
	
	
	public String getNum_ident_fiscal() {
		return num_ident_fiscal;
	}

	public void setNum_ident_fiscal(String numIdentFiscal) {
		num_ident_fiscal = numIdentFiscal;
	}

	public Long getPais_que_asigna() {
		return pais_que_asigna;
	}

	public void setPais_que_asigna(Long paisQueAsigna) {
		pais_que_asigna = paisQueAsigna;
	}

	public List<ClaveDescripcion> getListNacioExtranjero() {
		if(listNacioExtranjero == null){
			listNacioExtranjero = new ArrayList<ClaveDescripcion>();
		}
		return listNacioExtranjero;
	}

	public void setListNacioExtranjero(List<ClaveDescripcion> listNacioExtranjero) {
		this.listNacioExtranjero = listNacioExtranjero;
	}

	public String getNum_pasaporte() {
		return num_pasaporte;
	}

	public void setNum_pasaporte(String numPasaporte) {
		num_pasaporte = numPasaporte;
	}

	public String getFecha_vencimi_pasap() {
		return fecha_vencimi_pasap;
	}

	public void setFecha_vencimi_pasap(String fechaVencimiPasap) {
		fecha_vencimi_pasap = fechaVencimiPasap;
	}

	public String getResidencia_en_pais() {
		return residencia_en_pais;
	}

	public void setResidencia_en_pais(String residenciaEnPais) {
		residencia_en_pais = residenciaEnPais;
	}

	public Long getId_tipo_residencia() {
		return id_tipo_residencia;
	}

	public void setId_tipo_residencia(Long idTipoResidencia) {
		id_tipo_residencia = idTipoResidencia;
	}

	public String getAnios_residencia() {
		return anios_residencia;
	}

	public void setAnios_residencia(String aniosResidencia) {
		anios_residencia = aniosResidencia;
	}

	public Long getId_documento_migratorio() {
		return id_documento_migratorio;
	}

	public void setId_documento_migratorio(Long idDocumentoMigratorio) {
		id_documento_migratorio = idDocumentoMigratorio;
	}

	public String getNumero_docum_migratorio() {
		return numero_docum_migratorio;
	}

	public void setNumero_docum_migratorio(String numeroDocumMigratorio) {
		numero_docum_migratorio = numeroDocumMigratorio;
	}

	public String getFecha_vencimi_forma_mig() {
		return fecha_vencimi_forma_mig;
	}

	public void setFecha_vencimi_forma_mig(String fechaVencimiFormaMig) {
		fecha_vencimi_forma_mig = fechaVencimiFormaMig;
	}

	public List<ClaveDescripcion> getListDocumentos() {
		if(listDocumentos ==null){
			listDocumentos = new ArrayList<ClaveDescripcion>();
		}
		return listDocumentos;
	}

	public void setListDocumentos(List<ClaveDescripcion> listDocumentos) {
		this.listDocumentos = listDocumentos;
	}

	public String getMensajeDatos() {
		return mensajeDatos;
	}

	public void setMensajeDatos(String mensajeDatos) {
		this.mensajeDatos = mensajeDatos;
	}

	public String getComboParentesco() {
		return comboParentesco;
	}

	public void setComboParentesco(String comboParentesco) {
		this.comboParentesco = comboParentesco;
	}

	public List<ClaveDescripcion> getListaParentesco() {
		if(listaParentesco == null){
			listaParentesco = new ArrayList<ClaveDescripcion>();
		}
		return listaParentesco;
	}

	public void setListaParentesco(List<ClaveDescripcion> listaParentesco) {
		this.listaParentesco = listaParentesco;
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

	public String getComboPais() {
		return comboPais;
	}

	public void setComboPais(String comboPais) {
		this.comboPais = comboPais;
	}

	public List<ClaveDescripcion> getListaPais() {
		if(listaPais ==null){
			listaPais = new ArrayList<ClaveDescripcion>();
		}
		return listaPais;
	}

	public void setListaPais(List<ClaveDescripcion> listaPais) {
		this.listaPais = listaPais;
	}

	public String getGenero() {
		return genero;
	}
	public void setGenero(String genero) {
		this.genero = genero;
	}
	public String getFechaNacimiento() {
		return fechaNacimiento;
	}
	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}
	public String getCboEstadoNacimiento() {
		return cboEstadoNacimiento;
	}
	public void setCboEstadoNacimiento(String cboEstadoNacimiento) {
		this.cboEstadoNacimiento = cboEstadoNacimiento;
	}
	public List<ClaveDescripcion> getListEdoNacimiento() {
		return listEdoNacimiento;
	}
	public void setListEdoNacimiento(List<ClaveDescripcion> listEdoNacimiento) {
		this.listEdoNacimiento = listEdoNacimiento;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public String getEfirma() {
		return efirma;
	}
	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}
	public String getIdentificacionTipo() {
		return identificacionTipo;
	}
	public void setIdentificacionTipo(String identificacionTipo) {
		this.identificacionTipo = identificacionTipo;
	}
	public String getIdentificacionNumero() {
		return identificacionNumero;
	}
	public void setIdentificacionNumero(String identificacionNumero) {
		this.identificacionNumero = identificacionNumero;
	}
	public String getIdentificacionVencimiento() {
		return identificacionVencimiento;
	}
	public void setIdentificacionVencimiento(String identificacionVencimiento) {
		this.identificacionVencimiento = identificacionVencimiento;
	}

	public String getActividad() {
		return actividad;
	}
	public void setActividad(String actividad) {
		this.actividad = actividad;
	}
	
	public String getAntiguedad() {
		return antiguedad;
	}
	public void setAntiguedad(String antiguedad) {
		this.antiguedad = antiguedad;
	}
	public String getCboNacionalidad() {
		return cboNacionalidad;
	}
	public void setCboNacionalidad(String cboNacionalidad) {
		this.cboNacionalidad = cboNacionalidad;
	}
	
	public String getTxtCalle() {
		return txtCalle;
	}
	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}
	public String getTxtNoInt() {
		return txtNoInt;
	}
	public void setTxtNoInt(String txtNoInt) {
		this.txtNoInt = txtNoInt;
	}
	public String getTxtCP() {
		return txtCP;
	}
	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}
	public String getCboCiudad() {
		return cboCiudad;
	}
	public void setCboCiudad(String cboCiudad) {
		this.cboCiudad = cboCiudad;
	}
	public String getCboEstado() {
		return cboEstado;
	}
	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}
	public String getCboColonia() {
		return cboColonia;
	}
	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}
	public List<ClaveDescripcion> getListCd() {
		if(listCd==null){
			listCd = new ArrayList<ClaveDescripcion>();
		}
		return listCd;
	}
	public void setListCd(List<ClaveDescripcion> listCd) {
		this.listCd = listCd;
	}
	public List<ClaveDescripcion> getListEdo() {
		if(listEdo==null){
			listEdo = new ArrayList<ClaveDescripcion>();
		}
		return listEdo;
	}
	public void setListEdo(List<ClaveDescripcion> listEdo) {
		this.listEdo = listEdo;
	}
	public List<ClaveDescripcion> getListCol() {
		if(listCol==null){
			listCol = new ArrayList<ClaveDescripcion>();
		}
		return listCol;
	}
	public void setListCol(List<ClaveDescripcion> listCol) {
		this.listCol = listCol;
	}
	
	public List<ClaveDescripcion> getListaNacionalidad() {
		if(listaNacionalidad ==null){
			listaNacionalidad = new ArrayList<ClaveDescripcion>(); 
		}
		return listaNacionalidad;
	}
	public void setListaNacionalidad(List<ClaveDescripcion> listaNacionalidad) {
		this.listaNacionalidad = listaNacionalidad;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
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
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	
	public String getComboTipoDomicilio() {
		return comboTipoDomicilio;
	}
	public void setComboTipoDomicilio(String comboTipoDomicilio) {
		this.comboTipoDomicilio = comboTipoDomicilio;
	}
	public List<ClaveDescripcion> getListaTipoDomicilio() {
		return listaTipoDomicilio;
	}
	public void setListaTipoDomicilio(List<ClaveDescripcion> listaTipoDomicilio) {
		if(listaTipoDomicilio ==null){
			listaTipoDomicilio = new ArrayList<ClaveDescripcion>(); 
		}
		this.listaTipoDomicilio = listaTipoDomicilio;
	}
	
	public String getComboTipoCalle() {
		return comboTipoCalle;
	}
	public void setComboTipoCalle(String comboTipoCalle) {
		this.comboTipoCalle = comboTipoCalle;
	}
	public List<ClaveDescripcion> getListaTipoCalle() {
		if(listaTipoCalle ==null){
			listaTipoCalle = new ArrayList<ClaveDescripcion>(); 
		}
		return listaTipoCalle;
	}
	public void setListaTipoCalle(List<ClaveDescripcion> listaTipoCalle) {
		this.listaTipoCalle = listaTipoCalle;
	}
	
	public String getTxtNoExt() {
		return txtNoExt;
	}
	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}

	public String getCboPuestoPep() {
		return cboPuestoPep;
	}

	public void setCboPuestoPep(String cboPuestoPep) {
		this.cboPuestoPep = cboPuestoPep;
	}

	public List<ClaveDescripcion> getListPuestoPep() {
		return listPuestoPep;
	}

	public void setListPuestoPep(List<ClaveDescripcion> listPuestoPep) {
		this.listPuestoPep = listPuestoPep;
	}

	public String getCboPuestoPepExtranjero() {
		return cboPuestoPepExtranjero;
	}

	public void setCboPuestoPepExtranjero(String cboPuestoPepExtranjero) {
		this.cboPuestoPepExtranjero = cboPuestoPepExtranjero;
	}

	public List<ClaveDescripcion> getListPuestoPepExtranjero() {
		return listPuestoPepExtranjero;
	}

	public void setListPuestoPepExtranjero(
			List<ClaveDescripcion> listPuestoPepExtranjero) {
		this.listPuestoPepExtranjero = listPuestoPepExtranjero;
	}
	
}
