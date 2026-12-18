package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;

/**
 * 
 * @author AMARROQUIN
 * @since 20170912
 * 
 */
@SuppressWarnings("serial")
public class TarifaEdicionForm extends TarifaForm {

	{
		setCveSubPantalla(PantallasReportes.SUBMENU_TARIFAS.getClave());
		setCvePantallaActiva(PantallasReportes.TARIFA_EDICION.getClave());
		setAction("/catalogos/tarifaEdicion");
	}

	private String txtFechaIni;
	private String txtFechaFin;
	private String txtFechaIniTmp;
	private String txtFechaFinTmp;

	private Long idTipoPersonaTarifa;
	private Long idVariante;
	private Long idTipoAutoTarifa;
	private Long idClienteEmpleado;
	
	private Long cveUsoVehiculo;
	private Long cveRamo;

	private List<ClaveDescripcion> lstTasas = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoPersona = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoPlan = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoAuto = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstAnios = new ArrayList<ClaveDescripcion>();
	
	private List<ClaveDescripcion> lstUso = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstRamo = new ArrayList<ClaveDescripcion>();

	private List<ClaveDescripcion> lstPlazoCarencia = new ArrayList<ClaveDescripcion>();
	private Long comboPlazoCarencia;
	private List<ClaveDescripcion> lstTipoPoliza = new ArrayList<ClaveDescripcion>();
	private Long[] comboTipoPoliza;
	
	private String descripcionPolizasTarifas; 
	private String apagarAnualNivelado;
	
	
	public String getApagarAnualNivelado() {
		return apagarAnualNivelado;
	}

	public void setApagarAnualNivelado(String apagarAnualNivelado) {
		this.apagarAnualNivelado = apagarAnualNivelado;
	}

	public String getDescripcionPolizasTarifas() {
		return descripcionPolizasTarifas;
	}

	public void setDescripcionPolizasTarifas(String descripcionPolizasTarifas) {
		this.descripcionPolizasTarifas = descripcionPolizasTarifas;
	}

	public Long[] getComboTipoPoliza() {
		return comboTipoPoliza;
	}

	public void setComboTipoPoliza(Long[] comboTipoPoliza) {
		this.comboTipoPoliza = comboTipoPoliza;
	}

	public List<ClaveDescripcion> getLstTipoPoliza() {
		return lstTipoPoliza;
	}

	public void setLstTipoPoliza(List<ClaveDescripcion> lstTipoPoliza) {
		this.lstTipoPoliza = lstTipoPoliza;
	}

	public Long getComboPlazoCarencia() {
		return comboPlazoCarencia;
	}




	public void setComboPlazoCarencia(Long comboPlazoCarencia) {
		this.comboPlazoCarencia = comboPlazoCarencia;
	}




	public List<ClaveDescripcion> getLstPlazoCarencia() {
		if(lstPlazoCarencia==null){
			lstPlazoCarencia = new ArrayList<ClaveDescripcion>();	
		}
		return lstPlazoCarencia;
	}




	public void setLstPlazoCarencia(List<ClaveDescripcion> lstPlazoCarencia) {
		this.lstPlazoCarencia = lstPlazoCarencia;
	}
	
	public String getTxtFechaIni() {
		return txtFechaIni;
	}

	public void setTxtFechaIni(String txtFechaIni) {
		this.txtFechaIni = txtFechaIni;
	}

	public String getTxtFechaFin() {
		return txtFechaFin;
	}

	public void setTxtFechaFin(String txtFechaFin) {
		this.txtFechaFin = txtFechaFin;
	}

	public String getTxtFechaIniTmp() {
		return txtFechaIniTmp;
	}

	public void setTxtFechaIniTmp(String txtFechaIniTmp) {
		this.txtFechaIniTmp = txtFechaIniTmp;
	}

	public String getTxtFechaFinTmp() {
		return txtFechaFinTmp;
	}

	public void setTxtFechaFinTmp(String txtFechaFinTmp) {
		this.txtFechaFinTmp = txtFechaFinTmp;
	}


	public Long getIdTipoPersonaTarifa() {
		return idTipoPersonaTarifa;
	}

	public void setIdTipoPersonaTarifa(Long idTipoPersonaTarifa) {
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
	}

	public Long getIdVariante() {
		return idVariante;
	}

	public void setIdVariante(Long idVariante) {
		this.idVariante = idVariante;
	}

	public Long getIdTipoAutoTarifa() {
		return idTipoAutoTarifa;
	}

	public void setIdTipoAutoTarifa(Long idTipoAutoTarifa) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
	}

	public Long getIdClienteEmpleado() {
		return idClienteEmpleado;
	}

	public void setIdClienteEmpleado(Long idClienteEmpleado) {
		this.idClienteEmpleado = idClienteEmpleado;
	}

	public List<ClaveDescripcion> getLstTasas() {
		return lstTasas;
	}

	public void setLstTasas(List<ClaveDescripcion> lstTasas) {
		this.lstTasas = lstTasas;
	}

	public List<ClaveDescripcion> getLstTipoPersona() {
		return lstTipoPersona;
	}

	public void setLstTipoPersona(List<ClaveDescripcion> lstTipoPersona) {
		this.lstTipoPersona = lstTipoPersona;
	}

	public List<ClaveDescripcion> getLstTipoPlan() {
		return lstTipoPlan;
	}

	public void setLstTipoPlan(List<ClaveDescripcion> lstTipoPlan) {
		this.lstTipoPlan = lstTipoPlan;
	}

	public List<ClaveDescripcion> getLstTipoAuto() {
		return lstTipoAuto;
	}

	public void setLstTipoAuto(List<ClaveDescripcion> lstTipoAuto) {
		this.lstTipoAuto = lstTipoAuto;
	}

	public List<ClaveDescripcion> getLstAnios() {
		return lstAnios;
	}

	public void setLstAnios(List<ClaveDescripcion> lstAnios) {
		this.lstAnios = lstAnios;
	}

	public List<ClaveDescripcion> getLstUso() {
		return lstUso;
	}

	public void setLstUso(List<ClaveDescripcion> lstUso) {
		this.lstUso = lstUso;
	}

	public List<ClaveDescripcion> getLstRamo() {
		return lstRamo;
	}

	public void setLstRamo(List<ClaveDescripcion> lstRamo) {
		this.lstRamo = lstRamo;
	}

	public Long getCveUsoVehiculo() {
		return cveUsoVehiculo;
	}

	public void setCveUsoVehiculo(Long cveUsoVehiculo) {
		this.cveUsoVehiculo = cveUsoVehiculo;
	}

	public Long getCveRamo() {
		return cveRamo;
	}

	public void setCveRamo(Long cveRamo) {
		this.cveRamo = cveRamo;
	}

}
