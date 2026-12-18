package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.solicitud.DatosUnidadBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatftCatMotivoExcepcion;
import finanmadrid.persistencia.pojo.FmatftCatPerfilExcepcion;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * 
 * @author amarroqu
 */
public class CalificacionForm extends DetalleSolicitudForm {
	private static final long serialVersionUID = 9125308046616275040L;
	
	private String prescriptor;
	private TipoPersona tipoPersona;
	private Long idPersona;
	private Long idProsOper;
	private String observacion;
	private CatUsuarios catUsuario;
	private String usuario;
	private String password;
	private DatosUnidadBean datosUnidad;
	private ProspectoOperaciones prospectoOperaciones;
	private List<CatStatusOperacion> estatusList;
	private CatStatusOperacion catStatusOperacion;
	//private ClaveDescripcion causaEstatus;
	private int[] causaEstatusCanceladosRechazos;
	private List<ClaveDescripcion> causaEstatusList;
	private Integer totalIngresadas;
	private Integer totalRechazadas;
	private Integer totalActivas;
	private Integer totalJuridico;
	private Integer totalImpagadas;
	private Double importeIngresadas;
	private Double importeRechazadas;
	private Double importeActivas;
	private Double importeJuridico;
	private Double importeImpagadas;
	private Double indiceImpagadas;
	private Double indiceJuricico;
	private String mensajeExito;
	private String refenciasPersonales;
	private String referenciasLaborales;
	private String referenciaasLabAval;
	private String referenciasEstudio;
	private String resultadoBuroMoral;
	private String resultadoTelefonicoMoral;
	
	private String hayExcepcion;
	private List<FmatftCatMotivoExcepcion> excepcionList;
	private FmatftCatMotivoExcepcion catMotivoExcepcion;
	private String motivosSeleccionados;
	
	private List<FmatftCatPerfilExcepcion> perfilExcepcionList;
	private FmatftCatPerfilExcepcion catPerfilExcepcion;
	
	private String avisoVisitaOcular;
	
	private Double valorCapacidadPago;
	private String attrColorCP;
	private String cerrarAprobacion;
	private Long   estatusHastaAhora;
	private String modoAprobacion;
	private Boolean activarAprobacionCalidadCalifica;
	private List<ClaveDescripcion> tipoAprobacionList; 

	private Long comboTipoAprobacion;
		
