package finanmadrid.beans.procesos.cobros;

public class ReversoCobrosBean {
	
	private String idOper;
	private String idDetCobros;
	private String descTipo;
	private String numeroRecibo;
	private String fechaVencimiento;
	private String saldoInsoluto;
	private String mensualidad;
	private String estatus;
	private String fechaCobro;
	private String impPagado;
	private String impDisperso;
	private String tipoAplicacion;
	private String descBanco;
	private String fechaFirma;
	private String totalFinanciar;
	
	
	public ReversoCobrosBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getDescBanco() {
		return descBanco;
	}
	
	public String getIdOper() {
		return idOper;
	}

	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}

	public String getIdDetCobros() {
		return idDetCobros;
	}

	public void setIdDetCobros(String idDetCobros) {
		this.idDetCobros = idDetCobros;
	}

	public String getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(String numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public String getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public String getSaldoInsoluto() {
		return saldoInsoluto;
	}

	public void setSaldoInsoluto(String saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}

	public String getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(String mensualidad) {
		this.mensualidad = mensualidad;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getFechaCobro() {
		return fechaCobro;
	}

	public void setFechaCobro(String fechaCobro) {
		this.fechaCobro = fechaCobro;
	}

	public String getImpPagado() {
		return impPagado;
	}

	public void setImpPagado(String impPagado) {
		this.impPagado = impPagado;
	}

	public String getImpDisperso() {
		return impDisperso;
	}

	public void setImpDisperso(String impDisperso) {
		this.impDisperso = impDisperso;
	}

	public String getTipoAplicacion() {
		return tipoAplicacion;
	}

	public void setTipoAplicacion(String tipoAplicacion) {
		this.tipoAplicacion = tipoAplicacion;
	}

	public String getFechaFirma() {
		return fechaFirma;
	}

	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}

	public String getTotalFinanciar() {
		return totalFinanciar;
	}

	public void setTotalFinanciar(String totalFinanciar) {
		this.totalFinanciar = totalFinanciar;
	}

	public void setDescBanco(String descBanco) {
		this.descBanco = descBanco;
	}

	public String getDescTipo() {
		return descTipo;
	}

	public void setDescTipo(String descTipo) {
		this.descTipo = descTipo;
	}

	public ReversoCobrosBean(String idOper, String idDetCobros,
			String descTipo, String numeroRecibo, String fechaVencimiento,
			String saldoInsoluto, String mensualidad, String estatus,
			String fechaCobro, String impPagado, String impDisperso,
			String tipoAplicacion, String descBanco, String fechaFirma,
			String totalFinanciar) {
		super();
		this.idOper = idOper;
		this.idDetCobros = idDetCobros;
		this.descTipo = descTipo;
		this.numeroRecibo = numeroRecibo;
		this.fechaVencimiento = fechaVencimiento;
		this.saldoInsoluto = saldoInsoluto;
		this.mensualidad = mensualidad;
		this.estatus = estatus;
		this.fechaCobro = fechaCobro;
		this.impPagado = impPagado;
		this.impDisperso = impDisperso;
		this.tipoAplicacion = tipoAplicacion;
		this.descBanco = descBanco;
		this.fechaFirma = fechaFirma;
		this.totalFinanciar = totalFinanciar;
	}
	
}
