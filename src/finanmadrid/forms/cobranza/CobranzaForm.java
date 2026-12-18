package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.cobranza.CarteraBean;
import finanmadrid.beans.operaciones.Contratable;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.DetalleCarteraId;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.VwConsultaCobranza;
import finanmadrid.persistencia.pojo.VwConsultaCobranzaId;

public class CobranzaForm extends BaseForm implements ValueObject, Contratable
{
	private static final long serialVersionUID = 1L;
	private Double minMonto;
	private Double maxMonto;
	private String txtContrato;
	private String txtCliente;
	private String txtPaterno;
	private String txtMaterno;
	private String txtCP;
	private String txtEmpCobra;
	private String txtCobra;
	private String cboEstado;
	private String intImpagados;
	private String txtCartera;
	private String txtEmpCobraLt;
	private String txtCobraLt;
	private String dtSalidaCarte;
	private String cboCartera;
	private boolean reasign = false;
	private List<NombreValor> lstCobras;
	private List<NombreValor> lstEdos;
	private List<NombreValor> lstEmpsCarte;
	private List<NombreValor> lstCartes;
	private List<VwConsultaCobranza> lstCobranza;
	private List<CarteraBean> lstPend;
	private String checkboxTipoOrder = null;
	private String txtActaJuridico;
	private boolean tipoJuridico = false;
	private String fechaCambioPeriodo;
	
	public String getFechaCambioPeriodo() {
		return fechaCambioPeriodo;
	}

	public void setFechaCambioPeriodo(String fechaCambioPeriodo) {
		this.fechaCambioPeriodo = fechaCambioPeriodo;
	}

	public boolean isTipoJuridico() {
		return tipoJuridico;
	}

	public void setTipoJuridico(boolean tipoJuridico) {
		this.tipoJuridico = tipoJuridico;
	}

	public String getTxtActaJuridico() {
		return txtActaJuridico;
	}

	public void setTxtActaJuridico(String txtActaJuridico) {
		this.txtActaJuridico = txtActaJuridico;
	}

	public String getCheckboxTipoOrder() {
		return checkboxTipoOrder;
	}

	public void setCheckboxTipoOrder(String checkboxTipoOrder) {
		this.checkboxTipoOrder = checkboxTipoOrder;
	}
	public String getTxtContrato() {
		return txtContrato;
	}

	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}

	public String getTxtCP() {
		return txtCP;
	}

	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}

	public String getTxtEmpCobra() {
		return txtEmpCobra;
	}

	public void setTxtEmpCobra(String txtEmpCobra) {
		this.txtEmpCobra = txtEmpCobra;
	}

	public String getCboEstado() {
		return cboEstado;
	}

	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}

	public String getIntImpagados() {
		return intImpagados;
	}

	public void setIntImpagados(String intImpagados) {
		this.intImpagados = intImpagados;
	}

	public String getTxtCartera() {
		return txtCartera;
	}

	public void setTxtCartera(String txtCartera) {
		this.txtCartera = txtCartera;
	}

	public String getTxtEmpCobraLt() {
		return txtEmpCobraLt;
	}

	public void setTxtEmpCobraLt(String txtEmpCobraLt) {
		this.txtEmpCobraLt = txtEmpCobraLt;
	}

	public String getTxtCobraLt() {
		return txtCobraLt;
	}

	public void setTxtCobraLt(String txtCobraLt) {
		this.txtCobraLt = txtCobraLt;
	}

	public List<NombreValor> getLstCartes() 
	{
		if(lstCartes == null)
			lstCartes = new ArrayList<NombreValor>();
		return lstCartes;
	}

	public void setLstCartes(List<NombreValor> lstCartes) 
	{
		this.lstCartes = lstCartes;
	}
	
	public List<NombreValor> getLstEdos() 
	{
		if(lstEdos == null)
			lstEdos = new ArrayList<NombreValor>();
		return lstEdos;
	}

	public void setLstEdos(List<NombreValor> lstEdos) {
		this.lstEdos = lstEdos;
	}
