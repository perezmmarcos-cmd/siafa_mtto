package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.reportes.RptInstLocalizadores;

public class ConsultaLocalizadoresForm extends BaseForm {
	private static final long serialVersionUID = -8792712025360679903L;
	
	private String 	op;
	private Long idProsOper;
	private String contrato;
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;
	private String fechaFirma;
	private List<RptInstLocalizadores> lstClientesLocalizador;
	private String detContrato;
	private String detCliente;
	private String detEmail;
	private String detMarca;
	private String detModelo;
	private String detSerie;
	private String detMotor;
	private String detFechaInstala;
	private String detHoraInstala;
	private String detContacto;
	private String rbTipoDomicilio;
	private String StatusInstalacion;
	private List<ClaveDescripcion> lstHoras;
	private List<ClaveDescripcion> lstMinutos;
	private String cboDetHoras;
	private String cboDetMinutos;
	private String fechaInicioCons;
	private String fechaFinCons;
	private String fecha_generacion;
	private List<ClaveDescripcion> lstOficinas;
	private String cboOficina;
	private Domicilios domParticular;
	private String idDomParticular;
	
	private Domicilios domEmpleo;
	private String idDomEmpleo;
	
	private Domicilios domAgencia;
	private String idDomAgencia;
	
	private Domicilios domAlterno;
	private String idDomAlterno;
	
	private String idDomicilio;
	
	private SqlDomicilios domicilio = new SqlDomicilios();
	private List<ClaveDescripcion> listaCalles = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listEdo = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listCd = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listCol = new ArrayList<ClaveDescripcion>();
	
	private String cboCalle = null;
	private String txtCalle = null;
	private String txtNoExt = null;
	private String txtNoInt = null;
	private String cboColonia = null;
	private String txtCP = null;
	private String cboEstado = null;
	private String cboCiudad = null;
	
	private boolean showOficina=false;
	private String msg=null;
	
	private String detAnio;
	
	private String fechaCompara;
	
	private FormFile archivoLocalizadores;
	private String   nombreArchivoEntrada;
	private String   mensajeExitoCarga;
	private Boolean  perfilesCarganLayout;
	private Long   idCargaArchivo;
	private String nombreArchivo;
	private String estatusInstalacion;
	
