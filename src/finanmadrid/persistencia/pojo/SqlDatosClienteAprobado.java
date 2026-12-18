package finanmadrid.persistencia.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@Entity
@Immutable
public class SqlDatosClienteAprobado implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -4931960241950119778L;
	/**
	 * 
	 */

	private Long idProsOper;
	private String fechaEntrada;
	private Long   idDatosPerNivel;
	private String correoAsesor;
	private String nombreAsesor;
	private String paternoAsesor;
	private String maternoAsesor;
	private Long idNivel1As;
	private Long idNivel2As;
	
	private String usuarioAs;
	private String correoOfi;
	private Long idDatosPerNivelOfi;
	private String nombreOfi;
	private String usuarioOfi;
	
	private Double montoFinanciado;
	private String nombreCliente;
	
	private String correoCte;
	private Long plazo;
	
	@Id
	@Column(name="id_pros_oper")
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	@Column(name="fecha_entrada")
	public String getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}
	
	@Column(name="id_datos_per_nivel")
	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}
	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}
	
	@Column(name="correo_asesor")
	public String getCorreoAsesor() {
		return correoAsesor;
	}
	public void setCorreoAsesor(String correoAsesor) {
		this.correoAsesor = correoAsesor;
	}
	
	@Column(name="nombre_as")
	public String getNombreAsesor() {
		return nombreAsesor;
	}
	public void setNombreAsesor(String nombreAsesor) {
		this.nombreAsesor = nombreAsesor;
	}
	
	@Column(name="paterno_as")
	
	public String getPaternoAsesor() {
		return paternoAsesor;
	}
	public void setPaternoAsesor(String paternoAsesor) {
		this.paternoAsesor = paternoAsesor;
	}
	
	@Column(name="materno_as")
	public String getMaternoAsesor() {
		return maternoAsesor;
	}
	public void setMaternoAsesor(String maternoAsesor) {
		this.maternoAsesor = maternoAsesor;
	}
	
	@Column(name="USUARIO_as")
	public String getUsuarioAs() {
		return usuarioAs;
	}
	public void setUsuarioAs(String usuarioAs) {
		this.usuarioAs = usuarioAs;
	}
	

	@Column(name="monto_financiado")
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
	
	@Column(name="nombre_cte")
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}

	@Column(name="correo_cte")
	public String getCorreoCte() {
		return correoCte;
	}
	public void setCorreoCte(String correoCte) {
		this.correoCte = correoCte;
	}

	@Column(name="plazo")
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	@Column(name="id_nivel_1_as")
	public Long getIdNivel1As() {
		return idNivel1As;
	}
	public void setIdNivel1As(Long idNivel1As) {
		this.idNivel1As = idNivel1As;
	}
	
	@Column(name="id_nivel_2_as")
	public Long getIdNivel2As() {
		return idNivel2As;
	}
	public void setIdNivel2As(Long idNivel2As) {
		this.idNivel2As = idNivel2As;
	}
	
	@Column(name="correo_ofi")
	public String getCorreoOfi() {
		return correoOfi;
	}
	public void setCorreoOfi(String correoOfi) {
		this.correoOfi = correoOfi;
	}
	
	@Column(name="id_datos_per_nivel_ofi")
	public Long getIdDatosPerNivelOfi() {
		return idDatosPerNivelOfi;
	}
	public void setIdDatosPerNivelOfi(Long idDatosPerNivelOfi) {
		this.idDatosPerNivelOfi = idDatosPerNivelOfi;
	}
	
	@Column(name="nombre_ofi")
	public String getNombreOfi() {
		return nombreOfi;
	}
	public void setNombreOfi(String nombreOfi) {
		this.nombreOfi = nombreOfi;
	}
	
	@Column(name="usu_ofi")
	public String getUsuarioOfi() {
		return usuarioOfi;
	}
	public void setUsuarioOfi(String usuarioOfi) {
		this.usuarioOfi = usuarioOfi;
	}
}