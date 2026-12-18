package finanmadrid.forms.reportes.auditoria;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.catalogos.SqlGestores;

public class RptAccionistasForm extends ReportesSiafaForm {

	private static final long serialVersionUID = 1L;
	
    private String txtFechaInicio;
    private String txtFechaFin;
    private String cboHoraIni;
    private String cboHoraFin;
    private String cboMinIni;
    private String cboMinFin;
    private List lstMinIni;
    private List lstMinFin;
    private List lstHoraIni;
    private List lstHoraFin;
    private Date fechaIni;
    private Date fechaFin;
    private Long idUsuario;
	private List<SqlGestores> lstGestores = new ArrayList<SqlGestores>();
	private Boolean mostrarModoAuditoria;
	private String contrato;
	private List<Operaciones> listaOperaciones;
	
	{
		setNombreSubPantalla("Accionistas");
	}
	
	public String getTxtFechaInicio() {
		return txtFechaInicio;
	}

	public void setTxtFechaInicio(String txtFechaInicio) {
		this.txtFechaInicio = txtFechaInicio;
	}

	public String getTxtFechaFin() {
		return txtFechaFin;
	}

	public void setTxtFechaFin(String txtFechaFin) {
		this.txtFechaFin = txtFechaFin;
	}

	public String getCboHoraIni() {
		return cboHoraIni;
	}

	public void setCboHoraIni(String cboHoraIni) {
		this.cboHoraIni = cboHoraIni;
	}

	public String getCboHoraFin() {
		return cboHoraFin;
	}

	public void setCboHoraFin(String cboHoraFin) {
		this.cboHoraFin = cboHoraFin;
	}

	public String getCboMinIni() {
		return cboMinIni;
	}

	public void setCboMinIni(String cboMinIni) {
		this.cboMinIni = cboMinIni;
	}

	public String getCboMinFin() {
		return cboMinFin;
	}

	public void setCboMinFin(String cboMinFin) {
		this.cboMinFin = cboMinFin;
	}

	public List getLstMinIni() {
		return lstMinIni;
	}

	public void setLstMinIni(List lstMinIni) {
		this.lstMinIni = lstMinIni;
	}

	public List getLstMinFin() {
		return lstMinFin;
	}

	public void setLstMinFin(List lstMinFin) {
		this.lstMinFin = lstMinFin;
	}

	public List getLstHoraIni() {
		return lstHoraIni;
	}

	public void setLstHoraIni(List lstHoraIni) {
		this.lstHoraIni = lstHoraIni;
	}

	public List getLstHoraFin() {
		return lstHoraFin;
	}

	public void setLstHoraFin(List lstHoraFin) {
		this.lstHoraFin = lstHoraFin;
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

	public List<SqlGestores> getLstGestores() {
		return lstGestores;
	}

	public void setLstGestores(List<SqlGestores> lstGestores) {
		this.lstGestores = lstGestores;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Boolean getMostrarModoAuditoria() {
		return mostrarModoAuditoria;
	}

	public void setMostrarModoAuditoria(Boolean mostrarModoAuditoria) {
		this.mostrarModoAuditoria = mostrarModoAuditoria;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public List<Operaciones> getListaOperaciones() {
		return listaOperaciones;
	}

	public void setListaOperaciones(List<Operaciones> listaOperaciones) {
		this.listaOperaciones = listaOperaciones;
	}
	
}
