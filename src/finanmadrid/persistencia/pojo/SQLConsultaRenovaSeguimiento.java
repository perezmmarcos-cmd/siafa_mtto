package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SQLConsultaRenovaSeguimiento implements Serializable {

	private String contrato; 			//NUM_CREDITO
	private String numPolizaNueva;		//NUM__NUEVA
	private String tipoPoliza;			//TIPO_POLIZA
	private Double primaNeta;			//PRIMA_NETA
	private Double derechoPoliza;		//DERECHO_POLIZA,
	private Double iva;                 //IVA
	private Double primaTotal;          //PRIMA_TOTAL,
    private String aseguradora;			//ASEGURADORA,
    private String fechaInicioVigencia; //VIG_INICIAL,
    private String fechaFinVigencia;    // VIG_FINAL,
    private String numPolizaAnt;		//NUM_POLIZA_ANT,
    private Long   plazoTotal;          //PLAZO_TOTAL,
    private Long   plazoRemanente;      //PLAZO_REMANENTE,
    private String fechaInicialCredito; //FECHA_INICAL,    
    private String fechaFinalCredito;   //FECHA_FINAL,
    private Double mensualidadAnterior; //MENSUALIDAD_ANT,
    private Double mensualidadNueva;    //MENSUALIDAD_NVA,
    private String paterno;				//PATERNO,
    private String materno;				//AS MATERNO
    private String nombre;				//NOMBRE
    private String nombreCompleto;		//NOMBRE_COMPLETO
	private String calle;				//CALLE
	private String colonia;				//COLONIA
	private String cp;					//CP
	private String poblacion;			//POBLACION
	private String estado;				//ESTADO
	private String marca;				//MARCA
	private String tipo;				//tipo
	private String subTipo;				//subtipo
	private String modelo;				//MODELO.
	private String serie;				//serie
	private String telCasa;				//TEL_CASA
	private String telOficina;			//TEL_OFICINA,
	private String telCelular;			//TEL_CELULAR.
	private String correo;				//correo
	
	private Long   idContactado;		//id_contactado
	private Long   idTipoContacto;	//id_tipo_contacto
	private Long   idEstatusSeguimiento;//id_estatus_seguimiento
	private Long   idMotivoRechazo;	//id_motivo_rechazo
	
	private String observaciones;		//Observaciones
	private String correoSeguimiento;	//correo Seguimiento
	
	private Long   idPoliza;
	private Long   idOper;
	
	private String urlEmision; //URL_EMISION
	
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getNumPolizaNueva() {
		return numPolizaNueva;
	}
	public void setNumPolizaNueva(String numPolizaNueva) {
		this.numPolizaNueva = numPolizaNueva;
	}
	public String getTipoPoliza() {
		return tipoPoliza;
	}
	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}
	public Double getPrimaNeta() {
		return primaNeta;
	}
	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}
	public Double getDerechoPoliza() {
		return derechoPoliza;
	}
	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	public Double getPrimaTotal() {
		return primaTotal;
	}
	public void setPrimaTotal(Double primaTotal) {
		this.primaTotal = primaTotal;
	}
	public String getAseguradora() {
		return aseguradora;
	}
	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}
	public String getFechaInicioVigencia() {
		return fechaInicioVigencia;
	}
	public void setFechaInicioVigencia(String fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}
	public String getFechaFinVigencia() {
		return fechaFinVigencia;
	}
	public void setFechaFinVigencia(String fechaFinVigencia) {
		this.fechaFinVigencia = fechaFinVigencia;
	}
	public String getNumPolizaAnt() {
		return numPolizaAnt;
	}
	public void setNumPolizaAnt(String numPolizaAnt) {
		this.numPolizaAnt = numPolizaAnt;
	}
	public Long getPlazoTotal() {
		return plazoTotal;
	}
	public void setPlazoTotal(Long plazoTotal) {
		this.plazoTotal = plazoTotal;
	}
	public Long getPlazoRemanente() {
		return plazoRemanente;
	}
	public void setPlazoRemanente(Long plazoRemanente) {
		this.plazoRemanente = plazoRemanente;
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
	public Double getMensualidadAnterior() {
		return mensualidadAnterior;
	}
	public void setMensualidadAnterior(Double mensualidadAnterior) {
		this.mensualidadAnterior = mensualidadAnterior;
	}
	public Double getMensualidadNueva() {
		return mensualidadNueva;
	}
	public void setMensualidadNueva(Double mensualidadNueva) {
		this.mensualidadNueva = mensualidadNueva;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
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
	public String getSubTipo() {
		return subTipo;
	}
	public void setSubTipo(String subTipo) {
		this.subTipo = subTipo;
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
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
	public Long getIdContactado() {
		return idContactado;
	}
	public void setIdContactado(Long idContactado) {
		this.idContactado = idContactado;
	}
	public Long getIdTipoContacto() {
		return idTipoContacto;
	}
	public void setIdTipoContacto(Long idTipoContacto) {
		this.idTipoContacto = idTipoContacto;
	}
	public Long getIdEstatusSeguimiento() {
		return idEstatusSeguimiento;
	}
	public void setIdEstatusSeguimiento(Long idEstatusSeguimiento) {
		this.idEstatusSeguimiento = idEstatusSeguimiento;
	}
	public Long getIdMotivoRechazo() {
		return idMotivoRechazo;
	}
	public void setIdMotivoRechazo(Long idMotivoRechazo) {
		this.idMotivoRechazo = idMotivoRechazo;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public String getCorreoSeguimiento() {
		return correoSeguimiento;
	}
	public void setCorreoSeguimiento(String correoSeguimiento) {
		this.correoSeguimiento = correoSeguimiento;
	}
	public Long getIdPoliza() {
		return idPoliza;
	}
	public void setIdPoliza(Long idPoliza) {
		this.idPoliza = idPoliza;
	}
	public String getUrlEmision() {
		return urlEmision;
	}
	public void setUrlEmision(String urlEmision) {
		this.urlEmision = urlEmision;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
}