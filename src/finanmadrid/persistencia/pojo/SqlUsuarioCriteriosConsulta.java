package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;

public class SqlUsuarioCriteriosConsulta implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private SqlUsuarioCriteriosConsultaId id;
	private String numeroContrato;
	private String tipoPersona;
	private String nombreCliente;
	private Date   fechaActivacion;
	private String estatus;
	private Double importeFinanciado;
	private Double saldoInsoluto;
	private Double importeImpagado;
	private Long   idProsOper;
	private String rfc;
	private String asesor;
	private String oficina;
	private String vendedor;
	private String deudaCovid;
	private String sucursalCi;
	private String regionalCi;
	private String reestructurado;
	private String etapaActual;
	
	public String getEtapaActual() {
		return etapaActual;
	}

	public void setEtapaActual(String etapaActual) {
		this.etapaActual = etapaActual;
	}

	public String getReestructurado() {
		return reestructurado;
	}

	public void setReestructurado(String reestructurado) {
		this.reestructurado = reestructurado;
	}

	public String getSucursalCi() {
		return sucursalCi;
	}

	public void setSucursalCi(String sucursalCi) {
		this.sucursalCi = sucursalCi;
	}

	public String getRegionalCi() {
		return regionalCi;
	}

	public void setRegionalCi(String regionalCi) {
		this.regionalCi = regionalCi;
	}

	public String getDeudaCovid() {
		return deudaCovid;
	}

	public void setDeudaCovid(String deudaCovid) {
		this.deudaCovid = deudaCovid;
	}

	public String getVendedor() {
		return vendedor;
	}

	public void setVendedor(String vendedor) {
		this.vendedor = vendedor;
	}

	public SqlUsuarioCriteriosConsultaId getId() {
		return id;
	}

	public void setId(SqlUsuarioCriteriosConsultaId id) {
		this.id = id;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getFechaFormateada(){
		if(fechaActivacion!= null){
			return Parser.shDate(fechaActivacion);
		} else {
			return "";
		}
	}
	
	public String getFinanciadoFormateado(){
		if(importeFinanciado!= null){
			return Parser.toFmtMoneda(importeFinanciado);
		}else{
			return "";
		}
	}
	
	public String getInsolutoFormateado(){
		if(saldoInsoluto!= null){
			return Parser.toFmtMoneda(saldoInsoluto);
		}else{
			return "";
		}
	}
	
	public String getImpagadoFormateado(){
		if(importeImpagado!= null){
			return Parser.toFmtMoneda(importeImpagado);
		}else{
			return "";
		}
	}
	
	public String getAmortizacion(){
		return "mostrar";
	}
	
	public String getConsulta(){
		return "detalle";
	}

	public String getPagos(){
		return "simulador";
	}

	public String getCobros(){
		return "cobros";
	}		
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}
	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}
	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}
	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	public Double getImporteImpagado() {
		return importeImpagado;
	}
	public void setImporteImpagado(Double importeImpagado) {
		this.importeImpagado = importeImpagado;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getAsesor() {
		return asesor;
	}

	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	
	
}
