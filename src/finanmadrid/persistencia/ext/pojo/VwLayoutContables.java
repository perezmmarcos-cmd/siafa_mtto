package finanmadrid.persistencia.ext.pojo;

import java.util.Date;

import finanmadrid.xml.xmlContabilidad.com.xml2cpp.config.LineType;

/**
 * VwLayoutContables entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwLayoutContables implements java.io.Serializable {

	// Fields
	private Long idContable;
	private Long idCuenta;
	private String periodo;
	private String fecha;
	private Double importe;
	private String naturaleza;
	private String tipoAsiento;
	private String referencia;
	private String descripcion;
	private String numeroContrato;
	private String centroCostos;
	private String agente;
	private String proveedores;
	private Date fechaContable;
	private Date fechaCreacion;
	private Long audUsuario;
	private Long idPeriodo;
	private Long idBanco;
	private Long idTransaccion;
	private Long idProceso;
	private Long idTipoCobro;
	private String numCtoCompleto;
	private Long idPropietario;
	private String subidentificador;

	// Constructors

	public String getNumCtoCompleto() {
		return numCtoCompleto;
	}

	public void setNumCtoCompleto(String numCtoCompleto) {
		this.numCtoCompleto = numCtoCompleto;
	}

	/** default constructor */
	public VwLayoutContables() {
	}
	
	public Long getIdContable() {
		return idContable;
	}

	public void setIdContable(Long idContable) {
		this.idContable = idContable;
	}

	public Long getIdCuenta() {
		return this.idCuenta;
	}

	public void setIdCuenta(Long idCuenta) {
		this.idCuenta = idCuenta;
	}

	public String getPeriodo() {
		return this.periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getFecha() {
		return this.fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public Double getImporte() {
		return this.importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public String getNaturaleza() {
		return this.naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public String getTipoAsiento() {
		return this.tipoAsiento;
	}

	public void setTipoAsiento(String tipoAsiento) {
		this.tipoAsiento = tipoAsiento;
	}

	public String getReferencia() {
		return this.referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getCentroCostos() {
		return this.centroCostos;
	}

	public void setCentroCostos(String centroCostos) {
		this.centroCostos = centroCostos;
	}

	public String getAgente() {
		return this.agente;
	}

	public void setAgente(String agente) {
		this.agente = agente;
	}

	public String getProveedores() {
		return this.proveedores;
	}

	public void setProveedores(String proveedores) {
		this.proveedores = proveedores;
	}

	public Date getFechaContable() {
		return this.fechaContable;
	}

	public void setFechaContable(Date fechaContable) {
		this.fechaContable = fechaContable;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Long getAudUsuario() {
		return this.audUsuario;
	}

	public void setAudUsuario(Long audUsuario) {
		this.audUsuario = audUsuario;
	}

	public Long getIdPeriodo() {
		return this.idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIdBanco() {
		return this.idBanco;
	}

	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}

	public Long getIdTransaccion() {
		return this.idTransaccion;
	}

	public void setIdTransaccion(Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	public Long getIdProceso() {
		return this.idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}

	public Long getIdTipoCobro() {
		return this.idTipoCobro;
	}

	public void setIdTipoCobro(Long idTipoCobro) {
		this.idTipoCobro = idTipoCobro;
	}
	
	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	

	public String getSubidentificador() {
		return subidentificador;
	}

	public void setSubidentificador(String subidentificador) {
		this.subidentificador = subidentificador;
	}

	public LineType parse2LineType(){
		LineType line= new LineType();
		line.setAccountCode(this.getIdCuenta()+"");
		line.setAccountingPeriod(this.getPeriodo().substring(4,7)+this.getPeriodo().substring(0,4));
		line.setBaseRate("1");
		line.setDebitCredit(this.getNaturaleza());
		line.setTransactionAmount(""+(double)(this.getImporte()));
		line.setCurrencyCode("MXN");
		line.setTransactionDate(this.getFecha().substring(6,8)+this.getFecha().substring(4,6)+this.getFecha().substring(0,4));
		line.setJournalSource(this.getAgente()+"");
		line.setJournalType(""+this.getTipoAsiento());
		line.setTransactionReference(""+this.getReferencia());
		line.setDescription(""+this.getDescripcion());
		line.setAllocationMarker("");
		line.setDueDate("");
		line.setAssetCode("");
		line.setAssetIndicator("");
		line.setAssetSubCode("");
		line.setAnalysisCode1(this.numeroContrato);
		line.setAnalysisCode2(this.centroCostos);
		line.setAnalysisCode3(this.getAgente());
		line.setAnalysisCode4(this.getProveedores());
		line.setAnalysisCode5("");
		line.setAnalysisCode6("");
		line.setAnalysisCode7("");
		line.setAnalysisCode8("");
		line.setAnalysisCode9("");
		line.setAnalysisCode10("");
		line.setSecondReference("");
		return line;
	}

}