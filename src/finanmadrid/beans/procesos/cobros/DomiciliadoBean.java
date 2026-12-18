package finanmadrid.beans.procesos.cobros;

import finanmadrid.beans.apertura.Personable;

public class DomiciliadoBean implements Personable//,Comparable<DomiciliadoBean>
{		
	private String numeroRecibo;
	private String fechaExigibilidad;
	private String primaNeta; 
	private String iva;
	private String numCuenta;
	private String cveTipoCuenta;
	private String nombre;
	private String paterno;
	private String materno;
	private String referenciaUnica;
	private String contrato;
	private String idBanco;
	private String referncia;
	private String registroPar;
	private String adjuntar;
	
	private String excluir;
	private String modificado;
	
	private String fechaLiquidacion;
	private String cveDevolucion;
	private String descDevolucion;
	private String cveTipoCta;	
	private String importe;
	private String NomCompleto;
	 	
	
	public String getRegistroPar() {
		return registroPar;
	}
	public void setRegistroPar(String registroPar) {
		this.registroPar = registroPar;
	}
	public String getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(String numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	public String getFechaExigibilidad() {
		return fechaExigibilidad;
	}
	public void setFechaExigibilidad(String fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}
	public String getPrimaNeta() {
		return primaNeta;
	}
	public void setPrimaNeta(String primaNeta) {
		this.primaNeta = primaNeta;
	}
	public String getIva() {
		return iva;
	}
	public void setIva(String iva) {
		this.iva = iva;
	}
	public String getNumCuenta() {
		return numCuenta;
	}
	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}
	public String getCveTipoCuenta() {
		return cveTipoCuenta;
	}
	public void setCveTipoCuenta(String cveTipoCuenta) {
		this.cveTipoCuenta = cveTipoCuenta;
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
	public String getIdBanco() {
		return idBanco;
	}
	public void setIdBanco(String idBanco) {
		this.idBanco = idBanco;
	}
	public String getReferncia() {
		return referncia;
	}
	public void setReferncia(String referncia) {
		this.referncia = referncia;
	}
	public String getAdjuntar() {
		return adjuntar;
	}
	public void setAdjuntar(String adjuntar) {
		this.adjuntar = adjuntar;
	}
	public String getFechaLiquidacion() {
		return fechaLiquidacion;
	}
	public void setFechaLiquidacion(String fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}
	public String getCveDevolucion() {
		return cveDevolucion;
	}
	public void setCveDevolucion(String cveDevolucion) {
		this.cveDevolucion = cveDevolucion;
	}
	public String getDescDevolucion() {
		return descDevolucion;
	}
	public void setDescDevolucion(String descDevolucion) {
		this.descDevolucion = descDevolucion;
	}
	public String getCveTipoCta() {
		return cveTipoCta;
	}
	public void setCveTipoCta(String cveTipoCta) {
		this.cveTipoCta = cveTipoCta;
	}
	public String getImporte() {
		return importe;
	}
	public void setImporte(String importe) {
		this.importe = importe;
	}
	
	
	public String getExcluir() {
		return excluir;
	}
	public void setExcluir(String excluir) {
		this.excluir = excluir;
	}
	public String getModificado() {
		return modificado;
	}
	public void setModificado(String modificado) {
		this.modificado = modificado;
	}


	@Override
	public String toString() {
		return "DomiciliadoBean [numeroRecibo=" + numeroRecibo
				+ ", fechaExigibilidad=" + fechaExigibilidad + ", primaNeta="
				+ primaNeta + ", iva=" + iva + ", numCuenta=" + numCuenta
				+ ", cveTipoCuenta=" + cveTipoCuenta + ", nombre=" + nombre
				+ ", paterno=" + paterno + ", materno=" + materno
				+ ", referenciaUnica=" + referenciaUnica + ", contrato="
				+ contrato + ", idBanco=" + idBanco + ", referncia="
				+ referncia + ", registroPar=" + registroPar + ", adjuntar="
				+ adjuntar + ", excluir=" + excluir + ", modificado="
				+ modificado + ", fechaLiquidacion=" + fechaLiquidacion
				+ ", cveDevolucion=" + cveDevolucion + ", descDevolucion="
				+ descDevolucion + ", cveTipoCta=" + cveTipoCta + ", importe="
				+ importe + ", NomCompleto=" + NomCompleto + "]";
	}
	public String getNomCompleto() {
		return NomCompleto;
	}
	public void setNomCompleto(String nomCompleto) {
		NomCompleto = nomCompleto;
	}

//	@Override
//	public int compareTo(DomiciliadoBean o) {
//		return importe.compareToIgnoreCase(o.getImporte());		
//	}

}
