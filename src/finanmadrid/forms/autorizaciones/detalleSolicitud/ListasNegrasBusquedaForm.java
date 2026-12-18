package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatFtListasNegras;
import finanmadrid.persistencia.pojo.SqlConsultaListasNegras;

public class ListasNegrasBusquedaForm extends BaseForm {

	private Long   idProsOper;
	private String nombreCliente;
	private String mensaje;
	private String mensajeDetermina;
	private List<SqlConsultaListasNegras> listasNegrasCoincidencias;
	private Long comboPresuntamente;
	private List<ClaveDescripcion> listaPresuntamente;
	private String institucionBancaria;
	private String identificacion;
	private String comprobanteIngresos;
	private String comprobanteDomicilio;
	private String estudioVisita;
	private String comentariosRelevantes;
	private Long   comboRol;
	private List<FmatFtListasNegras> listasNegrasEdicion; 
	private String mensajeListasNegras;
	private Long idListasNegras;
	
	public ListasNegrasBusquedaForm() {
		super();
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public List<ClaveDescripcion> getListaPresuntamente() {
		if(listaPresuntamente ==null) {
			listaPresuntamente = new ArrayList<ClaveDescripcion>();
		}
		return listaPresuntamente;
	}

	public void setListaPresuntamente(List<ClaveDescripcion> listaPresuntamente) {
		this.listaPresuntamente = listaPresuntamente;
	}

	public Long getComboPresuntamente() {
		return comboPresuntamente;
	}

	public void setComboPresuntamente(Long comboPresuntamente) {
		this.comboPresuntamente = comboPresuntamente;
	}

	public String getInstitucionBancaria() {
		return institucionBancaria;
	}

	public void setInstitucionBancaria(String institucionBancaria) {
		this.institucionBancaria = institucionBancaria;
	}

	public String getIdentificacion() {
		return identificacion;
	}

	public void setIdentificacion(String identificacion) {
		this.identificacion = identificacion;
	}

	public String getComprobanteIngresos() {
		return comprobanteIngresos;
	}

	public void setComprobanteIngresos(String comprobanteIngresos) {
		this.comprobanteIngresos = comprobanteIngresos;
	}

	public String getComprobanteDomicilio() {
		return comprobanteDomicilio;
	}

	public void setComprobanteDomicilio(String comprobanteDomicilio) {
		this.comprobanteDomicilio = comprobanteDomicilio;
	}

	public String getEstudioVisita() {
		return estudioVisita;
	}

	public void setEstudioVisita(String estudioVisita) {
		this.estudioVisita = estudioVisita;
	}

	public String getComentariosRelevantes() {
		return comentariosRelevantes;
	}

	public void setComentariosRelevantes(String comentariosRelevantes) {
		this.comentariosRelevantes = comentariosRelevantes;
	}

	public Long getComboRol() {
		return comboRol;
	}

	public void setComboRol(Long comboRol) {
		this.comboRol = comboRol;
	}

	public List<SqlConsultaListasNegras> getListasNegrasCoincidencias() {
		if(listasNegrasCoincidencias ==null) {
			listasNegrasCoincidencias = new ArrayList<SqlConsultaListasNegras>();
		}
		return listasNegrasCoincidencias;		
	}

	public void setListasNegrasCoincidencias(List<SqlConsultaListasNegras> listasNegrasCoincidencias) {
		this.listasNegrasCoincidencias = listasNegrasCoincidencias;
	}

	public List<FmatFtListasNegras> getListasNegrasEdicion() {
		if(listasNegrasEdicion ==null) {
			listasNegrasEdicion = new ArrayList<FmatFtListasNegras>();
		}
		return listasNegrasEdicion;	
	}

	public void setListasNegrasEdicion(List<FmatFtListasNegras> listasNegrasEdicion) {
		this.listasNegrasEdicion = listasNegrasEdicion;
	}

	public String getMensajeDetermina() {
		return mensajeDetermina;
	}

	public void setMensajeDetermina(String mensajeDetermina) {
		this.mensajeDetermina = mensajeDetermina;
	}

	public String getMensajeListasNegras() {
		return mensajeListasNegras;
	}

	public void setMensajeListasNegras(String mensajeListasNegras) {
		this.mensajeListasNegras = mensajeListasNegras;
	}

	public Long getIdListasNegras() {
		return idListasNegras;
	}

	public void setIdListasNegras(Long idListasNegras) {
		this.idListasNegras = idListasNegras;
	}
	
	
		
}
