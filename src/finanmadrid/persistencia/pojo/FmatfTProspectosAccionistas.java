package finanmadrid.persistencia.pojo;

/**
 * FmatfTProspectosAccionistas entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTProspectosAccionistas implements java.io.Serializable {

	// Fields

	private Long idProsAccionista;
	private String cargoPublico;
	private Long participacionPorcentaje;
	private Double participacionMonto;
	private FmatfTRegimenAccionista fmatfTRegimenAccionista;
	private FmatfTCatCargoPuestoReal fmatfTCatCargoPuestoReal;
	// Constructors

	/** default constructor */
	public FmatfTProspectosAccionistas() {
	}

	/** minimal constructor */
	public FmatfTProspectosAccionistas(Long idProsAccionista) {
		this.idProsAccionista = idProsAccionista;
	}

	/** full constructor */
	public FmatfTProspectosAccionistas(Long idProsAccionista, String cargoPublico, Long participacionPorcentaje, Double participacionMonto) {
		this.idProsAccionista = idProsAccionista;
		this.cargoPublico = cargoPublico;
		this.participacionPorcentaje = participacionPorcentaje;
		this.participacionMonto = participacionMonto;
	}

	// Property accessors
	
	public Long getIdProsAccionista() {
		return this.idProsAccionista;
	}

	public FmatfTCatCargoPuestoReal getFmatfTCatCargoPuestoReal() {
		return fmatfTCatCargoPuestoReal;
	}

	public void setFmatfTCatCargoPuestoReal(
			FmatfTCatCargoPuestoReal fmatfTCatCargoPuestoReal) {
		this.fmatfTCatCargoPuestoReal = fmatfTCatCargoPuestoReal;
	}

	public void setIdProsAccionista(Long idProsAccionista) {
		this.idProsAccionista = idProsAccionista;
	}

	public String getCargoPublico() {
		return this.cargoPublico;
	}

	public void setCargoPublico(String cargoPublico) {
		this.cargoPublico = cargoPublico;
	}

	public Long getParticipacionPorcentaje() {
		return this.participacionPorcentaje;
	}

	public void setParticipacionPorcentaje(Long participacionPorcentaje) {
		this.participacionPorcentaje = participacionPorcentaje;
	}

	public Double getParticipacionMonto() {
		return this.participacionMonto;
	}

	public void setParticipacionMonto(Double participacionMonto) {
		this.participacionMonto = participacionMonto;
	}

	public FmatfTRegimenAccionista getFmatfTRegimenAccionista() {
		return fmatfTRegimenAccionista;
	}

	public void setFmatfTRegimenAccionista(
			FmatfTRegimenAccionista fmatfTRegimenAccionista) {
		this.fmatfTRegimenAccionista = fmatfTRegimenAccionista;
	}

	
	

}