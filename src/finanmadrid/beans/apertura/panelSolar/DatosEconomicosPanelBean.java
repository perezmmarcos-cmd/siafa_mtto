package finanmadrid.beans.apertura.panelSolar;

public class DatosEconomicosPanelBean implements java.io.Serializable {	
	private static final long serialVersionUID = -8601434484642101064L;
	
	private Double bruto;
	private Double Neto;
	private Double egresoMensualFijo;
	private Double egresoAlquilerHipoteca;
	private Double variable;
	private String conceptoVariable;
	private Double otrosIngresos;
	private String conceptoOtrosIngresos;
	private String vehiculoPropio;
	private String vehiculoPropioDescripcion;
	private Double valorPatrimonio;
	private String valorPatrimonioDescripcion;
	private Long idOrigenRecursos;//FmatfTCatOrigenRecursos fmatfTCatOrigenRecursos;
	private String efirma;
	
	
	private Long cveTipoCalleFiscales;
	private String nombreCalleFiscales;
	private String numExternoFiscales;
	private String numInternoFiscales;

	private String claveCodigoPostalFiscales;
	private String claveEstadoFiscales;
	private String claveCiudadFiscales;
	private String claveColoniaFiscales;
	
	public DatosEconomicosPanelBean() {
		super();
	}
	
	public DatosEconomicosPanelBean(Double bruto, Double neto, Double egresoMensualFijo, Double egresoAlquilerHipoteca,
			Double variable, String conceptoVariable, Double otrosIngresos, String conceptoOtrosIngresos,
			String vehiculoPropio, String vehiculoPropioDescripcion, Double valorPatrimonio,
			String valorPatrimonioDescripcion, Long idOrigenRecursos, String efirma, Long cveTipoCalleFiscales,
			String nombreCalleFiscales, String numExternoFiscales, String numInternoFiscales,
			String claveCodigoPostalFiscales, String claveEstadoFiscales, String claveCiudadFiscales,
			String claveColoniaFiscales) {
		super();
		this.bruto = bruto;
		Neto = neto;
		this.egresoMensualFijo = egresoMensualFijo;
		this.egresoAlquilerHipoteca = egresoAlquilerHipoteca;
		this.variable = variable;
		this.conceptoVariable = conceptoVariable;
		this.otrosIngresos = otrosIngresos;
		this.conceptoOtrosIngresos = conceptoOtrosIngresos;
		this.vehiculoPropio = vehiculoPropio;
		this.vehiculoPropioDescripcion = vehiculoPropioDescripcion;
		this.valorPatrimonio = valorPatrimonio;
		this.valorPatrimonioDescripcion = valorPatrimonioDescripcion;
		this.idOrigenRecursos = idOrigenRecursos;
		this.efirma = efirma;
		this.cveTipoCalleFiscales = cveTipoCalleFiscales;
		this.nombreCalleFiscales = nombreCalleFiscales;
		this.numExternoFiscales = numExternoFiscales;
		this.numInternoFiscales = numInternoFiscales;
		this.claveCodigoPostalFiscales = claveCodigoPostalFiscales;
		this.claveEstadoFiscales = claveEstadoFiscales;
		this.claveCiudadFiscales = claveCiudadFiscales;
		this.claveColoniaFiscales = claveColoniaFiscales;
	}

	public void setVehiculoPropio(String vehiculoPropio) {
		this.vehiculoPropio = vehiculoPropio;
	}

	public Double getBruto() {
		return bruto;
	}

	public void setBruto(Double bruto) {
		this.bruto = bruto;
	}

	public Double getNeto() {
		return Neto;
	}

	public void setNeto(Double neto) {
		Neto = neto;
	}

	public String getConceptoVariable() {
		return conceptoVariable;
	}

	public void setConceptoVariable(String conceptoVariable) {
		this.conceptoVariable = conceptoVariable;
	}

	public String getConceptoOtrosIngresos() {
		return conceptoOtrosIngresos;
	}


