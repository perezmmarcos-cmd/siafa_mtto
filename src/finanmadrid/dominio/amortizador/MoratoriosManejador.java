package finanmadrid.dominio.amortizador;

import finanmadrid.comun.dominio.DataHard;


public class MoratoriosManejador extends AmortizadorManejador
{
	
	public static double mkDoubleRate(double monto, int dias, double tasa, double iva)
	{
		return (monto * dias * 2 * tasa /360) * (1 + iva);
	}
	
	public static double mkTenRate(double monto)
	{
		return monto * DataHard.DEMORA_X_MENSUAL;
	}
	
//	private static Object[] dateRate(SqlAmortizaciones amortiza)
//	{
//		Object solve[] = new Object[3];
//		solve[0] = false;
//		solve[1] = Calendar.getInstance();
//		solve[2] = Calendar.getInstance();
//		((Calendar)solve[1]).setTime(AmortizaDeco.getExige(amortiza.getAmortizaciones()));
//		if(amortiza != null && amortiza.getDetCobros() != null && amortiza.getDetCobros().getCobros() != null && 
//			amortiza.getDetCobros().getCobros().getFechaCobro() != null)
//			((Calendar)solve[2]).setTime(amortiza.getDetCobros().getCobros().getFechaCobro());
//		if(!((Calendar)solve[2]).after(((Calendar)solve[1])))
//			return solve;
//		solve[0] = true;
//		return solve;
//	}
	
//	public static double mkDoubleRate(SqlAmortizaciones amortiza)
//	{
//		double debt = Parser.round(AmortizaDeco.getDebtContra(amortiza));
//		if(debt == 0)
//			return 0;
//		Object rate[] = dateRate(amortiza);
//		if(!(Boolean)rate[0])
//			return 0;
//		if(amortiza == null || amortiza.getAmortizaciones() == null || amortiza.getAmortizaciones().getId() == null || 
//			amortiza.getAmortizaciones().getId().getOperaciones() == null || 
//			amortiza.getAmortizaciones().getId().getOperaciones().getProspectoOperaciones() == null ||
//			amortiza.getAmortizaciones().getId().getOperaciones().getProspectoOperaciones().getIdProsOper() == null)
//			return 0;
//		VwProsVehiculoCotizacionExtDAO vpvcdao = new VwProsVehiculoCotizacionExtDAO();
//		VwProsVehiculoCotizacion vpvc = 
//			vpvcdao.findByPOper(amortiza.getAmortizaciones().getId().getOperaciones().getProspectoOperaciones().getIdProsOper());
//		if(vpvc == null || vpvc.getCotizaciones() == null || vpvc.getCotizaciones().getCondicionesTarifa() == null || 
//			vpvc.getCotizaciones().getCondicionesTarifa().getTasaBase() == null  || vpvc.getCotizaciones().getCatIva() == null || 
//			vpvc.getCotizaciones().getCatIva().getValor() == null)
//			return 0;
//		return mkDoubleRate(debt, Parser.calculate((Calendar)rate[1],(Calendar)rate[2]),
//			vpvc.getCotizaciones().getCondicionesTarifa().getTasaBase()/100,  vpvc.getCotizaciones().getCatIva().getValor());
//	}
	
//	public static double mkTenRate(SqlAmortizaciones amortiza)
//	{
//		double debt = Parser.round(AmortizaDeco.getDebtContra(amortiza));
//		if(debt == 0)
//			return 0;
//		Object rate[] = dateRate(amortiza);
//		if(!(Boolean)rate[0])
//			return 0;
//		return mkTenRate(debt);
//	}
}