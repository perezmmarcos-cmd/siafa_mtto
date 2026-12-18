package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatFTCatTipoVehiBroker implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private FmatFTCatTipoVehiBrokerId id;
	private Long idTipoUnidadBroker;
	private Long cveRamo;
	
	public FmatFTCatTipoVehiBrokerId getId() {
		return id;
	}
	public void setId(FmatFTCatTipoVehiBrokerId id) {
		this.id = id;
	}
	public Long getIdTipoUnidadBroker() {
		return idTipoUnidadBroker;
	}
	public void setIdTipoUnidadBroker(Long idTipoVehiBroker) {
		this.idTipoUnidadBroker = idTipoVehiBroker;
	}
	public Long getCveRamo() {
		return cveRamo;
	}
	public void setCveRamo(Long cveRamo) {
		this.cveRamo = cveRamo;
	}

	
}
