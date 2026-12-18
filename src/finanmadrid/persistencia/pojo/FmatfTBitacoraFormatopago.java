package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTBitacoraFormatopago implements Serializable {

	private Long idBitacoraFormatopago;
	private ProspectoOperaciones prospectoOperaciones;
	private String contrato;
	private String cliente;
	private String oficina;
	private Date fechaInicial;
	private Date fechaFinal;
	private String duracion;
	private FmatfTCatStatusFormatopago fmatfTCatStatusFormatopago;
	private String area;
	private FmatfTCatRechazos fmatfTCatRechazos;
	private String observacion;
	private CatUsuarios catUsuarios;
	
	
	public FmatfTBitacoraFormatopago() {
		super();
	}

	public FmatfTBitacoraFormatopago(Long idBitacoraFormatopago) {
		super();
		this.idBitacoraFormatopago = idBitacoraFormatopago;
	}
	
	public FmatfTBitacoraFormatopago(Long idBitacoraFormatopago,ProspectoOperaciones prospectoOperaciones, String contrato, String cliente, String oficina, Date fechaInicial,
			Date fechaFinal, String duracion,	FmatfTCatStatusFormatopago fmatfTCatStatusFormatopago, String area,
			FmatfTCatRechazos fmatfTCatRechazos, String observacion) {
		super();
		this.idBitacoraFormatopago = idBitacoraFormatopago;
		this.prospectoOperaciones = prospectoOperaciones;
		this.contrato = contrato;
		this.cliente = cliente;
		this.oficina = oficina;
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.duracion = duracion;
		this.fmatfTCatStatusFormatopago = fmatfTCatStatusFormatopago;
		this.area = area;
		this.fmatfTCatRechazos = fmatfTCatRechazos;
		this.observacion = observacion;
	}

	public Long getIdBitacoraFormatopago() {
		return idBitacoraFormatopago;
	}
	public void setIdBitacoraFormatopago(Long idBitacoraFormatopago) {
		this.idBitacoraFormatopago = idBitacoraFormatopago;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public Date getFechaInicial() {
		return fechaInicial;
	}
	public void setFechaInicial(Date fechaInicial) {
		this.fechaInicial = fechaInicial;
	}
	public Date getFechaFinal() {
		return fechaFinal;
	}
	public void setFechaFinal(Date fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	public FmatfTCatStatusFormatopago getFmatfTCatStatusFormatopago() {
		return fmatfTCatStatusFormatopago;
	}
	public void setFmatfTCatStatusFormatopago(FmatfTCatStatusFormatopago fmatfTCatStatusFormatopago) {
		this.fmatfTCatStatusFormatopago = fmatfTCatStatusFormatopago;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public FmatfTCatRechazos getFmatfTCatRechazos() {
		return fmatfTCatRechazos;
	}
	public void setFmatfTCatRechazos(FmatfTCatRechazos fmatfTCatRechazos) {
		this.fmatfTCatRechazos = fmatfTCatRechazos;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public String getDuracion() {
		return duracion;
	}
	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	
}
