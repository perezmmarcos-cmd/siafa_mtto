package finanmadrid.beans.consulta;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.procesos.cobros.CalculaMoratoriosBean;
import finanmadrid.beans.procesos.cobros.LstImpable;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class SimuladorPagosBean implements ValueObject, LstImpable
{
	private static final long serialVersionUID = 1L;

	private Operaciones operaciones;
	private List<CalculaMoratoriosBean> impas;
	private TiposAplicacion tipo;
	private AmortizadorBean amortiza;
	
	private VwClientesProspecto vwCliente;
	private VwProsVehiculoCotizacion financia;
	private VwMontoFinanciado vwMonto;
	//private VwProsAccesoriosFinanciados VwProsAccesoriosFinanciados;
	
	/**
	 * atributos del estatus de la operacion
	 */
	private Calendar finContrato;
	private Calendar initContrato;
	private Date fecha; 
	private Double liquida;
	private Double pago;
	private Double insoluto = 0D;
	private Double impagado = 0D;
	
	/**
	 * atributos para la simulacion
	 */
	private Calendar simula;	
	private Double noVencido = 0D;
	private Double pendiente = 0D;
	
	
	private Double importeSeguroVidaDoceMeses;
	private Double importeSeguroAutoDoceMeses;
	private String tipoPoliza;
	
	
	//private int pagosPorRestar = 0;
	//private Amortizaciones amortizaciones;
	
	public Double getImporteSeguroVidaDoceMeses() {
		return importeSeguroVidaDoceMeses;
	}

	public void setImporteSeguroVidaDoceMeses(Double importeSeguroVidaDoceMeses) {
		this.importeSeguroVidaDoceMeses = importeSeguroVidaDoceMeses;
	}

	public Double getImporteSeguroAutoDoceMeses() {
		return importeSeguroAutoDoceMeses;
	}

	public void setImporteSeguroAutoDoceMeses(Double importeSeguroAutoDoceMeses) {
		this.importeSeguroAutoDoceMeses = importeSeguroAutoDoceMeses;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

	//private VwRecibosIa vwRecibosIa;
	//private VwTablaAmortiza vwTablaAmortiza;
	//private VwTablaAmortiza vwTablaAmortizaReciboSig;
	public int obtenPlazo() 
	{
		int plazo = 0;
		for (int i=0; i < amortiza.getPagos().size(); i++) 
		{
			if (amortiza.getPagos().get(i).getInsol() <= 0)
			{
				amortiza.getPagos().remove(i);
				i--;
				continue;
			}
			plazo++;
		}
		return plazo;
	}
	
	public double getIva()
	{
		return OperacionesManejador.getIva(operaciones.getIdOper(),null,null,null);
	}
	
	public double getTasa()
	{
		return financia.getCotizaciones().getCondicionesTarifa().getTasaBase() / 100;
	}
	
	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Double getImpagado() {
		return impagado;
	}

	public void setImpagado(Double impagado) {
		this.impagado = impagado;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public VwClientesProspecto getVwCliente() {
		return vwCliente;
	}

	public void setVwCliente(VwClientesProspecto vwCliente) {
		this.vwCliente = vwCliente;
	}

	public VwMontoFinanciado getVwMonto() {
		return vwMonto;
	}

	public void setVwMonto(VwMontoFinanciado vwMonto) {
		this.vwMonto = vwMonto;
	}
/*
	public List getLstImpagados() {
		return lstImpagados;
	}

	public void setLstImpagados(List lstImpagados) {
		this.lstImpagados = lstImpagados;
	}
*
	public VwRecibosIa getVwRecibosIa() {
		return vwRecibosIa;
	}

	public void setVwRecibosIa(VwRecibosIa vwRecibosIa) {
		this.vwRecibosIa = vwRecibosIa;
	}

	public Amortizaciones getAmortizaciones() {
		return amortizaciones;
	}

	public void setAmortizaciones(Amortizaciones amortizaciones) {
		this.amortizaciones = amortizaciones;
	}

	public VwTablaAmortiza getVwTablaAmortiza() {
		return vwTablaAmortiza;
	}

	public void setVwTablaAmortiza(VwTablaAmortiza vwTablaAmortiza) {
		this.vwTablaAmortiza = vwTablaAmortiza;
	}

	public int getPagosPorRestar() {
		return pagosPorRestar;
	}

	public void setPagosPorRestar(int pagosPorRestar) {
		this.pagosPorRestar = pagosPorRestar;
	}
*/
	public AmortizadorBean getAmortiza() {
		return amortiza;
	}

	public void setAmortiza(AmortizadorBean amortiza) {
		this.amortiza = amortiza;
	}

	@Override
	public Long getIdOpera() {
		if(operaciones == null)
			return null;
		return operaciones.getIdOper();
	}

	@Override
	public List<CalculaMoratoriosBean> getImpagados() {
		return impas;
	}

	@Override
	public void setImpagados(List<CalculaMoratoriosBean> impas) {
		this.impas = impas;
		
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public List<CalculaMoratoriosBean> getImpas() {
		return impas;
	}

	public void setImpas(List<CalculaMoratoriosBean> impas) {
		this.impas = impas;
	}

	public Double getLiquida() {
		return liquida;
	}

	public void setLiquida(Double liquida) {
		this.liquida = liquida;
	}

	public TiposAplicacion getTipo() {
		return tipo;
	}

	public void setTipo(TiposAplicacion tipo) {
		this.tipo = tipo;
	}

	public Double getPago() {
		return pago;
	}

	public void setPago(Double pago) {
		this.pago = pago;
	}

	public VwProsVehiculoCotizacion getFinancia() {
		return financia;
	}

	public void setFinancia(VwProsVehiculoCotizacion financia) {
		this.financia = financia;
	}

	public Double getNoVencido() {
		return noVencido;
	}

	public void setNoVencido(Double noVencido) {
		this.noVencido = noVencido;
	}

	public Calendar getFinContrato() {
		return finContrato;
	}

	public void setFinContrato(Calendar finContrato) {
		this.finContrato = finContrato;
	}
	

	public Calendar getSimula() {
		return simula;
	}

	public void setSimula(Calendar simula) {
		this.simula = simula;
	}
	
	public Double getPendiente() {
		return pendiente;
	}

	public void setPendiente(Double pendiente) {
		this.pendiente = pendiente;
	}

	public Calendar getInitContrato() {
		return initContrato;
	}

	public void setInitContrato(Calendar initContrato) {
		this.initContrato = initContrato;
	}
	
	public void setInitContrato(Date initContrato) 
	{
		this.initContrato = Calendar.getInstance();
		this.initContrato.setTime(initContrato);
	}
	
	public void setSimula(Date simula) 
	{
		this.simula = Calendar.getInstance();
		this.simula.setTime(simula);
	}
	
	public void setFinContrato(Date finContrato) 
	{
		this.finContrato = Calendar.getInstance();
		this.finContrato.setTime(finContrato);
	}
}
