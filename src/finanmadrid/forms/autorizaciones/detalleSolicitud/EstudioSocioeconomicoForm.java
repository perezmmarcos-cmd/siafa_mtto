package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTEstudioSocioeconomico;

public class EstudioSocioeconomicoForm extends BaseForm {

	private Long idProsOper;
	private Long comboClasificacionEstudio;
	
	//private Long comboTipoEstudio;
	//private String cargoAlProspecto;
	private String nombreCliente;
	
	private List<ClaveDescripcion> listaClasificacion;
	
	//private List<ClaveDescripcion> listaTipo;
	//private List<ClaveDescripcion> listaCargoAlProspecto;
	
	private List<FmatfTEstudioSocioeconomico> listaEstudioSocioeconomico;
	private String mensajeEstudio;
	

    private Long comboCasaOpcion;
    private Long comboCasaFinanmadrid;
    private Long comboCasaProspecto;
    private Long comboEmpleoOpcion;
    private Long comboEmpleoFinanmadrid;
    private Long comboEmpleoProspecto;
	private String observacionesAnalisis;
	



	public EstudioSocioeconomicoForm() {
		super();
	}
	
	public List<FmatfTEstudioSocioeconomico> getListaEstudioSocioeconomico() {
		if(listaEstudioSocioeconomico == null){
			listaEstudioSocioeconomico = new ArrayList<FmatfTEstudioSocioeconomico>();
		}
		return listaEstudioSocioeconomico;
	}

	public void setListaEstudioSocioeconomico(
			List<FmatfTEstudioSocioeconomico> listaEstudioSocioeconomico) {
		this.listaEstudioSocioeconomico = listaEstudioSocioeconomico;
	}

	public String getMensajeEstudio() {
		return mensajeEstudio;
	}

	public void setMensajeEstudio(String mensajeEstudio) {
		this.mensajeEstudio = mensajeEstudio;
	}

	public List<ClaveDescripcion> getListaClasificacion() {
		if(listaClasificacion==null){
			listaClasificacion = new ArrayList<ClaveDescripcion>();
		}
		return listaClasificacion;
	}
	public void setListaClasificacion(List<ClaveDescripcion> listaClasificacion) {
		this.listaClasificacion = listaClasificacion;
	}


	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getComboClasificacionEstudio() {
		return comboClasificacionEstudio;
	}
	public void setComboClasificacionEstudio(Long comboClasificacionEstudio) {
		this.comboClasificacionEstudio = comboClasificacionEstudio;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public Long getComboCasaOpcion() {
		return comboCasaOpcion;
	}

	public void setComboCasaOpcion(Long comboCasaOpcion) {
		this.comboCasaOpcion = comboCasaOpcion;
	}

	public Long getComboCasaFinanmadrid() {
		return comboCasaFinanmadrid;
	}

	public void setComboCasaFinanmadrid(Long comboCasaFinanmadrid) {
		this.comboCasaFinanmadrid = comboCasaFinanmadrid;
	}

	public Long getComboCasaProspecto() {
		return comboCasaProspecto;
	}

	public void setComboCasaProspecto(Long comboCasaProspecto) {
		this.comboCasaProspecto = comboCasaProspecto;
	}

	public Long getComboEmpleoOpcion() {
		return comboEmpleoOpcion;
	}

	public void setComboEmpleoOpcion(Long comboEmpleoOpcion) {
		this.comboEmpleoOpcion = comboEmpleoOpcion;
	}

	public Long getComboEmpleoFinanmadrid() {
		return comboEmpleoFinanmadrid;
	}

	public void setComboEmpleoFinanmadrid(Long comboEmpleoFinanmadrid) {
		this.comboEmpleoFinanmadrid = comboEmpleoFinanmadrid;
	}

	public Long getComboEmpleoProspecto() {
		return comboEmpleoProspecto;
	}

	public void setComboEmpleoProspecto(Long comboEmpleoProspecto) {
		this.comboEmpleoProspecto = comboEmpleoProspecto;
	}

	public String getObservacionesAnalisis() {
		return observacionesAnalisis;
	}

	public void setObservacionesAnalisis(String observacionesAnalisis) {
		this.observacionesAnalisis = observacionesAnalisis;
	}
	
	
}
