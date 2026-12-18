package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

import finanmadrid.persistencia.pojo.pucBuc.creditos.Credito;
import finanmadrid.persistencia.pojo.pucBuc.creditos.Identificacion;

public class DatosClienteAltaPUCReq implements java.io.Serializable {
	
	public DatosClienteAltaPUCReq() {
		super();
		
	}
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3638660460458799645L;
	String	idEnAplicativo	;
	int	operacionRegistro	;
	String	idAplicativo	;
	String	idPUC	;
	String	bucPuc	;
	Long	idUsuario	;
	Integer tipoIdentificacionDocumentoTitular;
	Integer tipoComprobanteDomicilioTitular;
	
	String	apellPaterno	;
	String	apellMaterno	;
	String	nombre	;
	String	fchNac	;
	String	sexo	;
	String	curp	;
	Integer	edoCivil	;
	String	rfc	;
	String	fiel	;
	Integer	regimen	;
	Integer	cveOcupacion	;
	Integer	cvePais	;
	Integer	cveEstado	;
	Integer	paisnald	;
	Integer	estadonald	;
	String	estadoextr	;
	Integer	tiempoResid	;
	String	usuariocrea	;
	String	fchcreacion	;
	String codRegionS;
	Integer idActividadAdicional;
	String nacDocumentos;
	String idContrato;
	
	Long idPersona;
	Integer clasificacionCte;
	
	
	
	
	List <Domicilio> domicilios;
	Empleo empleo;
	List <Correo> correos;
	List <Telefono> telefonos;
	List <PaginaWeb> pagsWeb;
	Pep pep;
	List<RelacioneWeb> relsWeb;
	List<Tercero> terceros;
	Long	timeUpdated;

	Credito credito; 
	Identificacion identificacion;
	
	
	
	
	public Integer getTipoIdentificacionDocumentoTitular() {
		return tipoIdentificacionDocumentoTitular;
	}
	public void setTipoIdentificacionDocumentoTitular(
			Integer tipoIdentificacionDocumentoTitular) {
		this.tipoIdentificacionDocumentoTitular = tipoIdentificacionDocumentoTitular;
	}
	public Integer getTipoComprobanteDomicilioTitular() {
		return tipoComprobanteDomicilioTitular;
	}
	public void setTipoComprobanteDomicilioTitular(
			Integer tipoComprobanteDomicilioTitular) {
		this.tipoComprobanteDomicilioTitular = tipoComprobanteDomicilioTitular;
	}
	public Identificacion getIdentificacion() {
		return identificacion;
	}
	public void setIdentificacion(Identificacion identificacion) {
		this.identificacion = identificacion;
	}
	public Integer getIdActividadAdicional() {
		return idActividadAdicional;
	}
	public void setIdActividadAdicional(Integer idActividadAdicional) {
		this.idActividadAdicional = idActividadAdicional;
	}
	public String getNacDocumentos() {
		return nacDocumentos;
	}
	public void setNacDocumentos(String nacDocumentos) {
		this.nacDocumentos = nacDocumentos;
	}
	public String getIdContrato() {
		return idContrato;
	}
	public void setIdContrato(String idContrato) {
		this.idContrato = idContrato;
	}
	public String getCodRegionS() {
		return codRegionS;
	}
	public void setCodRegionS(String codRegionS) {
		this.codRegionS = codRegionS;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public String getIdEnAplicativo() {
		return idEnAplicativo;
	}
	public void setIdEnAplicativo(String idEnAplicativo) {
		this.idEnAplicativo = idEnAplicativo;
	}
	public int getOperacionRegistro() {
		return operacionRegistro;
	}
	public void setOperacionRegistro(int operacionRegistro) {
		this.operacionRegistro = operacionRegistro;
	}
	public String getIdAplicativo() {
		return idAplicativo;
	}
	public void setIdAplicativo(String idAplicativo) {
		this.idAplicativo = idAplicativo;
	}
	public String getIdPUC() {
		return idPUC;
	}
	public void setIdPUC(String idPUC) {
		this.idPUC = idPUC;
	}
	public String getBucPuc() {
		return bucPuc;
	}
	public void setBucPuc(String bucPuc) {
		this.bucPuc = bucPuc;
	}
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getApellPaterno() {
		return apellPaterno;
	}
	public void setApellPaterno(String apellPaterno) {
		this.apellPaterno = apellPaterno;
	}
	public String getApellMaterno() {
		return apellMaterno;
	}
	public void setApellMaterno(String apellMaterno) {
		this.apellMaterno = apellMaterno;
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
	public String getUsuariocrea() {
		return usuariocrea;
	}
	public void setUsuariocrea(String usuariocrea) {
		this.usuariocrea = usuariocrea;
	}
	public String getFchcreacion() {
		return fchcreacion;
	}
	public void setFchcreacion(String fchcreacion) {
		this.fchcreacion = fchcreacion;
	}
	public List<Domicilio> getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(List<Domicilio> domicilios) {
		this.domicilios = domicilios;
	}
	public Empleo getEmpleo() {
		return empleo;
	}
	public void setEmpleo(Empleo empleo) {
		this.empleo = empleo;
	}
	
	public List<Correo> getCorreos() {
		return correos;
	}
	public void setCorreos(List<Correo> correos) {
		this.correos = correos;
	}
	
	public Pep getPep() {
		return pep;
	}
	public void setPep(Pep pep) {
		this.pep = pep;
	}
	public List<RelacioneWeb> getRelsWeb() {
		return relsWeb;
	}
	public void setRelsWeb(List<RelacioneWeb> relsWeb) {
		this.relsWeb = relsWeb;
	}
	public List<Tercero> getTerceros() {
		return terceros;
	}
	public void setTerceros(List<Tercero> terceros) {
		this.terceros = terceros;
	}
	
	public Long getTimeUpdated() {
		return timeUpdated;
	}
	public void setTimeUpdated(Long timeUpdated) {
		this.timeUpdated = timeUpdated;
	}
	public List<Telefono> getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(List<Telefono> telefonos) {
		this.telefonos = telefonos;
	}
	public List<PaginaWeb> getPagsWeb() {
		return pagsWeb;
	}
	public void setPagsWeb(List<PaginaWeb> pagsWeb) {
		this.pagsWeb = pagsWeb;
	}
	public Integer getClasificacionCte() {
		return clasificacionCte;
	}
	public void setClasificacionCte(Integer clasificacionCte) {
		this.clasificacionCte = clasificacionCte;
	}
	public Credito getCredito() {
		return credito;
	}
	public void setCredito(Credito credito) {
		this.credito = credito;
	}

	
}


