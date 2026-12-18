package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatFTCatMarcaBroker implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private FmatFTCatMarcaBrokerId id;
	private Long 	  idMarcaBroker;

	public FmatFTCatMarcaBrokerId getId() {
		return id;
	}

	public void setId(FmatFTCatMarcaBrokerId id) {
		this.id = id;
	}

	public Long getIdMarcaBroker() {
		return idMarcaBroker;
	}

	public void setIdMarcaBroker(Long idMarcaBroker) {
		this.idMarcaBroker = idMarcaBroker;
	}
	
	
}
