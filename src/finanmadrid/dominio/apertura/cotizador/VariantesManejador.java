package finanmadrid.dominio.apertura.cotizador;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.amortizador.AmortizadorManejador;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.forms.apertura.cotizador.VariantesForm;
import finanmadrid.persistencia.ext.dao.RelTarifaVarianteExtDAO;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVarianteId;

public class VariantesManejador extends AmortizadorManejador
{
	private transient RelTarifaVarianteExtDAO relTVDAO = new RelTarifaVarianteExtDAO();
	
	public boolean chgVarias(ValueObject vo) //there are plans
	{
		VariantesForm bean = (VariantesForm) vo;
		Long tpPerson = Parser.mkLong(bean.getTipoPersona());
		if(tpPerson == null || tpPerson == 2)
		{
			return false;
		}
		if(lstPlans(bean))
			rsExtPay(bean.getPagos());
		if(bean.getPlanes() == null || bean.getPlanes().size() == 0)
			return false;
		return true;
	}
	
	private boolean lstPlans(VariantesForm bean)
	{
		boolean rstPays = true;
		Long tarifa = Parser.mkLong(bean.getTarifa());
		if(tarifa == null)
			return rstPays;
		RelTarifaVariante rel = new RelTarifaVariante();
		rel.setId(new RelTarifaVarianteId());
		rel.getId().setCveTarifa(tarifa);
		List<RelTarifaVariante>planes = relTVDAO.findVarCond(rel);
		bean.setPlanes(new ArrayList<String>());
		for(RelTarifaVariante plan : planes)
		{	
			bean.getPlanes().add(plan.getId().getCatVariantes().getIdVariante().toString());
			if(plan.getId().getCatVariantes().getIdVariante() == 2)
				rstPays = false;
		}
		return rstPays;
	}
	
	private boolean isVariante(List<String> planes, String splan)
	{
		for(String plan : planes)
		{
			if(plan.equals(splan))
				return true;
		}
		return false;
	}
	
	public void iniVExtra(VariantesForm bean)
	{
		if(!isVariante(bean.getPlanes(),"2"))
			return;
		if( bean.getLPlazo() == null)
			return;
		iniPagos(bean.getLPlazo(), bean.getPagos());
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.DAY_OF_MONTH, 1);
		setDates(bean, cal);
	}

	public void iniVConfia(VariantesForm bean)
	{
		bean.setMontoConfia("0");
		if(!isVariante(bean.getPlanes(),"1"))
			return;
		bean.setMontoConfia(Parametros.INVESTIGACION);
	}
	
	public void payType(String done, VariantesForm bean)
	{
		bean.setPlanes(new ArrayList<String>());
		bean.getPlanes().add("2");//pagos extraordinarios
		mkSPay(done, bean);
	}
	
	public void mkSPay(String spay, Aplazable bean)
	{
		bean.setPagos(new ArrayList<PagoBean>());
		String item[] = spay.split("\\|");
		if(item.length==0)
			return;
		Long plazo = Parser.mkLong(item[0]);
		if(plazo == null)
			return;
		bean.setPlazo(plazo.intValue());
		iniPagos(plazo, bean.getPagos());
		for(int i=1;i<item.length;i++)
		{
			String spays[] = item[i].split("-");
			if(spays.length<2)
				continue;
			Long inx = Parser.mkLong(spays[0]);
			if(inx==null || inx >= bean.getPagos().size())
				continue;
			PagoBean pago = new PagoBean();
			Double extra = Parser.mkDouble(spays[1]);
			if(extra == null)
				continue;
			pago.setExtra(extra);
			bean.getPagos().set(inx.intValue(), pago);
		}
		if(bean.getPagos().size() ==0)
			return;
		setDates(bean, Calendar.getInstance());
	}
}
