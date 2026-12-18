package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class Campana implements java.io.Serializable {
	
	private Long idProsOper;
	private Long idCotiza;
	private Long ordina;
	private Long confianz;
	private Long extra;
	
	
	public Campana() {
	}

	/** full constructor */
	public Campana(Long idProsOper, Long idCotiza, Long ordina, Long confianz, Long extra) {
		this.idProsOper = idProsOper;
		this.idCotiza = idCotiza;		
		this.ordina = ordina;
		this.confianz = confianz;
		this.extra = extra;

	}
	
	
	public Long getIdCotiza() {
		return idCotiza;
	}
	public void setIdCotiza(Long idCotiza) {
		this.idCotiza = idCotiza;
	}
	public Long getOrdina() {
		return ordina;
	}
	public void setOrdina(Long ordina) {
		this.ordina = ordina;
	}
	public Long getConfianz() {
		return confianz;
	}
	public void setConfianz(Long confianz) {
		this.confianz = confianz;
	}
	public Long getExtra() {
		return extra;
	}
	public void setExtra(Long extra) {
		this.extra = extra;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	

}
