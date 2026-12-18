package finanmadrid.beans.comision;

import java.util.Date;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.parser.Parser;

public class ConsultaComisionBean implements ValueObject  {
	private static final long serialVersionUID = 1L;
	
	private Long   idOper;
	private String numeroContrato;
	private Date   fechaActivacion;
	private String cliente;
	private String prescriptor;
	private String asesor;
	private String oficina;
	private String tarifa;
	private Double tasa;
	private Double comisionPrescriptor;
	private Long   plazoFinal;
	private Double montoFinanciado;
	private Double comisionCedida;
	private String comisionista;
	private Date   fechaPago;
	private Double importePago;
	private Double porcentaje;
	private Double montoAccesorios;
	private Double montoGaraExt;

	private String descripcionComiApe;
	private Double montoComiApe;
	private String descripcionAuto;
	private Double montoAuto;
	private String descripcionSegVida;
	private Double montoSegVida;
	private String descripcionSegAuto;	
	private Double montoSegAuto;

	
	public String getMontoAccesoriosFt(){
		if(montoAccesorios==null)
			return "";
		return Parser.toMoneda(montoAccesorios); 
	}
	public String getMontoGaraExtFt(){
		if(montoGaraExt==null)
			return "";	
		return Parser.toMoneda(montoGaraExt); 
	}
	
	public Double getMontoAccesorios() {
		return montoAccesorios;
	}
	public void setMontoAccesorios(Double montoAccesorios) {
		this.montoAccesorios = montoAccesorios;
	}
	public Double getMontoGaraExt() {
		return montoGaraExt;
	}
	public void setMontoGaraExt(Double montoGaraExt) {
		this.montoGaraExt = montoGaraExt;
	}
	public Double getPorcentaje() {
		return porcentaje;
	}
	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}
	public String getFechaPagoFt(){
		if(fechaPago==null)
			return "";
		return Parser.shDate(fechaPago); 
	}	
	public String getMontoAutoFt(){
		if(montoAuto==null)
			return "";
		return Parser.toMoneda(montoAuto); 
	}
	public String getMontoComiApeFt(){
		if(montoComiApe==null)
			return "";
		return Parser.toMoneda(montoComiApe); 
	}
	public String getMontoSegVidaFt(){
		if(montoSegVida==null)
			return "";
		return Parser.toMoneda(montoSegVida); 
	}
	public String getMontoSegAutoFt(){
		if(montoSegAuto==null)
			return "";
		return Parser.toMoneda(montoSegAuto); 
	}
	
	public String getComiCedida(){
		if(comisionCedida==null)
			return "";
		return Parser.toMoneda(comisionCedida); 
	}
	
	public String getImpPago(){
		if(importePago==null)
			return "";
		return Parser.toMoneda(importePago); 
	}
	
	public Double getImportePago() {
		return importePago;
	}

	public void setImportePago(Double importePago) {
		this.importePago = importePago;
	}

	public String getMontoFinan(){
		if(montoFinanciado==null)
			return "";
		return Parser.toMoneda(montoFinanciado); 
	}
	
	public String getFechaActi(){
		return Parser.shDate(fechaActivacion);
	} 
	
	public Date getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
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
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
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
	public String getTarifa() {
		return tarifa;
	}
	public void setTarifa(String tarifa) {
		this.tarifa = tarifa;
	}
	public Double getTasa() {
		return tasa;
	}
	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}
	public Double getComisionPrescriptor() {
		return comisionPrescriptor;
	}
	public void setComisionPrescriptor(Double comisionPrescriptor) {
		this.comisionPrescriptor = comisionPrescriptor;
	}
	public Long getPlazoFinal() {
		return plazoFinal;
	}
	public void setPlazoFinal(Long plazoFinal) {
		this.plazoFinal = plazoFinal;
	}
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	public Double getComisionCedida() {
		return comisionCedida;
	}
	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}
	public String getComisionista() {
		return comisionista;
	}
	public void setComisionista(String comisionista) {
		this.comisionista = comisionista;
	}
	public String getDescripcionComiApe() {
		return descripcionComiApe;
	}
	public void setDescripcionComiApe(String descripcionComiApe) {
		this.descripcionComiApe = descripcionComiApe;
	}
	public Double getMontoComiApe() {
		return montoComiApe;
	}
	public void setMontoComiApe(Double montoComiApe) {
		this.montoComiApe = montoComiApe;
	}
	public String getDescripcionAuto() {
		return descripcionAuto;
	}
	public void setDescripcionAuto(String descripcionAuto) {
		this.descripcionAuto = descripcionAuto;
	}
	public Double getMontoAuto() {
		return montoAuto;
	}
	public void setMontoAuto(Double montoAuto) {
		this.montoAuto = montoAuto;
	}
	public String getDescripcionSegVida() {
		return descripcionSegVida;
	}
	public void setDescripcionSegVida(String descripcionSegVida) {
		this.descripcionSegVida = descripcionSegVida;
	}
	public Double getMontoSegVida() {
		return montoSegVida;
	}
	public void setMontoSegVida(Double montoSegVida) {
		this.montoSegVida = montoSegVida;
	}
	public String getDescripcionSegAuto() {
		return descripcionSegAuto;
	}
	public void setDescripcionSegAuto(String descripcionSegAuto) {
		this.descripcionSegAuto = descripcionSegAuto;
	}
	public Double getMontoSegAuto() {
		return montoSegAuto;
	}
	public void setMontoSegAuto(Double montoSegAuto) {
		this.montoSegAuto = montoSegAuto;
	}
	
}
