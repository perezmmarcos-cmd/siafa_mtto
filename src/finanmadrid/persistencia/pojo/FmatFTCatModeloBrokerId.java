package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;

public class FmatFTCatModeloBrokerId implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private CatModelos catModelos;
	
	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}
	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}
	public CatModelos getCatModelos() {
		return catModelos;
	}
	public void setCatModelos(CatModelos catModelos) {
		this.catModelos = catModelos;
	}
	
	
}
