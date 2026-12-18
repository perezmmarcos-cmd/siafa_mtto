package finanmadrid.comun.dominio.decora;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlSegCobra;

public class SegCobraDeco {
	
	public static String getCartera(SqlSegCobra nxt)
	{
		if( nxt.getId() == null || nxt.getId().getDetalleCartera() == null || nxt.getId().getDetalleCartera().getCartera() == null || nxt.getId().getDetalleCartera().getCartera().getDescripcion() == null)
			return "";
		return nxt.getId().getDetalleCartera().getCartera().getDescripcion();
	} 
	public static String getEmpresa(SqlSegCobra nxt)
	{
		if(nxt.getEmpresaCartera() == null || nxt.getEmpresaCartera().getNombre() == null)
			return "";
		return nxt.getEmpresaCartera().getNombre();
	}
	
	private static Operaciones getOper(SqlSegCobra nxt)
	{
		if(nxt.getId() == null || nxt.getId().getDetalleCartera() == null || nxt.getId().getDetalleCartera().getId() == null )
			return null;
		return nxt.getId().getDetalleCartera().getId().getOperaciones();
	}
	
	public static String getSldImpa(SqlSegCobra nxt)
	{
		if(nxt.getSaldosImpagados() == null || nxt.getSaldosImpagados().getSaldosImpagados() == null)
			return "";
		return Str.toMoneda(nxt.getSaldosImpagados().getSaldosImpagados().doubleValue());
	}
	
	public static String getContra(SqlSegCobra nxt)
	{
		Operaciones oper = getOper(nxt);
		if(oper == null || oper.getNumeroContrato() == null)
			return "";
		return oper.getNumeroContrato();
	}
	
	public static Long getIdOper(SqlSegCobra nxt)
	{
		Operaciones oper = getOper(nxt);
		if(oper == null || oper.getIdOper() == null)
			return 0L;
		return oper.getIdOper();
	}
	
	public static Personable getPerson(SqlSegCobra nxt)
	{
		if(nxt == null || nxt.getId() == null )
			return null;
		return nxt.getId().getVwClientesProspecto();
	}
}
