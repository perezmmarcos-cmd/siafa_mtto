package finanmadrid.forms.reportes.comerciales
;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class RptPagoComisionesForm extends ReportesSiafaForm {
	
	private Long tipoReporte; 
	
	private Long propietario;
	private String txtContrato;
	private Long consumoComercialCombo;
	
	private Long cboPeriodo;
	private String txtFechaInicio;
	private String txtFechaFin;
	
	private List<ClaveDescripcion> lstPeriodos = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstCartera = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> consmoComercialList = new ArrayList<ClaveDescripcion>();;
	private List<ClaveDescripcion> lstPropietarios = new ArrayList<ClaveDescripcion>(); 
	{
		setNombreSubPantalla("Pago Comisiones");
	}
	
	public Long getTipoReporte() {
		return tipoReporte;
	}
	public void setTipoReporte(Long tipoReporte) {
		this.tipoReporte = tipoReporte;
	}
	public Long getPropietario() {
		return propietario;
	}
	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public Long getCboPeriodo() {
		return cboPeriodo;
	}
	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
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
	public List<ClaveDescripcion> getLstPeriodos() {
		return lstPeriodos;
	}
	public void setLstPeriodos(List<ClaveDescripcion> lstPeriodos) {
		this.lstPeriodos = lstPeriodos;
	}
	public List<ClaveDescripcion> getLstCartera() {
		return lstCartera;
	}
	public void setLstCartera(List<ClaveDescripcion> lstCartera) {
		this.lstCartera = lstCartera;
	}
	public List<ClaveDescripcion> getLstPropietarios() {
		return lstPropietarios;
	}
	public void setLstPropietarios(List<ClaveDescripcion> lstPropietarios) {
		this.lstPropietarios = lstPropietarios;
	}
	public Long getConsumoComercialCombo() {
		return consumoComercialCombo;
	}
	public void setConsumoComercialCombo(Long consumoComercialCombo) {
		this.consumoComercialCombo = consumoComercialCombo;
	}
	public List<ClaveDescripcion> getConsmoComercialList() {
		return consmoComercialList;
	}
	public void setConsmoComercialList(List<ClaveDescripcion> consmoComercialList) {
		this.consmoComercialList = consmoComercialList;
	}

}
