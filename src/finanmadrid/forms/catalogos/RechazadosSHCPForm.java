package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;

/**+
 * 
 * @author AMARROQUIN
 * @version 20/07/2015 - version inicial
 */
public class RechazadosSHCPForm extends CatalogosSiafaForm {

	private static final long serialVersionUID = 3549931796517981943L;

	private static String PAGINADOR_PARAM = "d-1333963-p";
	
	private String rfcBuscar;
	private String nombreBuscar;
	private String rfc;
	private String nombre;
	private Long[] idRechazadosArray;
	private Long idRechazado;
	private FormFile archivoRechazados;
	private Paginador attPagRechazados = new Paginador(PAGINADOR_PARAM);

	private List<RechazadosHacienda> rechazadosList = new ArrayList<RechazadosHacienda>();
	private List<SqlCargaArchivos> cargaArchivosList = new ArrayList<SqlCargaArchivos>();
	
	private Boolean guardarExito;
	
	public String getRfcBuscar() {
		return rfcBuscar;
	}

	public void setRfcBuscar(String rfcBuscar) {
		this.rfcBuscar = rfcBuscar;
	}

	public String getNombreBuscar() {
		return nombreBuscar;
	}

	public void setNombreBuscar(String nombreBuscar) {
		this.nombreBuscar = nombreBuscar;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Long getIdRechazado() {
		return idRechazado;
	}

	public void setIdRechazado(Long idRechazados) {
		this.idRechazado = idRechazados;
	}

	public Long[] getIdRechazadosArray() {
		return idRechazadosArray;
	}

	public void setIdRechazadosArray(Long[] idRechazadosArray) {
		this.idRechazadosArray = idRechazadosArray;
	}

	public Paginador getAttPagRechazados() {
		return attPagRechazados;
	}

	public void setAttPagRechazados(Paginador attPagRechazados) {
		this.attPagRechazados = attPagRechazados;
	}

	public List<RechazadosHacienda> getRechazadosList() {
		return rechazadosList;
	}

	public void setRechazadosList(List<RechazadosHacienda> rechazadosList) {
		this.rechazadosList = rechazadosList;
	}

	public FormFile getArchivoRechazados() {
		return archivoRechazados;
	}

	public void setArchivoRechazados(FormFile archivoRechazados) {
		this.archivoRechazados = archivoRechazados;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public List<SqlCargaArchivos> getCargaArchivosList() {
		return cargaArchivosList;
	}

	public void setCargaArchivosList(List<SqlCargaArchivos> cargaArchivosList) {
		this.cargaArchivosList = cargaArchivosList;
	}


}
