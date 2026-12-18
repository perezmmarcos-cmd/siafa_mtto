package finanmadrid.beans.cobranza;

import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.VwStatCobranzaCarte;
import hildebrando.framework.util.hql.PagerBean;

import java.util.HashMap;
import java.util.List;

public class StatCobraBean //extends StatCobraDeco 
{
	public static int NO_DATOS = 0;
	public static int DATOS_OPER = 1;
	public static int JURIDICO = 1;
	public static int NO_JURIDICO = 0;
	public static int DETALLE = 2;
	
	public enum StatCobra
	{
		//NO_DATOS(5),
		//DATOS_OPER(4),
		//DETALLE(3),
		JURIDICO(2),
		NO_JURIDICO(1);
		int id;
		private StatCobra(int id)
		{
			this.id = id;
		}
	}
	public enum TitleCarte
	{
		TLT_CARTE(0), TLT_CARTE_DETA(1), TLT_CARTE_COM(2);
		int id;
		private TitleCarte(int id)
		{
			this.id = id;
		}
	}
	
	private PagerBean saldosCarteraJ;//JURIDICOS
	private PagerBean saldosCarteraNJ; //NO JURIDICOS
	private PagerBean saldosCom; 
	//private HashMap<Short, Double> karteVMonto;
	private HashMap<Short, Cartera> karteVCarte;
	//private HashMap<Short, Short> karteVColumn;
	private List<DetailZnBean> pgsDetail;
	private VwStatCobranzaCarte total;
	//private boolean bloca;
	
	public void intSubTotal()
	{
		total = new VwStatCobranzaCarte();
		total.setSaldo(0d);
		total.setCobroAmortizacion(0d);
		total.setCobroInteres(0d);
		total.setCobroIva(0d);
		total.setPena(0d);
		total.setPenaIva(0d);
		total.setCobroPena(0d);
		total.setCobroIvaPena(0d);
		total.setSaldoPena(0d);
	}

	public void addSubTotal(VwStatCobranzaCarte stotal)
	{
		total.setSaldo(total.getSaldo() + (stotal.getSaldo() != null ? stotal.getSaldo() : 0));
		total.setCobroAmortizacion(total.getCobroAmortizacion()+(stotal.getCobroAmortizacion() != null ? stotal.getCobroAmortizacion() : 0));
		total.setCobroInteres(total.getCobroInteres() + (stotal.getCobroInteres() != null ? stotal.getCobroInteres() : 0));
		total.setCobroIva(total.getCobroIva() + (stotal.getCobroIva() != null ? stotal.getCobroIva() : 0));
		total.setPena(total.getPena() + (stotal.getPena() != null ? stotal.getPena() : 0));
		total.setPenaIva(total.getPenaIva() + (stotal.getPenaIva() != null ? stotal.getPenaIva() : 0));
		total.setCobroPena(total.getCobroPena() + (stotal.getCobroPena() != null ? stotal.getCobroPena() : 0));
		total.setCobroIvaPena(total.getCobroIvaPena() + (stotal.getCobroIvaPena() != null ? stotal.getCobroIvaPena() : 0));
		total.setSaldoPena(total.getSaldoPena() + (stotal.getSaldoPena() != null ? stotal.getSaldoPena() : 0));
	}
	/*
	public Double getPerCarte(RptCobrable stc)
	{
		if(stc == null)
			return 0d;
		if(bloca)
		{
			Double den = CobranzaDeco.getSaldo(stc);
			if(den==null || den==0)
				return 0d;
			return CobranzaDeco.getCobrado(stc)/den;
		}
		Double mcarte = null;
		Cartera carte = null;
		if(stc instanceof VwStatCobranzaCom && ((VwStatCobranzaCom)stc).getId() != null)
			carte = ((VwStatCobranzaCom)stc).getId().getCartera();
		if(stc instanceof VwStatCobranzaCarte)
			carte = ((VwStatCobranzaCarte)stc).getCartera();
		if(carte == null)
			return 0d;
		mcarte = karteVMonto.get(carte.getIdCartera());
		if(mcarte == null || mcarte == 0)
			return 0d;
		return CobranzaDeco.getCobrado(stc)/mcarte;
	}
*/
	public PagerBean getSaldosCom() {
		return saldosCom;
	}
	public void setSaldosCom(PagerBean saldosCom) {
		this.saldosCom = saldosCom;
	}
	public PagerBean getSaldosCarteraJ() {
		return saldosCarteraJ;
	}
	public void setSaldosCarteraJ(PagerBean saldosCarteraJ) {
		this.saldosCarteraJ = saldosCarteraJ;
	}
	public PagerBean getSaldosCarteraNJ() {
		return saldosCarteraNJ;
	}
	public void setSaldosCarteraNJ(PagerBean saldosCarteraNJ) {
		this.saldosCarteraNJ = saldosCarteraNJ;
	}
	public VwStatCobranzaCarte getTotal() {
		return total;
	}
	public void setTotal(VwStatCobranzaCarte total) {
		this.total = total;
	}

	public List<DetailZnBean> getPgsDetail() {
		return pgsDetail;
	}

	public void setPgsDetail(List<DetailZnBean> pgsDetail) {
		this.pgsDetail = pgsDetail;
	}

	public HashMap<Short, Cartera> getKarteVCarte() {
		return karteVCarte;
	}

	public void setKarteVCarte(HashMap<Short, Cartera> karteVCarte) {
		this.karteVCarte = karteVCarte;
	}	
}
