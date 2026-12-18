package finanmadrid.beans.amortizador;

/**
 * @author MCHAVEZ
 *
 */
public class CatBean {

	private double monto;
	private double tasa;
	private int plazo;
	private double mensualidad;
	private double cat;
	public double getMonto() {
		return monto;
	}
	public void setMonto(double monto) {
		this.monto = monto;
	}
	public double getTasa() {
		return tasa;
	}
	public void setTasa(double tasa) {
		this.tasa = tasa;
	}
	public int getPlazo() {
		return plazo;
	}
	public void setPlazo(int plazo) {
		this.plazo = plazo;
	}
	public double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public double getCat() {
		return cat;
	}
	public void setCat(double cat) {
		this.cat = cat;
	}
	
}
