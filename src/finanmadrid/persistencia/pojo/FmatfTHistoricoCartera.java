package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTHistoricoCartera entity. @author MyEclipse Persistence Tools
 */

public class FmatfTHistoricoCartera implements java.io.Serializable {

	// Fields

	private static final long serialVersionUID = 1L;
	private Long idCobranza;
	private Date fechaEntrada;
	private Date fechaSalida;
	private String activa;
	private Set<RelDetalleCartera> relDetalleCarteras = new HashSet<RelDetalleCartera>(0);
	private Set<DetalleCartera> detalleCarteras = new HashSet<DetalleCartera>(0);

	// Constructors

	public FmatfTHistoricoCartera(Long idCobranza) {
		this.idCobranza = idCobranza;
	}
	
	/** default constructor */
	public FmatfTHistoricoCartera() {
	}

	/** minimal constructor */
	public FmatfTHistoricoCartera(Long idCobranza, Date fechaEntrada) {
		this.idCobranza = idCobranza;
		this.fechaEntrada = fechaEntrada;
	}

	/** full constructor */
	public FmatfTHistoricoCartera(Long idCobranza, Date fechaEntrada,
			Date fechaSalida, String activa, Set<RelDetalleCartera> relDetalleCarteras,
			Set<DetalleCartera> detalleCarteras) {
		this.idCobranza = idCobranza;
		this.fechaEntrada = fechaEntrada;
		this.fechaSalida = fechaSalida;
		this.activa = activa;
		this.relDetalleCarteras = relDetalleCarteras;
		this.detalleCarteras = detalleCarteras;
	}

	// Property accessors

	public Long getIdCobranza() {
		return this.idCobranza;
	}

	public void setIdCobranza(Long idCobranza) {
		this.idCobranza = idCobranza;
	}

	public Date getFechaEntrada() {
		return this.fechaEntrada;
	}

	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public Date getFechaSalida() {
		return this.fechaSalida;
	}

	public void setFechaSalida(Date fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	public String getActiva() {
		return this.activa;
	}

	public void setActiva(String activa) {
		this.activa = activa;
	}

	public Set<RelDetalleCartera> getRelDetalleCarteras() {
		return this.relDetalleCarteras;
	}

	public void setRelDetalleCarteras(Set<RelDetalleCartera> relDetalleCarteras) {
		this.relDetalleCarteras = relDetalleCarteras;
	}

	public Set<DetalleCartera> getDetalleCarteras() {
		return this.detalleCarteras;
	}

	public void setDetalleCarteras(Set<DetalleCartera> detalleCarteras) {
		this.detalleCarteras = detalleCarteras;
	}

}