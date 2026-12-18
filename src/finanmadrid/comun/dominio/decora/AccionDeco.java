package finanmadrid.comun.dominio.decora;

import java.util.Date;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.beans.cobranza.Cobrable;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.SqlAcciones;
import finanmadrid.persistencia.pojo.SqlAccionesCobranza;
import finanmadrid.persistencia.pojo.SqlAccionesPendientes;
import finanmadrid.persistencia.pojo.SqlCobranzaResume;
import finanmadrid.persistencia.pojo.SqlSiguePendiente;

public class AccionDeco
{
	public static boolean isRpt(SqlAccionesCobranza acc)
	{
		if(acc.getAccionesCobranza()!= null && acc.getAccionesCobranza().getCatActividadCobranza()!= null && 
			acc.getAccionesCobranza().getCatActividadCobranza().getIdActividad()!= null && 
			acc.getAccionesCobranza().getCatActividadCobranza().getIdActividad().intValue()== 1)
			return false;
		return true;
	}
	public static boolean isRptAcciones(SqlAcciones acc)
	{
		if(acc.getAccionesCobranza()!= null && acc.getAccionesCobranza().getCatActividadCobranza()!= null && 
			acc.getAccionesCobranza().getCatActividadCobranza().getIdActividad()!= null && 
			acc.getAccionesCobranza().getCatActividadCobranza().getIdActividad().intValue()== 1)
			return false;
		return true;
	}	
	
	public static String getContrato(Cobrable acc)
	{
		if(acc == null)
			return "";
		Operaciones oper = null;
		if(acc instanceof SqlAccionesCobranza)
		{
			if(((SqlAccionesCobranza)acc).getId() != null)
			{
				oper = ((SqlAccionesCobranza)acc).getId().getOperaciones();
			}	
		}else if (acc instanceof SqlSiguePendiente){
			oper = ((SqlSiguePendiente)acc).getOperaciones();
		}
		if(oper == null  || oper.getNumeroContrato()== null)
			return "";	
		return oper.getNumeroContrato();
	}
	
	public static String getContratoPendientes(final SqlAccionesPendientes acc)
	{
		if(acc == null)
			return "";
		if(acc.getRelDetalleCartera() == null)
			return "";
		if(acc.getRelDetalleCartera().getDetalleCartera() == null)
			return "";
		if(acc.getRelDetalleCartera().getDetalleCartera().getId() == null)
			return "";
		if(acc.getRelDetalleCartera().getDetalleCartera().getId().getOperaciones() == null)
			return "";
		return acc.getRelDetalleCartera().getDetalleCartera().getId().getOperaciones().getNumeroContrato();
	}
	
	public static String getUsuarioPendientes(SqlAccionesPendientes acc)
	{
		if(acc == null)
			return "";
		if(acc.getCobrador() == null)
			return "";
		return acc.getCobrador().getCatUsuarios().getUsuario();
	}
	public static String getEmpresaPendientes(SqlAccionesPendientes acc)
	{
		if(acc == null)
			return "";
		if(acc.getEmpresaCartera() == null)
			return "";
		return acc.getEmpresaCartera().getNombre();
	}
	public static String getCarteraPendientes(SqlAccionesPendientes acc)
	{
		if(acc == null)
			return "";
		if(acc.getCartera() == null)
			return "";
		return acc.getCartera().getDescripcion();
	}	
	public static String getPersonaPendientes(SqlAccionesPendientes acc)
	{
		if(acc == null)
			return "";
		if(acc.getId() == null)
			return "";
		return Decora.getFullName(acc.getId().getVwClientesProspecto());
	}
	public static String getFechaGestionPendientes(SqlAccionesPendientes acc)
	{
		if(acc == null)
			return "";
		if(acc.getNextGestion() == null)
			return "";
		return  Parser.shDate(acc.getNextGestion());
	}	
	public static String getCliente(Cobrable acc)
	{
		if(acc == null)
			return "";
		Personable person = null;
		if(acc instanceof SqlAccionesCobranza)
		{
			if(((SqlAccionesCobranza)acc).getId()!= null || ((SqlAccionesCobranza)acc).getId().getOperaciones()!= null && 
				((SqlAccionesCobranza)acc).getId().getOperaciones().getProspectoOperaciones()!= null &&
				((SqlAccionesCobranza)acc).getId().getOperaciones().getProspectoOperaciones().getIdProsOper()!= null)
			{		
				VwClientesProspectoExtDAO vwcpdao = new VwClientesProspectoExtDAO();
				person = vwcpdao.findById(((SqlAccionesCobranza)acc).getId().getOperaciones().getProspectoOperaciones().getIdProsOper());
			}
		}else if (acc instanceof SqlSiguePendiente){
			person = (SqlSiguePendiente)acc;
		}
		return Decora.getFullName(person);
	}
/*	
	public static String getAccionCobra(SqlAccionesCobranza acc)
	{	
		return acc.getLnkActividad();
	}
	
	public static String getRespClient(SqlAccionesCobranza acc)
	{
		return acc.getLnkResp();
	}
	
	public static String getSeguimiento(SqlAccionesCobranza acc)
	{
		if(acc.getAccionesCobranza()==null || acc.getAccionesCobranza().getCatSeguimientoCobranza()==null || 
			acc.getAccionesCobranza().getCatSeguimientoCobranza().getDescripcion()==null)
			return "";
		return acc.getAccionesCobranza().getCatSeguimientoCobranza().getDescripcion();
	}
	
	public static String getComments(SqlAccionesCobranza acc)
	{
		if(acc.getAccionesCobranza()==null || acc.getAccionesCobranza().getComentario()==null)
			return "";
		return acc.getAccionesCobranza().getComentario();	
	}
	*/
	public static String getUser(Cobrable acc)
	{
		if(acc == null)
			return "";
		CatUsuarios user = null;
		if(acc instanceof SqlAccionesCobranza)
		{
			if(((SqlAccionesCobranza)acc).getAccionesCobranza() != null)
				user = ((SqlAccionesCobranza)acc).getAccionesCobranza().getCatUsuarios();
		}else if (acc instanceof SqlSiguePendiente){
			if(((SqlSiguePendiente)acc).getCobradores() != null)
				user = ((SqlSiguePendiente)acc).getCobradores().getCatUsuarios();
		}
		if(user == null || user.getUsuario() == null)
			return "";
		return user.getUsuario();
	}
	
