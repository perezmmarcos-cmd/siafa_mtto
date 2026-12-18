package finanmadrid.beans.apertura.cotizador;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.pojo.VehiculosExt;
import finanmadrid.persistencia.pojo.Cotizaciones;

public class CotizadorBean {
	//atributos que se generan de los calculos
	private double sumaAsegurarVida=0.0;
	private double cat;
	private double montoFinanciado;
	private double vehFinanciado;
	private double mensualidad;
	private double mensualidadExtra;
	//atributos que toman valor de la vista
	private Double vehValor;
	private Double enganche;
	private Double enganchePer;
	private Double pagoInicio;
	private Double pagoInsuraVeh;
	private Long iva;
	private Long[] rnPlazo;
	private Long tarifa; //identificador de la tarifa	
	private String leyendaBroker;
	private VariantesConfianzaBean confia = null;
	private AmortizadorBean amortiza;
	
	private Cotizaciones cotizaDB = null;
	//private CatProveedores agencia;
	private List<MovtoBean> catMovtoBD = null;
	private List<VariantesExtraBean> listExtrPay = new ArrayList<VariantesExtraBean>();
	private List<AccesorioFinanciableBean> listAccFinan;

	private VehiculosExt vehi = null;
	private double comisionInteresIva;
	
	private Double comision;
	private Double ivaComision;
	private Long plazoCarencia;
	
	public Double getComision() {
		return comision;
	}
	public void setComision(Double comision) {
		this.comision = comision;
	}
	public Double getIvaComision() {
		return ivaComision;
	}
	public void setIvaComision(Double ivaComision) {
		this.ivaComision = ivaComision;
	}
	public Long getPlazoCarencia() {
		return plazoCarencia;
	}
	public void setPlazoCarencia(Long plazoCarencia) {
		this.plazoCarencia = plazoCarencia;
	}
	public AmortizadorBean getAmortiza() {
		return amortiza;
	}
	public void setAmortiza(AmortizadorBean amortiza) {
		this.amortiza = amortiza;
	}
	public List<VariantesExtraBean> getListExtrPay() {
		return listExtrPay;
	}
	public void setListExtrPay(List<VariantesExtraBean> listExtrPay) {
		this.listExtrPay = listExtrPay;
	}
	public VariantesConfianzaBean getConfia() {
		return confia;
	}
	public void setConfia(VariantesConfianzaBean confia) {
		this.confia = confia;
	}
	public VehiculosExt getVehi() {
		return vehi;
	}
	public void setVehi(VehiculosExt vehi) {
		this.vehi = vehi;
	}
	public List<MovtoBean> getCatMovtoBD() {
		return catMovtoBD;
	}
	public void setCatMovtoBD(List<MovtoBean> catMovtoBD) {
		this.catMovtoBD = catMovtoBD;
	}
	public double getSumaAsegurarVida() {
		return sumaAsegurarVida;
	}
	public void setSumaAsegurarVida(double sumaAsegurarVida) {
		this.sumaAsegurarVida = sumaAsegurarVida;
	}
	public double getCat() {
		return cat;
	}
	public void setCat(double cat) {
		this.cat = cat;
	}
	public double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	
	public List<PagoBean> getPagos() {
		if(amortiza == null)
			amortiza = new AmortizadorBean();
		return amortiza.getPagos();
	}
	public void setPagos(List<PagoBean> pagos) {
		if(amortiza == null)
			amortiza = new AmortizadorBean();
		amortiza.setPagos(pagos);
	}
	public Cotizaciones getCotizaDB() {
		return cotizaDB;
	}
	public void setCotizaDB(Cotizaciones cotizaDB) {
		this.cotizaDB = cotizaDB;
	}/*
	public CatProveedores getAgencia() {
		return agencia;
	}
	public void setAgencia(CatProveedores agencia) {
		this.agencia = agencia;
	}*/
	public double getVehFinanciado() {
		return vehFinanciado;
	}
	public void setVehFinanciado(double vehFinanciado) {
		this.vehFinanciado = vehFinanciado;
	}
	
	
	public double getFinan(int field)// 0 exact 1 integer 2 decimal
	{
		double monto=0;
		for(int i=0;i< listAccFinan.size();i++)
		{
			AccesorioFinanciableBean acc = (AccesorioFinanciableBean) listAccFinan.get(i);
			if(acc.getFinan().equals("1"))
				monto += Double.parseDouble(acc.getMonto());
		}
		monto = Parser.round(monto);
		if(field ==0)//exact
			return monto; 
		int iMont = (int) monto;
		if(field ==1)//integer
			return (double) iMont;
		return monto - iMont * 100;
	}

	public List<AccesorioFinanciableBean> getListAccFinan() {
		return listAccFinan;
	}

	public void setListAccFinan(List<AccesorioFinanciableBean> listAccFinan) {
		this.listAccFinan = listAccFinan;
	}

	public AccesorioFinanciableBean getAccFinan(int index)
	{
		if(listAccFinan == null)
			listAccFinan = new ArrayList<AccesorioFinanciableBean>();
		if(listAccFinan.size() <= index)
		{	
			for(int i = listAccFinan.size(); i <= index; i++)
				listAccFinan.add(i, new AccesorioFinanciableBean());	
		}			
		return listAccFinan.get(index);
	}
	public Double getVehValor() {
		return vehValor;
	}
	public void setVehValor(Double vehValor) {
		this.vehValor = vehValor;
	}
	public Double getEnganche() {
		return enganche;
	}
	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}
	public Double getEnganchePer() {
		return enganchePer;
	}
	public void setEnganchePer(Double enganchePer) {
		this.enganchePer = enganchePer;
	}
	public Double getPagoInicio() {
		return pagoInicio;
	}
	public void setPagoInicio(Double pagoInicio) {
		this.pagoInicio = pagoInicio;
	}
	public Double getPagoInsuraVeh() {
		return pagoInsuraVeh;
	}
	public void setPagoInsuraVeh(Double pagoInsuraVeh) {
		this.pagoInsuraVeh = pagoInsuraVeh;
	}
	public Long getTarifa() {
		return tarifa;
	}
	public void setTarifa(Long tarifa) {
		this.tarifa = tarifa;
	}/*
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}*/
	public Long getIva() {
		return iva;
	}
	public void setIva(Long iva) {
		this.iva = iva;
	}
	public Long[] getRnPlazo() {
		return rnPlazo;
	}
	public void setRnPlazo(Long[] rnPlazo) {
		this.rnPlazo = rnPlazo;
	}
	public double getMensualidadExtra() {
		return mensualidadExtra;
	}
	public void setMensualidadExtra(double mensualidadExtra) {
		this.mensualidadExtra = mensualidadExtra;
	}
	public double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public Long getPlazo() {
		if(amortiza == null)
			return 0L;
		return (long)amortiza.getPlazo();
	}
	public void setPlazo(Long plazo) 
	{
		if(plazo == null)
			return;
		if(amortiza == null)
			amortiza = new AmortizadorBean();
		amortiza.setPlazo(plazo.intValue());
	}
	public double getComisionInteresIva() {
		return comisionInteresIva;
	}
	public void setComisionInteresIva(double comisionInteresIva) {
		this.comisionInteresIva = comisionInteresIva;
	}
	public String getLeyendaBroker() {
		return leyendaBroker;
	}
	public void setLeyendaBroker(String leyendaBroker) {
		this.leyendaBroker = leyendaBroker;
	}
	
	
}
