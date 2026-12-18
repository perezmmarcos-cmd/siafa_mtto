package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlSaldosAfavor implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private Long idProsOper;
	private String numeroContrato;
	private String propietario;
//	private String fechaInicio;
//	private String fechaFin;
//	private String periodo;
	
	private String tipoCartera;
	private String fechaActivacion;
	private String fechaLiquidacion;
	private String estatusContrato;
	private String conceptoCuenta;
	private String fechaNotificacion;
	private Double saldosAfavor;
	private Double saldoPagado;
	private Double saldoPorPagar;
	private String fechaPago;
	private String correo;
	private String telefono;
	private String titularCuenta;
	private String banco; 
	private String nombreCompletoCliente;
	private String nombreCompletoTitular;
	private String tipoCuenta;
	private String cuenta;
	private Double monto;
	private String estatusNotificacion;
	private String periodo;
	private Long idSaldosDevolucion;
	private String rfc;
	private Long idEstatusSaldos;
	private String fechaCobro;
	private String fecha_validar_por_pagar;
	
	
	public SqlSaldosAfavor() {
	}
	
	public String getFecha_validar_por_pagar() {
		return fecha_validar_por_pagar;
	}

	public void setFecha_validar_por_pagar(String fechaValidarPorPagar) {
		fecha_validar_por_pagar = fechaValidarPorPagar;
	}

		public String getFechaCobro() {
		return fechaCobro;
	}

	public void setFechaCobro(String fechaCobro) {
		this.fechaCobro = fechaCobro;
	}

	public Long getIdEstatusSaldos() {
		return idEstatusSaldos;
	}

	public void setIdEstatusSaldos(Long idEstatusSaldos) {
		this.idEstatusSaldos = idEstatusSaldos;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public Long getIdSaldosDevolucion() {
		return idSaldosDevolucion;
	}

	public void setIdSaldosDevolucion(Long idSaldosDevolucion) {
		this.idSaldosDevolucion = idSaldosDevolucion;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getTipoCuenta() {
		return tipoCuenta;
	}

	public void setTipoCuenta(String tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public String getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getFechaLiquidacion() {
		return fechaLiquidacion;
	}

	public void setFechaLiquidacion(String fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}

	public String getEstatusContrato() {
		return estatusContrato;
	}

	public void setEstatusContrato(String estatusContrato) {
		this.estatusContrato = estatusContrato;
	}

	public String getConceptoCuenta() {
		return conceptoCuenta;
	}

	public void setConceptoCuenta(String conceptoCuenta) {
		this.conceptoCuenta = conceptoCuenta;
	}

	public String getFechaNotificacion() {
		return fechaNotificacion;
	}

	public void setFechaNotificacion(String fechaNotificacion) {
		this.fechaNotificacion = fechaNotificacion;
	}

	public Double getSaldosAfavor() {
		return saldosAfavor;
	}

	public void setSaldosAfavor(Double saldosAfavor) {
		this.saldosAfavor = saldosAfavor;
	}

	public Double getSaldoPagado() {
		return saldoPagado;
	}

	public void setSaldoPagado(Double saldoPagado) {
		this.saldoPagado = saldoPagado;
	}

	public Double getSaldoPorPagar() {
		return saldoPorPagar;
	}

	public void setSaldoPorPagar(Double saldoPorPagar) {
		this.saldoPorPagar = saldoPorPagar;
	}

	public String getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getTitularCuenta() {
		return titularCuenta;
	}

	public void setTitularCuenta(String titularCuenta) {
		this.titularCuenta = titularCuenta;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}


	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public String getNombreCompletoCliente() {
		return nombreCompletoCliente;
	}

	public void setNombreCompletoCliente(String nombreCompletoCliente) {
		this.nombreCompletoCliente = nombreCompletoCliente;
	}

	public String getNombreCompletoTitular() {
		return nombreCompletoTitular;
	}

	public void setNombreCompletoTitular(String nombreCompletoTitular) {
		this.nombreCompletoTitular = nombreCompletoTitular;
	}


	public String getEstatusNotificacion() {
		return estatusNotificacion;
	}


	public void setEstatusNotificacion(String estatusNotificacion) {
		this.estatusNotificacion = estatusNotificacion;
	}
	
	
	
	
	
}
