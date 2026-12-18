package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class ProveedorRecursosPldForm extends BaseForm {
	private String idProsOper;

	private Long comboTipoProveedorRecursos;
	private List<ClaveDescripcion> listaTipoProveedorRecursos;
	private String otrosEspecificar;
	
	private String paterno;
	private String materno;
	private String nombre;
	private String rfc;
	private String numeroIdentificacionFiscal;

	private String cboCalle;
	private List<ClaveDescripcion> listaCalles;
	private String txtCalle;
	//private String calle;
	private String txtNoInt;
	private String txtNoExt;
	private String txtCP;

	
	private List<ClaveDescripcion> listaNacionalidad;
	private String cboNacionalidad;
	private String eFirma;
	
	private String comboTipoDomicilio;
	private List<ClaveDescripcion> listaTipoDomicilio;

	private String comboPais;
	private List<ClaveDescripcion> listaPais;

	private String comboTipoCalle;
	private List<ClaveDescripcion> listaTipoCalle;

	private String noExt;
	private Long cboCiudad;
	private String cboEstado;
	private String cboColonia;
	private List<ClaveDescripcion> listCd;
	private List<ClaveDescripcion> listEdo;
	private List<ClaveDescripcion> listCol;
	
	private String mensajeDatos;
	
	private Long cboEmpleoInegi;
	private List<ClaveDescripcion> listaEmpleoInegi;
	
	private Long cboActividadCnbv;
	private List<ClaveDescripcion> listaActividadCnbv;
	
	private Long cboParientesPep;
	private List<ClaveDescripcion> listaParientesPep;
	
	private String fechaNacimientoStr;
	private String curpTerceros;
	private Long cboSexo;
	private Long cboDocumentos;
	private Long arraigoAnios;
	private Long arraigoMeses;
	
	private String telefono;
	private String extension;
	private String lada;
	private String email;
	
	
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getArraigoAnios() {
		return arraigoAnios;
	}

	public void setArraigoAnios(Long arraigoAnios) {
		this.arraigoAnios = arraigoAnios;
	}

	public Long getArraigoMeses() {
		return arraigoMeses;
	}

	public void setArraigoMeses(Long arraigoMeses) {
		this.arraigoMeses = arraigoMeses;
	}

	public Long getCboDocumentos() {
		return cboDocumentos;
	}

	public void setCboDocumentos(Long cboDocumentos) {
		this.cboDocumentos = cboDocumentos;
	}

	public Long getCboSexo() {
		return cboSexo;
	}

	public void setCboSexo(Long cboSexo) {
		this.cboSexo = cboSexo;
	}

	public String getCurpTerceros() {
		return curpTerceros;
	}

	public void setCurpTerceros(String curpTerceros) {
		this.curpTerceros = curpTerceros;
	}

	public String getFechaNacimientoStr() {
		return fechaNacimientoStr;
	}

	public void setFechaNacimientoStr(String fechaNacimientoStr) {
		this.fechaNacimientoStr = fechaNacimientoStr;
	}

	public Long getCboParientesPep() {
		return cboParientesPep;
	}

	public void setCboParientesPep(Long cboParientesPep) {
		this.cboParientesPep = cboParientesPep;
	}

	public List<ClaveDescripcion> getListaParientesPep() {
		return listaParientesPep;
	}

	public void setListaParientesPep(List<ClaveDescripcion> listaParientesPep) {
		this.listaParientesPep = listaParientesPep;
	}

	public Long getCboActividadCnbv() {
		return cboActividadCnbv;
	}

	public void setCboActividadCnbv(Long cboActividadCnbv) {
		this.cboActividadCnbv = cboActividadCnbv;
	}

	public List<ClaveDescripcion> getListaActividadCnbv() {
		if(listaActividadCnbv==null){
			listaActividadCnbv = new ArrayList<ClaveDescripcion>();
		} 
		return listaActividadCnbv;
	}

	public void setListaActividadCnbv(List<ClaveDescripcion> listaActividadCnbv) {
		this.listaActividadCnbv = listaActividadCnbv;
	}

	public Long getCboEmpleoInegi() {
		return cboEmpleoInegi;
	}

	public void setCboEmpleoInegi(Long cboEmpleoInegi) {
		this.cboEmpleoInegi = cboEmpleoInegi;
	}

	public List<ClaveDescripcion> getListaEmpleoInegi() {
		if(listaEmpleoInegi == null){
			listaEmpleoInegi = new ArrayList<ClaveDescripcion>();
		}
		return listaEmpleoInegi;
	}

	public void setListaEmpleoInegi(List<ClaveDescripcion> listaEmpleoInegi) {
		this.listaEmpleoInegi = listaEmpleoInegi;
	}
	
	public String getMensajeDatos() {
		return mensajeDatos;
	}
	public void setMensajeDatos(String mensajeDatos) {
		this.mensajeDatos = mensajeDatos;
	}
	public String getCboNacionalidad() {
		return cboNacionalidad;
	}
	public void setCboNacionalidad(String cboNacionalidad) {
		this.cboNacionalidad = cboNacionalidad;
	}
	public String getCboCalle() {
		return cboCalle;
	}
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}
	public List<ClaveDescripcion> getListaCalles() {
		if(listaCalles==null){
			listaCalles = new ArrayList<ClaveDescripcion>();
		}
		return listaCalles;
	}
	public void setListaCalles(List<ClaveDescripcion> listaCalles) {
		this.listaCalles = listaCalles;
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
	public Long getCboCiudad() {
		return cboCiudad;
	}
	public void setCboCiudad(Long cboCiudad) {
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
	public String getOtrosEspecificar() {
		return otrosEspecificar;
	}
	public void setOtrosEspecificar(String otrosEspecificar) {
		this.otrosEspecificar = otrosEspecificar;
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
	public Long getComboTipoProveedorRecursos() {
		return comboTipoProveedorRecursos;
	}
	public void setComboTipoProveedorRecursos(Long comboTipoProveedorRecursos) {
		this.comboTipoProveedorRecursos = comboTipoProveedorRecursos;
	}
	public List<ClaveDescripcion> getListaTipoProveedorRecursos() {
		if(listaTipoProveedorRecursos ==null){
			listaTipoProveedorRecursos = new ArrayList<ClaveDescripcion>(); 
		}
		return listaTipoProveedorRecursos;
	}
	public void setListaTipoProveedorRecursos(
			List<ClaveDescripcion> listaTipoProveedorRecursos) {
		this.listaTipoProveedorRecursos = listaTipoProveedorRecursos;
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
	public String getNumeroIdentificacionFiscal() {
		return numeroIdentificacionFiscal;
	}
	public void setNumeroIdentificacionFiscal(String numeroIdentificacionFiscal) {
		this.numeroIdentificacionFiscal = numeroIdentificacionFiscal;
	}

	public String geteFirma() {
		return eFirma;
	}
	public void seteFirma(String eFirma) {
		this.eFirma = eFirma;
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
	public String getComboPais() {
		return comboPais;
	}
	public void setComboPais(String comboPais) {
		this.comboPais = comboPais;
	}
	public List<ClaveDescripcion> getListaPais() {
		return listaPais;
	}
	public void setListaPais(List<ClaveDescripcion> listaPais) {
		this.listaPais = listaPais;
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
	
	public String getNoExt() {
		return noExt;
	}
	public void setNoExt(String noExt) {
		this.noExt = noExt;
	}
	public String getTxtNoExt() {
		return txtNoExt;
	}
	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}
	
	
}
