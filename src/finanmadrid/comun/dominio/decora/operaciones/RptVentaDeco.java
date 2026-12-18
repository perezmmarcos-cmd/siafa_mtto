package finanmadrid.comun.dominio.decora.operaciones;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlRptVenta;
import finanmadrid.persistencia.pojo.SqlRsmVenta;

public class RptVentaDeco 
{
	public static String getContrato(SqlRptVenta srv)
	{
		if(srv == null || srv.getId() == null || srv.getId().getOperaciones() == null || 
			srv.getId().getOperaciones().getNumeroContrato() == null)
			return "";
		return srv.getId().getOperaciones().getNumeroContrato();		
	}
		
	public static String getFechaActivacion(SqlRptVenta srv)
	{
		if(srv == null || srv.getId() == null || srv.getId().getOperaciones() == null)
			return "";
		return Parser.shDate(srv.getId().getOperaciones().getFechaActivacion());
	}
	
	
	
	public static String getTipoAseguradora(SqlRptVenta srv) {
		if(srv == null || srv.getId() == null || srv.getId().getOperaciones() == null || srv.getId().getOperaciones().getProspectoOperaciones() == null 
						|| srv.getId().getOperaciones().getProspectoOperaciones().getFmatfTCatTipoPoliza() == null || srv.getId().getOperaciones().getFmatfTCatAseguradoras() == null)
			return "";
		
		if (srv.getId().getOperaciones().getFmatfTCatAseguradoras().getIdAseguradora() == 2) {
			return srv.getId().getOperaciones().getProspectoOperaciones().getFmatfTCatTipoPoliza().getDescripcion();
		} else {
			return "OTROS";
		}
	}
	
	public static String getCliente(SqlRptVenta srv)
	{
		return Decora.getFullName(srv);
	}
		
	public static String getPrescriptor(SqlRptVenta srv)
	{
		DatosPerNiveles dpn = srv.getDatosNivel5();
		if(dpn == null)
			dpn = srv.getDatosNivel4();
		if(dpn == null)
			dpn = srv.getDatosNivel3();
		return Decora.getFullName(dpn);
	}
		
	public static String getAsesor(SqlRptVenta srv)
	{
		return Decora.getFullName(srv.getDatosNivel2());
	}
		
	public static String getProveedor(SqlRptVenta srv)
	{
		if(srv == null || srv.getCatProveedores() == null || srv.getCatProveedores().getNombre() == null)
			return "";
		return srv.getCatProveedores().getNombre();
	}	

	public static Double getTasa(SqlRptVenta srv)
	{
		if(srv == null || srv.getCotizaciones() == null || srv.getCotizaciones().getCondicionesTarifa() == null || 
			srv.getCotizaciones().getCondicionesTarifa().getTasaBase() == null)
			return 0d;
		return srv.getCotizaciones().getCondicionesTarifa().getTasaBase();
	}
		
	public static Long getPlazo(SqlRptVenta srv)
	{
		if(srv == null || srv.getCotizaciones() == null || srv.getCotizaciones().getPlazo() == null)
			return 0l;
		return srv.getCotizaciones().getPlazo();
	}

	public static Double getMontoFinanciado(SqlRptVenta srv)
	{
		if(srv == null || srv.getMontoFinanciado() == null)
			return 0d;
		return srv.getMontoFinanciado();		
	}
	
	public static String getCoordina(SqlRsmVenta srv) 
	{
		if(srv == null)
			return "";
		return Decora.getFullName(srv.getDatosNivel1());
	}
	
	public static Long getOperaciones(SqlRsmVenta srv) 
	{
		if(srv == null || srv.getOperaciones() == null) 
			return 0l;
		return srv.getOperaciones();
	}
	
	public static Double getMontoFinanciado(SqlRsmVenta srv) 
	{
		if(srv == null || srv.getMontoFinanciado() == null)
			return 0d;
		return srv.getMontoFinanciado();
	}
	
	public static Double getTasa(SqlRsmVenta srv) 
	{
		if(srv == null || srv.getTasa() == null)
			return 0d;
		return srv.getTasa();
	}
	
	public static Double getPlazo(SqlRsmVenta srv) 
	{
		if(srv == null || srv.getPlazo() == null)
			return 0d;
		return srv.getPlazo();
	}
}