	public String getEstatusInstalacion() {
		return estatusInstalacion;
	}
	public void setEstatusInstalacion(String estatusInstalacion) {
		this.estatusInstalacion = estatusInstalacion;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public Long getIdCargaArchivo() {
		return idCargaArchivo;
	}
	public void setIdCargaArchivo(Long idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}
	public Boolean getPerfilesCarganLayout() {
		return perfilesCarganLayout;
	}
	public void setPerfilesCarganLayout(Boolean perfilesCarganLayout) {
		this.perfilesCarganLayout = perfilesCarganLayout;
	}
	public String getMensajeExitoCarga() {
		return mensajeExitoCarga;
	}
	public void setMensajeExitoCarga(String mensajeExitoCarga) {
		this.mensajeExitoCarga = mensajeExitoCarga;
	}
	public String getNombreArchivoEntrada() {
		return nombreArchivoEntrada;
	}
	public void setNombreArchivoEntrada(String nombreArchivoEntrada) {
		this.nombreArchivoEntrada = nombreArchivoEntrada;
	}
	public FormFile getArchivoLocalizadores() {
		return archivoLocalizadores;
	}
	public void setArchivoLocalizadores(FormFile archivoLocalizadores) {
		this.archivoLocalizadores = archivoLocalizadores;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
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
	public String getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public List<RptInstLocalizadores> getLstClientesLocalizador() {
		return lstClientesLocalizador;
	}
	public void setLstClientesLocalizador(
			List<RptInstLocalizadores> lstClientesLocalizador) {
		this.lstClientesLocalizador = lstClientesLocalizador;
	}
	public String getDetContrato() {
		return detContrato;
	}
	public void setDetContrato(String detContrato) {
		this.detContrato = detContrato;
	}
	public String getDetCliente() {
		return detCliente;
	}
	public void setDetCliente(String detCliente) {
		this.detCliente = detCliente;
	}
	public String getDetEmail() {
		return detEmail;
	}
	public void setDetEmail(String detEmail) {
		this.detEmail = detEmail;
	}
	public String getDetMarca() {
		return detMarca;
	}
	public void setDetMarca(String detMarca) {
		this.detMarca = detMarca;
	}
	public String getDetModelo() {
		return detModelo;
	}
	public void setDetModelo(String detModelo) {
		this.detModelo = detModelo;
	}
	public String getDetSerie() {
		return detSerie;
	}
	public void setDetSerie(String detSerie) {
		this.detSerie = detSerie;
	}
	public String getDetMotor() {
		return detMotor;
	}
	public void setDetMotor(String detMotor) {
		this.detMotor = detMotor;
	}
	public String getDetFechaInstala() {
		return detFechaInstala;
	}
	public void setDetFechaInstala(String detFechaInstala) {
		this.detFechaInstala = detFechaInstala;
	}
	public String getDetHoraInstala() {
		return detHoraInstala;
	}
	public void setDetHoraInstala(String detHoraInstala) {
		this.detHoraInstala = detHoraInstala;
	}
	public String getDetContacto() {
		return detContacto;
	}
	public void setDetContacto(String detContacto) {
		this.detContacto = detContacto;
	}
	public String getRbTipoDomicilio() {
		return rbTipoDomicilio;
	}
	public void setRbTipoDomicilio(String rbTipoDomicilio) {
		this.rbTipoDomicilio = rbTipoDomicilio;
	}
	public String getStatusInstalacion() {
		return StatusInstalacion;
	}
	public void setStatusInstalacion(String statusInstalacion) {
		StatusInstalacion = statusInstalacion;
	}
	public List<ClaveDescripcion> getLstHoras() {
		return lstHoras;
	}
	public void setLstHoras(List<ClaveDescripcion> lstHoras) {
		this.lstHoras = lstHoras;
	}
	public List<ClaveDescripcion> getLstMinutos() {
		return lstMinutos;
	}
	public void setLstMinutos(List<ClaveDescripcion> lstMinutos) {
		this.lstMinutos = lstMinutos;
	}
	public String getCboDetHoras() {
		return cboDetHoras;
	}
	public void setCboDetHoras(String cboDetHoras) {
		this.cboDetHoras = cboDetHoras;
	}
	public String getCboDetMinutos() {
		return cboDetMinutos;
	}
	public void setCboDetMinutos(String cboDetMinutos) {
		this.cboDetMinutos = cboDetMinutos;
	}
	public String getFechaInicioCons() {
		return fechaInicioCons;
	}
	public void setFechaInicioCons(String fechaInicioCons) {
		this.fechaInicioCons = fechaInicioCons;
	}
	public String getFechaFinCons() {
		return fechaFinCons;
	}
	public void setFechaFinCons(String fechaFinCons) {
		this.fechaFinCons = fechaFinCons;
	}
	public String getFecha_generacion() {
		return fecha_generacion;
	}
	public void setFecha_generacion(String fechaGeneracion) {
		fecha_generacion = fechaGeneracion;
	}

	public List<ClaveDescripcion> getLstOficinas() {
		return lstOficinas;
	}
	public void setLstOficinas(List<ClaveDescripcion> lstOficinas) {
		this.lstOficinas = lstOficinas;
	}
	public String getCboOficina() {
		return cboOficina;
	}
	public void setCboOficina(String cboOficina) {
		this.cboOficina = cboOficina;
	}
	public Domicilios getDomParticular() {
		return domParticular;
	}
	public void setDomParticular(Domicilios domParticular) {
		this.domParticular = domParticular;
	}
	public Domicilios getDomEmpleo() {
		return domEmpleo;
	}
	public void setDomEmpleo(Domicilios domEmpleo) {
		this.domEmpleo = domEmpleo;
	}
	public Domicilios getDomAgencia() {
		return domAgencia;
	}
	public void setDomAgencia(Domicilios domAgencia) {
		this.domAgencia = domAgencia;
	}
	public Domicilios getDomAlterno() {
		return domAlterno;
	}
	public void setDomAlterno(Domicilios domAlterno) {
		this.domAlterno = domAlterno;
	}
	public String getIdDomParticular() {
		return idDomParticular;
	}
	public void setIdDomParticular(String idDomParticular) {
		this.idDomParticular = idDomParticular;
	}
	public String getIdDomEmpleo() {
		return idDomEmpleo;
	}
	public void setIdDomEmpleo(String idDomEmpleo) {
		this.idDomEmpleo = idDomEmpleo;
	}
	public String getIdDomAgencia() {
		return idDomAgencia;
	}
	public void setIdDomAgencia(String idDomAgencia) {
		this.idDomAgencia = idDomAgencia;
	}
	public String getIdDomAlterno() {
		return idDomAlterno;
	}
	public void setIdDomAlterno(String idDomAlterno) {
		this.idDomAlterno = idDomAlterno;
	}
	public SqlDomicilios getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(SqlDomicilios domicilio) {
		this.domicilio = domicilio;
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
	public String getCboCalle() {
		return cboCalle;
	}
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}
	public String getTxtCalle() {
		return txtCalle;
	}
	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}
	public String getTxtNoExt() {
		return txtNoExt;
	}
	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}
	public String getTxtNoInt() {
		return txtNoInt;
	}
	public void setTxtNoInt(String txtNoInt) {
		this.txtNoInt = txtNoInt;
	}
	public String getCboColonia() {
		return cboColonia;
	}
	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}
	public String getTxtCP() {
		return txtCP;
	}
	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}
	public String getCboEstado() {
		return cboEstado;
	}
	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}
	public String getCboCiudad() {
		return cboCiudad;
	}
	public void setCboCiudad(String cboCiudad) {
		this.cboCiudad = cboCiudad;
	}
	public List<ClaveDescripcion> getListaCalles() {
		return listaCalles;
	}
	public void setListaCalles(List<ClaveDescripcion> listaCalles) {
		this.listaCalles = listaCalles;
	}
	public String getIdDomicilio() {
		return idDomicilio;
	}
	public void setIdDomicilio(String idDomicilio) {
		this.idDomicilio = idDomicilio;
	}
	public boolean isShowOficina() {
		return showOficina;
	}
	public void setShowOficina(boolean showOficina) {
		this.showOficina = showOficina;
	}
	public String getDetAnio() {
		return detAnio;
	}
	public void setDetAnio(String detAnio) {
		this.detAnio = detAnio;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getFechaCompara() {
		return fechaCompara;
	}
	public void setFechaCompara(String fechaCompara) {
		this.fechaCompara = fechaCompara;
	}
	
}
