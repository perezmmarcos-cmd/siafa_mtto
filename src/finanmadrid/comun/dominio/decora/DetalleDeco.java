package finanmadrid.comun.dominio.decora;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.persistencia.pojo.Cotizaciones;

/**
 * detalle de operaciones
 * @author jbaldera
 *
 */
public class DetalleDeco 
{
	public static double getMensualVigente(ConsultaDetalleBean vo)
	{
		if(vo == null || vo.getMensualActual() == null)
			return 0;
		return vo.getMensualActual().doubleValue();
	}
	
	public static Cotizaciones getCotizacion(OperacionBean vo)
	{
		if(vo == null || vo.getSol() == null || vo.getSol().getOperBean() == null || vo.getSol().getOperBean().getCot() == null)
			return null;
		return vo.getSol().getOperBean().getCot().getCot();
	}
	public static double getMensualContrato(OperacionBean vo)
	{
		Cotizaciones cotiza = getCotizacion(vo);
		if(cotiza == null || cotiza.getMensualidad() == null)
			return 0;
		return vo.getSol().getOperBean().getCot().getCot().getMensualidad();
	}
	
	public static double getTasa(OperacionBean vo)
	{
		Cotizaciones cotiza = getCotizacion(vo);
		if(cotiza == null || cotiza.getCondicionesTarifa() == null || cotiza.getCondicionesTarifa().getTasaBase() == null )
			return 0;
		return cotiza.getCondicionesTarifa().getTasaBase();
	}
	
	public static String getTarifa(OperacionBean vo)
	{
		Cotizaciones cotiza = getCotizacion(vo);
		if(cotiza == null || cotiza.getCondicionesTarifa() == null || cotiza.getCondicionesTarifa().getCatTarifas() == null || 
			cotiza.getCondicionesTarifa().getCatTarifas().getNombre() == null)
			return "";
		return cotiza.getCondicionesTarifa().getCatTarifas().getNombre();
	}

	public static int getPlazo(OperacionBean vo)
	{
		Cotizaciones cotiza = getCotizacion(vo);
		if(cotiza == null || cotiza.getPlazo()== null)
			return 0;
		return cotiza.getPlazo().intValue();
	}
}
