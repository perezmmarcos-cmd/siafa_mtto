package finanmadrid.comun.dominio.decora;

import java.util.Date;

import finanmadrid.beans.consulta.expediente.ProfileConstants;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuenta;

/**
 * objeto decorador de registros del estado de cuenta
 * @author jbaldera
 * @see finanmadrid.persistencia.pojo.FmatfTEstadoCuenta
 */
public class MovtoECDeco 
{	
	private static boolean isReverse(FmatfTEstadoCuenta movto)
	{
		if(movto.getReverso() != null && movto.getReverso().intValue() == 2)
			return true;
		return false;
	}
	
	public static Date getDateValor(FmatfTEstadoCuenta movto)
	{
		return movto.getFechaValor();
	}

	public static Date getDate(FmatfTEstadoCuenta movto)
	{
		if(movto.getFmatfTMovtosEstadoCuenta() != null && movto.getFmatfTMovtosEstadoCuenta().getIdMvtoEstadoCuenta() != null)
		{
			switch(ProfileConstants.Movtos.getMovtoId(movto.getFmatfTMovtosEstadoCuenta().getIdMvtoEstadoCuenta()))
			{
				case ALTA:
					return movto.getId().getOperaciones().getFechaFirma();
				case FACTURA:
					//return movto.getAmortizaciones();
					break;
				case COBRO:
						if(movto.getDetCobros() != null && movto.getDetCobros().getCobros()!= null)
							return movto.getDetCobros().getCobros().getFechaCobro();
					break;
			}
		}
		return null;
	}

	public static String getPerson(FmatfTEstadoCuenta movto)
	{
		if(movto.getCatUsuarios() == null || movto.getCatUsuarios().getUsuario() == null)
			return "";
		return movto.getCatUsuarios().getUsuario();
		/*
		Long usr = null;
		if(movto.getBitContabilidad() != null)
			usr = movto.getBitContabilidad().getAudUsuario();
		DetCobros dc = getDetCobro(movto);
		if(usr == null && dc != null )
			usr = dc.getAudUsuario();
		if(usr == null)
			return "";
		CatUsuariosExtDAO cudao = new CatUsuariosExtDAO();
		CatUsuarios cu = cudao.findById(usr);
		if(cu == null)
			return "";
		return cu.getUsuario();
		*/
	}
	
	public static String getMovimiento(FmatfTEstadoCuenta movto)
	{
		String cade = "";
		if(isReverse(movto))
		{
			cade += "REV. ";
		}
		if(movto.getFmatfTMovtosEstadoCuenta() != null && movto.getFmatfTMovtosEstadoCuenta().getDescripcion() != null)
		{
			return cade + movto.getFmatfTMovtosEstadoCuenta().getDescripcion();
		}
		return cade;
	}
	
	public static Long getRecibo(FmatfTEstadoCuenta movto)
	{
		return movto.getNumeroRecibo();
	}
	/*
	public static DetCobros getDetCobro(FmatfTEstadoCuenta movto)
	{
		if(movto.getCobrosAmortizacion() != null)
			return movto.getCobrosAmortizacion().getId().getDetCobros();
		if(movto.getCobrosPenalizacion() != null)
			return movto.getCobrosPenalizacion().getId().getDetCobros();
		if(movto.getReversoAmortiza() != null)
			return movto.getReversoAmortiza().getId().getDetCobros();
		return null;
	}
	*/
	public static String getActua(FmatfTEstadoCuenta movto)
	{
		if(movto.getDetCobros() != null && movto.getDetCobros().getCobros() != null && movto.getDetCobros().getCobros().getCatBancos() != null && 
			movto.getDetCobros().getCobros().getArchivo() != null)
		{
			return movto.getDetCobros().getCobros().getArchivo();//CatBancos().getDescripcion();
		}	
		return "";
	}
	/*
	private static String getDescTar(FmatfTEstadoCuenta movto)
	{
		if(movto.getCatTipoAplicacionCobro() != null)
		{
			return movto.getCatTipoAplicacionCobro().getDescripcion();
		}
		return "";
	}
	*/
	public static String getDesc(FmatfTEstadoCuenta movto)
	{
		if(movto.getCatTipoAplicacionCobro() != null)
		{
			return movto.getCatTipoAplicacionCobro().getDescripcion();
		}
		return "";
	}

