package finanmadrid.persistencia.pojo;

/**
 * MACA 03/09/2015
 */
@SuppressWarnings("serial")
public class VwProsAccesoriosNoFinan implements java.io.Serializable {

	// Fields
	private Long idProsOper;
	private ProspectoOperaciones prospectoOperaciones;
	private Cotizaciones cotizaciones;
	private Double seguroVida;
	private Double seguroAuto;
	private Double comisionApertura;
	private Double otrosGastos;
	private Double iva;

	// Constructors

	public VwProsAccesoriosNoFinan(Long idProsOper,
			ProspectoOperaciones prospectoOperaciones,
			Cotizaciones cotizaciones, Double seguroVida,
			Double seguroAuto, Double comisionApertura, 
			Double otrosGastos) {
		super();
		this.idProsOper = idProsOper;
		this.prospectoOperaciones = prospectoOperaciones;
		this.cotizaciones = cotizaciones;
		this.seguroVida = seguroVida;
		this.seguroAuto = seguroAuto;
		this.comisionApertura = comisionApertura;
		this.otrosGastos = otrosGastos;
	}

	/** default constructor */
	public VwProsAccesoriosNoFinan() {
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public Cotizaciones getCotizaciones() {
		return cotizaciones;
	}

	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	}

	public Double getSeguroVida() {
		return seguroVida;
	}

	public void setSeguroVida(Double seguroVida) {
		this.seguroVida = seguroVida;
	}

	public Double getSeguroAuto() {
		return seguroAuto;
	}

	public void setSeguroAuto(Double seguroAuto) {
		this.seguroAuto = seguroAuto;
	}

	public Double getComisionApertura() {
		return comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getOtrosGastos() {
		return otrosGastos;
	}

	public void setOtrosGastos(Double otrosGastos) {
		this.otrosGastos = otrosGastos;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

}