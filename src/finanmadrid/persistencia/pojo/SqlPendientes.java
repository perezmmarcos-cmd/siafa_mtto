package finanmadrid.persistencia.pojo;


/**
 * SaldosImpagados entity. @author MyEclipse Persistence Tools
 */

public class SqlPendientes implements java.io.Serializable {
	private static final long serialVersionUID = 1L;

	private SqlPendientesId id;
	private Penalizaciones penalizacion;
	private Double cobroAmortiza;
	private Double cobroAmortizaInteres;
	private Double cobroAmortizaIva;
	private Double cobroPenaliza;
	private Double cobroPenalizaIva;
	
	private Double comisionCobro;
	private Double ivaComisionCobro;
	private Double comisionDeber;
	private Double ivaComisionDeber;
	private Double mensualidadNominal;
	private Double mensualidadNominalCovid;
	private Double penalizacionDeber;
	private Double penalizacionCobrado;
	private Double pendienteNominal;
	private Double pendienteCovid;
	private Double pendientePenalizacion;
	private Double pendienteTotal;
	public SqlPendientes() {

	}

	public SqlPendientes(SqlPendientesId id, Penalizaciones penalizacion,
			Double cobroAmortiza, Double cobroPenaliza) {
		super();
		this.id = id;
		this.penalizacion = penalizacion;
		this.cobroAmortiza = cobroAmortiza;
		this.cobroPenaliza = cobroPenaliza;
	}
	
	
	
	public Double getPendienteTotal() {
		return pendienteTotal;
	}

	public void setPendienteTotal(Double pendienteTotal) {
		this.pendienteTotal = pendienteTotal;
	}

	public Double getPendientePenalizacion() {
		return pendientePenalizacion;
	}

	public void setPendientePenalizacion(Double pendientePenalizacion) {
		this.pendientePenalizacion = pendientePenalizacion;
	}

	public Double getPendienteNominal() {
		return pendienteNominal;
	}

	public void setPendienteNominal(Double pendienteNominal) {
		this.pendienteNominal = pendienteNominal;
	}

	public Double getPendienteCovid() {
		return pendienteCovid;
	}

	public void setPendienteCovid(Double pendienteCovid) {
		this.pendienteCovid = pendienteCovid;
	}

	public Double getPenalizacionCobrado() {
		return penalizacionCobrado;
	}

	public void setPenalizacionCobrado(Double penalizacionCobrado) {
		this.penalizacionCobrado = penalizacionCobrado;
	}

	public Double getPenalizacionDeber() {
		return penalizacionDeber;
	}

	public void setPenalizacionDeber(Double penalizacionDeber) {
		this.penalizacionDeber = penalizacionDeber;
	}

	public Double getComisionCobro() {
		return comisionCobro;
	}

	public void setComisionCobro(Double comisionCobro) {
		this.comisionCobro = comisionCobro;
	}

	public Double getIvaComisionCobro() {
		return ivaComisionCobro;
	}

	public void setIvaComisionCobro(Double ivaComisionCobro) {
		this.ivaComisionCobro = ivaComisionCobro;
	}

	public Double getComisionDeber() {
		return comisionDeber;
	}

	public void setComisionDeber(Double comisionDeber) {
		this.comisionDeber = comisionDeber;
	}

	public Double getIvaComisionDeber() {
		return ivaComisionDeber;
	}

	public void setIvaComisionDeber(Double ivaComisionDeber) {
		this.ivaComisionDeber = ivaComisionDeber;
	}

	public Double getMensualidadNominal() {
		return mensualidadNominal;
	}

	public void setMensualidadNominal(Double mensualidadNominal) {
		this.mensualidadNominal = mensualidadNominal;
	}

	public Double getMensualidadNominalCovid() {
		return mensualidadNominalCovid;
	}

	public void setMensualidadNominalCovid(Double mensualidadNominalCovid) {
		this.mensualidadNominalCovid = mensualidadNominalCovid;
	}

	public SqlPendientesId getId() {
		return id;
	}

	public void setId(SqlPendientesId id) {
		this.id = id;
	}

	public Penalizaciones getPenalizacion() {
		return penalizacion;
	}

	public void setPenalizacion(Penalizaciones penalizacion) {
		this.penalizacion = penalizacion;
	}

	public Double getCobroAmortiza() {
		return cobroAmortiza;
	}

	public void setCobroAmortiza(Double cobroAmortiza) {
		this.cobroAmortiza = cobroAmortiza;
	}

	public Double getCobroPenaliza() {
		return cobroPenaliza;
	}

	public void setCobroPenaliza(Double cobroPenaliza) {
		this.cobroPenaliza = cobroPenaliza;
	}

	public Double getCobroAmortizaInteres() {
		return cobroAmortizaInteres;
	}

	public void setCobroAmortizaInteres(Double cobroAmortizaInteres) {
		this.cobroAmortizaInteres = cobroAmortizaInteres;
	}

	public Double getCobroAmortizaIva() {
		return cobroAmortizaIva;
	}

	public void setCobroAmortizaIva(Double cobroAmortizaIva) {
		this.cobroAmortizaIva = cobroAmortizaIva;
	}

	public Double getCobroPenalizaIva() {
		return cobroPenalizaIva;
	}

	public void setCobroPenalizaIva(Double cobroPenalizaIva) {
		this.cobroPenalizaIva = cobroPenalizaIva;
	}

	public SqlPendientes(SqlPendientesId id, Penalizaciones penalizacion,
			Double cobroAmortiza, Double cobroAmortizaInteres,
			Double cobroAmortizaIva, Double cobroPenaliza,
			Double cobroPenalizaIva) {
		super();
		this.id = id;
		this.penalizacion = penalizacion;
		this.cobroAmortiza = cobroAmortiza;
		this.cobroAmortizaInteres = cobroAmortizaInteres;
		this.cobroAmortizaIva = cobroAmortizaIva;
		this.cobroPenaliza = cobroPenaliza;
		this.cobroPenalizaIva = cobroPenalizaIva;
	}
}