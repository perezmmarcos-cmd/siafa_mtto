package finanmadrid.forms.cobranza.catalogos.empresasCartera;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.EmpresasCartera;

/**
 * @author cchora - Version inicial
 * @author amarroqu - Mantenimiento
 *
 */
@SuppressWarnings("serial")
public class EmpresasCobranzaForm extends BaseForm {
	
	private static String PAGINADOR_PARAM = "d-1333963-p";
	
	private Paginador attPagEmpresas;
	private EmpresasCartera empresasCartera;
	private Cartera cartera;
	
	private Cartera carteraCbo;
	private List<Cartera> carteraList;
	
	private boolean guardarExito;
	
	public void reset() {
		attPagEmpresas = null;
		empresasCartera = null;
		carteraCbo = null;
		cartera = null;
		carteraList = null;
	}

	public EmpresasCartera getEmpresasCartera() {
		if (empresasCartera == null){
			empresasCartera = new EmpresasCartera();
		}
		return empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}

	public Cartera getCarteraCbo() {
		if (carteraCbo == null){
			carteraCbo = new Cartera();
		}
		return carteraCbo;
	}

	public void setCarteraCbo(Cartera carteraCbo) {
		this.carteraCbo = carteraCbo;
	}

	public Paginador getAttPagEmpresas() {
		if (attPagEmpresas == null){
			attPagEmpresas = new Paginador(PAGINADOR_PARAM);
		}
		return attPagEmpresas;
	}

	public void setAttPagEmpresas(Paginador attPagEmpresas) {
		this.attPagEmpresas = attPagEmpresas;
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

	public List<Cartera> getCarteraList() {
		if (carteraList == null){
			carteraList = new ArrayList<Cartera>();
		}
		return carteraList;
	}

	public void setCarteraList(List<Cartera> carteraList) {
		this.carteraList = carteraList;
	}

	public boolean isGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

}
