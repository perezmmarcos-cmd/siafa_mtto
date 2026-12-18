package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlResultadoCampaniaTelefonica implements Serializable{

	private String numeroContrato;
	private String contactado;
	private String tipoContacto;
	private String estatusPoliza;
	private String motivoRechazo;
	private String polizaVigente;
	private String tipoPoliza;
	private String primaNeta;
	private String derechoPoliza;
	private String iva;
	private String primaTotal;
	private String aseguradoraActual;
	private String vigenciaInicial;
	private String vigenciaFinal;
	private String polizaAnterior;
	private String aseguradoraAnterior;
	private String plazoCreditoTotal;
	private String plazoCreditoRemanente;
	private String fechaInicialCredito;
	private String fechaFinalCredito;
	private String mensualidadAnterior;
	private String mensualidadNueva;
	private String apellidoPaterno;
	private String apellidoMaterno;
	private String nombre;
	private String domicilio;
	private String colonia;
	private String cp;
	private String poblacion;
	private String estado;
	private String marca;
	private String tipo;
	private String subtipo;
	private String modelo;
	private String serie;
	private String telCasa;
	private String telOficina;
	private String telCelular;
	private String email;
	
	public SqlResultadoCampaniaTelefonica() {
	}

	public SqlResultadoCampaniaTelefonica(String vigenciaInicial, String vigenciaFin) {
		this.vigenciaInicial = vigenciaInicial;
		this.vigenciaFinal = vigenciaFin;
	}
	
	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getContactado() {
		return contactado;
	}

	public void setContactado(String contactado) {
		this.contactado = contactado;
	}

	public String getTipoContacto() {
		return tipoContacto;
	}

	public void setTipoContacto(String tipoContacto) {
		this.tipoContacto = tipoContacto;
	}

	public String getEstatusPoliza() {
		return estatusPoliza;
	}

	public void setEstatusPoliza(String estatusPoliza) {
		this.estatusPoliza = estatusPoliza;
	}

	public String getMotivoRechazo() {
		return motivoRechazo;
	}

	public void setMotivoRechazo(String motivoRechazo) {
		this.motivoRechazo = motivoRechazo;
	}

	public String getPolizaVigente() {
		return polizaVigente;
	}

	public void setPolizaVigente(String polizaVigente) {
		this.polizaVigente = polizaVigente;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}

	public String getPrimaNeta() {
		return primaNeta;
	}

	public void setPrimaNeta(String primaNeta) {
		this.primaNeta = primaNeta;
	}

	public String getDerechoPoliza() {
		return derechoPoliza;
	}

	public void setDerechoPoliza(String derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}

	public String getIva() {
		return iva;
	}

	public void setIva(String iva) {
		this.iva = iva;
	}

	public String getPrimaTotal() {
		return primaTotal;
	}

	public void setPrimaTotal(String primaTotal) {
		this.primaTotal = primaTotal;
	}

	public String getAseguradoraActual() {
		return aseguradoraActual;
	}

	public void setAseguradoraActual(String aseguradoraActual) {
		this.aseguradoraActual = aseguradoraActual;
	}

	public String getVigenciaInicial() {
		return vigenciaInicial;
	}

	public void setVigenciaInicial(String vigenciaInicial) {
		this.vigenciaInicial = vigenciaInicial;
	}

	public String getVigenciaFinal() {
		return vigenciaFinal;
	}

	public void setVigenciaFinal(String vigenciaFinal) {
		this.vigenciaFinal = vigenciaFinal;
	}

	public String getPolizaAnterior() {
		return polizaAnterior;
	}

	public void setPolizaAnterior(String polizaAnterior) {
		this.polizaAnterior = polizaAnterior;
	}

	public String getAseguradoraAnterior() {
		return aseguradoraAnterior;
	}

	public void setAseguradoraAnterior(String aseguradoraAnterior) {
		this.aseguradoraAnterior = aseguradoraAnterior;
	}

	public String getPlazoCreditoTotal() {
		return plazoCreditoTotal;
	}

	public void setPlazoCreditoTotal(String plazoCreditoTotal) {
		this.plazoCreditoTotal = plazoCreditoTotal;
	}

	public String getPlazoCreditoRemanente() {
		return plazoCreditoRemanente;
	}

	public void setPlazoCreditoRemanente(String plazoCreditoRemanente) {
		this.plazoCreditoRemanente = plazoCreditoRemanente;
	}

	public String getFechaInicialCredito() {
		return fechaInicialCredito;
	}

	public void setFechaInicialCredito(String fechaInicialCredito) {
		this.fechaInicialCredito = fechaInicialCredito;
	}

	public String getFechaFinalCredito() {
		return fechaFinalCredito;
	}

	public void setFechaFinalCredito(String fechaFinalCredito) {
		this.fechaFinalCredito = fechaFinalCredito;
	}

	public String getMensualidadAnterior() {
		return mensualidadAnterior;
	}

	public void setMensualidadAnterior(String mensualidadAnterior) {
		this.mensualidadAnterior = mensualidadAnterior;
	}

	public String getMensualidadNueva() {
		return mensualidadNueva;
	}

	public void setMensualidadNueva(String mensualidadNueva) {
		this.mensualidadNueva = mensualidadNueva;
	}

	public String getApellidoPaterno() {
		return apellidoPaterno;
	}

	public void setApellidoPaterno(String apellidoPaterno) {
		this.apellidoPaterno = apellidoPaterno;
	}

	public String getApellidoMaterno() {
		return apellidoMaterno;
	}

	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDomicilio() {
		return domicilio;
	}

	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getPoblacion() {
		return poblacion;
	}

	public void setPoblacion(String poblacion) {
		this.poblacion = poblacion;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getSubtipo() {
		return subtipo;
	}

	public void setSubtipo(String subtipo) {
		this.subtipo = subtipo;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getSerie() {
		return serie;
	}

	public void setSerie(String serie) {
		this.serie = serie;
	}

	public String getTelCasa() {
		return telCasa;
	}

	public void setTelCasa(String telCasa) {
		this.telCasa = telCasa;
	}

	public String getTelOficina() {
		return telOficina;
	}

	public void setTelOficina(String telOficina) {
		this.telOficina = telOficina;
	}

	public String getTelCelular() {
		return telCelular;
	}

	public void setTelCelular(String telCelular) {
		this.telCelular = telCelular;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}

