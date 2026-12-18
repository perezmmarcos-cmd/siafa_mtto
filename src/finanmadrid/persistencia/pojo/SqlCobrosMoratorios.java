package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlCobrosMoratorios implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private SqlCobrosMoratoriosId id;
	private String numeroContrato;
	private String nombreCliente;
	private String propietario;
	private Date   fechaVencimiento;
	private Double totalVencido;
	private Double moratorios;
	private Double ivaMoratorios;
	private Double capitalCobrado;
	private Double interesesCobrado;
	private Double moratorioCobrado;
	private Date   fechaPago;
	private Double moratorioCondonado;
	private String usuarioCondonacion;
	private String motivoCondonacion;
	private Date   fechaCondonacion;
	private Long   reciboB;
	
	public Long getReciboB() {
		return reciboB;
	}
	public void setReciboB(Long reciboB) {
		this.reciboB = reciboB;
	}
	public SqlCobrosMoratoriosId getId() {
		return id;
	}
	public void setId(SqlCobrosMoratoriosId id) {
		this.id = id;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	public Double getTotalVencido() {
		return totalVencido;
	}
	public void setTotalVencido(Double totalVencido) {
		this.totalVencido = totalVencido;
	}
	public Double getMoratorios() {
		return moratorios;
	}
	public void setMoratorios(Double moratorios) {
		this.moratorios = moratorios;
	}
	public Double getIvaMoratorios() {
		return ivaMoratorios;
	}
	public void setIvaMoratorios(Double ivaMoratorios) {
		this.ivaMoratorios = ivaMoratorios;
	}
	public Double getCapitalCobrado() {
		return capitalCobrado;
	}
	public void setCapitalCobrado(Double capitalCobrado) {
		this.capitalCobrado = capitalCobrado;
	}
	public Double getInteresesCobrado() {
		return interesesCobrado;
	}
	public void setInteresesCobrado(Double interesesCobrado) {
		this.interesesCobrado = interesesCobrado;
	}
	public Double getMoratorioCobrado() {
		return moratorioCobrado;
	}
	public void setMoratorioCobrado(Double moratorioCobrado) {
		this.moratorioCobrado = moratorioCobrado;
	}
	public Date getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}
	public Double getMoratorioCondonado() {
		return moratorioCondonado;
	}
	public void setMoratorioCondonado(Double moratorioCondonado) {
		this.moratorioCondonado = moratorioCondonado;
	}
	public String getUsuarioCondonacion() {
		return usuarioCondonacion;
	}
	public void setUsuarioCondonacion(String usuarioCondonacion) {
		this.usuarioCondonacion = usuarioCondonacion;
	}
	public String getMotivoCondonacion() {
		return motivoCondonacion;
	}
	public void setMotivoCondonacion(String motivoCondonacion) {
		this.motivoCondonacion = motivoCondonacion;
	}
	public Date getFechaCondonacion() {
		return fechaCondonacion;
	}
	public void setFechaCondonacion(Date fechaCondonacion) {
		this.fechaCondonacion = fechaCondonacion;
	}
	
}
