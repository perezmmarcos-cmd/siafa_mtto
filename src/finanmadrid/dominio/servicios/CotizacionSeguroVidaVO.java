package finanmadrid.dominio.servicios;
/**
 * 
 * @author jesusechn
 *
 */
public class CotizacionSeguroVidaVO {
	
	private long idCotizacion; 
	private double primaNeta; 
	private double recargos; 
	private	double derechos;  
	private double impuestos ;
	private double primaTotal; 
	private long codCobertura;
	private String descCobertura;  
	private double sumaAsegurada;   
	private double prima;  
	private String poliza;
	public long getIdCotizacion() {
		return idCotizacion;
	}
	public void setIdCotizacion(long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}
	public double getPrimaNeta() {
		return primaNeta;
	}
	public void setPrimaNeta(double primaNeta) {
		this.primaNeta = primaNeta;
	}
	public double getRecargos() {
		return recargos;
	}
	public void setRecargos(double recargos) {
		this.recargos = recargos;
	}
	public double getDerechos() {
		return derechos;
	}
	public void setDerechos(double derechos) {
		this.derechos = derechos;
	}
	public double getImpuestos() {
		return impuestos;
	}
	public void setImpuestos(double impuestos) {
		this.impuestos = impuestos;
	}
	public double getPrimaTotal() {
		return primaTotal;
	}
	public void setPrimaTotal(double primaTotal) {
		this.primaTotal = primaTotal;
	}
	public long getCodCobertura() {
		return codCobertura;
	}
	public void setCodCobertura(long codCobertura) {
		this.codCobertura = codCobertura;
	}
	public String getDescCobertura() {
		return descCobertura;
	}
	public void setDescCobertura(String descCobertura) {
		this.descCobertura = descCobertura;
	}
	public double getSumaAsegurada() {
		return sumaAsegurada;
	}
	public void setSumaAsegurada(double sumaAsegurada) {
		this.sumaAsegurada = sumaAsegurada;
	}
	public double getPrima() {
		return prima;
	}
	public void setPrima(double prima) {
		this.prima = prima;
	}
	public String getPoliza() {
		return poliza;
	}
	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}
	 
	   

}
