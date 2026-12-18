package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.SqlConsultaAltoRiesgoPld;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

public class ConsultaAltoRiesgoPldForm extends BaseForm{

private static final long serialVersionUID = 1L;
	
	private String fechaInicial;
	private String fechaFinal;
	private String contrato;
	
	private Long   tipoPersona;
	private Long   idAsignacionSolPres;
	private Long   idDatosPerNivel;
	private Long   cvePerfil;
	private Long   idProsOper;
	
	private Long   estatusId;
	private String paternoCliente;
	private String maternoCliente;
	private String nombreCliente;

	private String paternoPrescriptor;
	private String maternoPrescriptor;
	private String nombrePrescriptor;
	private String rfcPrescriptor;
	private Long   oficinaId;
	
	private String paternoClienteB;
	private String maternoClienteB;
	private String nombreClienteB;
	
	
	private Long idPersona;
	private String rfc;
	private String dictamen;
	private List<NombreValor> lsTpCliente = new ArrayList<NombreValor>();
	
	private List<CatStatusOperacion> estatusList;
	private List<NombreValor> oficinasList;
	private List<CatPerfiles> perfilesList;
	private List<NombreValor> operadoresList;
	private List<SqlConsultaAltoRiesgoPld> listaGrid;
	
	private SqlSolicitantes cliente;
	private SqlSolicitudAsignada solicitud;
	
	private Long comboClasificacion;
	private List<ClaveDescripcion> listaOrganizaComboClasi;

	
	public SqlSolicitantes getCliente() {
		if (cliente == null){
			cliente = new SqlSolicitantes();
		}
		return cliente;
	}

	public void setCliente(SqlSolicitantes cliente) {
		this.cliente = cliente;
	}

	public SqlSolicitudAsignada getSolicitud() {
		if (solicitud == null){
			solicitud = new SqlSolicitudAsignada();
		}
		return solicitud;
	}

	public void setSolicitud(SqlSolicitudAsignada solicitud) {
		this.solicitud = solicitud;
	}

	public List<SqlConsultaAltoRiesgoPld> getListaGrid() {
		return listaGrid;
	}

	public void setListaGrid(List<SqlConsultaAltoRiesgoPld> listaGrid) {
		this.listaGrid = listaGrid;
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

	public List<NombreValor> getOficinasList() {
		if (oficinasList == null){
			oficinasList = new ArrayList<NombreValor>();
		}
		return oficinasList;
	}

	public void setOficinasList(List<NombreValor> oficinasList) {
		this.oficinasList = oficinasList;
	}

	public List<CatPerfiles> getPerfilesList() {
		if (perfilesList == null){
			perfilesList = new ArrayList<CatPerfiles>();
		}

		return perfilesList;
	}

	public void setPerfilesList(List<CatPerfiles> perfilesList) {
		this.perfilesList = perfilesList;
	}

	public List<NombreValor> getOperadoresList() {
		if (operadoresList == null){
			operadoresList = new ArrayList<NombreValor>();
		}
		return operadoresList;
	}

	public void setOperadoresList(List<NombreValor> operadoresList) {
		this.operadoresList = operadoresList;
	}

	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public Long getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public Long getIdAsignacionSolPres() {
		return idAsignacionSolPres;
	}

	public void setIdAsignacionSolPres(Long idAsignacionSolPres) {
		this.idAsignacionSolPres = idAsignacionSolPres;
	}

	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public Long getCvePerfil() {
		return cvePerfil;
	}

	public void setCvePerfil(Long cvePerfil) {
		this.cvePerfil = cvePerfil;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getEstatusId() {
		return estatusId;
	}

	public void setEstatusId(Long estatusId) {
		this.estatusId = estatusId;
	}

	public String getPaternoCliente() {
		return paternoCliente;
	}

	public void setPaternoCliente(String paternoCliente) {
		this.paternoCliente = paternoCliente;
	}

	public String getMaternoCliente() {
		return maternoCliente;
	}

	public void setMaternoCliente(String maternoCliente) {
		this.maternoCliente = maternoCliente;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getPaternoPrescriptor() {
		return paternoPrescriptor;
	}

	public void setPaternoPrescriptor(String paternoPrescriptor) {
		this.paternoPrescriptor = paternoPrescriptor;
	}

	public String getMaternoPrescriptor() {
		return maternoPrescriptor;
	}

	public void setMaternoPrescriptor(String maternoPrescriptor) {
		this.maternoPrescriptor = maternoPrescriptor;
	}

	public String getNombrePrescriptor() {
		return nombrePrescriptor;
	}

	public void setNombrePrescriptor(String nombrePrescriptor) {
		this.nombrePrescriptor = nombrePrescriptor;
	}

	public String getRfcPrescriptor() {
		return rfcPrescriptor;
	}

	public void setRfcPrescriptor(String rfcPrescriptor) {
		this.rfcPrescriptor = rfcPrescriptor;
	}

	public Long getOficinaId() {
		return oficinaId;
	}

	public void setOficinaId(Long oficinaId) {
		this.oficinaId = oficinaId;
	}

	public List<NombreValor> getLsTpCliente() {
		return lsTpCliente;
	}

	public void setLsTpCliente(List<NombreValor> lsTpCliente) {
		this.lsTpCliente = lsTpCliente;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getPaternoClienteB() {
		return paternoClienteB;
	}

	public void setPaternoClienteB(String paternoClienteB) {
		this.paternoClienteB = paternoClienteB;
	}

	public String getMaternoClienteB() {
		return maternoClienteB;
	}

	public void setMaternoClienteB(String maternoClienteB) {
		this.maternoClienteB = maternoClienteB;
	}

	public String getNombreClienteB() {
		return nombreClienteB;
	}

	public void setNombreClienteB(String nombreClienteB) {
		this.nombreClienteB = nombreClienteB;
	}
	
	public Long getComboClasificacion() {
		return comboClasificacion;
	}

	public void setComboClasificacion(Long comboClasificacion) {
		this.comboClasificacion = comboClasificacion;
	}

	public List<ClaveDescripcion> getListaOrganizaComboClasi() {
		return listaOrganizaComboClasi;
	}
	public void setListaOrganizaComboClasi(
			List<ClaveDescripcion> listaOrganizaComboClasi) {
		this.listaOrganizaComboClasi = listaOrganizaComboClasi;
	}

	public String getDictamen() {
		return dictamen;
	}

	public void setDictamen(String dictamen) {
		this.dictamen = dictamen;
	}
	
}
