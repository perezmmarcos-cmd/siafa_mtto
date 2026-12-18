package finanmadrid.beans.apertura.solicitud.fisica;

import finanmadrid.bo.VO.ValueObject;

public class OperaBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String tarifa = "";
	private String vehi = "";
	private String ant = "";
	private String fFac = "";
	private String marca = "";
	private String modelo = "";
	private String precio = "";
	private String plazo = "";
	private String grExt = "";
	private String comAper = "";
	private String segAuto = "";
	private String otrGas = "";
	private String segVida = "";
	
	private String enga = "";
	private String engaPer = "";
	private String impVehiFin= "";
	private String impTotFin = "";
		
	public String getTarifa() {
		return tarifa;
	}
	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}
	public String getVehi() {
		return vehi;
	}
	public void setVehi(String vehi) {
		this.vehi = vehi;
	}
	public String getAnt() {
		return ant;
	}
	public void setAnt(String ant) {
		this.ant = ant;
	}
	public String getFFac() {
		return fFac;
	}
	public void setFFac(String fac) {
		fFac = fac;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getPrecio() {
		return precio;
	}
	public void setPrecio(String precio) {
		this.precio = precio;
	}
	public String getPlazo() {
		return plazo;
	}
	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}
	public String getGrExt() {
		return grExt;
	}
	public void setGrExt(String grExt) {
		this.grExt = grExt;
	}
	public String getComAper() {
		return comAper;
	}
	public void setComAper(String comAper) {
		this.comAper = comAper;
	}
	public String getSegAuto() {
		return segAuto;
	}
	public void setSegAuto(String segAuto) {
		this.segAuto = segAuto;
	}
	public String getOtrGas() {
		return otrGas;
	}
	public void setOtrGas(String otrGas) {
		this.otrGas = otrGas;
	}
	public String getSegVida() {
		return segVida;
	}
	public void setSegVida(String segVida) {
		this.segVida = segVida;
	}
	public String getEnga() {
		return enga;
	}
	public void setEnga(String enga) {
		this.enga = enga;
	}
	public String getEngaPer() {
		return engaPer;
	}
	public void setEngaPer(String engaPer) {
		this.engaPer = engaPer;
	}
	public String getImpVehiFin() {
		return impVehiFin;
	}
	public void setImpVehiFin(String impVehiFin) {
		this.impVehiFin = impVehiFin;
	}
	public String getImpTotFin() {
		return impTotFin;
	}
	public void setImpTotFin(String impTotFin) {
		this.impTotFin = impTotFin;
	}
}
