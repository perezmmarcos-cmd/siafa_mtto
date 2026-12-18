package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwDatosDomicilia entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwDatosDomicilia2 implements java.io.Serializable {

	// Fields

	private VwDatosDomiciliaId2 id;
//	private VwClientesProspecto vwClientesProspecto;
//	private Cotizaciones cotizaciones;
		private Date fechaExigibilidad;
		private String primaNeta;
		private Double iva;
		private String fechaActual;
		private String referenciaUnica;
		private String contrato;
		private String referencia;
		private String esRia;
		private Long idPropietario;
		
		private String cveBanco;
		private Long cveTipoCuenta;
		private String numCuentanumCuenta;
		private String nombre;
		private String paterno;
		private String materno;
		private String numCuenta;
		
		

		public VwDatosDomicilia2() {
			super();
		}
		public VwDatosDomicilia2(VwDatosDomiciliaId2 id,
				Date fechaExigibilidad, String primaNeta, Double iva,
				String fechaActual, String referenciaUnica, String contrato,
				String referencia, String esRia, Long idPropietario,
				String cveBanco, Long cveTipoCuenta, String numCuentanumCuenta,
				String nombre, String paterno, String materno, String numCuenta) {
			super();
			this.id = id;
			this.fechaExigibilidad = fechaExigibilidad;
			this.primaNeta = primaNeta;
			this.iva = iva;
			this.fechaActual = fechaActual;
			this.referenciaUnica = referenciaUnica;
			this.contrato = contrato;
			this.referencia = referencia;
			this.esRia = esRia;
			this.idPropietario = idPropietario;
			this.cveBanco = cveBanco;
			this.cveTipoCuenta = cveTipoCuenta;
			this.numCuentanumCuenta = numCuentanumCuenta;
			this.nombre = nombre;
			this.paterno = paterno;
			this.materno = materno;
			this.numCuenta = numCuenta;
		}
		public VwDatosDomiciliaId2 getId() {
			return id;
		}
		public void setId(VwDatosDomiciliaId2 id) {
			this.id = id;
		}
		public Date getFechaExigibilidad() {
			return fechaExigibilidad;
		}
		public void setFechaExigibilidad(Date fechaExigibilidad) {
			this.fechaExigibilidad = fechaExigibilidad;
		}
		public String getPrimaNeta() {
			return primaNeta;
		}
		public void setPrimaNeta(String primaNeta) {
			this.primaNeta = primaNeta;
		}
		public Double getIva() {
			return iva;
		}
		public void setIva(Double iva) {
			this.iva = iva;
		}
		public String getFechaActual() {
			return fechaActual;
		}
		public void setFechaActual(String fechaActual) {
			this.fechaActual = fechaActual;
		}
		public String getReferenciaUnica() {
			return referenciaUnica;
		}
		public void setReferenciaUnica(String referenciaUnica) {
			this.referenciaUnica = referenciaUnica;
		}
		public String getContrato() {
			return contrato;
		}
		public void setContrato(String contrato) {
			this.contrato = contrato;
		}
		public String getReferencia() {
			return referencia;
		}
		public void setReferencia(String referencia) {
			this.referencia = referencia;
		}
		public String getEsRia() {
			return esRia;
		}
		public void setEsRia(String esRia) {
			this.esRia = esRia;
		}
		public Long getIdPropietario() {
			return idPropietario;
		}
		public void setIdPropietario(Long idPropietario) {
			this.idPropietario = idPropietario;
		}
		public String getCveBanco() {
			return cveBanco;
		}
		public void setCveBanco(String cveBanco) {
			this.cveBanco = cveBanco;
		}
		public Long getCveTipoCuenta() {
			return cveTipoCuenta;
		}
		public void setCveTipoCuenta(Long cveTipoCuenta) {
			this.cveTipoCuenta = cveTipoCuenta;
		}
		public String getNumCuentanumCuenta() {
			return numCuentanumCuenta;
		}
		public void setNumCuentanumCuenta(String numCuentanumCuenta) {
			this.numCuentanumCuenta = numCuentanumCuenta;
		}
		public String getNombre() {
			return nombre;
		}
		public void setNombre(String nombre) {
			this.nombre = nombre;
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
		public String getNumCuenta() {
			return numCuenta;
		}
		public void setNumCuenta(String numCuenta) {
			this.numCuenta = numCuenta;
		}
		
	// Constructors

}