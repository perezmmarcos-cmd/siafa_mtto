package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.ConsultaBuroBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.SqlReporteBuroAutorizaciones;

/**
 * 
 * @author flagunas
 *
 */
public class ReporteConsultaBuroForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;

	private String fechaInicial;
	private String fechaFinal;
	private List<ConsultaBuroBean> solicitudesList;
	private SolicitudBean solicitudBean;
	private List<SqlReporteBuroAutorizaciones> vwBuroCliente;
	private int maxRows;
	

	public void reset(){
		fechaInicial = null;
		fechaFinal = null;
		solicitudesList = null;
		getSolicitudBean().reset();
	}
	
	public String getFechaInicial() {
		return fechaInicial;
	}
	public void setFechaInicial(String fecha) {
		this.fechaInicial = fecha;
	}
	
	public String getFechaFinal() {
		return fechaFinal;
	}
	public void setFechaFinal(String fecha) {
		this.fechaFinal = fecha;
	}
	
	public List<ConsultaBuroBean> getSolicitudesList() {
		if (solicitudesList == null){
			solicitudesList = new ArrayList<ConsultaBuroBean>();
		}
		return solicitudesList;
	}
	public void setSolicitudesList(List<ConsultaBuroBean> lista) {
		this.solicitudesList = lista;
	}
	
	public SolicitudBean getSolicitudBean() {
		if (solicitudBean == null){
			solicitudBean = new SolicitudBean();
		}
		return solicitudBean;
	}
	public void setSolicitudBean(SolicitudBean solicitud) {
		this.solicitudBean = solicitud;
	}

	public List<SqlReporteBuroAutorizaciones> getVwBuroCliente() {
		if (vwBuroCliente == null){
			vwBuroCliente = new ArrayList<SqlReporteBuroAutorizaciones>();
		}
		return vwBuroCliente;
	}

	public void setVwBuroCliente(List<SqlReporteBuroAutorizaciones> vwBuroCliente) {
		this.vwBuroCliente = vwBuroCliente;
	}
	
	public int getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(int maxRows) {
		this.maxRows = maxRows;
	}

}