	public static String getFechaGestion(Cobrable acc)
	{
		if(acc == null)
			return "";
		Date date = null;
		if(acc instanceof SqlAccionesCobranza)
		{
			if(((SqlAccionesCobranza)acc).getAccionesCobranza() != null)
				date = ((SqlAccionesCobranza)acc).getAccionesCobranza().getFecha();	
		}else if (acc instanceof SqlSiguePendiente){
			date = ((SqlSiguePendiente)acc).getFechaGestion();
		}
		return Parser.shDate(date);
	}
	
	public static String getFechaGestionRptCobranza(SqlCobranzaResume acc)
	{
		if(acc == null)
			return "";
		Date date = null;
		if(acc instanceof SqlCobranzaResume)
		{
			if(((SqlCobranzaResume)acc) != null)
				date = ((SqlCobranzaResume)acc).getUltimoPago();	
		}else if (acc instanceof SqlCobranzaResume){
			date = ((SqlCobranzaResume)acc).getUltimoPago();
		}
		return Parser.shDate(date);
	}
	
	
	/*
	public static String getUser(SqlAccionesCobranza acc)
	{
		if(acc.getAccionesCobranza()==null || acc.getAccionesCobranza().getCatUsuarios()==null || 
			acc.getAccionesCobranza().getCatUsuarios().getUsuario()==null)
			return "";
		return acc.getAccionesCobranza().getCatUsuarios().getUsuario();
	}
	*/
	public static double getMontoCarte(SqlAccionesCobranza acc)
	{
		double solve =0;
		if(acc != null && acc.getRelDetalleCartera() != null && acc.getRelDetalleCartera().getDetalleCartera() != null && 
			acc.getRelDetalleCartera().getDetalleCartera().getMonto() != null)
			solve += acc.getRelDetalleCartera().getDetalleCartera().getMonto();
		return solve;
	}
	
	public static double getMontoCarteAcciones(RelDetalleCartera relDetalleCartera)
	{
		double solve =0;
		if(relDetalleCartera != null && relDetalleCartera != null && relDetalleCartera.getDetalleCartera() != null && 
				relDetalleCartera.getDetalleCartera().getMonto() != null)
			solve += relDetalleCartera.getDetalleCartera().getMonto();
		return solve;
	}
	
	public static String getEmpreCarte(Cobrable acc)
	{
		if(acc == null || acc.getEmpresasCartera() == null || acc.getEmpresasCartera().getNombre() == null)
			return "";
		 return acc.getEmpresasCartera().getNombre();
	}
	
