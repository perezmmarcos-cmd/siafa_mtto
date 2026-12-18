package finanmadrid.beans.procesos.renovacionesSeguros;

import javax.validation.constraints.NotNull;

public class ReversoRenovacionSeguroBean  {
	
	@NotNull(message="Es requerido")
	private String contrato;

	@NotNull(message="Es requerido")
	private String tipoPoliza;
	
	public ReversoRenovacionSeguroBean(){
		
	}

	public ReversoRenovacionSeguroBean(String contrato, String tipoPoliza) {
		super();
		this.contrato = contrato;
		this.tipoPoliza = tipoPoliza;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

}
