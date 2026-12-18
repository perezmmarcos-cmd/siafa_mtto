package finanmadrid.forms.cobranza.catalogos.empresasCartera;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatEstados;

/**
 * @author cchora - Version inicial
 * @author amarroqu - Mantenimiento
 *
 */
@SuppressWarnings("serial")
public class EmpresasCobranzaAgregarForm extends BaseForm {
	
	private Integer idEmpresaCartera;
	private Short idCartera;
	private String tipoCartera;
	
	private boolean pantallaEdicion;
	private boolean guardarExito;
	
	
	private Cartera cartera;
	private List<Cartera> carteraList;
	
	private String[] zonasSelList;
	private List<CatEstados> zonasList;
	
	private String[] zonasAsgList;
	private List<CatEstados> zonasAsignadasList;
	
	
	public void reset(){
		carteraList = null;
	    zonasAsgList = null;
	}

	public List<Cartera> getCarteraList() {
		if (carteraList == null){
			carteraList = new ArrayList<Cartera>();
		}
		return carteraList;
	}

	public void setCarteraList(List<Cartera> carteraList) {
		this.carteraList = carteraList;
	}

	public List<CatEstados> getZonasAsignadasList() {
		if (zonasAsignadasList == null){
			zonasAsignadasList = new ArrayList<CatEstados>();
		}
		return zonasAsignadasList;
	}

	public void setZonasAsignadasList(List<CatEstados> zonasAsignadasList) {
		this.zonasAsignadasList = zonasAsignadasList;
	}

	public Integer getIdEmpresaCartera() {
		return idEmpresaCartera;
	}

	public void setIdEmpresaCartera(Integer idEmpresaCartera) {
		this.idEmpresaCartera = idEmpresaCartera;
	}

	public List<CatEstados> getZonasList() {
		if (zonasList == null){
			zonasList = new ArrayList<CatEstados>();
		}
		return zonasList;
	}

	public void setZonasList(List<CatEstados> zonasList) {
		this.zonasList = zonasList;
	}

	public boolean isPantallaEdicion() {
		return pantallaEdicion;
	}

	public void setPantallaEdicion(boolean pantallaEdicion) {
		this.pantallaEdicion = pantallaEdicion;
	}

	public boolean isGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public Short getIdCartera() {
		return idCartera;
	}

	public void setIdCartera(Short idCartera) {
		this.idCartera = idCartera;
	}

	public Cartera getCartera() {
		if (cartera == null){
			cartera = new Cartera();
		}
		return cartera;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public String[] getZonasSelList() {
		return zonasSelList;
	}

	public void setZonasSelList(String[] zonasSelList) {
		this.zonasSelList = zonasSelList;
	}

	public String[] getZonasAsgList() {
		return zonasAsgList;
	}

	public void setZonasAsgList(String[] zonasAsgList) {
		this.zonasAsgList = zonasAsgList;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	
}
