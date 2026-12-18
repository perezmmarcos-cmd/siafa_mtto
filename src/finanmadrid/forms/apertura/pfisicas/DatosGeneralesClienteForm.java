package finanmadrid.forms.apertura.pfisicas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class DatosGeneralesClienteForm extends AperturaBaseForm {
	private static final long serialVersionUID = 1L;
	
	private String idRol;
	private String idPersonaAval;
	private String txtDatos;
	private Boolean validaBuro = false;
	
	private PersonaVentasBean vendedor = new PersonaVentasBean();
	private PersonaVentasBean usuarioVentas = new PersonaVentasBean();
	private SqlProspectosFisicos prospectoFisico = new SqlProspectosFisicos(); 
	private SqlDomicilios domicilio = new SqlDomicilios();
	private SqlDomicilios domicilioAnt = new SqlDomicilios();
	private SqlTelefonos telefonoCasa = new SqlTelefonos();
	private SqlTelefonos telefonoOtro = new SqlTelefonos();
	private SqlTelefonos telefonoFax = new SqlTelefonos();
	
	//Combos
	private List<ClaveDescripcion> lstNivel1 = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstNivel2 = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstNivel3 = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstNivel4 = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstNivel5 = new ArrayList<ClaveDescripcion>();
	
	private List<ClaveDescripcion> listEdo = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listCd = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listCol = new ArrayList<ClaveDescripcion>();
	
	private List<ClaveDescripcion> listEdoOld = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listCdOld = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listColOld = new ArrayList<ClaveDescripcion>();
	
	private List<ClaveDescripcion> listaParentescos = new ArrayList<ClaveDescripcion>();
	
	private List<ClaveDescripcion> listNacio = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listEdoCiv = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listSitViven = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listEdoNac = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaStudy = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaCalles = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listaTeles = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listTipoDomicilio = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listTipoDomicilioOld = new ArrayList<ClaveDescripcion>();
	private Long numerarDomicilioXomni;
	private String validarInformacionPldApertura;
	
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
	private String estadoExtranjero;
	
	
	public String getEstadoExtranjero() {
		return estadoExtranjero;
	}

	public void setEstadoExtranjero(String estadoExtranjero) {
		this.estadoExtranjero = estadoExtranjero;
	}

	public List<ClaveDescripcion> getListNacioExtranjero() {
		if(listNacioExtranjero==null){
			listNacioExtranjero = new ArrayList<ClaveDescripcion>();
		}
		return listNacioExtranjero;
	}

	public void setListNacioExtranjero(List<ClaveDescripcion> listNacioExtranjero) {
		this.listNacioExtranjero = listNacioExtranjero;
	}

	public String getNum_ident_fiscal() {
		return num_ident_fiscal;
	}

	public void setNum_ident_fiscal(String numIdentFiscal) {
		num_ident_fiscal = numIdentFiscal;
	}

	public String getNum_pasaporte() {
		return num_pasaporte;
	}

	public void setNum_pasaporte(String numPasaporte) {
		num_pasaporte = numPasaporte;
	}

	public Long getPais_que_asigna() {
		return pais_que_asigna;
	}

	public void setPais_que_asigna(Long paisQueAsigna) {
		pais_que_asigna = paisQueAsigna;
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

	public String getValidarInformacionPldApertura() {
		return validarInformacionPldApertura;
	}

	public void setValidarInformacionPldApertura(
			String validarInformacionPldApertura) {
		this.validarInformacionPldApertura = validarInformacionPldApertura;
	}

	public Long getNumerarDomicilioXomni() {
		return numerarDomicilioXomni;
	}

	public void setNumerarDomicilioXomni(Long numerarDomicilioXomni) {
		this.numerarDomicilioXomni = numerarDomicilioXomni;
	}

	public List<ClaveDescripcion> getListTipoDomicilioOld() {
		 if(listTipoDomicilioOld==null){
			 listTipoDomicilioOld = new ArrayList<ClaveDescripcion>();
		 }
		return listTipoDomicilioOld;
	}

	public void setListTipoDomicilioOld(List<ClaveDescripcion> listTipoDomicilioOld) {
		this.listTipoDomicilioOld = listTipoDomicilioOld;
	}

	public List<ClaveDescripcion> getListTipoDomicilio() {
		 if(listTipoDomicilio==null){
			 listTipoDomicilio = new ArrayList<ClaveDescripcion>();
		 }

		return listTipoDomicilio;
	}

	public void setListTipoDomicilio(List<ClaveDescripcion> listTipoDomicilio) {
		this.listTipoDomicilio = listTipoDomicilio;
	}

	public String getIdRol() {
		return idRol;
	}

	public void setIdRol(String idRol) {
		this.idRol = idRol;
	}

	public SqlProspectosFisicos getProspectoFisico() {
		return prospectoFisico;
	}

	public void setProspectoFisico(SqlProspectosFisicos prospectoFisico) {
		this.prospectoFisico = prospectoFisico;
	}

	public SqlDomicilios getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(SqlDomicilios domicilio) {
		this.domicilio = domicilio;
	}

	public SqlDomicilios getDomicilioAnt() {
		if (domicilioAnt == null){
			domicilioAnt = new SqlDomicilios();
		}
		return domicilioAnt;
	}

	public void setDomicilioAnt(SqlDomicilios domicilioAnt) {
		this.domicilioAnt = domicilioAnt;
	}

	public SqlTelefonos getTelefonoCasa() {
		if (telefonoCasa == null){
			telefonoCasa = new SqlTelefonos();
		}
		return telefonoCasa;
	}

	public void setTelefonoCasa(SqlTelefonos telefonoCasa) {
		this.telefonoCasa = telefonoCasa;
	}

	public SqlTelefonos getTelefonoOtro() {
		if (telefonoOtro == null){
			telefonoOtro = new SqlTelefonos();
		}		
		return telefonoOtro;
	}

	public void setTelefonoOtro(SqlTelefonos telefonoOtro) {
		this.telefonoOtro = telefonoOtro;
	}

	public SqlTelefonos getTelefonoFax() {
		if (telefonoFax == null){
			telefonoFax = new SqlTelefonos();
		}		
		return telefonoFax;
	}

	public void setTelefonoFax(SqlTelefonos telefonoFax) {
		this.telefonoFax = telefonoFax;
	}

	public String getTxtDatos() {
		return txtDatos;
	}

	public void setTxtDatos(String txtDatos) {
		this.txtDatos = txtDatos;
	}

	public PersonaVentasBean getVendedor() {
		return vendedor;
	}

	public void setVendedor(PersonaVentasBean vendedor) {
		this.vendedor = vendedor;
	}

	public PersonaVentasBean getUsuarioVentas() {
		return usuarioVentas;
	}

	public void setUsuarioVentas(PersonaVentasBean usuarioVentas) {
		this.usuarioVentas = usuarioVentas;
	}

	public List<ClaveDescripcion> getLstNivel1() {
		return lstNivel1;
	}

	public void setLstNivel1(List<ClaveDescripcion> lstNivel1) {
		this.lstNivel1 = lstNivel1;
	}

	public List<ClaveDescripcion> getLstNivel2() {
		return lstNivel2;
	}

	public void setLstNivel2(List<ClaveDescripcion> lstNivel2) {
		this.lstNivel2 = lstNivel2;
	}

	public List<ClaveDescripcion> getLstNivel3() {
		return lstNivel3;
	}

	public void setLstNivel3(List<ClaveDescripcion> lstNivel3) {
		this.lstNivel3 = lstNivel3;
	}

	public List<ClaveDescripcion> getLstNivel4() {
		return lstNivel4;
	}

	public void setLstNivel4(List<ClaveDescripcion> lstNivel4) {
		this.lstNivel4 = lstNivel4;
	}

	public List<ClaveDescripcion> getLstNivel5() {
		return lstNivel5;
	}

	public void setLstNivel5(List<ClaveDescripcion> lstNivel5) {
		this.lstNivel5 = lstNivel5;
	}

	public List<ClaveDescripcion> getListEdo() {
		return listEdo;
	}

	public void setListEdo(List<ClaveDescripcion> listEdo) {
		this.listEdo = listEdo;
	}

	public List<ClaveDescripcion> getListCd() {
		return listCd;
	}

	public void setListCd(List<ClaveDescripcion> listCd) {
		this.listCd = listCd;
	}

	public List<ClaveDescripcion> getListCol() {
		return listCol;
	}

	public void setListCol(List<ClaveDescripcion> listCol) {
		this.listCol = listCol;
	}

	public List<ClaveDescripcion> getListEdoOld() {
		return listEdoOld;
	}

	public void setListEdoOld(List<ClaveDescripcion> listEdoOld) {
		this.listEdoOld = listEdoOld;
	}

	public List<ClaveDescripcion> getListCdOld() {
		return listCdOld;
	}

	public void setListCdOld(List<ClaveDescripcion> listCdOld) {
		this.listCdOld = listCdOld;
	}

	public List<ClaveDescripcion> getListColOld() {
		return listColOld;
	}

	public void setListColOld(List<ClaveDescripcion> listColOld) {
		this.listColOld = listColOld;
	}

	public List<ClaveDescripcion> getListaParentescos() {
		return listaParentescos;
	}

	public void setListaParentescos(List<ClaveDescripcion> listaParentescos) {
		this.listaParentescos = listaParentescos;
	}

	public List<ClaveDescripcion> getListNacio() {
		return listNacio;
	}

	public void setListNacio(List<ClaveDescripcion> listNacio) {
		this.listNacio = listNacio;
	}

	public List<ClaveDescripcion> getListEdoCiv() {
		return listEdoCiv;
	}

	public void setListEdoCiv(List<ClaveDescripcion> listEdoCiv) {
		this.listEdoCiv = listEdoCiv;
	}

	public List<ClaveDescripcion> getListSitViven() {
		return listSitViven;
	}

	public void setListSitViven(List<ClaveDescripcion> listSitViven) {
		this.listSitViven = listSitViven;
	}

	public List<ClaveDescripcion> getListEdoNac() {
		return listEdoNac;
	}

	public void setListEdoNac(List<ClaveDescripcion> listEdoNac) {
		this.listEdoNac = listEdoNac;
	}

	public List<ClaveDescripcion> getListaStudy() {
		return listaStudy;
	}

	public void setListaStudy(List<ClaveDescripcion> listaStudy) {
		this.listaStudy = listaStudy;
	}

	public List<ClaveDescripcion> getListaCalles() {
		return listaCalles;
	}

	public void setListaCalles(List<ClaveDescripcion> listaCalles) {
		this.listaCalles = listaCalles;
	}

	public List<ClaveDescripcion> getListaTeles() {
		return listaTeles;
	}

	public void setListaTeles(List<ClaveDescripcion> listaTeles) {
		this.listaTeles = listaTeles;
	}

	public Boolean getValidaBuro() {
		return validaBuro;
	}

	public void setValidaBuro(Boolean validaBuro) {
		this.validaBuro = validaBuro;
	}

	public String getIdPersonaAval() {
		return idPersonaAval;
	}

	public void setIdPersonaAval(String idPersonaAval) {
		this.idPersonaAval = idPersonaAval;
	}

}