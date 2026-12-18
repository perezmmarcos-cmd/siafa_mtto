package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;

public class FmatFTCatTipoVehiBrokerId implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private Long cveTipoVehiculo;
	
	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}
	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}
	public Long getCveTipoVehiculo() {
		return cveTipoVehiculo;
	}
	public void setCveTipoVehiculo(Long cveTipoVehiculo) {
		this.cveTipoVehiculo = cveTipoVehiculo;
	}
	
}
