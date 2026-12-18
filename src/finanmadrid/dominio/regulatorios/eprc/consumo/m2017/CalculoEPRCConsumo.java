package finanmadrid.dominio.regulatorios.eprc.consumo.m2017;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CalculoEPRCConsumo {

	
	private Boolean alto;
	private Boolean medio;
	private Boolean bajo;
	private Integer meses;
	private Double z;
	
	private Double pi;
	private Double piCalculada;
	
	private Double coberturaGarantia;
	
	private Double sp;
	private Double spCubierto;
	private Double spExpuesto;
	
	private Double ei;
	private Double eiCubierto;
	private Double eiExpuesto;
	
	private Double reservaCubierta;
	private Double reservaExpuesta;
	private Double reservaTotal;
	
	private Double porcReserva;
	
	private Integer etapaActual;
	private Integer etapaAnterior;
	
	public CalculoEPRCConsumo() {
		super();
	}


	public CalculoEPRCConsumo(Boolean alto, Boolean medio, Boolean bajo, Integer meses, Double z, Double pi, Double piCalculada, Double sp, Double eiCubierto, Double eiExpuesto,
			Double reservaCubierta, Double reservaExpuesta, Double reservaTotal, Double porcReserva, Integer etapaActual, Integer etapaAnterior) {
		super();
		this.alto = alto;
		this.medio = medio;
		this.bajo = bajo;
		this.meses = meses;
		this.z = z;
		this.pi = pi;
		this.piCalculada = piCalculada;
		this.sp = sp;
		this.eiCubierto = eiCubierto;
		this.eiExpuesto = eiExpuesto;
		this.reservaCubierta = reservaCubierta;
		this.reservaExpuesta = reservaExpuesta;
		this.reservaTotal = reservaTotal;
		this.porcReserva = porcReserva;
		this.etapaActual = etapaActual;
		this.etapaAnterior = etapaAnterior;
	}



	public Boolean getAlto() {
		return alto;
	}

	public void setAlto(Boolean alto) {
		this.alto = alto;
	}

	public Boolean getMedio() {
		return medio;
	}

	public void setMedio(Boolean medio) {
		this.medio = medio;
	}

	public Boolean getBajo() {
		return bajo;
	}

	public void setBajo(Boolean bajo) {
		this.bajo = bajo;
	}

	public Integer getMeses() {
		return meses;
	}

	public void setMeses(Integer meses) {
		this.meses = meses;
	}

	public Double getZ() {
		return z;
	}

	public void setZ(Double z) {
		this.z = z;
	}

	public Double getPi() {
		return pi;
	}

	public void setPi(Double pi) {
		this.pi = pi;
	}

	public Double getPiCalculada() {
		return piCalculada;
	}

	public void setPiCalculada(Double piCalculada) {
		this.piCalculada = piCalculada;
	}

	public Double getSp() {
		return sp;
	}

	public void setSp(Double sp) {
		this.sp = sp;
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

	public Double getCoberturaGarantia() {
		return coberturaGarantia;
	}

	public void setCoberturaGarantia(Double coberturaGarantia) {
		this.coberturaGarantia = coberturaGarantia;
	}

	public Double getSpCubierto() {
		return spCubierto;
	}

	public void setSpCubierto(Double spCubierto) {
		this.spCubierto = spCubierto;
	}

	public Double getSpExpuesto() {
		return spExpuesto;
	}

	public void setSpExpuesto(Double spExpuesto) {
		this.spExpuesto = spExpuesto;
	}

	public Double getEi() {
		return ei;
	}

	public void setEi(Double ei) {
		this.ei = ei;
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
