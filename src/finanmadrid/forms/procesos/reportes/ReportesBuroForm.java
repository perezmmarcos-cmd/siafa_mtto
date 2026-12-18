package finanmadrid.forms.procesos.reportes;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

@SuppressWarnings("serial")
public class ReportesBuroForm extends ReportesSiafaForm {

	private Integer tpersona;
	private String txtFechaReporte;
	private Date fechaIni;
	private Date fechaFin;
	private String cboTipoPersona;
	private Long cboCartera;
	private Long cboTipoArchivo;
	private String tipoReporte;
	private Long cboPeriodo;

	private List<NombreValor> lstTipoPersona = new ArrayList<NombreValor>();
	private List<ClaveDescripcion> lstCartera = new ArrayList<ClaveDescripcion>();
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
	

	public Integer getTpersona() {
		return tpersona;
	}

	public void setTpersona(Integer tpersona) {
		this.tpersona = tpersona;
	}

	public String getTxtFechaReporte() {
		return txtFechaReporte;
	}

	public void setTxtFechaReporte(String txtFechaReporte) {
		this.txtFechaReporte = txtFechaReporte;
	}

	public Date getFechaIni() {
		return fechaIni;
	}

	public void setFechaIni(Date fechaIni) {
		this.fechaIni = fechaIni;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getCboTipoPersona() {
		return cboTipoPersona;
	}

	public void setCboTipoPersona(String cboTipoPersona) {
		this.cboTipoPersona = cboTipoPersona;
	}

	public List<NombreValor> getLstTipoPersona() {
		return lstTipoPersona;
	}

	public void setLstTipoPersona(List<NombreValor> lstTipoPersona) {
		this.lstTipoPersona = lstTipoPersona;
	}

	public Long getCboCartera() {
		return cboCartera;
	}

	public void setCboCartera(Long cboCartera) {
		this.cboCartera = cboCartera;
	}

	public List<ClaveDescripcion> getLstCartera() {
		return lstCartera;
	}

	public void setLstCartera(List<ClaveDescripcion> lstCartera) {
		this.lstCartera = lstCartera;
	}

	public Long getCboTipoArchivo() {
		return cboTipoArchivo;
	}

	public void setCboTipoArchivo(Long cboTipoArchivo) {
		this.cboTipoArchivo = cboTipoArchivo;
	}
	
	public String getTipoReporte() {
		return tipoReporte;
	}

	public void setTipoReporte(String tipoReporte) {
		this.tipoReporte = tipoReporte;
	}
	
	public Long getCboPeriodo() {
		return cboPeriodo;
	}

	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

}
