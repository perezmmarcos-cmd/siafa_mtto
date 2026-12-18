package finanmadrid.forms.reportes.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatRelacionesComerciales;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;

/**
 * @author MCHAVEZ
 * @since 19/07/2017
 */

public class RptScreeningForm  extends ReportesSiafaForm {

	private static final long serialVersionUID = -6499165953935461188L;
	
    private String txtFechaIni;
    private String txtFechaEnd;
	private Long idEstatus;
	private Long tipoRelacion;
	private List<SqlReporteScreening> lstScreening = new ArrayList<SqlReporteScreening>();
	private List<CatStatusOperacion> lstEstatus = new ArrayList<CatStatusOperacion>();
	private List<CatRelacionesComerciales> lstRelacion = new ArrayList<CatRelacionesComerciales>();
	private String mensajeError;
	public String getTxtFechaIni() {
		return txtFechaIni;
	}
	public void setTxtFechaIni(String txtFechaIni) {
		this.txtFechaIni = txtFechaIni;
	}
	public String getTxtFechaEnd() {
		return txtFechaEnd;
	}
	public void setTxtFechaEnd(String txtFechaEnd) {
		this.txtFechaEnd = txtFechaEnd;
	}
	public Long getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(Long idEstatus) {
		this.idEstatus = idEstatus;
	}
	public Long getTipoRelacion() {
		return tipoRelacion;
	}
	public void setTipoRelacion(Long tipoRelacion) {
		this.tipoRelacion = tipoRelacion;
	}
	public List<SqlReporteScreening> getLstScreening() {
		return lstScreening;
	}
	public void setLstScreening(List<SqlReporteScreening> lstScreening) {
		this.lstScreening = lstScreening;
	}
	public String getMensajeError() {
		return mensajeError;
	}
	public void setMensajeError(String mensajeError) {
		this.mensajeError = mensajeError;
	}
	public List<CatStatusOperacion> getLstEstatus() {
		return lstEstatus;
	}
	public void setLstEstatus(List<CatStatusOperacion> lstEstatus) {
		this.lstEstatus = lstEstatus;
	}
	public List<CatRelacionesComerciales> getLstRelacion() {
		return lstRelacion;
	}
	public void setLstRelacion(List<CatRelacionesComerciales> lstRelacion) {
		this.lstRelacion = lstRelacion;
	}

}

