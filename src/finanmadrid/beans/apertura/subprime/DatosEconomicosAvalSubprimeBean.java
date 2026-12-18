package finanmadrid.beans.apertura.subprime;

public class DatosEconomicosAvalSubprimeBean implements java.io.Serializable {	
	private static final long serialVersionUID = -7838250485319877704L;
	
	private Double brutoAval;
	private Double netoAval;
	private Double egresoMensualFijoAval;
	private Double egresoAlquilerHipotecaAval;
	private Double variableAval;
	private String conceptoVariableAval;
	private Double otrosIngresosAval;
	private String conceptoOtrosIngresosAval;
	private String vehiculoPropioAval;
	private String vehiculoPropioDescripcionAval;
	private Double valorPatrimonioAval;
	private String valorPatrimonioDescripcionAval;
	private Long idOrigenRecursosAval;//FmatfTCatOrigenRecursos fmatfTCatOrigenRecursos;
	private String efirmaAval;
	
	public DatosEconomicosAvalSubprimeBean() {
		super();
	}

	public DatosEconomicosAvalSubprimeBean(Double brutoAval, Double netoAval, Double egresoMensualFijoAval,
			Double egresoAlquilerHipotecaAval, Double variableAval, String conceptoVariableAval,
			Double otrosIngresosAval, String conceptoOtrosIngresosAval, String vehiculoPropioAval,
			String vehiculoPropioDescripcionAval, Double valorPatrimonioAval, String valorPatrimonioDescripcionAval,
			Long idOrigenRecursosAval, String efirmaAval) {
		super();
		this.brutoAval = brutoAval;
		this.netoAval = netoAval;
		this.egresoMensualFijoAval = egresoMensualFijoAval;
		this.egresoAlquilerHipotecaAval = egresoAlquilerHipotecaAval;
		this.variableAval = variableAval;
		this.conceptoVariableAval = conceptoVariableAval;
		this.otrosIngresosAval = otrosIngresosAval;
		this.conceptoOtrosIngresosAval = conceptoOtrosIngresosAval;
		this.vehiculoPropioAval = vehiculoPropioAval;
		this.vehiculoPropioDescripcionAval = vehiculoPropioDescripcionAval;
		this.valorPatrimonioAval = valorPatrimonioAval;
		this.valorPatrimonioDescripcionAval = valorPatrimonioDescripcionAval;
		this.idOrigenRecursosAval = idOrigenRecursosAval;
		this.efirmaAval = efirmaAval;
	}

	public Double getBrutoAval() {
		return brutoAval;
	}

	public void setBrutoAval(Double brutoAval) {
		this.brutoAval = brutoAval;
	}

	public Double getNetoAval() {
		return netoAval;
	}

	public void setNetoAval(Double netoAval) {
		this.netoAval = netoAval;
	}

	public Double getEgresoMensualFijoAval() {
		return egresoMensualFijoAval;
	}

	public void setEgresoMensualFijoAval(Double egresoMensualFijoAval) {
		this.egresoMensualFijoAval = egresoMensualFijoAval;
	}

	public Double getEgresoAlquilerHipotecaAval() {
		return egresoAlquilerHipotecaAval;
	}

	public void setEgresoAlquilerHipotecaAval(Double egresoAlquilerHipotecaAval) {
		this.egresoAlquilerHipotecaAval = egresoAlquilerHipotecaAval;
	}

	public Double getVariableAval() {
		return variableAval;
	}

	public void setVariableAval(Double variableAval) {
		this.variableAval = variableAval;
	}

	public String getConceptoVariableAval() {
		return conceptoVariableAval;
	}

	public void setConceptoVariableAval(String conceptoVariableAval) {
		this.conceptoVariableAval = conceptoVariableAval;
	}

	public Double getOtrosIngresosAval() {
		return otrosIngresosAval;
	}

	public void setOtrosIngresosAval(Double otrosIngresosAval) {
		this.otrosIngresosAval = otrosIngresosAval;
	}

	public String getConceptoOtrosIngresosAval() {
		return conceptoOtrosIngresosAval;
	}

	public void setConceptoOtrosIngresosAval(String conceptoOtrosIngresosAval) {
		this.conceptoOtrosIngresosAval = conceptoOtrosIngresosAval;
	}

	public String getVehiculoPropioAval() {
		return vehiculoPropioAval;
	}

	public void setVehiculoPropioAval(String vehiculoPropioAval) {
		this.vehiculoPropioAval = vehiculoPropioAval;
	}

	public String getVehiculoPropioDescripcionAval() {
		return vehiculoPropioDescripcionAval;
	}

	public void setVehiculoPropioDescripcionAval(String vehiculoPropioDescripcionAval) {
		this.vehiculoPropioDescripcionAval = vehiculoPropioDescripcionAval;
	}

	public Double getValorPatrimonioAval() {
		return valorPatrimonioAval;
	}

	public void setValorPatrimonioAval(Double valorPatrimonioAval) {
		this.valorPatrimonioAval = valorPatrimonioAval;
	}

	public String getValorPatrimonioDescripcionAval() {
		return valorPatrimonioDescripcionAval;
	}

	public void setValorPatrimonioDescripcionAval(String valorPatrimonioDescripcionAval) {
		this.valorPatrimonioDescripcionAval = valorPatrimonioDescripcionAval;
	}

	public Long getIdOrigenRecursosAval() {
		return idOrigenRecursosAval;
	}

	public void setIdOrigenRecursosAval(Long idOrigenRecursosAval) {
		this.idOrigenRecursosAval = idOrigenRecursosAval;
	}

	public String getEfirmaAval() {
		return efirmaAval;
	}

	public void setEfirmaAval(String efirmaAval) {
		this.efirmaAval = efirmaAval;
	}
	
}
