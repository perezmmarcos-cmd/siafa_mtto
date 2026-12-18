package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlSaldosCobranza implements Serializable {
	private static final long serialVersionUID = 1L;

	Long idOper;
	String contrato;//CONTRATO;	
	String estatus;//ESTATUS;	
	String nombreCliente;//NOMBRE_CLIENTE;	
	Double capitalVencido;//CAPITAL_VENCIDO;	
	Double interesVencido;//INTERES_VENCIDO;	
	Double ivaVencido;//IVA_VENCIDO;	
	Double cargos;//CARGOS;	
	Double interesMoratorio;//INTERES_MORATORIO;	
	Double ivaMoratorio;//IVA_MORATORIO;	
	Double total;//TOTAL;	
	Integer diasVencido;//DIAS_VENCIDO;	
	Double igual30Dias;//IGUAL_30_DIAS;	
	Double igual60Dias;//IGUAL_60_DIAS;	
	Double igual90Dias;//IGUAL_90_DIAS;	
	Double igual120Dias;//IGUAL_120_DIAS;	
	Double igual150Dias;//IGUAL_150_DIAS;	
	Double igual1800Dias;//IGUAL_180_DIAS;	
	Double igual210Dias;//IGUAL_210_DIAS;	
	Double igual240Dias;//IGUAL_240_DIAS;	
	Double mayor240Dias;//;	MAYOR_240_DIAS
	Double saldoInsoluto;//SALDO_INSOLUTO;	
	Double interesPeriodo;//INTERES_PERIODO;	
	Double ivaPeriodo;//IVA_PERIODO;	
	String fechaUltimoPago;//FECHA_ULTIMO_PAGO;	
	Double montoPagado;//MONTO_PAGADO;	
	Double mensualidad;//MENSUALIDAD;	
	Double totalInteresCovid;//TOTAL_INTERES_COVID;
	Double totalIvaCovid;//TOTAL_IVA_COVID;	
	Double totalCovid;//TOTAL_COVID;	
	Double pagoMensualInteresCovid;//PAGO_MENSUAL_INTERES_COVID;	
	Double pagoMensualdIvaCovid;//PAGO_MENSUAL_IVA_COVID;	
	Double totalmensualCovid;//TOTAL_MENSUAL_COVID;	
	Double sumaProximoPaoMasCovid;//SUMA_PROX_PAGO_MAS_COVID;
	Double diferidoInteresPendiente; //DIFER_INT_PEND
	Double diferidoIVAPendiente;//DIFER_IVA_PEND
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public Double getCapitalVencido() {
		return capitalVencido;
	}
	public void setCapitalVencido(Double capitalVencido) {
		this.capitalVencido = capitalVencido;
	}
	public Double getInteresVencido() {
		return interesVencido;
	}
	public void setInteresVencido(Double interesVencido) {
		this.interesVencido = interesVencido;
	}
	public Double getIvaVencido() {
		return ivaVencido;
	}
	public void setIvaVencido(Double ivaVencido) {
		this.ivaVencido = ivaVencido;
	}
	public Double getCargos() {
		return cargos;
	}
	public void setCargos(Double cargos) {
		this.cargos = cargos;
	}
	public Double getInteresMoratorio() {
		return interesMoratorio;
	}
	public void setInteresMoratorio(Double interesMoratorio) {
		this.interesMoratorio = interesMoratorio;
	}
	public Double getIvaMoratorio() {
		return ivaMoratorio;
	}
	public void setIvaMoratorio(Double ivaMoratorio) {
		this.ivaMoratorio = ivaMoratorio;
	}
	public Double getTotal() {
		return total;
	}
	public void setTotal(Double total) {
		this.total = total;
	}
	public Integer getDiasVencido() {
		return diasVencido;
	}
	public void setDiasVencido(Integer diasVencido) {
		this.diasVencido = diasVencido;
	}
	public Double getIgual30Dias() {
		return igual30Dias;
	}
	public void setIgual30Dias(Double igual30Dias) {
		this.igual30Dias = igual30Dias;
	}
	public Double getIgual60Dias() {
		return igual60Dias;
	}
	public void setIgual60Dias(Double igual60Dias) {
		this.igual60Dias = igual60Dias;
	}
	public Double getIgual90Dias() {
		return igual90Dias;
	}
	public void setIgual90Dias(Double igual90Dias) {
		this.igual90Dias = igual90Dias;
	}
	public Double getIgual120Dias() {
		return igual120Dias;
	}
	public void setIgual120Dias(Double igual120Dias) {
		this.igual120Dias = igual120Dias;
	}
	public Double getIgual150Dias() {
		return igual150Dias;
	}
	public void setIgual150Dias(Double igual150Dias) {
		this.igual150Dias = igual150Dias;
	}
	public Double getIgual1800Dias() {
		return igual1800Dias;
	}
	public void setIgual1800Dias(Double igual1800Dias) {
		this.igual1800Dias = igual1800Dias;
	}
	public Double getIgual210Dias() {
		return igual210Dias;
	}
	public void setIgual210Dias(Double igual210Dias) {
		this.igual210Dias = igual210Dias;
	}
	public Double getIgual240Dias() {
		return igual240Dias;
	}
	public void setIgual240Dias(Double igual240Dias) {
		this.igual240Dias = igual240Dias;
	}
	public Double getMayor240Dias() {
		return mayor240Dias;
	}
	public void setMayor240Dias(Double mayor240Dias) {
		this.mayor240Dias = mayor240Dias;
	}
	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}
	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	public Double getInteresPeriodo() {
		return interesPeriodo;
	}
	public void setInteresPeriodo(Double interesPeriodo) {
		this.interesPeriodo = interesPeriodo;
	}
	public Double getIvaPeriodo() {
		return ivaPeriodo;
	}
	public void setIvaPeriodo(Double ivaPeriodo) {
		this.ivaPeriodo = ivaPeriodo;
	}
	public String getFechaUltimoPago() {
		return fechaUltimoPago;
	}
	public void setFechaUltimoPago(String fechaUltimoPago) {
		this.fechaUltimoPago = fechaUltimoPago;
	}
	public Double getMontoPagado() {
		return montoPagado;
	}
	public void setMontoPagado(Double montoPagado) {
		this.montoPagado = montoPagado;
	}
	public Double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public Double getTotalInteresCovid() {
		return totalInteresCovid;
	}
	public void setTotalInteresCovid(Double totalInteresCovid) {
		this.totalInteresCovid = totalInteresCovid;
	}
	public Double getTotalIvaCovid() {
		return totalIvaCovid;
	}
	public void setTotalIvaCovid(Double totalIvaCovid) {
		this.totalIvaCovid = totalIvaCovid;
	}
	public Double getTotalCovid() {
		return totalCovid;
	}
	public void setTotalCovid(Double totalCovid) {
		this.totalCovid = totalCovid;
	}
	public Double getPagoMensualInteresCovid() {
		return pagoMensualInteresCovid;
	}
	public void setPagoMensualInteresCovid(Double pagoMensualInteresCovid) {
		this.pagoMensualInteresCovid = pagoMensualInteresCovid;
	}
	public Double getPagoMensualdIvaCovid() {
		return pagoMensualdIvaCovid;
	}
	public void setPagoMensualdIvaCovid(Double pagoMensualdIvaCovid) {
		this.pagoMensualdIvaCovid = pagoMensualdIvaCovid;
	}
	public Double getTotalmensualCovid() {
		return totalmensualCovid;
	}
	public void setTotalmensualCovid(Double totalmensualCovid) {
		this.totalmensualCovid = totalmensualCovid;
	}
	public Double getSumaProximoPaoMasCovid() {
		return sumaProximoPaoMasCovid;
	}
	public void setSumaProximoPaoMasCovid(Double sumaProximoPaoMasCovid) {
		this.sumaProximoPaoMasCovid = sumaProximoPaoMasCovid;
	}
	
	public Double getDiferidoInteresPendiente() {
		return diferidoInteresPendiente;
	}
	public void setDiferidoInteresPendiente(Double diferidoInteresPendiente) {
		this.diferidoInteresPendiente = diferidoInteresPendiente;
	}
	public Double getDiferidoIVAPendiente() {
		return diferidoIVAPendiente;
	}
	public void setDiferidoIVAPendiente(Double diferidoIVAPendiente) {
		this.diferidoIVAPendiente = diferidoIVAPendiente;
	}
	@Override
	public String toString() {
		return  contrato + "|" 
				+  estatus + "|" 
				+ nombreCliente + "|" 
				+ capitalVencido + "|" 
				+ interesVencido + "|" 
				+ ivaVencido + "|" 
				+ cargos + "|" 
				+ interesMoratorio + "|" 
				+ ivaMoratorio + "|" 
				+ total + "|" 
				+ diasVencido + "|" 
				+ igual30Dias + "|" 
				+ igual60Dias + "|" 
				+ igual90Dias + "|" 
				+ igual120Dias + "|" 
				+ igual150Dias + "|" 
				+ igual1800Dias + "|" 
				+ igual210Dias + "|" 
				+ igual240Dias + "|" 
				+ mayor240Dias + "|" 
				+ saldoInsoluto + "|" 
				+ interesPeriodo + "|" 
				+ ivaPeriodo + "|" 
				+ fechaUltimoPago  + "|" 
				+ montoPagado + "|" 
				+ mensualidad + "|" 
				+ totalInteresCovid + "|" 
				+ totalIvaCovid + "|" 
				+ totalCovid + "|" 
				+ pagoMensualInteresCovid + "|" 
				+ pagoMensualdIvaCovid + "|" 
				+ totalmensualCovid + "|" 
				+ sumaProximoPaoMasCovid + "|" 
				+ diferidoInteresPendiente + "|" 
				+ diferidoIVAPendiente 
				;
	}

	
}
