package finanmadrid.dominio.operacionesFinanmadrid;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import finanmadrid.beans.amortizador.Aplazable;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.cotizador.VariantesForm;
import finanmadrid.persistencia.filters.operaciones.RelTarifaVarianteHqlFilter;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVarianteId;
import finanmadrid.persistencia.servicios.FilterService;

public class VarianteManejador extends SiafaManejador implements VarianteService {

	private FilterService filterService;

	@Override
	public boolean chgVarias(ValueObject vo) {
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
	
	@SuppressWarnings("unchecked")
	private boolean lstPlans(VariantesForm bean)
	{
		boolean rstPays = true;
		Long tarifa = Parser.mkLong(bean.getTarifa());
		if(tarifa == null)
			return rstPays;
		RelTarifaVariante rel = new RelTarifaVariante();
		rel.setId(new RelTarifaVarianteId());
		rel.getId().setCveTarifa(tarifa);
		RelTarifaVarianteHqlFilter relTarifaVarianteHqlFilter = new RelTarifaVarianteHqlFilter(rel);
		List<RelTarifaVariante> planes;
		try {
			planes = (List<RelTarifaVariante>) filterService.findByHqlFilter(relTarifaVarianteHqlFilter);
			//List<RelTarifaVariante>planes = relTVDAO.findVarCond(rel);
			bean.setPlanes(new ArrayList<String>());
			for(RelTarifaVariante plan : planes)
			{	
				bean.getPlanes().add(plan.getId().getCatVariantes().getIdVariante().toString());
				if(plan.getId().getCatVariantes().getIdVariante() == 2)
					rstPays = false;
			}
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return rstPays;
	}
	
	public void rsExtPay(List<PagoBean> pagos)
	{	
		if(pagos == null)
			return;
		for(PagoBean pago : pagos)
		{
			pago.setExtra(0.0);
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	@Override
	public void iniVConfia(VariantesForm bean) {
		bean.setMontoConfia("0");
		if(!isVariante(bean.getPlanes(),"1"))
			return;
		bean.setMontoConfia(Parametros.INVESTIGACION);
		
	}

	@Override
	public void iniVExtra(VariantesForm bean) {
		if(!isVariante(bean.getPlanes(),"2"))
			return;
		if( bean.getLPlazo() == null)
			return;
		iniPagos(bean.getLPlazo(), bean.getPagos());
		Calendar cal = Calendar.getInstance();
		cal.set(Calendar.DAY_OF_MONTH, 1);
		setDates(bean, cal);
		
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
	
	public void iniPagos(Long plazo, List<PagoBean> pagos)
	{
		if(pagos == null)
			pagos = new ArrayList<PagoBean>();
		if(plazo == null)
			return;
		while(plazo < pagos.size())
		{
			pagos.remove(pagos.size() - 1);
		}			
		while(plazo > pagos.size())
		{
			pagos.add(new PagoBean());
		}
	}
	
	public void setDates(Aplazable bean, Calendar cal) 
	{
		List<PagoBean> pagos = bean.getPagos(); 
		for(PagoBean pago : pagos)
		{
			pago.setInit(cal.getTime());
			cal.add(Calendar.MONTH, 1);
			cal.add(Calendar.DAY_OF_MONTH, -1);
			pago.setFin(cal.getTime());
			cal.add(Calendar.DAY_OF_MONTH, 1);
		}
	}
	
}
