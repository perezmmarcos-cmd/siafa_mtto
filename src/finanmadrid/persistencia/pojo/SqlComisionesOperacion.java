package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
/**
 * 
 * @author amarroqu
 *
 */
public class SqlComisionesOperacion {
	
	private Long idOper;
	private String numeroContrato;
	private Date fechaActivacion;	
	private Long cveStatus;
	private String estatus;
	private VwClientesProspecto cliente;
	private DatosPerNiveles asesor;
	private DatosPerNiveles prescriptor;
	private Double importeFinanciado;
	private Double comisionInicial;
	private Double comisionActual;
	private Double importePagado;
	private String idNivel1;
	
	
	public String getIdNivel1() {
		return idNivel1;
	}
	public void setIdNivel1(String idNivel1) {
		this.idNivel1 = idNivel1;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public Long getCveStatus() {
		return cveStatus;
	}
	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public VwClientesProspecto getCliente() {
		if (cliente == null){
			cliente = new VwClientesProspecto();
		}
		return cliente;
	}
	public void setCliente(VwClientesProspecto cliente) {
		this.cliente = cliente;
	}
	public DatosPerNiveles getAsesor() {
		if (asesor == null){
			asesor = new DatosPerNiveles();
		}
		return asesor;
	}
	public void setAsesor(DatosPerNiveles asesor) {
		this.asesor = asesor;
	}
	public DatosPerNiveles getPrescriptor() {
		if (prescriptor == null){
			prescriptor = new DatosPerNiveles();
		}
		return prescriptor;
	}
	public void setPrescriptor(DatosPerNiveles prescriptor) {
		this.prescriptor = prescriptor;
	}
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}
	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}
	public Double getComisionInicial() {
		return comisionInicial;
	}
	public void setComisionInicial(Double comisionInicial) {
		this.comisionInicial = comisionInicial;
	}
	public Double getComisionActual() {
		return comisionActual;
	}
	public void setComisionActual(Double comisionActual) {
		this.comisionActual = comisionActual;
	}
	public Double getImportePagado() {
		return importePagado;
	}
	public void setImportePagado(Double importePagado) {
		this.importePagado = importePagado;
	}
	
	public boolean isEditable(){
	  boolean editable = false;
		if (this.cveStatus != null){
			editable = (EstatusOperacion.VIGENTE.getClave().equals(cveStatus) || EstatusOperacion.VENCIDO.getClave().equals(cveStatus));
		}
		return editable;
	}
}
