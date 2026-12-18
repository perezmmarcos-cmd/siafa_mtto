package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.procesos.cobros.CalculaMoratoriosBean;
import finanmadrid.beans.procesos.cobros.LstImpable;
import finanmadrid.beans.procesos.cobros.MoratorioBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;

//@SuppressWarnings("unchecked")
public class CalculaMoratoriosForm extends BaseForm implements ValueObject, LstImpable {	
	private MoratorioBean mora;
	private static final long serialVersionUID = 1L;
	private Double txtTotalImpagados = null;
	private Double txtMontoPago = null;
	private Double txtTasa = null;
	private Double txtNominal = null;
	private Double txtMoratorio = null;
	private Double txtIvaMoratorio = null;
	private Double txtCobranza = null;
	private Double txtAsignarCobranza = null;
	private Double txtAsignarMoratorio = null;
	private Double txtTotalDescuentoRecibo = null;
	private Double txtPagoVsImpagados = null;
	private Double txtInsuluto = null;

	private String txtIdContrato = null; 
	private String txtFechaFirma = null;
	private String txtNombreCliente = null;
	private String txtMarca = null;
	private String txtPrescriptor = null;
	private String txtModelo = null;
	private String txtAnio = null;
	
	private String txtRecibo = null;
	private String muestraCobranza = "N";
	
	private String txtPlazo = null;
	private String txtStatus = null;
	private String txtProveedor = null;
	private String txtFechaVencimiento = null;
	
	private Long idOper = null;
	private String idCobro = null;
	private String txtIncidencias = null;
	private String txtPeorCartera = null;
	
	private String condonacionUsuario; 
	private String muestraEdicionMoratorio;
	
	private Double montoTotalDeuda;
	private Double totalMensualidades;
	private Double diferenciaDeudaMensualidades;
	private String   numeroReciboParametro;
	private String numeroReferencia;
	private Long idProsOper;
	
	
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNumeroReferencia() {
		return numeroReferencia;
	}

	public void setNumeroReferencia(String numeroReferencia) {
		this.numeroReferencia = numeroReferencia;
	}
	
	
	public String getNumeroReciboParametro() {
		return numeroReciboParametro;
	}

	public void setNumeroReciboParametro(String numeroReciboParametro) {
		this.numeroReciboParametro = numeroReciboParametro;
	}

	public Double getDiferenciaDeudaMensualidades() {
		return diferenciaDeudaMensualidades;
	}

	public void setDiferenciaDeudaMensualidades(Double diferenciaDeudaMensualidades) {
		this.diferenciaDeudaMensualidades = diferenciaDeudaMensualidades;
	}

	public Double getTotalMensualidades() {
		return totalMensualidades;
	}

	public void setTotalMensualidades(Double totalMensualidades) {
		this.totalMensualidades = totalMensualidades;
	}

	public Double getMontoTotalDeuda() {
		return montoTotalDeuda;
	}

	public void setMontoTotalDeuda(Double montoTotalDeuda) {
		this.montoTotalDeuda = montoTotalDeuda;
	}

	public String getMuestraEdicionMoratorio() {
		return muestraEdicionMoratorio;
	}

	public void setMuestraEdicionMoratorio(String muestraEdicionMoratorio) {
		this.muestraEdicionMoratorio = muestraEdicionMoratorio;
	}

	public String getCondonacionUsuario() {
		return condonacionUsuario;
	}

	public void setCondonacionUsuario(String condonacionUsuario) {
		this.condonacionUsuario = condonacionUsuario;
	}

	public String getTxtPeorCartera() {
		return txtPeorCartera;
	}

	public void setTxtPeorCartera(String txtPeorCartera) {
		this.txtPeorCartera = txtPeorCartera;
	}

	public String getTxtIncidencias() {
		return txtIncidencias;
	}

	public void setTxtIncidencias(String txtIncidencias) {
		this.txtIncidencias = txtIncidencias;
	}

	
	private List<CalculaMoratoriosBean> orderList;	

	public String getTxtIdContrato() {
		return txtIdContrato;
	}

	public void setTxtIdContrato(String txtIdContrato) {
		this.txtIdContrato = txtIdContrato;
	}

	public String getTxtFechaFirma() {
		return txtFechaFirma;
	}

	public void setTxtFechaFirma(String txtFechaFirma) {
		this.txtFechaFirma = txtFechaFirma;
	}
	public String getTxtNombreCliente() {
		return txtNombreCliente;
	}

	public void setTxtNombreCliente(String txtNombreCliente) {
		this.txtNombreCliente = txtNombreCliente;
	}

	public String getTxtMarca() {
		return txtMarca;
	}

	public void setTxtMarca(String txtMarca) {
		this.txtMarca = txtMarca;
	}

	public String getTxtPrescriptor() {
		return txtPrescriptor;
	}

	public void setTxtPrescriptor(String txtPrescriptor) {
		this.txtPrescriptor = txtPrescriptor;
	}

	public String getTxtModelo() {
		return txtModelo;
	}

	public void setTxtModelo(String txtModelo) {
		this.txtModelo = txtModelo;
	}

	public String getTxtRecibo() {
		return txtRecibo;
	}

	public void setTxtRecibo(String txtRecibo) {
		this.txtRecibo = txtRecibo;
	}
	public Long getIdOper() 
	{
		return idOper;
	}

