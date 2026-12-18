package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatFTCatRamoBroker implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private FmatFTCatRamoBrokerId id;
	private Long idRamoBroker;

	public FmatFTCatRamoBrokerId getId() {
		return id;
	}

	public void setId(FmatFTCatRamoBrokerId id) {
		this.id = id;
	}

	public Long getIdRamoBroker() {
		return idRamoBroker;
	}

	public void setIdRamoBroker(Long idRamoBroker) {
		this.idRamoBroker = idRamoBroker;
	}
	
	
	
}
