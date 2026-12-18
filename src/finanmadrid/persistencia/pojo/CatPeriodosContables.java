package finanmadrid.persistencia.pojo;


/**
 * CatPeriodosContables entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatPeriodosContables implements java.io.Serializable {

	// Fields

	private Long idPeriodo;
	private String periodo;
	private String abierto;

	// Constructors

	/** default constructor */
	public CatPeriodosContables() {
	}

	/** minimal constructor */
	public CatPeriodosContables(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	
	public CatPeriodosContables(Long idPeriodo, String periodo, String abierto) {
		this.idPeriodo = idPeriodo;
		this.periodo = periodo;
		this.abierto = abierto;
	}

	// Property accessors

	public Long getIdPeriodo() {
		return this.idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getPeriodo() {
		return this.periodo;
	}

	public String getPeriodoTxt() 
	{
		if(periodo == null || periodo.length() < 4)
			return "";
		return periodo.substring(0,4) + "0" + periodo.substring(4);
	}
	
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getAbierto() {
		return this.abierto;
	}

	public void setAbierto(String abierto) {
		this.abierto = abierto;
	}

}