package finanmadrid.persistencia.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@Entity
@Immutable
public class SqlDatosClienteForma implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7266015875657930152L;

	private String nombre;
	private String fechaFirma;
	private String domicilio;
	private String numeroContrato;
	private Double MontoFinanciado;
	private Long plazo;
	private String fechaPago;
	private String correo;
	private Long idOper;
	private String rfc;
	

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	@Column(name="rfc")
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	@Column(name="correo")
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	@Column(name="nombre")
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	@Column(name="fechA_firma")
	public String getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(String fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	@Column(name="domicilio")
	public String getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}
	
	@Column(name="numero_contrato")
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	@Column(name="monto_financiado")
	public Double getMontoFinanciado() {
		return MontoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		MontoFinanciado = montoFinanciado;
	}
	@Column(name="plazo")
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	@Column(name="fecha_pago")	
	public String getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}
	
	
}