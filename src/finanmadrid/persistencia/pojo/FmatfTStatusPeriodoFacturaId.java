package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTStatusPeriodoFacturaId implements Serializable {

	public FmatfTCatPropietario idPropietario;
	public CatPeriodosContables idPeriodo;
	
	public FmatfTStatusPeriodoFacturaId(){
		
	}
	
	public FmatfTStatusPeriodoFacturaId(FmatfTCatPropietario idPropietario, CatPeriodosContables idPeriodo){
		super();
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
	}

	public FmatfTCatPropietario getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(FmatfTCatPropietario idPropietario) {
		this.idPropietario = idPropietario;
	}

	public CatPeriodosContables getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(CatPeriodosContables idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	
}
