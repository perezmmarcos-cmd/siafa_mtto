package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatfThistoricoMensualReporteId implements Serializable{
	private static final long serialVersionUID = 7315025397421410026L;
	
	private Operaciones operaciones;
	private CatPeriodosContables catPeriodosContables;
	
	
	public FmatfThistoricoMensualReporteId(){
		
	}


	public FmatfThistoricoMensualReporteId(Operaciones operaciones, CatPeriodosContables catPeriodosContables) {
		super();
		this.operaciones = operaciones;
		this.catPeriodosContables = catPeriodosContables;
	}


	public Operaciones getOperaciones() {
		return operaciones;
	}


	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}


	public CatPeriodosContables getCatPeriodosContables() {
		return catPeriodosContables;
	}


	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}
	

}
