package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;
import org.fmm.archivos.carga.ArchivoCargado;

import finanmadrid.forms.procesos.ProcesosSiafaForm;
import finanmadrid.persistencia.pojo.Amortizaciones;

public class ReversoDetalleAmortizacionForm extends ProcesosSiafaForm{	
	private static final long serialVersionUID = 1L;
	private String mensajeExitoProceso;
	
	private String polizaAutoActual;

	private String cliente;
	private String contrato;
	private String propietario;
	
	private String txtContrato;
	
	private FormFile archivoReversos;
	
	private List<Amortizaciones> tablaAmortizacionActualList;
	private List<Amortizaciones> tablaAmortizacionSimulacionList;
	private List<ArchivoCargado> listaCargaArchivo;
	
	private String mensajeReciboIncremento;
	private String mensajeExistenPagosAReversar;
	private String mensajeIluminarReciboPivote;
	private String mensajeNORecibosAreversar;
	private String mensajeExitoCarga = "";
	
	
	private Long idProsOper;
	private String subOp;
	private String op;
	
	public String getMensajeNORecibosAreversar() {
		return mensajeNORecibosAreversar;
	}
	public void setMensajeNORecibosAreversar(String mensajeNORecibosAreversar) {
		this.mensajeNORecibosAreversar = mensajeNORecibosAreversar;
	}
	public String getMensajeIluminarReciboPivote() {
		return mensajeIluminarReciboPivote;
	}
	public void setMensajeIluminarReciboPivote(String mensajeIluminarReciboPivote) {
		this.mensajeIluminarReciboPivote = mensajeIluminarReciboPivote;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getSubOp() {
		return subOp;
	}
	public void setSubOp(String subOp) {
		this.subOp = subOp;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getPolizaAutoActual() {
		return polizaAutoActual;
	}
	public void setPolizaAutoActual(String polizaAutoActual) {
		this.polizaAutoActual = polizaAutoActual;
	}
	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}
	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}
	public List<Amortizaciones> getTablaAmortizacionActualList() {
		if(tablaAmortizacionActualList == null){
			tablaAmortizacionActualList = new ArrayList<Amortizaciones>();
		} 
		return tablaAmortizacionActualList;
	}
	public void setTablaAmortizacionActualList(
			List<Amortizaciones> tablaAmortizacionActualList) {
		this.tablaAmortizacionActualList = tablaAmortizacionActualList;
	}
	public List<Amortizaciones> getTablaAmortizacionSimulacionList() {
		if(tablaAmortizacionSimulacionList == null){
			tablaAmortizacionSimulacionList = new ArrayList<Amortizaciones>();
		} 
		return tablaAmortizacionSimulacionList;
		
	}
	public void setTablaAmortizacionSimulacionList(
			List<Amortizaciones> tablaAmortizacionSimulacionList) {
		this.tablaAmortizacionSimulacionList = tablaAmortizacionSimulacionList;
	}
	public String getMensajeReciboIncremento() {
		return mensajeReciboIncremento;
	}
	public void setMensajeReciboIncremento(String mensajeReciboIncremento) {
		this.mensajeReciboIncremento = mensajeReciboIncremento;
	}
	public String getMensajeExistenPagosAReversar() {
		return mensajeExistenPagosAReversar;
	}
	public void setMensajeExistenPagosAReversar(String mensajeExistenPagosAReversar) {
		this.mensajeExistenPagosAReversar = mensajeExistenPagosAReversar;
	}
	public FormFile getArchivoReversos() {
		return archivoReversos;
	}
	public void setArchivoReversos(FormFile archivoReversos) {
		this.archivoReversos = archivoReversos;
	}
	public String getMensajeExitoCarga() {
		return mensajeExitoCarga;
	}
	public void setMensajeExitoCarga(String mensajeExitoCarga) {
		this.mensajeExitoCarga = mensajeExitoCarga;
	}
	public List<ArchivoCargado> getListaCargaArchivo() {
		return listaCargaArchivo;
	}
	public void setListaCargaArchivo(List<ArchivoCargado> listaCargaArchivo) {
		this.listaCargaArchivo = listaCargaArchivo;
	}
	
}
