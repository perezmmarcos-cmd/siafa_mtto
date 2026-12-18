package finanmadrid.persistencia.ext.pojo;

import java.text.SimpleDateFormat;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Cotizaciones;

public class CotizacionesExt {
	private Cotizaciones cot;
	private SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
	
	public String getTarifaName()
	{
		if(cot == null || cot.getCondicionesTarifa() == null || cot.getCondicionesTarifa().getCatTarifas() == null || 
			cot.getCondicionesTarifa().getCatTarifas().getNombre() == null)
			return "";
        return cot.getCondicionesTarifa().getCatTarifas().getNombre();
    }
	
	public String getBanco() {
		if(cot.getCatBancos() == null)
			return "";
        return cot.getCatBancos().getDescripcion();
    }
	
	public CotizacionesExt(Cotizaciones cot)
	{
		this.cot = cot;
	}
	
	public String getPlazo() {
		if(cot.getPlazo() == null)
			return "";
		return cot.getPlazo().toString();
	}

	public String getValorVehiculo() {
		if(cot.getValorVehiculo() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(cot.getValorVehiculo());
	}

	public String getMontoEnganche() {
		if(cot.getEnganche() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(cot.getEnganche());
	}

	public String getEnganche() {
		if(cot.getEnganche() == null)
			return Parser.toFmtMoneda(0);
		return Parser.toFmtMoneda(cot.getEnganche());
	}
	public String getEnganchePer()
	{
		if(cot.getValorVehiculo()== null || cot.getEnganche() == null)
			return "0";
		return Double.toString(Parser.round(cot.getEnganche() / cot.getValorVehiculo() * 100)); 
	}
	public String getMensualidad() {
		if(cot.getMensualidad() == null)
			return "$ 0.00";
		return Parser.toFmtMoneda(cot.getMensualidad());
	}
	
	public String getFechaInicio() {
		if(cot.getFechaInicio() == null)
			return "";
		return sFormat.format(cot.getFechaInicio());
	}

	public String getFechaFin() {
		if(cot.getFechaFin() == null)
			return "";
		return sFormat.format(cot.getFechaFin());
	}

	public String getNumCuenta() {
		if(cot.getNumCuenta() == null)
			return "";
		return cot.getNumCuenta();
	}

	public String getTipoCotizacion() {
		if(cot.getTipoCotizacion() == null)
			return "";
		return cot.getTipoCotizacion();
	}

	public String getVendedor() {
		
		if(cot == null || cot.getVendedor() == null)
			return "";
		return cot.getVendedor();
	}

	public String getDomiciliado() {
		if(cot.getNumCuenta() == null)
			return "NO";
		return "SI";
	}

	public Cotizaciones getCot() {
		return cot;
	}
	/*
	public String getProveedor()
	{
		if(cot == null || cot.getCatProveedores().getNombre() == null || cot.getCatProveedores().getNombre()== null)
			return "";
		return cot.getCatProveedores().getNombre();
	}
	
	public String getCtaProveedor()
	{
		if(cot == null || cot.getCatProveedores().getNombre() == null || cot.getCatProveedores().getNumCuenta()== null)
			return "";
		return cot.getCatProveedores().getNumCuenta();
	}
	*/

	public void setCot(Cotizaciones cot) {
		this.cot = cot;
	}
}