/*
	public String getDblMonto() {
		return dblMonto;
	}

	public void setDblMonto(String dblMonto) {
		this.dblMonto = dblMonto;
	}
*/
	public List<NombreValor> getLstEmpsCarte() {
		if(lstEmpsCarte == null)
			lstEmpsCarte = new ArrayList<NombreValor>();
		return lstEmpsCarte;
	}

	public void setLstEmpsCarte(List<NombreValor> lstEmpsCarte) {
		this.lstEmpsCarte = lstEmpsCarte;
	}

	public List<VwConsultaCobranza> getLstCobranza() {
		if(lstCobranza == null)
			lstCobranza = new ArrayList<VwConsultaCobranza>();
		return lstCobranza;
	}

	public void setLstCobranza(List<VwConsultaCobranza> lstCobranza) {
		this.lstCobranza = lstCobranza;
	}
/*
	public String getInequa() {
		return inequa;
	}

	public void setInequa(String inequa) {
		this.inequa = inequa;
	}
*/
	public String getTxtCobra() {
		return txtCobra;
	}

	public void setTxtCobra(String txtCobra) {
		this.txtCobra = txtCobra;
	}

	public List<NombreValor> getLstCobras() 
	{
		if(lstCobras == null)
			lstCobras = new ArrayList<NombreValor>();
		return lstCobras;
	}

	public void setLstCobras(List<NombreValor> lstCobras) 
	{
		this.lstCobras = lstCobras;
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
	
	public void setCobra(int index, VwConsultaCobranza cobra)
	{
		lstCobranza.add(index, cobra);
	}
	
	public void setPend(int inx, CarteraBean carte)
	{
		lstPend.add(inx, carte);	
	}
	
	public CarteraBean getPend(int inx)
	{
		if(lstPend == null)
			lstPend = new ArrayList<CarteraBean>();
		while(lstPend.size() <= inx)
		{
			CarteraBean vo = new CarteraBean();
			vo.setCartera(new Cartera());
			vo.setEmpresa(new EmpresasCartera());
			vo.setCobra(new Cobradores());
			vo.setImpa(new SaldosImpagados());
			lstPend.add(vo);
		}
		return lstPend.get(inx);
	}
	public VwConsultaCobranza getCobra(int index)
	{
		if(lstCobranza == null)
			lstCobranza = new ArrayList<VwConsultaCobranza>();
		while(lstCobranza.size() <= index)
		{
			VwConsultaCobranza vcc = new VwConsultaCobranza();
			vcc.setId(new VwConsultaCobranzaId());
			vcc.getId().setDetalleCartera(new DetalleCartera());
			vcc.getId().getDetalleCartera().setId(new DetalleCarteraId());
			vcc.getId().getDetalleCartera().getId().setOperaciones(new Operaciones());
			lstCobranza.add(vcc);
		}
		return lstCobranza.get(index);
	}

	public String getCboCartera() {
		return cboCartera;
	}

	public void setCboCartera(String cboCartera) {
		this.cboCartera = cboCartera;
	}

	public String getDtSalidaCarte() {
		return dtSalidaCarte;
	}

	public void setDtSalidaCarte(String dtSalidaCarte) {
		this.dtSalidaCarte = dtSalidaCarte;
	}

	public String getNumeroContrato() 
	{
		return txtContrato;
	}

	public List<CarteraBean> getLstPend() {
		return lstPend;
	}

	public void setLstPend(List<CarteraBean> lstPend) {
		this.lstPend = lstPend;
	}

	public Double getMinMonto() {
		return minMonto;
	}

	public void setMinMonto(Double minMonto) {
		this.minMonto = minMonto;
	}

	public Double getMaxMonto() {
		return maxMonto;
	}

	public void setMaxMonto(Double maxMonto) {
		this.maxMonto = maxMonto;
	}

	public boolean isReasign() {
		return reasign;
	}

	public void setReasign(boolean reasign) {
		this.reasign = reasign;
	}

}
