package finanmadrid.comun.dominio.decora;

import java.text.DecimalFormat;
import java.util.Calendar;
import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.VwNextDomicilia;
import finanmadrid.persistencia.pojo.VwNextDomicilia2;

public class OperaDeco 
{
	public static Double getPrimaNeta(VwNextDomicilia nx)
	{
		Double valor = 0D;
		if(nx.getSaldoAmortiza() != null)
			valor += nx.getSaldoAmortiza();
		if(nx.getSaldoInteres() != null)
			valor += nx.getSaldoInteres();
		if(nx.getSaldoIva() != null)
			valor += nx.getSaldoIva();
		if(nx.getSaldoIvaPenalizacion() != null)
			valor += nx.getSaldoIvaPenalizacion();
		if(nx.getSaldoPenalizacion() != null)
			valor += nx.getSaldoPenalizacion();
		return valor;
	}
	public static Double getPrimaNeta(VwNextDomicilia2 nx)
	{
		Double valor = 0D;
		if(nx.getSaldoAmortiza() != null)
			valor += nx.getSaldoAmortiza();
		if(nx.getSaldoInteres() != null)
			valor += nx.getSaldoInteres();
		if(nx.getSaldoIva() != null)
			valor += nx.getSaldoIva();
		if(nx.getSaldoIvaPenalizacion() != null)
			valor += nx.getSaldoIvaPenalizacion();
		if(nx.getSaldoPenalizacion() != null)
			valor += nx.getSaldoPenalizacion();
		if(nx.getSaldoComision() != null)
			valor += nx.getSaldoComision();
		if(nx.getSaldoIvaComision() != null)
			valor += nx.getSaldoIvaComision();
		return valor;
	}
	
	public static String num2Dec(Double valor)
	{
		if(valor == null)
			return "0.00";
		DecimalFormat format = new DecimalFormat("###########0.00");
		return format.format(valor);
	}
	
	public static String getReference(VwNextDomicilia nx)
	{
		return Parser.rpad(nx.getId().getAmortizaciones().getId().getOperaciones().getReferenciaUnica(), ' ', 40);
	}
	public static String getReference(VwNextDomicilia2 nx)
	{
		return Parser.rpad(nx.getReferenciaUnica(), ' ', 40);
	}
	
	public static Double getTaxes(VwNextDomicilia nx)
	{
		Double valor = 0D;
		if(nx.getSaldoIva() != null)
			valor += nx.getSaldoIva();
		if(nx.getSaldoIvaPenalizacion() != null)
			valor += nx.getSaldoIvaPenalizacion();

		return valor;
	}
	public static Double getTaxes(VwNextDomicilia2 nx)
	{
		Double valor = 0D;
		if(nx.getSaldoIva() != null)
			valor += nx.getSaldoIva();
		if(nx.getSaldoIvaPenalizacion() != null)
			valor += nx.getSaldoIvaPenalizacion();

		return valor;
	}
	public static Date getVence(Object vo)
	{
		if(vo == null)
			return null;
		Date date = null;
		if(vo instanceof Date)
		{
			date = (Date)vo;
		} else if(vo instanceof Amortizaciones) {
			date = ((Amortizaciones)vo).getFechaFin();
		} else if(vo instanceof VwNextDomicilia) {
			date = ((VwNextDomicilia)vo).getId().getAmortizaciones().getFechaFin();
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return cal.getTime();		
	}
}
