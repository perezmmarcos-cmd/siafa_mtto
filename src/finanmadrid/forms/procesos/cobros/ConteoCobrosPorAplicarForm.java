package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.BaseForm;
import finanmadrid.model.nopersistente.SqlConciliacionCobros;
import finanmadrid.persistencia.pojo.Cobros;

/**
 * 
 * @author amarroqu
 */
public class ConteoCobrosPorAplicarForm extends BaseForm {
	
	private static final long serialVersionUID = 412994145191057146L;
	
	private Long cobrosPendientes;
	private String fechaCobrosAplicados;
	private String filename;
	private List<SqlConciliacionCobros> cobrosAplicadosList;
	private List<Cobros> listaArchivosCobros;
	private Long idCobro;
	
	
	
	
	{
		fechaCobrosAplicados = Parser.shDate(new Date());	
	}
	
	
	
	
	
	public List<Cobros> getListaArchivosCobros() {
		if (listaArchivosCobros == null){
			listaArchivosCobros = new ArrayList<Cobros>();
		}
		return listaArchivosCobros;
	}

	public void setListaArchivosCobros(List<Cobros> listaArchivosCobros) {
		this.listaArchivosCobros = listaArchivosCobros;
	}

	public Long getIdCobro() {
		return idCobro;
	}

	public void setIdCobro(Long idCobro) {
		this.idCobro = idCobro;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public void reset(){
		cobrosPendientes = null;
		cobrosAplicadosList = null;
	}
	
	public Long getCobrosPendientes() {
		return cobrosPendientes;
	}

	public void setCobrosPendientes(Long cobrosPendientes) {
		this.cobrosPendientes = cobrosPendientes;
	}

	public List<SqlConciliacionCobros> getCobrosAplicadosList() {
		if (cobrosAplicadosList == null){
			cobrosAplicadosList = new ArrayList<SqlConciliacionCobros>();
		}
		return cobrosAplicadosList;
	}

	public void setCobrosAplicadosList(List<SqlConciliacionCobros> cobrosAplicadosList) {
		this.cobrosAplicadosList = cobrosAplicadosList;
	}

	public String getFechaCobrosAplicados() {
		return fechaCobrosAplicados;
	}

	public void setFechaCobrosAplicados(String fechaCobrosAplicados) {
		this.fechaCobrosAplicados = fechaCobrosAplicados;
	}


	
}
