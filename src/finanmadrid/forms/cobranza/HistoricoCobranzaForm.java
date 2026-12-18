package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;

public class HistoricoCobranzaForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	private List<FmatfTHistoricoCartera> historicoCarteraList;
	private Long periodoTxt;
	private Long comboCartera;
	private List<Cartera> carteraList;
	
	public Long getComboCartera() {
		return comboCartera;
	}

	public void setComboCartera(Long comboCartera) {
		this.comboCartera = comboCartera;
	}

	public List<Cartera> getCarteraList() {
		if(carteraList==null){
			carteraList = new ArrayList<Cartera>();
		}
		return carteraList;
	}

	public void setCarteraList(List<Cartera> carteraList) {
		this.carteraList = carteraList;
	}

	public Long getPeriodoTxt() {
		return periodoTxt;
	}

	public void setPeriodoTxt(Long periodoTxt) {
		this.periodoTxt = periodoTxt;
	}

	public List<FmatfTHistoricoCartera> getHistoricoCarteraList() {
		if(historicoCarteraList==null){
			historicoCarteraList = new ArrayList<FmatfTHistoricoCartera>();
		}
		return historicoCarteraList;
	}
	
	public void setHistoricoCarteraList(List<FmatfTHistoricoCartera> historicoCarteraList) {
		this.historicoCarteraList = historicoCarteraList;
	} 
	
}
