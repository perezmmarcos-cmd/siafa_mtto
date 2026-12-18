package finanmadrid.forms.consulta;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;

public class TablaAmortizacionForm extends BaseForm implements ValueObject {
	private static final long serialVersionUID = 1L;
	private String txtContrato;
	private String txtReferencia;
	private String txtNombreCliente;
	private List<SqlAmortizaciones> lstTablaAmortiza;
	private String txtEtiqueta;
	private Double dblAmortizacion;
	private Double dblInteres;
	private Double dblIva;
	private Double dblMensualidad;
	private Double dblMoratorios;
	private String idProsOper;
	private String idOper;
	private String fechaFirma;
	private String tipoContratoComisionInteres;
	private String mensajeTiempoCarencia;
	
	
	
	public String getMensajeTiempoCarencia() {
		return mensajeTiempoCarencia;
	}
	public void setMensajeTiempoCarencia(String mensajeTiempoCarencia) {
		this.mensajeTiempoCarencia = mensajeTiempoCarencia;
	}
	public String getTipoContratoComisionInteres() {
		return tipoContratoComisionInteres;
	}
	public void setTipoContratoComisionInteres(String tipoContratoComisionInteres) {
		this.tipoContratoComisionInteres = tipoContratoComisionInteres;
	}
	public String getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public List<SqlAmortizaciones> getLstTablaAmortiza() {
		return lstTablaAmortiza;
	}
	public void setLstTablaAmortiza(List<SqlAmortizaciones> lstTablaAmortiza) {
		this.lstTablaAmortiza = lstTablaAmortiza;
	}
	
	public String getTxtNombreCliente() {
		return txtNombreCliente;
	}
	public void setTxtNombreCliente(String txtNombreCliente) {
		this.txtNombreCliente = txtNombreCliente;
	}
	public String getTxtContrato() {
	return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public Double getDblAmortizacion() {
		return dblAmortizacion;
	}
	public void setDblAmortizacion(Double dblAmortizacion) {
		this.dblAmortizacion = dblAmortizacion;
	}
	public String getTxtEtiqueta() {
		return txtEtiqueta;
	}
	public void setTxtEtiqueta(String txtEtiqueta) {
		this.txtEtiqueta = txtEtiqueta;
	}
	public Double getDblInteres() {
		return dblInteres;
	}
	public void setDblInteres(Double dblInteres) {
		this.dblInteres = dblInteres;
	}
	public Double getDblIva() {
		return dblIva;
	}
	public void setDblIva(Double dblIva) {
		this.dblIva = dblIva;
	}
	public Double getDblMensualidad() {
		return dblMensualidad;
	}
	public void setDblMensualidad(Double dblMensualidad) {
		this.dblMensualidad = dblMensualidad;
	}
	public String getTxtReferencia() {
		return txtReferencia;
	}
	public void setTxtReferencia(String txtReferencia) {
		this.txtReferencia = txtReferencia;
	}
	public Double getDblMoratorios() {
		return dblMoratorios;
	}
	public void setDblMoratorios(Double dblMoratorios) {
		this.dblMoratorios = dblMoratorios;
	}
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
	
	
}


