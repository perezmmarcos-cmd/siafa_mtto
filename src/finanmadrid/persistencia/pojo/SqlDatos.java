package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlDatos  implements Serializable{
	private static final long serialVersionUID = 1L;
	private DatosId id;
	private String numeroContrato;
	private String titular;
	private Long recibo;
	private Date fechaVencimiento;
	private Double importe;
	private Double cobrado;
	private Double demoras;
	private Double diferencia;
	private Date fecha;
	private String empresaCobranza;
	private String cobrador;
	private String calle;
	private String colonia;
	private String cp;
	private String poblacion;
	private String estado;
	private String telefono1;
	private String telefono2;
	private String anio;
	private String marca;
	private String modelo;
	private String nombrePropietario;
	private String oficina;
	private Long   idBanco;
	private Long   idTipoCobro;
	
	public Long getIdBanco() {
		return idBanco;
	}
	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}
	
	public Long getIdTipoCobro() {
		return idTipoCobro;
	}
	public void setIdTipoCobro(Long idTipoCobro) {
		this.idTipoCobro = idTipoCobro;
	}
	
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public String getNombrePropietario() {
		return nombrePropietario;
	}
	public void setNombrePropietario(String nombrePropietario) {
		this.nombrePropietario = nombrePropietario;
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
	public String getTelefono1() {
		return telefono1;
	}
	public void setTelefono1(String telefono1) {
		this.telefono1 = telefono1;
	}
	public String getTelefono2() {
		return telefono2;
	}
	public void setTelefono2(String telefono2) {
		this.telefono2 = telefono2;
	}
	public String getAnio() {
		return anio;
	}
	public void setAnio(String anio) {
		this.anio = anio;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public DatosId getId() {
		return id;
	}
	public void setId(DatosId id) {
		this.id = id;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}

	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public Double getCobrado() {
		return cobrado;
	}
	public void setCobrado(Double cobrado) {
		this.cobrado = cobrado;
	}
	public Double getDemoras() {
		return demoras;
	}
	public void setDemoras(Double demoras) {
		this.demoras = demoras;
	}
	public Double getDiferencia() {
		return diferencia;
	}
	public void setDiferencia(Double diferencia) {
		this.diferencia = diferencia;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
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
	
	
}