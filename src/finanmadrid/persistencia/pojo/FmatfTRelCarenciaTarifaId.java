package finanmadrid.persistencia.pojo;

import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.FmatfTCatCarenciaPlazo;



@SuppressWarnings("serial")
public class FmatfTRelCarenciaTarifaId implements java.io.Serializable {


	private CatTarifas catTarifas;
	private FmatfTCatCarenciaPlazo fmatfTCatCarenciaPlazo;
	
	public FmatfTRelCarenciaTarifaId(CatTarifas catTarifas,
			FmatfTCatCarenciaPlazo fmatfTCatCarenciaPlazo) {
		super();
		this.catTarifas = catTarifas;
		this.fmatfTCatCarenciaPlazo = fmatfTCatCarenciaPlazo;
	}
	
	public FmatfTRelCarenciaTarifaId() {
		super();
	}

	public CatTarifas getCatTarifas() {
		return catTarifas;
	}

	public void setCatTarifas(CatTarifas catTarifas) {
		this.catTarifas = catTarifas;
	}

	public FmatfTCatCarenciaPlazo getFmatfTCatCarenciaPlazo() {
		return fmatfTCatCarenciaPlazo;
	}

	public void setFmatfTCatCarenciaPlazo(
			FmatfTCatCarenciaPlazo fmatfTCatCarenciaPlazo) {
		this.fmatfTCatCarenciaPlazo = fmatfTCatCarenciaPlazo;
	}

	


}