	public void setConceptoOtrosIngresos(String conceptoOtrosIngresos) {
		this.conceptoOtrosIngresos = conceptoOtrosIngresos;
	}

	public String getVehiculoPropioDescripcion() {
		return vehiculoPropioDescripcion;
	}

	public void setVehiculoPropioDescripcion(String vehiculoPropioDescripcion) {
		this.vehiculoPropioDescripcion = vehiculoPropioDescripcion;
	}

	public Double getValorPatrimonio() {
		return valorPatrimonio;
	}

	public void setValorPatrimonio(Double valorPatrimonio) {
		this.valorPatrimonio = valorPatrimonio;
	}
	
	public String getValorPatrimonioDescripcion() {
		return valorPatrimonioDescripcion;
	}

	public void setValorPatrimonioDescripcion(String valorPatrimonioDescripcion) {
		this.valorPatrimonioDescripcion = valorPatrimonioDescripcion;
	}

	public Long getIdOrigenRecursos() {
		return idOrigenRecursos;
	}

	public void setIdOrigenRecursos(Long idOrigenRecursos) {
		this.idOrigenRecursos = idOrigenRecursos;
	}

	public String getEfirma() {
		return efirma;
	}

	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}

	public Double getEgresoMensualFijo() {
		return egresoMensualFijo;
	}

	public void setEgresoMensualFijo(Double egresoMensualFijo) {
		this.egresoMensualFijo = egresoMensualFijo;
	}

	public Double getEgresoAlquilerHipoteca() {
		return egresoAlquilerHipoteca;
	}

	public void setEgresoAlquilerHipoteca(Double egresoAlquilerHipoteca) {
		this.egresoAlquilerHipoteca = egresoAlquilerHipoteca;
	}

	public String getVehiculoPropio() {
		return vehiculoPropio;
	}

	public Double getVariable() {
		return variable;
	}

	public void setVariable(Double variable) {
		this.variable = variable;
	}

	public Double getOtrosIngresos() {
		return otrosIngresos;
	}

	public void setOtrosIngresos(Double otrosIngresos) {
		this.otrosIngresos = otrosIngresos;
	}

	public Long getCveTipoCalleFiscales() {
		return cveTipoCalleFiscales;
	}

	public void setCveTipoCalleFiscales(Long cveTipoCalleFiscales) {
		this.cveTipoCalleFiscales = cveTipoCalleFiscales;
	}

	public String getNombreCalleFiscales() {
		return nombreCalleFiscales;
	}

	public void setNombreCalleFiscales(String nombreCalleFiscales) {
		this.nombreCalleFiscales = nombreCalleFiscales;
	}

	public String getNumExternoFiscales() {
		return numExternoFiscales;
	}

	public void setNumExternoFiscales(String numExternoFiscales) {
		this.numExternoFiscales = numExternoFiscales;
	}

	public String getNumInternoFiscales() {
		return numInternoFiscales;
	}

	public void setNumInternoFiscales(String numInternoFiscales) {
		this.numInternoFiscales = numInternoFiscales;
	}

	public String getClaveCodigoPostalFiscales() {
		return claveCodigoPostalFiscales;
	}

	public void setClaveCodigoPostalFiscales(String claveCodigoPostalFiscales) {
		this.claveCodigoPostalFiscales = claveCodigoPostalFiscales;
	}

	public String getClaveEstadoFiscales() {
		return claveEstadoFiscales;
	}

	public void setClaveEstadoFiscales(String claveEstadoFiscales) {
		this.claveEstadoFiscales = claveEstadoFiscales;
	}

	public String getClaveCiudadFiscales() {
		return claveCiudadFiscales;
	}

	public void setClaveCiudadFiscales(String claveCiudadFiscales) {
		this.claveCiudadFiscales = claveCiudadFiscales;
	}

	public String getClaveColoniaFiscales() {
		return claveColoniaFiscales;
	}

	public void setClaveColoniaFiscales(String claveColoniaFiscales) {
		this.claveColoniaFiscales = claveColoniaFiscales;
	}
	
}
