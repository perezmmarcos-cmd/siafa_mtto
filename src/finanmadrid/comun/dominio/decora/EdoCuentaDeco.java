package finanmadrid.comun.dominio.decora;

import java.util.Date;

import finanmadrid.beans.consulta.expediente.ReporteBean;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.persistencia.pojo.Cotizaciones;

public class EdoCuentaDeco 
{
	public static int INICIAL = 0;
	public static int ACTUAL = 1;
	public static Double getPendiente(ReporteBean ecb)
	{
		double pend =getMontoFinan(ecb);
		if(ecb.getEdoCuenta() != null && ecb.getEdoCuenta().getPagoAmortiza() != null)
			pend -= ecb.getEdoCuenta().getPagoAmortiza();
		return pend; //Parser.toFmtMoneda(pend);
	}
	
	public static Double getVencidoAmortiza(ReporteBean ecb)
	{
		if(ecb.getVencidoOpera() == null)
			return 0D;
		return ecb.getVencidoOpera().getVencidoAmortiza();
	}
	
	public static Double getVencidoInteres(ReporteBean ecb)
	{
		if(ecb.getVencidoOpera() == null)
			return 0D;
		return ecb.getVencidoOpera().getVencidoInteres();
	}
	
	public static Double getVencidoIva(ReporteBean ecb)
	{
		if(ecb.getVencidoOpera() == null)
			return 0D;
		return ecb.getVencidoOpera().getVencidoIva();
	}
	public static Double getPendienteNoVence(ReporteBean ecb)
	{
		double noVence = 0;
		if(ecb.getEdoCuenta() != null && ecb.getEdoCuenta().getNoVence() != null)
			noVence = ecb.getEdoCuenta().getNoVence();
		return noVence; //Parser.toFmtMoneda(noVence);
	}

	public static String getCondicion(ReporteBean ecb)
	{
		return "";
	}
	
	public static String getStatus(ReporteBean ecb)
	{
		if(ecb.getEdoCuenta() == null || ecb.getEdoCuenta().getVwProsVehiculoCotizacion() == null || 
			ecb.getEdoCuenta().getVwProsVehiculoCotizacion().getProspectoOperaciones() == null || 
			ecb.getEdoCuenta().getVwProsVehiculoCotizacion().getProspectoOperaciones().getCatStatusOperacion() == null ||
			ecb.getEdoCuenta().getVwProsVehiculoCotizacion().getProspectoOperaciones().getCatStatusOperacion().getDescripcion() == null)
			return "";
		return ecb.getEdoCuenta().getVwProsVehiculoCotizacion().getProspectoOperaciones().getCatStatusOperacion().getDescripcion();
	}

	public static String getTitleDomicilia(ReporteBean ecb)
	{
		Cotizaciones cotiza = getCotizacion(ecb);
		if(cotiza==null || cotiza.getNumCuenta() == null )
			return "Referenciado";
		return "Domiciliacion";
	}

	public static String getDomicilia(ReporteBean ecb)
	{
		Cotizaciones cotiza = getCotizacion(ecb);
		if(cotiza==null || cotiza.getNumCuenta() == null )
			return "";
		return ecb.getEdoCuenta().getVwProsVehiculoCotizacion().getCotizaciones().getNumCuenta();
	}
	
	public static String getUltStatus(ReporteBean ecb)
	{
		return "";
	}
	 
	public static String getTpAmortiza(ReporteBean ecb, int tramo)
	{
		return ecb.getDetail().getCampana();
	}
	/*
	public static Double getComAper(ReporteBean ecb, int tramo)
	{
		//if(INICIAL == tramo)
		return ecb.getOpera().getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getComisionApertura();
	}
	
	public static String getTasa(ReporteBean ecb, int tramo)
	{
		return ecb.getOpera().getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getTasaBase() + " %";
	}
	*/
	public static String getCat(ReporteBean ecb, int tramo)
	{
		return ecb.getDetail().getCat() + "% sin IVA";
	}
/*	public static Double getMensual(ReporteBean ecb, int tramo)
	{
		if(INICIAL == tramo)
			return ecb.getOpera().getSol().getOperBean().getCot().getCot().getMensualidad();
		return ecb.getDetail().getMensualActual().doubleValue();
	}*/
	public static Double getComCed(ReporteBean ecb, int tramo)
	{
		//if(INICIAL == tramo)
		return ecb.getDetail().getComCedida();
		
	}
	/*
	public static Long getPlazo(ReporteBean ecb, int tramo)
	{
		if(INICIAL == tramo)
			return ecb.getOpera().getSol().getOperBean().getCot().getCot().getPlazo();
		return (long)ecb.getDetail().getPlazoActual();
	}
	*/
	public static String getFrecuencia(ReporteBean ecb, int tramo)
	{
		return "Mensual";
	}
	
	public static Date getFinContra(ReporteBean ecb, int tramo)
	{
		if(INICIAL == tramo)
			return ecb.getDetail().getFinContraInicio();
		return ecb.getDetail().getFinContraActual();
	}
	private static Cotizaciones getCotizacion(ReporteBean ecb)
	{
		if(ecb.getEdoCuenta() == null || ecb.getEdoCuenta().getVwProsVehiculoCotizacion() == null || 
			ecb.getEdoCuenta().getVwProsVehiculoCotizacion()== null)
			return null;
		return ecb.getEdoCuenta().getVwProsVehiculoCotizacion().getCotizaciones();
	}
	
	public static String getMoneda(ReporteBean ecb, int tramo)
	{
		Cotizaciones cotiza = getCotizacion(ecb);
		if(cotiza==null || cotiza.getCatTiposMoneda() == null ||cotiza.getCatTiposMoneda().getDescripcion() == null)
			return "";
		return ecb.getEdoCuenta().getVwProsVehiculoCotizacion().getCotizaciones().getCatTiposMoneda().getDescripcion();
	}
	
	public static double getMontoFinan(ReporteBean ecb)
	{
		if(ecb.getEdoCuenta()== null || ecb.getEdoCuenta().getVwMontoFinanciado() == null || 
			ecb.getEdoCuenta().getVwMontoFinanciado().getMonto() == null)
			return 0;
		return ecb.getEdoCuenta().getVwMontoFinanciado().getMonto();
	}
	
	public static String getContrato(ReporteBean ecb)
	{
		if(ecb.getEdoCuenta()== null || ecb.getEdoCuenta().getOperaciones()== null)
			return null;
		return ecb.getEdoCuenta().getOperaciones().getNumeroContrato();
	}
	
	public static Date getFechaFirma(ReporteBean ecb)
	{
		if(ecb.getEdoCuenta()== null || ecb.getEdoCuenta().getOperaciones()== null )
			return null;
		return ecb.getEdoCuenta().getOperaciones().getFechaFirma();
	}

	public static String getRFC(ReporteBean ecb)
	{
		if(ecb.getEdoCuenta() == null || ecb.getEdoCuenta().getVwClientesProspecto() == null || 
			ecb.getEdoCuenta().getVwClientesProspecto().getRfc() == null)
			return "";
		return ecb.getEdoCuenta().getVwClientesProspecto().getRfc();
	}
	
	public static String getCliente(ReporteBean ecb)
	{
		if(ecb.getEdoCuenta() == null || ecb.getEdoCuenta().getVwClientesProspecto() == null)
			return "";
		return Decora.getFullName(ecb.getEdoCuenta().getVwClientesProspecto());
	}
}
