package finanmadrid.persistencia.pojo;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;

public class FmatFTCatUsosBrokerId implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private Long idUso;
	private Long idTipoUnidad;
	
	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return fmatfTCatTipoBroker;
	}
	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}
	public Long getIdUso() {
		return idUso;
	}
	public void setIdUso(Long idUso) {
		this.idUso = idUso;
	}
	public Long getIdTipoUnidad() {
		return idTipoUnidad;
	}
	public void setIdTipoUnidad(Long idTipoUnidad) {
		this.idTipoUnidad = idTipoUnidad;
	}
	
}
