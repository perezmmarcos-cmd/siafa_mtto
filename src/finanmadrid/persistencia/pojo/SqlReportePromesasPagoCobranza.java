package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlReportePromesasPagoCobranza implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long   idPromesasCobranza;
	private Long   idOper;
	private String numeroContrato;
	private String nombreCliente;
	private Date   fechaCaptura;
	private Date   fechaIngresoPromesa;
	private String empresaCobranza;
	private String cobrador;
	private Date   fechaCobro;
	private Double montoCobro;
	private Double montoPromesa;
	private String comentario;
	private String seguimiento;
	private Double montoPromesaReal;
	private Date   fechaPromesaReal;
	
	public SqlReportePromesasPagoCobranza() {

	}

	public SqlReportePromesasPagoCobranza(Long idPromesasCobranza, Long idOper,
			String numeroContrato, String nombreCliente, Date fechaCaptura,
			Date fechaIngresoPromesa, String empresaCobranza, String cobrador,
			Date fechaCobro, Double montoCobro, Double montoPromesa,
			String comentario, String seguimiento, Double montoPromesaReal,
			Date fechaPromesaReal) {
		super();
		this.idPromesasCobranza = idPromesasCobranza;
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.nombreCliente = nombreCliente;
		this.fechaCaptura = fechaCaptura;
		this.fechaIngresoPromesa = fechaIngresoPromesa;
		this.empresaCobranza = empresaCobranza;
		this.cobrador = cobrador;
		this.fechaCobro = fechaCobro;
		this.montoCobro = montoCobro;
		this.montoPromesa = montoPromesa;
		this.comentario = comentario;
		this.seguimiento = seguimiento;
		this.montoPromesaReal = montoPromesaReal;
		this.fechaPromesaReal = fechaPromesaReal;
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

	public String getNombreCliente() {
		return nombreCliente;
	}

	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	public Date getFechaIngresoPromesa() {
		return fechaIngresoPromesa;
	}

	public void setFechaIngresoPromesa(Date fechaIngresoPromesa) {
		this.fechaIngresoPromesa = fechaIngresoPromesa;
	}

	public String getEmpresaCobranza() {
		return empresaCobranza;
	}

	public void setEmpresaCobranza(String empresaCobranza) {
		this.empresaCobranza = empresaCobranza;
	}

	public String getCobrador() {
		return cobrador;
	}

	public void setCobrador(String cobrador) {
		this.cobrador = cobrador;
	}

	public Date getFechaCobro() {
		return fechaCobro;
	}

	public void setFechaCobro(Date fechaCobro) {
		this.fechaCobro = fechaCobro;
	}

	public Double getMontoCobro() {
		return montoCobro;
	}

	public void setMontoCobro(Double montoCobro) {
		this.montoCobro = montoCobro;
	}

	public Date getFechaCaptura() {
		return fechaCaptura;
	}

	public void setFechaCaptura(Date fechaCaptura) {
		this.fechaCaptura = fechaCaptura;
	}

	public Long getIdPromesasCobranza() {
		return idPromesasCobranza;
	}

	public void setIdPromesasCobranza(Long idPromesasCobranza) {
		this.idPromesasCobranza = idPromesasCobranza;
	}

	public Double getMontoPromesa() {
		return montoPromesa;
	}

	public void setMontoPromesa(Double montoPromesa) {
		this.montoPromesa = montoPromesa;
	}

	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

	public String getSeguimiento() {
		return seguimiento;
	}

	public void setSeguimiento(String seguimiento) {
		this.seguimiento = seguimiento;
	}

	public Double getMontoPromesaReal() {
		return montoPromesaReal;
	}

	public void setMontoPromesaReal(Double montoPromesaReal) {
		this.montoPromesaReal = montoPromesaReal;
	}

	public Date getFechaPromesaReal() {
		return fechaPromesaReal;
	}

	public void setFechaPromesaReal(Date fechaPromesaReal) {
		this.fechaPromesaReal = fechaPromesaReal;
	}
	
}
