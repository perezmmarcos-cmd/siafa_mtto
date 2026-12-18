package finanmadrid.beans.solicitud;

import java.util.List;

import org.hibernate.Query;

import finanmadrid.persistencia.pojo.Prospecto;

public class FacturaBean 
{
	private String pros[];
	private List<AccesorioBean> facturas;
	private List<Query> updsFactura;
	private Prospecto accFactura;
	
	public List<Query> getUpdsFactura() {
		return updsFactura;
	}
	public void setUpdsFactura(List<Query> updsFactura) {
		this.updsFactura = updsFactura;
	}
	public Prospecto getAccFactura() {
		return accFactura;
	}
	public void setAccFactura(Prospecto accFactura) {
		this.accFactura = accFactura;
	}
	public List<AccesorioBean> getFacturas() {
		return facturas;
	}
	public void setFacturas(List<AccesorioBean> facturas) {
		this.facturas = facturas;
	}
	public String[] getPros() {
		return pros;
	}
	public void setPros(String[] pros) {
		this.pros = pros;
	}
}
