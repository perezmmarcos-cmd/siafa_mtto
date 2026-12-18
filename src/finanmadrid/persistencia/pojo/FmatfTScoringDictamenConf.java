package finanmadrid.persistencia.pojo;

/**
 * FmatfTScoringDictamenFinal entity. @author MyEclipse Persistence Tools
 */

public class FmatfTScoringDictamenConf implements java.io.Serializable {

	private static final long serialVersionUID = 3486800507337078153L;
	
	private Short id;
	private CatDictamen dictamenUno;		
	private CatDictamen dictamenDos;
	private CatDictamen dictamenFinal;
	private CatTipoDictamen tipoDictamen;
	
	// Constructors

	/** default constructor */
	public FmatfTScoringDictamenConf() {
	}

	public FmatfTScoringDictamenConf(Short id, CatDictamen dictamenOperacional, CatDictamen dictamenBuro, CatDictamen dictamenFinal) {
		super();
		this.id = id;
		this.dictamenUno = dictamenOperacional;
		this.dictamenDos = dictamenBuro;
		this.dictamenFinal = dictamenFinal;
	}

	public FmatfTScoringDictamenConf(Short id, CatDictamen dictamenOperacional, CatDictamen dictamenBuro, CatDictamen dictamenFinal, CatTipoDictamen tipoDictamen) {
		super();
		this.id = id;
		this.dictamenUno = dictamenOperacional;
		this.dictamenDos = dictamenBuro;
		this.dictamenFinal = dictamenFinal;
		this.tipoDictamen = tipoDictamen;
	}

	public Short getId() {
		return id;
	}

	public void setId(Short id) {
		this.id = id;
	}

	public CatDictamen getDictamenUno() {
		return dictamenUno;
	}

	public void setDictamenUno(CatDictamen dictamenUno) {
		this.dictamenUno = dictamenUno;
	}

	public CatDictamen getDictamenDos() {
		return dictamenDos;
	}

	public void setDictamenDos(CatDictamen dictamenDos) {
		this.dictamenDos = dictamenDos;
	}

	public CatDictamen getDictamenFinal() {
		return dictamenFinal;
	}

	public void setDictamenFinal(CatDictamen dictamenFinal) {
		this.dictamenFinal = dictamenFinal;
	}

	public CatTipoDictamen getTipoDictamen() {
		return tipoDictamen;
	}

	public void setTipoDictamen(CatTipoDictamen tipoDictamen) {
		this.tipoDictamen = tipoDictamen;
	}
	
}