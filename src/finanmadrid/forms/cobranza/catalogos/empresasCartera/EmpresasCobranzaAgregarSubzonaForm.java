package finanmadrid.forms.cobranza.catalogos.empresasCartera;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;

/**
 * 
 * 
 * @author amarroqu - Version inicial
 *
 */
@SuppressWarnings("serial")
public class EmpresasCobranzaAgregarSubzonaForm extends BaseForm {
	
	private Integer idEmpresaCartera;
	
	private Short idCartera;
	private String tipoCartera;
	
	private boolean pantallaEdicion;
	private boolean guardarExito;
	
	
	private Cartera cartera;
	
	private Long cveZona;
	private List<CatEstados> zonasList;
	
	private String[] subzonasSelList;
	private List<CatCiudades> subzonasList;
	
	private String[] subzonasAsgList;
	private List<CatCiudades> subzonasAsignadasList;
	
	
	public void reset(){
	}


	public Integer getIdEmpresaCartera() {
		return idEmpresaCartera;
	}


	public void setIdEmpresaCartera(Integer idEmpresaCartera) {
		this.idEmpresaCartera = idEmpresaCartera;
	}


	public Short getIdCartera() {
		return idCartera;
	}


	public void setIdCartera(Short idCartera) {
		this.idCartera = idCartera;
	}


	public String getTipoCartera() {
		return tipoCartera;
	}


	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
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


	public Cartera getCartera() {
		if (cartera == null){
			cartera = new Cartera();
		}
		return cartera;
	}


	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public Long getCveZona() {
		return cveZona;
	}


	public void setCveZona(Long cveZona) {
		this.cveZona = cveZona;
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


	public String[] getSubzonasSelList() {
		if (subzonasSelList == null){
			subzonasSelList = new String[0];
		}
		return subzonasSelList;
	}


	public void setSubzonasSelList(String[] subzonasSelList) {
		this.subzonasSelList = subzonasSelList;
	}


	public List<CatCiudades> getSubzonasList() {
		if (subzonasList == null){
			subzonasList = new ArrayList<CatCiudades>();
		}
		return subzonasList;
	}


	public void setSubzonasList(List<CatCiudades> subzonasList) {
		this.subzonasList = subzonasList;
	}


	public String[] getSubzonasAsgList() {
		if (subzonasAsgList == null){
			subzonasAsgList = new String[0];
		}
		return subzonasAsgList;
	}


	public void setSubzonasAsgList(String[] subzonasAsgList) {
		this.subzonasAsgList = subzonasAsgList;
	}


	public List<CatCiudades> getSubzonasAsignadasList() {
		if (subzonasAsignadasList == null){
			subzonasAsignadasList = new ArrayList<CatCiudades>();
		}
		return subzonasAsignadasList;
	}


	public void setSubzonasAsignadasList(List<CatCiudades> subzonasAsignadasList) {
		this.subzonasAsignadasList = subzonasAsignadasList;
	}

	
}