	public List<ClaveDescripcion> getTipoAprobacionList() {
		return tipoAprobacionList;
	}
	public void setTipoAprobacionList(List<ClaveDescripcion> tipoAprobacionList) {
		this.tipoAprobacionList = tipoAprobacionList;
	}
	public Long getComboTipoAprobacion() {
		return comboTipoAprobacion;
	}
	public void setComboTipoAprobacion(Long comboTipoAprobacion) {
		this.comboTipoAprobacion = comboTipoAprobacion;
	}
	public Boolean getActivarAprobacionCalidadCalifica() {
		return activarAprobacionCalidadCalifica;
	}
	public void setActivarAprobacionCalidadCalifica(Boolean activarAprobacionCalidadCalifica) {
		this.activarAprobacionCalidadCalifica = activarAprobacionCalidadCalifica;
	}
	public String getModoAprobacion() {
		return modoAprobacion;
	}
	public void setModoAprobacion(String modoAprobacion) {
		this.modoAprobacion = modoAprobacion;
	}
	public Long getEstatusHastaAhora() {
		return estatusHastaAhora;
	}
	public void setEstatusHastaAhora(Long estatusHastaAhora) {
		this.estatusHastaAhora = estatusHastaAhora;
	}
	public String getCerrarAprobacion() {
		return cerrarAprobacion;
	}
	public void setCerrarAprobacion(String cerrarAprobacion) {
		this.cerrarAprobacion = cerrarAprobacion;
	}
	public String getAvisoVisitaOcular() {
		return avisoVisitaOcular;
	}
	public void setAvisoVisitaOcular(String avisoVisitaOcular) {
		this.avisoVisitaOcular = avisoVisitaOcular;
	}
	public String getResultadoBuroMoral() {
		return resultadoBuroMoral;
	}
	public void setResultadoBuroMoral(String resultadoBuroMoral) {
		this.resultadoBuroMoral = resultadoBuroMoral;
	}
	public String getResultadoTelefonicoMoral() {
		return resultadoTelefonicoMoral;
	}
	public void setResultadoTelefonicoMoral(String resultadoTelefonicoMoral) {
		this.resultadoTelefonicoMoral = resultadoTelefonicoMoral;
	}
	public String getReferenciasEstudio() {
		return referenciasEstudio;
	}
	public void setReferenciasEstudio(String referenciasEstudio) {
		this.referenciasEstudio = referenciasEstudio;
	}
	public String getRefenciasPersonales() {
		return refenciasPersonales;
	}
	public void setRefenciasPersonales(String refenciasPersonales) {
		this.refenciasPersonales = refenciasPersonales;
	}
	public String getReferenciasLaborales() {
		return referenciasLaborales;
	}
	public void setReferenciasLaborales(String referenciasLaborales) {
		this.referenciasLaborales = referenciasLaborales;
	}
	public String getReferenciaasLabAval() {
		return referenciaasLabAval;
	}
	public void setReferenciaasLabAval(String referenciaasLabAval) {
		this.referenciaasLabAval = referenciaasLabAval;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public List<CatStatusOperacion> getEstatusList() {
		if (estatusList == null){
			estatusList = new ArrayList<CatStatusOperacion>();
		}
		return estatusList;
	}
	public void setEstatusList(List<CatStatusOperacion> estatusList) {
		this.estatusList = estatusList;
	}
	public CatStatusOperacion getCatStatusOperacion() {
		if (catStatusOperacion == null){
			catStatusOperacion = new CatStatusOperacion();
		}
		return catStatusOperacion;
	}
	public void setCatStatusOperacion(CatStatusOperacion catStatusOperacion) {
		this.catStatusOperacion = catStatusOperacion;
	}
	public Double getImporteIngresadas() {
		return importeIngresadas;
	}
	public void setImporteIngresadas(Double importeIngresadas) {
		this.importeIngresadas = importeIngresadas;
	}
	public Double getImporteRechazadas() {
		return importeRechazadas;
	}
	public void setImporteRechazadas(Double importeRechazadas) {
		this.importeRechazadas = importeRechazadas;
	}
	public Double getImporteActivas() {
		return importeActivas;
	}
	public void setImporteActivas(Double importeActivas) {
		this.importeActivas = importeActivas;
	}
	public Double getImporteJuridico() {
		return importeJuridico;
	}
	public void setImporteJuridico(Double importeJuridico) {
		this.importeJuridico = importeJuridico;
	}
	public Double getImporteImpagadas() {
		return importeImpagadas;
	}
	public void setImporteImpagadas(Double importeImpagadas) {
		this.importeImpagadas = importeImpagadas;
	}
	public Integer getTotalIngresadas() {
		return totalIngresadas;
	}
	public void setTotalIngresadas(Integer totalIngresadas) {
		this.totalIngresadas = totalIngresadas;
	}
	public Integer getTotalRechazadas() {
		return totalRechazadas;
	}
	public void setTotalRechazadas(Integer totalRechazadas) {
		this.totalRechazadas = totalRechazadas;
	}
	public Integer getTotalActivas() {
		return totalActivas;
	}
	public void setTotalActivas(Integer totalActivas) {
		this.totalActivas = totalActivas;
	}
	public Integer getTotalJuridico() {
		return totalJuridico;
	}
	public void setTotalJuridico(Integer totalJuridico) {
		this.totalJuridico = totalJuridico;
	}
	public Integer getTotalImpagadas() {
		return totalImpagadas;
	}
	public void setTotalImpagadas(Integer totalImpagadas) {
		this.totalImpagadas = totalImpagadas;
	}
	public Double getPorcentajeEnganche(){
		double indice = 0.0;
		if (getDatosUnidad() != null && getDatosUnidad().getCotizacion() != null){
			if (getDatosUnidad().getCotizacion().getValorVehiculo() != null && getDatosUnidad().getCotizacion().getEnganche() != null){
				indice = (getDatosUnidad().getCotizacion().getEnganche() * 100) / getDatosUnidad().getCotizacion().getValorVehiculo(); 
			}
		}
		return indice;
	}
	public DatosUnidadBean getDatosUnidad() {
		if (datosUnidad == null){
			datosUnidad = new DatosUnidadBean();
		}
		return datosUnidad;
	}
	public void setDatosUnidad(DatosUnidadBean datosUnidad) {
		this.datosUnidad = datosUnidad;
	}
	public TipoPersona getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(TipoPersona tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public CatUsuarios getCatUsuario() {
		if (catUsuario == null){
			catUsuario = new CatUsuarios();
		}
		return catUsuario;
	}
	public void setCatUsuario(CatUsuarios catUsuario) {
		this.catUsuario = catUsuario;
	}
	public List<ClaveDescripcion> getCausaEstatusList() {
		if (causaEstatusList == null){
			causaEstatusList = new  ArrayList<ClaveDescripcion>();
		}
		return causaEstatusList;
	}
	public void setCausaEstatusList(List<ClaveDescripcion> causaEstatusList) {
		this.causaEstatusList = causaEstatusList;
	}
	public int[] getCausaEstatusCanceladosRechazos() {
		return causaEstatusCanceladosRechazos;
	}
	public void setCausaEstatusCanceladosRechazos(
			int[] causaEstatusCanceladosRechazos) {
		this.causaEstatusCanceladosRechazos = causaEstatusCanceladosRechazos;
	}
	//	public ClaveDescripcion getCausaEstatus() {
//		if (causaEstatus == null){
//			causaEstatus = new ClaveDescripcion();
//		}
//		return causaEstatus;
//	}
//	public void setCausaEstatus(ClaveDescripcion causaEstatus) {
//		this.causaEstatus = causaEstatus;
//	}
	public ProspectoOperaciones getProspectoOperaciones() {
		if (prospectoOperaciones == null){
			prospectoOperaciones = new ProspectoOperaciones(); 
		}
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public Long getIdProsOper() {
		return this.getSolicitud().getIdProsOper();
				//idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Double getIndiceImpagadas() {
		return indiceImpagadas;
	}
	public void setIndiceImpagadas(Double indiceImpagadas) {
		this.indiceImpagadas = indiceImpagadas;
	}
	public Double getIndiceJuricico() {
		return indiceJuricico;
	}
	public void setIndiceJuricico(Double indiceJuricico) {
		this.indiceJuricico = indiceJuricico;
	}
	public String getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}
	public String getMensajeExito() {
		return mensajeExito;
	}
	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}
	public String getHayExcepcion() {
		return hayExcepcion;
	}
	public void setHayExcepcion(String hayExcepcion) {
		this.hayExcepcion = hayExcepcion;
	}
	public List<FmatftCatMotivoExcepcion> getExcepcionList() {
		if (excepcionList == null){
			excepcionList = new  ArrayList<FmatftCatMotivoExcepcion>();
		}
		return excepcionList;
	}
	public void setExcepcionList(List<FmatftCatMotivoExcepcion> excepcionList) {
		this.excepcionList = excepcionList;
	}
	public FmatftCatMotivoExcepcion getCatMotivoExcepcion() {
		if (catMotivoExcepcion == null){
			catMotivoExcepcion = new FmatftCatMotivoExcepcion();
		}
		return catMotivoExcepcion;
	}
	public void setCatMotivoExcepcion(FmatftCatMotivoExcepcion catMotivoExcepcion) {
		this.catMotivoExcepcion = catMotivoExcepcion;
	}
	public List<FmatftCatPerfilExcepcion> getPerfilExcepcionList() {
		if (perfilExcepcionList == null){
			perfilExcepcionList = new  ArrayList<FmatftCatPerfilExcepcion>();
		}
		return perfilExcepcionList;
	}
	public void setPerfilExcepcionList(
			List<FmatftCatPerfilExcepcion> perfilExcepcionList) {
		this.perfilExcepcionList = perfilExcepcionList;
	}
	public FmatftCatPerfilExcepcion getCatPerfilExcepcion() {
		if (catPerfilExcepcion == null){
			catPerfilExcepcion = new FmatftCatPerfilExcepcion();
		}
		return catPerfilExcepcion;
	}
	public void setCatPerfilExcepcion(FmatftCatPerfilExcepcion catPerfilExcepcion) {
		this.catPerfilExcepcion = catPerfilExcepcion;
	}
	public String getMotivosSeleccionados() {
		if(motivosSeleccionados==null)
			motivosSeleccionados = "";
		return motivosSeleccionados;
	}
	public void setMotivosSeleccionados(String motivosSeleccionados) {
		this.motivosSeleccionados = motivosSeleccionados;
	}
	public Double getValorCapacidadPago() {
		if(valorCapacidadPago==null) {
			valorCapacidadPago = 0.0;
		}
		return valorCapacidadPago;
	}
	public void setValorCapacidadPago(Double valorCapacidadPago) {
		this.valorCapacidadPago = valorCapacidadPago;
	}
	public String getAttrColorCP() {
		return attrColorCP;
	}
	public void setAttrColorCP(String attrColorCP) {
		this.attrColorCP = attrColorCP;
	}
	
	
}
