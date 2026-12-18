package finanmadrid.forms.apertura.cotizador;

import java.util.ArrayList;

import finanmadrid.beans.activacion.AmortizacionBean;

@SuppressWarnings("unchecked")
public class AmortizadorForm extends AmortizacionBean
{
	private static final long serialVersionUID = 1L;
	/*
	 mens 			R mensualidad 
	 monFinan 		E monto financiado
	 interes 		i tasa + iva
	 pagAnual (12)	m cobros al año
	 plazo 			p plazo
	*/
	private double mens = 0.0;
	private double mensExt = 0.0;
	private double monFinan = 0.0;
	private double interes = 0.0;
	private double tasa = 0.0;
	private double iva = 0.0;
	private int pagAnual = 12;
	private int plazo = 0;
	private double varia = 0.0;
	
	private ArrayList pagos = null;
	
	public AmortizadorForm()
	{
		pagos = new ArrayList();
	}
	public AmortizadorForm(double monFinan, double tasa, double iva, int pagAnual, int plazo)
	{
		this.monFinan = monFinan;
		this.interes = tasa + iva;
		this.tasa = tasa;
		this.iva = iva;
		this.pagAnual = pagAnual;
		this.plazo = plazo;
		
		pagos = new ArrayList();
		for(int i=0; i < plazo; i++)
		{
			Pago pago = new Pago();
			pagos.add(pago);
		}
	}
		
	//Accesors
	public double getInteres() {
		return interes;
	}
	public void setInteres(double interes) {
		this.interes = interes;
	}
	public double getIva() {
		return iva;
	}
	public void setIva(double iva) {
		this.iva = iva;
	}
	public double getMonFinan() {
		return monFinan;
	}
	public void setMonFinan(double monFinan) {
		this.monFinan = monFinan;
	}
	public int getPagAnual() {
		return pagAnual;
	}
	public void setPagAnual(int pagAnual) {
		this.pagAnual = pagAnual;
	}
	public int getPlazo() {
		return plazo;
	}
	public void setPlazo(int plazo) {
		this.plazo = plazo;		
		for(int i=pagos.size(); i < plazo; i++)
		{
			Pago pago = new Pago();
			pagos.add(pago);
		}
	}
	public double getTasa() {
		return tasa;
	}
	public void setTasa(double tasa) {
		this.tasa = tasa;
	}

	public ArrayList getPagos() {
		return pagos;
	}

	public void setPagos(ArrayList pagos) {
		this.pagos = pagos;
	}
	
	public Pago getPago(int index)
	{
		if(pagos == null)
			pagos = new ArrayList();
		if(pagos.size() <= index)
		{	
			for(int i = pagos.size(); i <= index; i++)
				pagos.add(i, new Pago());	
		}			
		return (Pago) pagos.get(index);
	}
	public double getMens() {
		return mens;
	}
	public void setMens(double mens) {
		this.mens = mens;
	}
	public double getVaria() {
		return varia;
	}
	public void setVaria(double varia) {
		this.varia = varia;
	}
	public double getMensExt() {
		return mensExt;
	}
	public void setMensExt(double mensExt) {
		this.mensExt = mensExt;
	}
}
