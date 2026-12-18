package finanmadrid.forms.autorizaciones.operadores;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.LimiteAutorizadoAnalista;

/**
 * 
 * @author apelaez
 * @author amarroqu
 */
public class CatalogoOperadoresForm extends AutorizacionBaseForm {
	private static final long serialVersionUID = 1L;
	
	
	private Paginador attPagCatAnalistas;
	private OperadorBean operadorBean;
	private Long idAnalista;
	
	private LimiteAutorizadoAnalista analista;
	
	private List<NombreValor> oficinasList;
	private List<CatPerfiles> perfilesList;
	private boolean facultadHabilitada;
	
	
	
	public void reset(){
		getOperadorBean().reset();
		getAttPagCatAnalistas().init();		
		analista = null;
		perfilesList = null;
		oficinasList = null;
		facultadHabilitada = false;

	}
	
	public LimiteAutorizadoAnalista getAnalista() {
		if (analista == null){
			analista = new LimiteAutorizadoAnalista();
		}
		return analista;
	}
	public void setAnalista(LimiteAutorizadoAnalista analista) {
		this.analista = analista;
	}
	public OperadorBean getOperadorBean() {
		if (operadorBean == null){
			operadorBean = new OperadorBean();
		}
		return operadorBean;
	}
	public void setOperadorBean(OperadorBean analistaBean) {
		this.operadorBean = analistaBean;
	}
	public Paginador getAttPagCatAnalistas() {
		if (attPagCatAnalistas == null){
			attPagCatAnalistas = new Paginador("d-3990001-p");
		}
		return attPagCatAnalistas;
	}
	public void setAttPagCatAnalistas(Paginador attPagCatAnalistas) {
		this.attPagCatAnalistas = attPagCatAnalistas;
	}

	public List<NombreValor> getOficinasList() {
		if (oficinasList == null){
			oficinasList = new ArrayList<NombreValor>();
		}
		return oficinasList;
	}

	public void setOficinasList(List<NombreValor> oficinasList) {
		this.oficinasList = oficinasList;
	}
	
	public List<CatPerfiles> getPerfilesList() {
		if (perfilesList == null){
			perfilesList = new ArrayList<CatPerfiles>();
		}
		return perfilesList;
	}

	public void setPerfilesList(List<CatPerfiles> perfilesList) {
		this.perfilesList = perfilesList;
	}

	public boolean isFacultadHabilitada() {
		return facultadHabilitada;
	}

	public void setFacultadHabilitada(boolean facultadHabilitada) {
		this.facultadHabilitada = facultadHabilitada;
	}

	public Long getIdAnalista() {
		return idAnalista;
	}

	public void setIdAnalista(Long idAnalista) {
		this.idAnalista = idAnalista;
	}

}
