package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTStatusPeriodoFactura implements Serializable {

	private FmatfTStatusPeriodoFacturaId id;
	private FmatfTCatEstatusFactura idEstatusFactura;
	
	public FmatfTStatusPeriodoFactura(){
		
	}
	
	public FmatfTStatusPeriodoFactura(FmatfTStatusPeriodoFacturaId id, FmatfTCatEstatusFactura idEstatusFactura){
		super();
		this.id = id;
		this.idEstatusFactura = idEstatusFactura;
	}

	public FmatfTStatusPeriodoFacturaId getId() {
		return id;
	}

	public void setId(FmatfTStatusPeriodoFacturaId id) {
		this.id = id;
	}

	public FmatfTCatEstatusFactura getIdEstatusFactura() {
		return idEstatusFactura;
	}

	public void setIdEstatusFactura(FmatfTCatEstatusFactura idEstatusFactura) {
		this.idEstatusFactura = idEstatusFactura;
	}
	
}
