package finanmadrid.forms.comision;

import java.util.Date;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlReportePagoComisionistas;

@SuppressWarnings("serial")
public class ReportePagoComisionistaForm extends BaseForm{
	
	private String fechaInicio;
	private String fechaFin;
	private List<?> lstHoraIni;
	private List<?> lstMinIni;
	private List<?> lstHoraFin;
	private List<?> lstMinFin;
	private String cboHoraIni;
	private String cboMinIni;
	private String cboHoraFin;
	private String cboMinFin;
	private String nombreComi;
	private String paternoComisionista;
	private String maternoComisionista;
	private String rfcComisionista;
	private Date fechaI;
	private Date fechaF;
	private List<SqlReportePagoComisionistas> lista;
	private String pagoComisionistasID;

	public String getPagoComisionistasID() {
		return pagoComisionistasID;
	}
	public void setPagoComisionistasID(String pagoComisionistasID) {
		this.pagoComisionistasID = pagoComisionistasID;
	}
	public List<SqlReportePagoComisionistas> getLista() {
		return lista;
	}
	public void setLista(List<SqlReportePagoComisionistas> lista) {
		this.lista = lista;
	}
	public String getNombreComi() {
		return nombreComi;
	}
	public void setNombreComi(String nombreComi) {
		this.nombreComi = nombreComi;
	}
	public String getPaternoComisionista() {
		return paternoComisionista;
	}
	public void setPaternoComisionista(String paternoComisionista) {
		this.paternoComisionista = paternoComisionista;
	}
	public String getMaternoComisionista() {
		return maternoComisionista;
	}
	public void setMaternoComisionista(String maternoComisionista) {
		this.maternoComisionista = maternoComisionista;
	}
	public List<?> getLstHoraIni() {
		return lstHoraIni;
	}
	public void setLstHoraIni(List<?> lstHoraIni) {
		this.lstHoraIni = lstHoraIni;
	}
	public List<?> getLstMinIni() {
		return lstMinIni;
	}
	public void setLstMinIni(List<?> lstMinIni) {
		this.lstMinIni = lstMinIni;
	}
	public List<?> getLstHoraFin() {
		return lstHoraFin;
	}
	public void setLstHoraFin(List<?> lstHoraFin) {
		this.lstHoraFin = lstHoraFin;
	}
	public List<?> getLstMinFin() {
		return lstMinFin;
	}
	public void setLstMinFin(List<?> lstMinFin) {
		this.lstMinFin = lstMinFin;
	}
	public String getCboHoraIni() {
		return cboHoraIni;
	}
	public void setCboHoraIni(String cboHoraIni) {
		this.cboHoraIni = cboHoraIni;
	}
	public String getCboMinIni() {
		return cboMinIni;
	}
	public void setCboMinIni(String cboMinIni) {
		this.cboMinIni = cboMinIni;
	}
	public String getCboHoraFin() {
		return cboHoraFin;
	}
	public void setCboHoraFin(String cboHoraFin) {
		this.cboHoraFin = cboHoraFin;
	}
	public String getCboMinFin() {
		return cboMinFin;
	}
	public void setCboMinFin(String cboMinFin) {
		this.cboMinFin = cboMinFin;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Date getFechaI() {
		return fechaI;
	}

	public void setFechaI(Date fechaI) {
		this.fechaI = fechaI;
	}

	public Date getFechaF() {
		return fechaF;
	}

	public void setFechaF(Date fechaF) {
		this.fechaF = fechaF;
	}
	
	public String getRfcComisionista() {
		return rfcComisionista;
	}
	
	public void setRfcComisionista(String rfcComisionista) {
		this.rfcComisionista = rfcComisionista;
	}
	
	
}