	public Long getIdOpera() {
		return idOper;
	}
	
//	public void setIdOper(Long idOper) {
//		this.idOper = idOper;
//	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public void setOrderList(List<CalculaMoratoriosBean> orderList)
    {
        this.orderList = orderList;
    }
 
    public List<CalculaMoratoriosBean> getOrderList()
    {
        return this.orderList;
    }
    
    public CalculaMoratoriosBean getCalculaMoratoriosBean(int index) {
		if(this.orderList == null)
			this.orderList = new ArrayList<CalculaMoratoriosBean>();
		if(this.orderList.size() <= index)
		{	
			for(int i = this.orderList.size(); i <= index; i++)
				this.orderList.add(i, new CalculaMoratoriosBean());	
		}			
		return (CalculaMoratoriosBean) this.orderList.get(index);
	}

	public String getIdCobro() {
		return idCobro;
	}

	public void setIdCobro(String idCobro) {
		this.idCobro = idCobro;
	}

	public String getMuestraCobranza() {
		return muestraCobranza;
	}

	public void setMuestraCobranza(String muestraCobranza) {
		this.muestraCobranza = muestraCobranza;
	}

	public String getTxtPlazo() {
		return txtPlazo;
	}

	public void setTxtPlazo(String txtPlazo) {
		this.txtPlazo = txtPlazo;
	}

	public String getTxtStatus() {
		return txtStatus;
	}

	public void setTxtStatus(String txtStatus) {
		this.txtStatus = txtStatus;
	}

	public String getTxtProveedor() {
		return txtProveedor;
	}

	public void setTxtProveedor(String txtProveedor) {
		this.txtProveedor = txtProveedor;
	}

	public String getTxtFechaVencimiento() {
		return txtFechaVencimiento;
	}

	public void setTxtFechaVencimiento(String txtFechaVencimiento) {
		this.txtFechaVencimiento = txtFechaVencimiento;
	}

	public String getTxtAnio() {
		return txtAnio;
	}

	public void setTxtAnio(String txtAnio) {
		this.txtAnio = txtAnio;
	}

	public MoratorioBean getMora() {
		if(mora == null)
			mora = new MoratorioBean();
		return mora;
	}

	public void setMora(MoratorioBean mora) {
		this.mora = mora;
	}

	public String getReference()
	{
		if(mora == null || mora.getOper() == null || mora.getOper().getReferenciaUnica() == null )
			return "";
		return mora.getOper().getReferenciaUnica();
	}

	@Override
	public List<CalculaMoratoriosBean> getImpagados() {
        return orderList;
	}

	@Override
	public void setImpagados(List<CalculaMoratoriosBean> impas) {
        this.orderList = impas;
	}

	public Double getTxtMontoPago() {
		return txtMontoPago;
	}

	public void setTxtMontoPago(Double txtMontoPago) {
		this.txtMontoPago = txtMontoPago;
	}

	public Double getTxtTasa() {
		return txtTasa;
	}

	public void setTxtTasa(Double txtTasa) {
		this.txtTasa = txtTasa;
	}

	public Double getTxtTotalImpagados() {
		return txtTotalImpagados;
	}

	public void setTxtTotalImpagados(Double txtTotalImpagados) {
		this.txtTotalImpagados = txtTotalImpagados;
	}

	public Double getTxtNominal() {
		return txtNominal;
	}

	public void setTxtNominal(Double txtNominal) {
		this.txtNominal = txtNominal;
	}

	public Double getTxtMoratorio() {
		return txtMoratorio;
	}

	public void setTxtMoratorio(Double txtMoratorio) {
		this.txtMoratorio = txtMoratorio;
	}

	public Double getTxtIvaMoratorio() {
		return txtIvaMoratorio;
	}

	public void setTxtIvaMoratorio(Double txtIvaMoratorio) {
		this.txtIvaMoratorio = txtIvaMoratorio;
	}

	public Double getTxtCobranza() {
		return txtCobranza;
	}

	public void setTxtCobranza(Double txtCobranza) {
		this.txtCobranza = txtCobranza;
	}

	public Double getTxtAsignarCobranza() {
		return txtAsignarCobranza;
	}

	public void setTxtAsignarCobranza(Double txtAsignarCobranza) {
		this.txtAsignarCobranza = txtAsignarCobranza;
	}

	public Double getTxtAsignarMoratorio() {
		return txtAsignarMoratorio;
	}

	public void setTxtAsignarMoratorio(Double txtAsignarMoratorio) {
		this.txtAsignarMoratorio = txtAsignarMoratorio;
	}

	public Double getTxtTotalDescuentoRecibo() {
		return txtTotalDescuentoRecibo;
	}

	public void setTxtTotalDescuentoRecibo(Double txtTotalDescuentoRecibo) {
		this.txtTotalDescuentoRecibo = txtTotalDescuentoRecibo;
	}

	public Double getTxtPagoVsImpagados() {
		return txtPagoVsImpagados;
	}

	public void setTxtPagoVsImpagados(Double txtPagoVsImpagados) {
		this.txtPagoVsImpagados = txtPagoVsImpagados;
	}

	public Double getTxtInsuluto() {
		return txtInsuluto;
	}

	public void setTxtInsuluto(Double txtInsuluto) {
		this.txtInsuluto = txtInsuluto;
	}
}

