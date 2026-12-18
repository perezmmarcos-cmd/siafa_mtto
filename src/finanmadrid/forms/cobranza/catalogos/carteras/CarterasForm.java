package finanmadrid.forms.cobranza.catalogos.carteras;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.FmatfTCatCartera;

/**
 * @author cchora - Version inicial
 * @author amarroqu - Mantenimiento
 *
 */
@SuppressWarnings("serial")
public class CarterasForm extends BaseForm {
	
	private static String PAGINADOR_PARAM = "d-1333963-p";
	
	private Paginador attPagCarteras;
	private Cartera cartera;
	
	private FmatfTCatCartera tipoCartera;
	private List<FmatfTCatCartera> tipoCarteraList;
	
	private CatStatusOperacion statusOperacion;
	private List<CatStatusOperacion> estatusOperacionesList;
	
	private CatEstados estado;
	private List<CatEstados> estadosList;
	
	private double monto;
	private int impagados;
	
	private boolean editable; 
	private String pantalla;
	
	
	public void reset(){
		attPagCarteras = null;
		tipoCartera = null;
		cartera = null;
		tipoCarteraList = null;
	}

	public FmatfTCatCartera getTipoCartera() {
		if (tipoCartera == null){
			tipoCartera = new FmatfTCatCartera();
		}
		return tipoCartera;
	}

	public void setTipoCartera(FmatfTCatCartera carteraCbo) {
		this.tipoCartera = carteraCbo;
	}

	public Paginador getAttPagCarteras() {
		if (attPagCarteras == null){
			attPagCarteras = new Paginador(PAGINADOR_PARAM);
		}
		return attPagCarteras;
	}

	public void setAttPagCarteras(Paginador attPagCarteras) {
		this.attPagCarteras = attPagCarteras;
	}

	public Cartera getCartera() {
		if (cartera == null){
			cartera = new Cartera();
			cartera.setCatCartera(new FmatfTCatCartera());
		}
		return cartera;
	}

	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}

	public List<FmatfTCatCartera> getTipoCarteraList() {
		if (tipoCarteraList == null){
			tipoCarteraList = new ArrayList<FmatfTCatCartera>();
		}
		return tipoCarteraList;
	}

	public void setTipoCarteraList(List<FmatfTCatCartera> carteraList) {
		this.tipoCarteraList = carteraList;
	}

	public List<CatStatusOperacion> getEstatusOperacionesList() {
		if (estatusOperacionesList == null){
			estatusOperacionesList = new ArrayList<CatStatusOperacion>();
		}
		return estatusOperacionesList;
	}

	public void setEstatusOperacionesList(List<CatStatusOperacion> estatusOperacionesList) {
		this.estatusOperacionesList = estatusOperacionesList;
	}

	public List<CatEstados> getEstadosList() {
		if (estadosList == null){
			estadosList = new ArrayList<CatEstados>();
		}
		return estadosList;
	}

	public void setEstadosList(List<CatEstados> estadosList) {
		this.estadosList = estadosList;
	}

	public CatStatusOperacion getStatusOperacion() {
		if (statusOperacion == null){
			statusOperacion = new CatStatusOperacion();
		}
		return statusOperacion;
	}

	public void setStatusOperacion(CatStatusOperacion statusOperacion) {
		this.statusOperacion = statusOperacion;
	}

	public CatEstados getEstado() {
		if (estado == null){
			estado = new CatEstados();
		}
		return estado;
	}

	public void setEstado(CatEstados estado) {
		this.estado = estado;
	}

	public String getPantalla() {
		return pantalla;
	}

	public void setPantalla(String pantalla) {
		this.pantalla = pantalla;
	}

	public boolean getEditable() {
		return editable;
	}

	public void setEditable(boolean editable) {
		this.editable = editable;
	}

	public static String getPAGINADOR_PARAM() {
		return PAGINADOR_PARAM;
	}

	public static void setPAGINADOR_PARAM(String pAGINADORPARAM) {
		PAGINADOR_PARAM = pAGINADORPARAM;
	}

	public double getMonto() {
		return monto;
	}

	public void setMonto(double monto) {
		this.monto = monto;
	}

	public int getImpagados() {
		return impagados;
	}

	public void setImpagados(int impagados) {
		this.impagados = impagados;
	}

}
