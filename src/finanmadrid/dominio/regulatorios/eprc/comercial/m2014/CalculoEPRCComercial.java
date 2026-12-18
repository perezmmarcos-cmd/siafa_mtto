package finanmadrid.dominio.regulatorios.eprc.comercial.m2014;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCComercial {

	private Double sp;
	private Double pi;
	private Double eiCubierto;
	private Double eiExpuesto;
	private Double reservaCubierta;
	private Double reservaExpuesta;
	private Double reservaTotal;
	private Double porcReserva;
	private Integer etapaActual;
	private Integer etapaAnterior;
	
	public CalculoEPRCComercial() {
		super();
	}

	public CalculoEPRCComercial(Double sp, Double pi, Double eiCubierta, Double eiExpuesta, Double reservaCubierta, Double reservaExpuesta, 
			Double reservaTotal, Double porcReserva, Integer etapaActual, Integer etapaAnterior) {
		super();
		this.sp = sp;
		this.pi = pi;
		this.eiCubierto = eiCubierta;
		this.eiExpuesto = eiExpuesta;
		this.reservaCubierta = reservaCubierta;
		this.reservaExpuesta = reservaExpuesta;
		this.reservaTotal = reservaTotal;
		this.porcReserva = porcReserva;
		this.etapaActual = etapaActual;
		this.etapaAnterior = etapaAnterior;
	}

	public Double getSp() {
		return sp;
	}

	public void setSp(Double sp) {
		this.sp = sp;
	}

	public Double getPi() {
		return pi;
	}

	public void setPi(Double pi) {
		this.pi = pi;
	}

	public Double getEiCubierto() {
		return eiCubierto;
	}

	public void setEiCubierto(Double eiCubierto) {
		this.eiCubierto = eiCubierto;
	}

	public Double getEiExpuesto() {
		return eiExpuesto;
	}

	public void setEiExpuesto(Double eiExpuesto) {
		this.eiExpuesto = eiExpuesto;
	}

	public Double getReservaCubierta() {
		return reservaCubierta;
	}

	public void setReservaCubierta(Double reservaCubierta) {
		this.reservaCubierta = reservaCubierta;
	}

	public Double getReservaExpuesta() {
		return reservaExpuesta;
	}

	public void setReservaExpuesta(Double reservaExpuesta) {
		this.reservaExpuesta = reservaExpuesta;
	}

	public Double getReservaTotal() {
		return reservaTotal;
	}

	public void setReservaTotal(Double reservaTotal) {
		this.reservaTotal = reservaTotal;
	}

	public Double getPorcReserva() {
		return porcReserva;
	}

	public void setPorcReserva(Double porcReserva) {
		this.porcReserva = porcReserva;
	}

	public Integer getEtapaActual() {
		return etapaActual;
	}

	public void setEtapaActual(Integer etapaActual) {
		this.etapaActual = etapaActual;
	}

	public Integer getEtapaAnterior() {
		return etapaAnterior;
	}

	public void setEtapaAnterior(Integer etapaAnterior) {
		this.etapaAnterior = etapaAnterior;
	}
	
}
