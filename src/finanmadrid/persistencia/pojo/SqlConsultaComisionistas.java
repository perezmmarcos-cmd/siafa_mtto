package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.comun.dominio.parser.Parser;

public class SqlConsultaComisionistas implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private SqlConsultaComisionistasId id;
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
	private Date   fechaPago;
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
	
	private Long   start;
	private boolean paginado;
	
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
	public Date getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}
	public SqlConsultaComisionistasId getId() {
		return id;
	}
	public void setId(SqlConsultaComisionistasId id) {
		this.id = id;
	}
	public String getDescripcionComiApe() {
		return descripcionComiApe;
	}
	public void setDescripcionComiApe(String descripcionComiApe) {
		this.descripcionComiApe = descripcionComiApe;
	}
	public String getDescripcionAuto() {
		return descripcionAuto;
	}
	public void setDescripcionAuto(String descripcionAuto) {
		this.descripcionAuto = descripcionAuto;
	}
	public String getDescripcionSegVida() {
		return descripcionSegVida;
	}
	public void setDescripcionSegVida(String descripcionSegVida) {
		this.descripcionSegVida = descripcionSegVida;
	}
	public String getDescripcionSegAuto() {
		return descripcionSegAuto;
	}
	public void setDescripcionSegAuto(String descripcionSegAuto) {
		this.descripcionSegAuto = descripcionSegAuto;
	}
	public Double getMontoComiApe() {
		return montoComiApe;
	}
	public void setMontoComiApe(Double montoComiApe) {
		this.montoComiApe = montoComiApe;
	}
	public Double getMontoAuto() {
		return montoAuto;
	}
	public void setMontoAuto(Double montoAuto) {
		this.montoAuto = montoAuto;
	}
	public Double getMontoSegVida() {
		return montoSegVida;
	}
	public void setMontoSegVida(Double montoSegVida) {
		this.montoSegVida = montoSegVida;
	}
	public Double getMontoSegAuto() {
		return montoSegAuto;
	}
	public void setMontoSegAuto(Double montoSegAuto) {
		this.montoSegAuto = montoSegAuto;
	}
	public String getMontoFinan(){
		if(montoFinanciado==null)
			return "";
		return Parser.toMoneda(montoFinanciado); 
	}
	public String getComiCedida(){
		if(comisionCedida==null)
			return "";
		return Parser.toMoneda(comisionCedida); 
	}
	public String getFechaActi(){
		return Parser.shDate(fechaActivacion);
	} 
	public Long getStart() {
		return start;
	}
	public void setStart(Long start) {
		this.start = start;
	}
	public boolean isPaginado() {
		return paginado;
	}
	public void setPaginado(boolean paginado) {
		this.paginado = paginado;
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


}
