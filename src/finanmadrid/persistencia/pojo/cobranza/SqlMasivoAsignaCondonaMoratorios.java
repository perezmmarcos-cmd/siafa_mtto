package finanmadrid.persistencia.pojo.cobranza;

import java.util.Date;

import finanmadrid.persistencia.pojo.MasivoAsignaCondonaMoratoriosId;

public class SqlMasivoAsignaCondonaMoratorios implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	private MasivoAsignaCondonaMoratoriosId id;
	
	private Double pendienteTotal;
	private Double montoCalculadoAlVuelo;
	private Double importe;
	private Double iva;
	private Double deberMora;
	private Double pagarMora;
	private Double deudaReciboMoratorio;
	private Double montoCalculadoAnterior;
	private Long numeroReciboAnterior;
	private Double pendienteAnterior;
	private Long idImpagoMoraCalculadoAnterior;
	private Long idOperAnterior;
	private Double montoTotalPorReciboInteres;
	private Double montoTotalPorReciboIva;
	private Double importEaRestar;
	private Double ivAaRestar;
	private Double saneadorInteresTotalRecibo;
	private Double saneadorIvaTotalRecibo;
	private Long diasCalculo;
	private Date fechaInicioCalculo;
	private Date fechaFinCalculo;
	
	
	
	


	public SqlMasivoAsignaCondonaMoratorios(MasivoAsignaCondonaMoratoriosId id,
			Double pendienteTotal, Double montoCalculadoAlVuelo,
			Double importe, Double iva, Double deberMora, Double pagarMora,
			Double deudaReciboMoratorio, Double montoCalculadoAnterior,
			Long numeroReciboAnterior, Double pendienteAnterior,
			Long idImpagoMoraCalculadoAnterior, Long idOperAnterior,
			Double montoTotalPorReciboInteres, Double montoTotalPorReciboIva,
			Double importEaRestar, Double ivAaRestar,
			Double saneadorInteresTotalRecibo, Double saneadorIvaTotalRecibo,
			Long diasCalculo, Date fechaInicioCalculo, Date fechaFinCalculo) {
		super();
		this.id = id;
		this.pendienteTotal = pendienteTotal;
		this.montoCalculadoAlVuelo = montoCalculadoAlVuelo;
		this.importe = importe;
		this.iva = iva;
		this.deberMora = deberMora;
		this.pagarMora = pagarMora;
		this.deudaReciboMoratorio = deudaReciboMoratorio;
		this.montoCalculadoAnterior = montoCalculadoAnterior;
		this.numeroReciboAnterior = numeroReciboAnterior;
		this.pendienteAnterior = pendienteAnterior;
		this.idImpagoMoraCalculadoAnterior = idImpagoMoraCalculadoAnterior;
		this.idOperAnterior = idOperAnterior;
		this.montoTotalPorReciboInteres = montoTotalPorReciboInteres;
		this.montoTotalPorReciboIva = montoTotalPorReciboIva;
		this.importEaRestar = importEaRestar;
		this.ivAaRestar = ivAaRestar;
		this.saneadorInteresTotalRecibo = saneadorInteresTotalRecibo;
		this.saneadorIvaTotalRecibo = saneadorIvaTotalRecibo;
		this.diasCalculo = diasCalculo;
		this.fechaInicioCalculo = fechaInicioCalculo;
		this.fechaFinCalculo = fechaFinCalculo;
	}




	public SqlMasivoAsignaCondonaMoratorios() {
		super();
	}
	
	
	

	public Long getDiasCalculo() {
		return diasCalculo;
	}




	public void setDiasCalculo(Long diasCalculo) {
		this.diasCalculo = diasCalculo;
	}




	public Date getFechaInicioCalculo() {
		return fechaInicioCalculo;
	}




	public void setFechaInicioCalculo(Date fechaInicioCalculo) {
		this.fechaInicioCalculo = fechaInicioCalculo;
	}




	public Date getFechaFinCalculo() {
		return fechaFinCalculo;
	}




	public void setFechaFinCalculo(Date fechaFinCalculo) {
		this.fechaFinCalculo = fechaFinCalculo;
	}




	public Double getSaneadorInteresTotalRecibo() {
		return saneadorInteresTotalRecibo;
	}


	public void setSaneadorInteresTotalRecibo(Double saneadorInteresTotalRecibo) {
		this.saneadorInteresTotalRecibo = saneadorInteresTotalRecibo;
	}


	public Double getSaneadorIvaTotalRecibo() {
		return saneadorIvaTotalRecibo;
	}


	public void setSaneadorIvaTotalRecibo(Double saneadorIvaTotalRecibo) {
		this.saneadorIvaTotalRecibo = saneadorIvaTotalRecibo;
	}


	public Double getImportEaRestar() {
		return importEaRestar;
	}

	public void setImportEaRestar(Double importEaRestar) {
		this.importEaRestar = importEaRestar;
	}






	public Double getIvAaRestar() {
		return ivAaRestar;
	}






	public void setIvAaRestar(Double ivAaRestar) {
		this.ivAaRestar = ivAaRestar;
	}






	public Double getMontoTotalPorReciboInteres() {
		return montoTotalPorReciboInteres;
	}



	public void setMontoTotalPorReciboInteres(Double montoTotalPorReciboInteres) {
		this.montoTotalPorReciboInteres = montoTotalPorReciboInteres;
	}



	public Double getMontoTotalPorReciboIva() {
		return montoTotalPorReciboIva;
	}



	public void setMontoTotalPorReciboIva(Double montoTotalPorReciboIva) {
		this.montoTotalPorReciboIva = montoTotalPorReciboIva;
	}



	public Long getIdOperAnterior() {
		return idOperAnterior;
	}







	public void setIdOperAnterior(Long idOperAnterior) {
		this.idOperAnterior = idOperAnterior;
	}







	public Long getIdImpagoMoraCalculadoAnterior() {
		return idImpagoMoraCalculadoAnterior;
	}

	public void setIdImpagoMoraCalculadoAnterior(Long idImpagoMoraCalculadoAnterior) {
		this.idImpagoMoraCalculadoAnterior = idImpagoMoraCalculadoAnterior;
	}

	public Double getMontoCalculadoAnterior() {
		return montoCalculadoAnterior;
	}

	public void setMontoCalculadoAnterior(Double montoCalculadoAnterior) {
		this.montoCalculadoAnterior = montoCalculadoAnterior;
	}

	public Long getNumeroReciboAnterior() {
		return numeroReciboAnterior;
	}

	public void setNumeroReciboAnterior(Long numeroReciboAnterior) {
		this.numeroReciboAnterior = numeroReciboAnterior;
	}

	public Double getPendienteAnterior() {
		return pendienteAnterior;
	}

	public void setPendienteAnterior(Double pendienteAnterior) {
		this.pendienteAnterior = pendienteAnterior;
	}

	public Double getDeberMora() {
		return deberMora;
	}

	public void setDeberMora(Double deberMora) {
		this.deberMora = deberMora;
	}

	public Double getPagarMora() {
		return pagarMora;
	}

	public void setPagarMora(Double pagarMora) {
		this.pagarMora = pagarMora;
	}

	public Double getDeudaReciboMoratorio() {
		return deudaReciboMoratorio;
	}

	public void setDeudaReciboMoratorio(Double deudaReciboMoratorio) {
		this.deudaReciboMoratorio = deudaReciboMoratorio;
	}

	public MasivoAsignaCondonaMoratoriosId getId() {
		return id;
	}
	public void setId(MasivoAsignaCondonaMoratoriosId id) {
		this.id = id;
	}
	public Double getPendienteTotal() {
		return pendienteTotal;
	}
	public void setPendienteTotal(Double pendienteTotal) {
		this.pendienteTotal = pendienteTotal;
	}
	public Double getMontoCalculadoAlVuelo() {
		return montoCalculadoAlVuelo;
	}
	public void setMontoCalculadoAlVuelo(Double montoCalculadoAlVuelo) {
		this.montoCalculadoAlVuelo = montoCalculadoAlVuelo;
	}
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	
	
}