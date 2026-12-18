package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class VwDetCarteraDomicilio implements Serializable 
{
	private VwDetCarteraDomicilioId id;

	public VwDetCarteraDomicilioId getId() {
		return id;
	}

	public VwDetCarteraDomicilio() {
		super();
	}

	public VwDetCarteraDomicilio(VwDetCarteraDomicilioId id) {
		super();
		this.id = id;
	}

	public void setId(VwDetCarteraDomicilioId id) {
		this.id = id;
	}
}
