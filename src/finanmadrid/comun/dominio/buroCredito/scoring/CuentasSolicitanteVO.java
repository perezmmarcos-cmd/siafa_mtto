package finanmadrid.comun.dominio.buroCredito.scoring;

import java.io.Serializable;
import java.util.Date;

public class CuentasSolicitanteVO implements Serializable {

	private static final long serialVersionUID = -7952164598728416296L;

	public CuentasSolicitanteVO() {
		super();
	}
	
	private String idTipodeContrato;
	private String creditoMaximo;
	private Double saldoActual;
	private Date fechadeApertura;
	private String historicodePagos;
	private Date fechadeCierre;
	private Double montoaPagar;
	private Double PagoMinimo;
	private String claveMoneda;
	private String idFrecuenciadePagos;
	private String nombredelOtorgante;
	private String idTipodeCuenta;
	private Double saldoVencido;
	private int idCredito;
	private String idMOPActual; 
	private Double LimiteCredito;

	public String getIdTipodeContrato() {
		return idTipodeContrato;
	}
	public void setIdTipodeContrato(String idTipodeContrato) {
		this.idTipodeContrato = idTipodeContrato;
	}
	public String getCreditoMaximo() {
		return creditoMaximo;
	}
	public void setCreditoMaximo(String creditoMaximo) {
		this.creditoMaximo = creditoMaximo;
	}
	public Date getFechadeApertura() {
		return fechadeApertura;
	}
	public void setFechadeApertura(Date fechadeApertura) {
		this.fechadeApertura = fechadeApertura;
	}
	public String getHistoricodePagos() {
		return historicodePagos;
	}
	public void setHistoricodePagos(String historicodePagos) {
		this.historicodePagos = historicodePagos;
	}
	public Date getFechadeCierre() {
		return fechadeCierre;
	}
	public void setFechadeCierre(Date fechadeCierre) {
		this.fechadeCierre = fechadeCierre;
	}
	public Double getMontoaPagar() {
		return montoaPagar;
	}
	public void setMontoaPagar(Double montoaPagar) {
		this.montoaPagar = montoaPagar;
	}
	public Double getPagoMinimo() {
		return PagoMinimo;
	}
	public void setPagoMinimo(Double pagoMinimo) {
		PagoMinimo = pagoMinimo;
	}
	public String getClaveMoneda() {
		return claveMoneda;
	}
	public void setClaveMoneda(String claveMoneda) {
		this.claveMoneda = claveMoneda;
	}
	public String getIdFrecuenciadePagos() {
		return idFrecuenciadePagos;
	}
	public void setIdFrecuenciadePagos(String idFrecuenciadePagos) {
		this.idFrecuenciadePagos = idFrecuenciadePagos;
	}
	public String getNombredelOtorgante() {
		return nombredelOtorgante;
	}
	public void setNombredelOtorgante(String nombredelOtorgante) {
		this.nombredelOtorgante = nombredelOtorgante;
	}
	public String getIdTipodeCuenta() {
		return idTipodeCuenta;
	}
	public void setIdTipodeCuenta(String idTipodeCuenta) {
		this.idTipodeCuenta = idTipodeCuenta;
	}
	public int getIdCredito() {
		return idCredito;
	}
	public void setIdCredito(int idCredito) {
		this.idCredito = idCredito;
	}
	public String getIdMOPActual() {
		return idMOPActual;
	}
	public void setIdMOPActual(String idMOPActual) {
		this.idMOPActual = idMOPActual;
	}
	public Double getSaldoActual() {
		return saldoActual;
	}
	public void setSaldoActual(Double saldoActual) {
		this.saldoActual = saldoActual;
	}
	public Double getSaldoVencido() {
		return saldoVencido;
	}
	public void setSaldoVencido(Double saldoVencido) {
		this.saldoVencido = saldoVencido;
	}
	public Double getLimiteCredito() {
		return LimiteCredito;
	}
	public void setLimiteCredito(Double limiteCredito) {
		LimiteCredito = limiteCredito;
	}


	
}
