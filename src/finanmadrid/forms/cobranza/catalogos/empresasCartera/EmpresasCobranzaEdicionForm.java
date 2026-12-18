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
public class EmpresasCobranzaEdicionForm extends BaseForm {
	
	private static String PAGINADOR_PARAM = "d-1333963-p";
	
	private Paginador attPagEmpresas;
	private Integer idEmpresaCartera;
	private Short idCartera;
	private EmpresasCartera empresasCartera;
	private List<Cartera> carteraList;
	private Long cveEstado;
	
	public void reset(){
		attPagEmpresas = null;
		empresasCartera = null;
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

	public Paginador getAttPagEmpresas() {
		if (attPagEmpresas == null){
			attPagEmpresas = new Paginador(PAGINADOR_PARAM);
		}
		return attPagEmpresas;
	}

	public void setAttPagEmpresas(Paginador attPagEmpresas) {
		this.attPagEmpresas = attPagEmpresas;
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

	public Long getCveEstado() {
		return cveEstado;
	}

	public void setCveEstado(Long cveEstado) {
		this.cveEstado = cveEstado;
	}

}
