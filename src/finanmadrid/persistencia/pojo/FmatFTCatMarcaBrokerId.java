package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;

public class FmatFTCatMarcaBrokerId implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private CatMarcas catMarcas;
	
	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}
	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}
	public CatMarcas getCatMarcas() {
		return catMarcas;
	}
	public void setCatMarcas(CatMarcas catMarcas) {
		this.catMarcas = catMarcas;
	}
	
}
