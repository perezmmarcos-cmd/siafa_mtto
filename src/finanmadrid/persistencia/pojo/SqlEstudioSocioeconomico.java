package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlEstudioSocioeconomico implements Serializable {
	
	private String nombre;
	private String asesor ;
	private Long   idProsOper;
	private String fecha;
	private String numeroContrato;
	private String estudio ;
	private String tipo;
	private String pagoCliente;
	private String usuario;
	private String oficina ;
	
	
    private Long casaOpcion;
    private Long casaFinanmadrid;
    private Long casaProspecto;
    private Long empleoOpcion;
    private Long empleoFinanmadrid;
    private Long empleoProspecto;
    private String observacionesAnalisis;

    
    
    
	public SqlEstudioSocioeconomico(String nombre, String asesor,
			Long idProsOper, String fecha, String numeroContrato,
			String estudio, String tipo, String pagoCliente, String usuario,
			String oficina, Long casaOpcion, Long casaFinanmadrid,
			Long casaProspecto, Long empleoOpcion, Long empleoFinanmadrid,
			Long empleoProspecto, String observacionesAnalisis) {
		super();
		this.nombre = nombre;
		this.asesor = asesor;
		this.idProsOper = idProsOper;
		this.fecha = fecha;
		this.numeroContrato = numeroContrato;
		this.estudio = estudio;
		this.tipo = tipo;
		this.pagoCliente = pagoCliente;
		this.usuario = usuario;
		this.oficina = oficina;
		this.casaOpcion = casaOpcion;
		this.casaFinanmadrid = casaFinanmadrid;
		this.casaProspecto = casaProspecto;
		this.empleoOpcion = empleoOpcion;
		this.empleoFinanmadrid = empleoFinanmadrid;
		this.empleoProspecto = empleoProspecto;
		this.observacionesAnalisis = observacionesAnalisis;
	}



	public SqlEstudioSocioeconomico() {
		super();
	}
	
	
	
	public Long getCasaOpcion() {
		return casaOpcion;
	}



	public void setCasaOpcion(Long casaOpcion) {
		this.casaOpcion = casaOpcion;
	}



	public Long getCasaFinanmadrid() {
		return casaFinanmadrid;
	}



	public void setCasaFinanmadrid(Long casaFinanmadrid) {
		this.casaFinanmadrid = casaFinanmadrid;
	}



	public Long getCasaProspecto() {
		return casaProspecto;
	}



	public void setCasaProspecto(Long casaProspecto) {
		this.casaProspecto = casaProspecto;
	}



	public Long getEmpleoOpcion() {
		return empleoOpcion;
	}



	public void setEmpleoOpcion(Long empleoOpcion) {
		this.empleoOpcion = empleoOpcion;
	}



	public Long getEmpleoFinanmadrid() {
		return empleoFinanmadrid;
	}



	public void setEmpleoFinanmadrid(Long empleoFinanmadrid) {
		this.empleoFinanmadrid = empleoFinanmadrid;
	}



	public Long getEmpleoProspecto() {
		return empleoProspecto;
	}



	public void setEmpleoProspecto(Long empleoProspecto) {
		this.empleoProspecto = empleoProspecto;
	}



	public String getObservacionesAnalisis() {
		return observacionesAnalisis;
	}



	public void setObservacionesAnalisis(String observacionesAnalisis) {
		this.observacionesAnalisis = observacionesAnalisis;
	}



	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getAsesor() {
		return asesor;
	}
	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getEstudio() {
		return estudio;
	}
	public void setEstudio(String estudio) {
		this.estudio = estudio;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getPagoCliente() {
		return pagoCliente;
	}
	public void setPagoCliente(String pagoCliente) {
		this.pagoCliente = pagoCliente;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	

	
	
	
}
