package finanmadrid.persistencia.pojo;

public class SqlAmortizacionContable implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	
	private AmortizacionesId id;
	private CatStatusRecibo catStatusRecibo;
	private Double insoluto;
	private Double amortizacion;
	private Double interes;
	private Double iva;
	private Double cCapital;
	private Double cInteres;
	private Double cIva;
	private Double siProvisionInteres;
	private Double siProvisionIva;
	
	
	public Double getSiProvisionInteres() {
		return siProvisionInteres;
	}

	public void setSiProvisionInteres(Double siProvisionInteres) {
		this.siProvisionInteres = siProvisionInteres;
	}

	public Double getSiProvisionIva() {
		return siProvisionIva;
	}

	public void setSiProvisionIva(Double siProvisionIva) {
		this.siProvisionIva = siProvisionIva;
	}

	public AmortizacionesId getId() {
		return this.id;
	}

	public void setId(AmortizacionesId id) {
		this.id = id;
	}
	
	public CatStatusRecibo getCatStatusRecibo() {
		return this.catStatusRecibo;
	}

	public void setCatStatusRecibo(CatStatusRecibo catStatusRecibo) {
		this.catStatusRecibo = catStatusRecibo;
	}
	
	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}
	
	public Double getInsoluto() {
		return insoluto;
	}
	
	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}
	
	public Double getAmortizacion() {
		return amortizacion;
	}
	
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	
	public Double getInteres() {
		return interes;
	}
	
	public void setIva(Double iva) {
		this.iva = iva;
	}
	
	public Double getIva() {
		return iva;
	}
	
	public void setcCapital(Double cCapital) {
		this.cCapital = cCapital;
	}
	
	public Double getcCapital() {
		return cCapital;
	}
	
	public void setcInteres(Double cInteres) {
		this.cInteres = cInteres;
	}
	
	public Double getcInteres() {
		return cInteres;
	}
	
	public void setcIva(Double cIva) {
		this.cIva = cIva;
	}
	
	public Double getcIva() {
		return cIva;
	}
}
