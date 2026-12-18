package finanmadrid.persistencia.pojo.seguros;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatAseguradoraBroker entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatAseguradoraBroker implements java.io.Serializable {

	
	private static final long serialVersionUID = 1451406489943903560L;

	// Fields
	private FmatfTCatAseguradoraBrokerId id;
	private FmatfTCatAseguradoras fmatfTCatAseguradoras;
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private Long idAseguradoraBroker;
	private String descripcionBroker;
	private Set<FmatfTCotizacionSeguro> fmatfTCotizacionSeguros = new HashSet<FmatfTCotizacionSeguro>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatAseguradoraBroker() {
	}
	
	public FmatfTCatAseguradoraBroker(Long idTipoBroker,
			Long idAseguradora) {
		this.id = new  FmatfTCatAseguradoraBrokerId(idTipoBroker, idAseguradora);
	}
	

	/** minimal constructor */
	public FmatfTCatAseguradoraBroker(FmatfTCatAseguradoraBrokerId id,
			FmatfTCatAseguradoras fmatfTCatAseguradoras,
			FmatfTCatTipoBroker fmatfTCatTipoBroker,
			Long idAseguradoraBroker, String descripcionBroker) {
		this.id = id;
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
		this.idAseguradoraBroker = idAseguradoraBroker;
		this.descripcionBroker = descripcionBroker;
	}

	/** full constructor */
	public FmatfTCatAseguradoraBroker(FmatfTCatAseguradoraBrokerId id,
			FmatfTCatAseguradoras fmatfTCatAseguradoras,
			FmatfTCatTipoBroker fmatfTCatTipoBroker,
			Long idAseguradoraBroker, String descripcionBroker,
			Set<FmatfTCotizacionSeguro> fmatfTCotizacionSeguros) {
		this.id = id;
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
		this.idAseguradoraBroker = idAseguradoraBroker;
		this.descripcionBroker = descripcionBroker;
		this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
	}

	// Property accessors

	public FmatfTCatAseguradoraBrokerId getId() {
		return this.id;
	}

	public void setId(FmatfTCatAseguradoraBrokerId id) {
		this.id = id;
	}

	public FmatfTCatAseguradoras getFmatfTCatAseguradoras() {
		return this.fmatfTCatAseguradoras;
	}

	public void setFmatfTCatAseguradoras(
			FmatfTCatAseguradoras fmatfTCatAseguradoras) {
		this.fmatfTCatAseguradoras = fmatfTCatAseguradoras;
	}

	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return this.fmatfTCatTipoBroker;
	}

	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}

	public Long getIdAseguradoraBroker() {
		return this.idAseguradoraBroker;
	}

	public void setIdAseguradoraBroker(Long idAseguradoraBroker) {
		this.idAseguradoraBroker = idAseguradoraBroker;
	}

	public String getDescripcionBroker() {
		return this.descripcionBroker;
	}

	public void setDescripcionBroker(String descripcionBroker) {
		this.descripcionBroker = descripcionBroker;
	}

	public Set<FmatfTCotizacionSeguro> getFmatfTCotizacionSeguros() {
		return this.fmatfTCotizacionSeguros;
	}

	public void setFmatfTCotizacionSeguros(Set<FmatfTCotizacionSeguro> fmatfTCotizacionSeguros) {
		this.fmatfTCotizacionSeguros = fmatfTCotizacionSeguros;
	}

}