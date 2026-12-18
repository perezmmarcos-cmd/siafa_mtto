package finanmadrid.forms.regulatorios.rug;

import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

/**
 * @author MPM
 * @version 1.0 12/02/2014
 *
 */
@SuppressWarnings("serial")
public class RugForm extends BaseForm {

	private int comboTipoTramite;
	private int comboStatusRUG;
	private int comboPropVentaC;
	private int comboLiquAnt;
	private List<ClaveDescripcion> listaTipoTramite;
	private List<ClaveDescripcion> listaPropVentaC;
	private List<ClaveDescripcion> listaLiquidadosAnt;
	private List<ClaveDescripcion> listaEstatusRUG;
	private String txtFecAct;
	private String chkPFisica;
	private String chkPMoral;
	private String nombreArchivo;
	private String fecha_generacion;
	
	private FormFile pathArchInscripciones;
	private FormFile pathArchCancelaciones;
	private String ext;
	private String banError;
	private String path;
	
	private String fechaInicioAct;
	private String fechaFinActivacion;	
	private String chkRepPFisica;
	private String chkRepPMoral;
	private String statusInscripcion;
	private String radtipoCancelacion;
	private String txtFecIniCancela;
	private String txtFecFinCancela;
	private boolean banTipoCancela;
	private String txtRegsTotales;
	
	
	public String getTxtRegsTotales() {
		return txtRegsTotales;
	}
	public void setTxtRegsTotales(String txtRegsTotales) {
		this.txtRegsTotales = txtRegsTotales;
	}
	public FormFile getPathArchInscripciones() {
		return pathArchInscripciones;
	}
	public void setPathArchInscripciones(FormFile pathArchInscripciones) {
		this.pathArchInscripciones = pathArchInscripciones;
	}
	public FormFile getPathArchCancelaciones() {
		return pathArchCancelaciones;
	}
	public void setPathArchCancelaciones(FormFile pathArchCancelaciones) {
		this.pathArchCancelaciones = pathArchCancelaciones;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public String getBanError() {
		return banError;
	}
	public void setBanError(String banError) {
		this.banError = banError;
	}
	public String getExt() {
		return ext;
	}
	public void setExt(String ext) {
		this.ext = ext;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public String getFecha_generacion() {
		return fecha_generacion;
	}
	public void setFecha_generacion(String fechaGeneracion) {
		fecha_generacion = fechaGeneracion;
	}
	public int getComboTipoTramite() {
		return comboTipoTramite;
	}
	public void setComboTipoTramite(int comboTipoTramite) {
		this.comboTipoTramite = comboTipoTramite;
	}
	public String getChkPFisica() {
		return chkPFisica;
	}
	public void setChkPFisica(String chkPFisica) {
		this.chkPFisica = chkPFisica;
	}
	public String getChkPMoral() {
		return chkPMoral;
	}
	public void setChkPMoral(String chkPMoral) {
		this.chkPMoral = chkPMoral;
	}
	public String getTxtFecAct() {
		return txtFecAct;
	}
	public void setTxtFecAct(String txtFecAct) {
		this.txtFecAct = txtFecAct;
	}
	
	public List<ClaveDescripcion> getListaTipoTramite() {
		return listaTipoTramite;
	}
	public void setListaTipoTramite(List<ClaveDescripcion> listaTipoTramite) {
		this.listaTipoTramite = listaTipoTramite;
	}
	public int getComboStatusRUG() {
		return comboStatusRUG;
	}
	public void setComboStatusRUG(int comboStatusRUG) {
		this.comboStatusRUG = comboStatusRUG;
	}
	public List<ClaveDescripcion> getListaEstatusRUG() {
		return listaEstatusRUG;
	}
	public void setListaEstatusRUG(List<ClaveDescripcion> listaEstatusRUG) {
		this.listaEstatusRUG = listaEstatusRUG;
	}
	public String getFechaInicioAct() {
		return fechaInicioAct;
	}
	public void setFechaInicioAct(String fechaInicioAct) {
		this.fechaInicioAct = fechaInicioAct;
	}
	public String getFechaFinActivacion() {
		return fechaFinActivacion;
	}
	public void setFechaFinActivacion(String fechaFinActivacion) {
		this.fechaFinActivacion = fechaFinActivacion;
	}
	public String getChkRepPFisica() {
		return chkRepPFisica;
	}
	public void setChkRepPFisica(String chkRepPFisica) {
		this.chkRepPFisica = chkRepPFisica;
	}
	public String getChkRepPMoral() {
		return chkRepPMoral;
	}
	public void setChkRepPMoral(String chkRepPMoral) {
		this.chkRepPMoral = chkRepPMoral;
	}
	public String getStatusInscripcion() {
		return statusInscripcion;
	}
	public void setStatusInscripcion(String statusInscripcion) {
		this.statusInscripcion = statusInscripcion;
	}

	public String getRadtipoCancelacion() {
		return radtipoCancelacion;
	}
	public void setRadtipoCancelacion(String radtipoCancelacion) {
		this.radtipoCancelacion = radtipoCancelacion;
	}
	public String getTxtFecIniCancela() {
		return txtFecIniCancela;
	}
	public void setTxtFecIniCancela(String txtFecIniCancela) {
		this.txtFecIniCancela = txtFecIniCancela;
	}
	public String getTxtFecFinCancela() {
		return txtFecFinCancela;
	}
	public void setTxtFecFinCancela(String txtFecFinCancela) {
		this.txtFecFinCancela = txtFecFinCancela;
	}
	public int getComboPropVentaC() {
		return comboPropVentaC;
	}
	public void setComboPropVentaC(int comboPropVentaC) {
		this.comboPropVentaC = comboPropVentaC;
	}
	public List<ClaveDescripcion> getListaPropVentaC() {
		return listaPropVentaC;
	}
	public void setListaPropVentaC(List<ClaveDescripcion> listaPropVentaC) {
		this.listaPropVentaC = listaPropVentaC;
	}
	public int getComboLiquAnt() {
		return comboLiquAnt;
	}
	public void setComboLiquAnt(int comboLiquAnt) {
		this.comboLiquAnt = comboLiquAnt;
	}
	public List<ClaveDescripcion> getListaLiquidadosAnt() {
		return listaLiquidadosAnt;
	}
	public void setListaLiquidadosAnt(List<ClaveDescripcion> listaLiquidadosAnt) {
		this.listaLiquidadosAnt = listaLiquidadosAnt;
	}
	public boolean isBanTipoCancela() {
		return banTipoCancela;
	}
	public void setBanTipoCancela(boolean banTipoCancela) {
		this.banTipoCancela = banTipoCancela;
	}
	
	
	
}