	public static Double getCapital(FmatfTEstadoCuenta movto)
	{
		if(movto.getAmortizacion() != null)
			return (isReverse(movto)? -1:1) * movto.getAmortizacion();
		return 0d;
	}
	
	public static double getInteres(FmatfTEstadoCuenta movto)
	{
		if(movto.getInteres() != null)
			return (isReverse(movto)? -1:1) * movto.getInteres();
		return 0d;
	}
	
	public static double getIva(FmatfTEstadoCuenta movto)
	{
		if(movto.getIva() != null)
			return (isReverse(movto)? -1:1) * movto.getIva();
		return 0d;
	}
/*
	public static String getComisiones(FmatfTEstadoCuenta movto)
	{
		double comis = 0;
		if(movto.getId().getCatProcesos() != null && movto.getId().getCatProcesos().getIdProceso() != null)
		{
			if(movto.getId().getCatProcesos().getIdProceso().intValue() == 1)
			{
			}else if(movto.getId().getCatProcesos().getIdProceso().intValue() == 2){
				if(movto.getCobrosAmortizacion() != null)
				{
					comis = movto.getAmortizaciones().getComisionCedida() + movto.getAmortizaciones().getComisionApertura();
				}
				if(movto.getReversoAmortiza() != null)
				{
					comis = -1 * movto.getReversoAmortiza().getComisionCedida() + movto.getReversoAmortiza().getComisionApertura();
				}
			}else if(movto.getId().getCatProcesos().getIdProceso().intValue() == 6){
			}
		}
		return Parser.toFmtMoneda(comis);
	}
*/
	public static Double getMoratorio(FmatfTEstadoCuenta movto)
	{
		double pmora = 0;
		if(movto.getMoratorio() != null)
			pmora = (isReverse(movto)? -1:1) * movto.getMoratorio();
		return pmora;
	}

	public static String getIvaMoratorio(FmatfTEstadoCuenta movto)
	{
		double ivaMora = 0;
		if(movto.getIvaMora() != null)
			ivaMora = (isReverse(movto)? -1:1) * movto.getIvaMora();
		return Parser.toFmtMoneda(ivaMora);
	}

	public static Double getMonto(FmatfTEstadoCuenta movto)
	{
		double monto = 0;
		if(movto.getImporteTotal() != null)
			monto = (isReverse(movto)? -1:1) * movto.getImporteTotal();
		return monto;
	}

	public static Double getNoVence(FmatfTEstadoCuenta movto)
	{
		return movto.getSaldoCapNoVencido();
	}

	public static Double getVencido(FmatfTEstadoCuenta movto)
	{
		return movto.getSaldoCapVencido();
	}
	
	public static String getContrato(FmatfTEstadoCuenta movto)
	{
		return movto.getId().getOperaciones().getNumeroContrato();
	}
	/*
	public static String getDemora(FmatfTEstadoCuenta movto)
	{
		double mora = 0;
		if(movto.getId().getCatProcesos() != null && movto.getId().getCatProcesos().getIdProceso() != null)
		{
			if(movto.getId().getCatProcesos().getIdProceso().intValue() == 1)
			{
			}else if(movto.getId().getCatProcesos().getIdProceso().intValue() == 2){
				if(movto.getCobrosPenalizacion() != null)
				{
					mora = movto.getCobrosPenalizacion().getId().getPenalizaciones().getImporte();
				}
				if(movto.getReversoAmortiza() != null)
				{
				}
			}else if(movto.getId().getCatProcesos().getIdProceso().intValue() == 6){
			}
		}		
		return Parser.toFmtMoneda(mora);
	}
	*/
}
