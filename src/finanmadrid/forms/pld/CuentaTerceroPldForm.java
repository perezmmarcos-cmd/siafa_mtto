	package finanmadrid.forms.pld;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTCuentaTercero;

public class CuentaTerceroPldForm extends BaseForm{

	private static final long serialVersionUID = 1L;
	
	private Long idCuentaTercero;
	private Long idCotizacion;
	private Long idEstatusCuentaTercero;
	private List<FmatfTCuentaTercero> listaGrid;
	private String verPerfil;

	public List<FmatfTCuentaTercero> getListaGrid() {
		return listaGrid;
	}
		
	public void setListaGrid(List<FmatfTCuentaTercero> listaGrid) {
		this.listaGrid = listaGrid;
	}

	public Long getIdCuentaTercero() {
		return idCuentaTercero;
	}

	public void setIdCuentaTercero(Long idCuentaTercero) {
		this.idCuentaTercero = idCuentaTercero;
	}

	public String getVerPerfil() {
		return verPerfil;
	}

	public void setVerPerfil(String verPerfil) {
		this.verPerfil = verPerfil;
	}

	public Long getIdCotizacion() {
		return idCotizacion;
	}

	public void setIdCotizacion(Long idCotizacion) {
		this.idCotizacion = idCotizacion;
	}

	public Long getIdEstatusCuentaTercero() {
		return idEstatusCuentaTercero;
	}

	public void setIdEstatusCuentaTercero(Long idEstatusCuentaTercero) {
		this.idEstatusCuentaTercero = idEstatusCuentaTercero;
	}

}
