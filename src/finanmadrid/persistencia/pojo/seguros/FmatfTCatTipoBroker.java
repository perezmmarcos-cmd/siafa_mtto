package finanmadrid.persistencia.pojo.seguros;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatTipoBroker entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatTipoBroker implements java.io.Serializable {

	// Fields

	private Long idTipoBroker;
	private String descripcion;
	private Long inicioRangoModelo;
	private Long finRangoModelo;
	private Set fmatfTPolizaSeguroses = new HashSet(0);
	private Set fmatfTCatAseguradoraBrokers = new HashSet(0);
	private Set fmatfTCotizacionSeguros = new HashSet(0);
	private Set prospectoOperacioneses = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTCatTipoBroker() {
	}

	/** minimal constructor */
	public FmatfTCatTipoBroker(Long idTipoBroker) {
		this.idTipoBroker = idTipoBroker;
	}

	/** full constructor */
	public FmatfTCatTipoBroker(Long idTipoBroker, String descripcion,
			Long inicioRangoModelo, Long finRangoModelo,
			Set fmatfTPolizaSeguroses, Set fmatfTCatAseguradoraBrokers,
			Set fmatfTCotizacionSeguros, Set prospectoOperacioneses) {
		this.idTipoBroker = idTipoBroker;
		this.descripcion = descripcion;
		this.inicioRangoModelo = inicioRangoModelo;
		this.finRangoModelo = finRangoModelo;
		this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
		this.fmatfTCatAseguradoraBrokers = fmatfTCatAseguradoraBrokers;
		this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
		this.prospectoOperacioneses = prospectoOperacioneses;
	}

	// Property accessors

	public Long getIdTipoBroker() {
		return this.idTipoBroker;
	}

	public void setIdTipoBroker(Long idTipoBroker) {
		this.idTipoBroker = idTipoBroker;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getInicioRangoModelo() {
		return this.inicioRangoModelo;
	}

	public void setInicioRangoModelo(Long inicioRangoModelo) {
		this.inicioRangoModelo = inicioRangoModelo;
	}

	public Long getFinRangoModelo() {
		return this.finRangoModelo;
	}

	public void setFinRangoModelo(Long finRangoModelo) {
		this.finRangoModelo = finRangoModelo;
	}

	public Set getFmatfTPolizaSeguroses() {
		return this.fmatfTPolizaSeguroses;
	}

	public void setFmatfTPolizaSeguroses(Set fmatfTPolizaSeguroses) {
		this.fmatfTPolizaSeguroses = fmatfTPolizaSeguroses;
	}

	public Set getFmatfTCatAseguradoraBrokers() {
		return this.fmatfTCatAseguradoraBrokers;
	}

	public void setFmatfTCatAseguradoraBrokers(Set fmatfTCatAseguradoraBrokers) {
		this.fmatfTCatAseguradoraBrokers = fmatfTCatAseguradoraBrokers;
	}

	public Set getFmatfTCotizacionSeguros() {
		return this.fmatfTCotizacionSeguros;
	}

	public void setFmatfTCotizacionSeguros(Set fmatfTCotizacionSeguros) {
		this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
	}

	public Set getProspectoOperacioneses() {
		return this.prospectoOperacioneses;
	}

	public void setProspectoOperacioneses(Set prospectoOperacioneses) {
		this.prospectoOperacioneses = prospectoOperacioneses;
	}

}