	public static String getCarte(Cobrable acc)
	{
		if(acc == null)
			return "";
		Cartera carte = null;
		if(acc instanceof SqlAccionesCobranza)
		{
			SqlAccionesCobranza sac = (SqlAccionesCobranza)acc;
			if(sac.getRelDetalleCartera()!=null && sac.getRelDetalleCartera().getDetalleCartera()!=null && sac.getRelDetalleCartera().getDetalleCartera().getId()!=null)
				carte = sac.getRelDetalleCartera().getDetalleCartera().getCartera();
		}else if (acc instanceof SqlSiguePendiente){
			carte = ((SqlSiguePendiente)acc).getCartera();
		}
		if(carte==null || carte.getDescripcion()==null)
			return "";
		return carte.getDescripcion();
	}
	
	public static double getPago(SqlAccionesCobranza acc)
	{
		double solve = 0;
		if(acc.getDetCobros()!= null && acc.getDetCobros().getFechaAplicacion() != null && 
			acc.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() != 13)
			solve +=acc.getDetCobros().getImpCobro();
		return solve;
	}
/*	public static double getPagoAcciones(DetCobros detCobros)
	{
		double solve = 0;
		if(detCobros!= null && detCobros.getFechaAplicacion() != null && 
				detCobros.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() != 13)
			solve +=detCobros.getImpCobro();
		return solve;
	}	
*/
	public static double getPagoAcciones(SqlAcciones acc)
	{
		if(acc.getPago()== null)
			return 0;
		return acc.getPago();
	}	

	public static double getReverso(SqlAccionesCobranza acc)
	{
		double solve = 0;
		if(acc.getDetCobros()!= null && acc.getDetCobros().getFechaAplicacion() != null && 
			acc.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 13)
			solve +=acc.getDetCobros().getImpCobro();
		return solve;
	}
	/*public static double getReversoAcciones(DetCobros detCobros)
	{
		double solve = 0;
		if(detCobros!= null &&detCobros.getFechaAplicacion() != null && 
				detCobros.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro().intValue() == 13)
			solve +=detCobros.getImpCobro();
		return solve;
	}*/	
	public static double getReversoAcciones(SqlAcciones acc)
	{
		if(acc.getReverso()== null)
			return 0;
		return acc.getReverso();
	}
	public static String getRespuestaClienteAcciones(final SqlAcciones acc)
	{
		if(acc.getAccionesCobranza().getCatRespuestaCliente()==null)
		{
			return "";
		}
		if(acc.getAccionesCobranza().getCatRespuestaCliente().getDescripcion()== null ||
				acc.getAccionesCobranza().getCatRespuestaCliente().getDescripcion().equals(""))
		{
			return "";
		}
		else
	    {
		return acc.getAccionesCobranza().getCatRespuestaCliente().getDescripcion();
		}
	}
	public static String getRespuestaSeguimientoAcciones(final SqlAcciones acc)
	{
		if(acc.getAccionesCobranza().getCatSeguimientoCobranza()==null)
		{
			return "";
		}
		if(acc.getAccionesCobranza().getCatSeguimientoCobranza().getDescripcion()== null || 
				acc.getAccionesCobranza().getCatSeguimientoCobranza().getDescripcion().equals(""))
		{
			return "";
		}
		else
		{
		return acc.getAccionesCobranza().getCatSeguimientoCobranza().getDescripcion();
		}
	}	
	
	public static String getComentarioAcciones(final SqlAcciones acc)
	{
		if(acc.getAccionesCobranza() == null || !Parser.isCad(acc.getAccionesCobranza().getComentario()))
		{
			return "";
		}
		return acc.getAccionesCobranza().getComentario();		
	}
	public static String getContratoAcciones(final SqlAcciones acc)
	{
		if(acc == null)
			return "";
		if(acc.getRelDetalleCartera() == null)
			return "";
		if(acc.getRelDetalleCartera().getDetalleCartera() == null)
			return "";
		if(acc.getRelDetalleCartera().getDetalleCartera().getId() == null)
			return "";
		if(acc.getRelDetalleCartera().getDetalleCartera().getId().getOperaciones() == null)
			return "";
		return acc.getRelDetalleCartera().getDetalleCartera().getId().getOperaciones().getNumeroContrato();
	}
	
	public static String getPersonaAcciones(SqlAcciones acc)
	{
		if(acc == null)
			return "";
		if(acc.getVwClientesProspecto() == null)
			return "";
		return Decora.getFullName(acc.getVwClientesProspecto());
	}
	public static String getFechaGestionAcciones(SqlAcciones acc)
	{
		if(acc == null)
			return "";
		if(acc.getAccionesCobranza() == null)
			return "";
		return  Parser.shDate(acc.getAccionesCobranza().getFecha());
	}	
	
}
