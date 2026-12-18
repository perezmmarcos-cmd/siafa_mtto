package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.SqlSegCobra;
import finanmadrid.persistencia.pojo.SqlSeguimientoCobranza;

public class SegCobranzaForm extends BaseForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private String idOper;
	private Long size;
	private String txtCobra; //empresa cobranza
	private String txtContrato;
	private String txtFecha;
	private String txtCliente;
	private String txtPaterno;
	private String txtMaterno;
	private String cboCartera;
	private String txtCobraLt;
	private boolean pendientes;
	private boolean tipoCartera;
	private String idOperLlamada;
	private Long idLlamada;
	
	private Paginador attPagSeguimiento;
	private List<SqlSeguimientoCobranza> seguimientoList = new ArrayList<SqlSeguimientoCobranza>();
	
	
	public boolean isTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(boolean tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public Long getSize() {
		return size;
	}
	public void setSize(Long size) {
		this.size = size;
	}

	public boolean getPendientes() {
		return pendientes;
	}
	public void setPendientes(boolean pendientes) {
		this.pendientes = pendientes;
	}
	public String getTxtCobraLt() {
		return txtCobraLt;
	}
	public void setTxtCobraLt(String txtCobraLt) {
		this.txtCobraLt = txtCobraLt;
	}

	private List<NombreValor>lstCobras;
	private List<NombreValor> lstCartes;
	private List<SqlSegCobra> lstSegCobra;
	private List<NombreValor> lstCobrador;

	public List<NombreValor> getLstCobrador() {
		return lstCobrador;
	}
	public void setLstCobrador(List<NombreValor> lstCobrador) {
		this.lstCobrador = lstCobrador;
	}
	
	public List<SqlSegCobra> getLstSegCobra() {
		return lstSegCobra;
	}
	public void setLstSegCobra(List<SqlSegCobra> lstSegCobra) {
		this.lstSegCobra = lstSegCobra;
	}
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
	public String getTxtCobra() {
		return txtCobra;
	}
	public void setTxtCobra(String txtCobra) {
		this.txtCobra = txtCobra;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getTxtFecha() {
		return txtFecha;
	}
	public void setTxtFecha(String txtFecha) {
		this.txtFecha = txtFecha;
	}
	public String getTxtCliente() {
		return txtCliente;
	}
	public void setTxtCliente(String txtCliente) {
		this.txtCliente = txtCliente;
	}
	public String getTxtPaterno() {
		return txtPaterno;
	}
	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}
	public String getTxtMaterno() {
		return txtMaterno;
	}
	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}
	public List<NombreValor> getLstCobras() {
		return lstCobras;
	}
	public void setLstCobras(List<NombreValor> lstCobras) {
		this.lstCobras = lstCobras;
	}
	public String getCboCartera() {
		return cboCartera;
	}
	public void setCboCartera(String cboCartera) {
		this.cboCartera = cboCartera;
	}
	public List<NombreValor> getLstCartes() {
		return lstCartes;
	}
	public void setLstCartes(List<NombreValor> lstCartes) {
		this.lstCartes = lstCartes;
	}
	public String getIdOperLlamada() {
		return idOperLlamada;
	}
	public void setIdOperLlamada(String idOperLlamada) {
		this.idOperLlamada = idOperLlamada;
	}

	public Long getIdLlamada() {
		return idLlamada;
	}
	public void setIdLlamada(Long idLlamada) {
		this.idLlamada = idLlamada;
	}
	
	public Paginador getAttPagSeguimiento() {
		if (attPagSeguimiento == null){
			attPagSeguimiento = new Paginador("d-8010723-p");
		}
		return attPagSeguimiento;
	}
	public void setAttPagSeguimiento(Paginador attPagSeguimiento) {
		this.attPagSeguimiento = attPagSeguimiento;
	}

	public List<SqlSeguimientoCobranza> getSeguimientoList() {
		return seguimientoList;
	}
	public void setSeguimientoList(List<SqlSeguimientoCobranza> seguimientoList) {
		this.seguimientoList = seguimientoList;
	}
	@Override
	public String toString() {
		return "SegCobranzaForm [idOper=" + idOper + ", size=" + size
				+ ", txtCobra=" + txtCobra + ", txtContrato=" + txtContrato
				+ ", txtFecha=" + txtFecha + ", txtCliente=" + txtCliente
				+ ", txtPaterno=" + txtPaterno + ", txtMaterno=" + txtMaterno
				+ ", cboCartera=" + cboCartera + ", txtCobraLt=" + txtCobraLt
				+ ", pendientes=" + pendientes + ", tipoCartera=" + tipoCartera
				+ ", idOperLlamada=" + idOperLlamada + ", idLlamada="
				+ idLlamada + ", attPagSeguimiento=" + attPagSeguimiento + ", lstCobras="
				+ lstCobras + ", lstCartes=" + lstCartes + ", lstSegCobra="
				+ lstSegCobra + ", lstCobrador=" + lstCobrador + "]";
	}

	
}
