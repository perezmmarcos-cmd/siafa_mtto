package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;

public class FmatFTCatTipoUnidadBrokerId implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private Long idTipoUnidad;
	
	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}
	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}
	public Long getIdTipoUnidad() {
		return idTipoUnidad;
	}
	public void setIdTipoUnidad(Long idTipoUnidad) {
		this.idTipoUnidad = idTipoUnidad;
	}
	
	
	
}
