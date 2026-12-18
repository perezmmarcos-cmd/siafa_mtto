package finanmadrid.beans.activacion;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.bussiness.Calculate;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.Amortizaciones;

public class AmortizacionBean extends ValidatorForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private List<Amortizaciones> amortiza = new ArrayList<Amortizaciones>();
	private Date[] getVenceDates()
	{
		Date vences[] = new Date[2];
		vences[0] = Calculate.venceAmor(amortiza.get(0)); 
		vences[1] = Calculate.venceAmor(amortiza.get(amortiza.size()-1));
		return vences;
	}
	public String getVence()
	{
		return getVence("al");
	}
	
	public String getVence(String conca)
	{
		if(amortiza == null || amortiza.size() == 0)
			return "";
		Date vence[] = getVenceDates();
		return Parser.shDate(vence[0]) + " " + conca + " " + Parser.shDate(vence[1]);
	}
	
	public String getVenceField(int field, int inx)
	{
		if(inx == -1)
			inx = amortiza.size()-1;
		if(amortiza == null || amortiza.size() <= inx)
			return "";
		return Parser.getDate(field,Calculate.venceAmor(amortiza.get(inx)));
	}
	
	public String getVenceAmor(int inx)
	{
		return Parser.shDate(getDVenceAmor(inx));
	}

	public Date getDVenceAmor(int inx)
	{
		if(amortiza == null)
			return null;
		if(inx < 0)
			inx = amortiza.size()-1;
		if(amortiza.size() <= inx || inx < 0)
			return null;
		return Calculate.venceAmor(amortiza.get(inx));
	}

	public double getTotalBy(int field)
	{
		double monto=0;
		for(int i=0;i< amortiza.size();i++)
		{
			Amortizaciones pago = (Amortizaciones) amortiza.get(i);
			if(field == 0)
				monto += pago.getInsoluto();
			if(field == 1)
				monto += pago.getAmortizacion();
			if(field == 2)
				monto += pago.getInteres();
			if(field == 3)
				monto += pago.getIva();
			if(field == 4)
				monto += pago.getExtra();
			if(field == 5)
				monto += pago.getAmortizacion() + pago.getInteres() + pago.getIva()+ pago.getExtra();
		}
		return Parser.round(monto);
	}
	public List<Amortizaciones> getAmortiza() {
		return amortiza;
	}
	public void setAmortiza(List<Amortizaciones> amortiza) {
		this.amortiza = amortiza;
	}
	public String getMontoPay(int i)
	{
		if(i== -1)
			i = amortiza.size()-1;
		if(i<0 || i>=amortiza.size())
			return Str.toMoneda(0);
		Amortizaciones pago = (Amortizaciones) amortiza.get(i);
		return Str.toMoneda(pago.getAmortizacion() + pago.getInteres() + pago.getIva()+ pago.getExtra());
	}
}
